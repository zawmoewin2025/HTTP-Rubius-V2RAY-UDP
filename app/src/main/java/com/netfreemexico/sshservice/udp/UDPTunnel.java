package com.netfreemexico.sshservice;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;


import com.netfreemexico.sshservice.config.Settings;
import com.netfreemexico.sshservice.logger.SkStatus;

import com.netfreemexico.sshservice.tunnel.*;
import java.io.File;
import java.io.PrintWriter;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;

public class UDPTunnel {
    private static String udp_server;
    private Context context;
    private UDPListener udpListener;
    private Thread udpService;
    private Process udpProcess;
    private File fileca;
    private File fileConf;
    private String dir;
    private DatagramConnection datagramConnection;
    //Udp Variables
    //private String udp_server;
    private String udp_auth;
    private String udp_obfs;
    private String udp_buffer;
    private String udp_down;
    private String udp_up;
    private String udp_address;
    private String udp_reconect;
    private String udp_listen = "127.0.0.1:1080";
    private String ca_path;
    private String retry = "3";
    private UDPStreamGobbler stream;
    private UDPStreamGobbler error;
    private String estado = "";
    private Settings mConfig;
    private boolean udpActivo = false;
    private boolean reiniciarUdp = false;
    private DatagramSocket socket;
    private InetAddress serverAddress;
    private int serverPort;
    private boolean isConnected;
    private Handler handler;
    private Runnable runnable;

    public UDPTunnel(Context context) {
        this.context = context;
        mConfig = new Settings(context);

        udp_server = mConfig.getPrivString(Settings.UDP_SERVER);
        udp_buffer = mConfig.getPrivString(Settings.UDP_BUFFER);
        udp_auth = mConfig.getPrivString(Settings.UDP_AUTH);
        udp_down = mConfig.getPrivString(Settings.UDP_DOWN);
        udp_obfs = mConfig.getPrivString(Settings.UDP_OBFS);
        udp_up = mConfig.getPrivString(Settings.UDP_UP);
        dir = context.getFilesDir().getPath();
        udpListener = TunnelManagerThread.getUDPListener();
        setUdpProcess();

        String serverIP = udp_server; // Dirección IP del servidor UDP
        int serverPort = 1-65000; // Puerto del servidor UDP
        datagramConnection = new DatagramConnection(serverIP, serverPort);
    }







    UDPStreamGobbler.OnResultListener resultListener = new UDPStreamGobbler.OnResultListener() {
        @Override
        public void onResult(String result) {
            // SkStatus.logInfo(result);
            if (result.contains("no recent network activity")) {
                if (!estado.equals("conexion perdida")) {
                    SkStatus.logInfo("<font color='white'><strong>Sin actividad reciente</strong></font>");
                    estado = "conexion perdida";
                    //udpListener.onConnectionLost();
                    udpListener.onReconnecting();
                    return;
                }
                //detenerUdp();
                //return;
            } else if (result.contains("auth error")) {
                if (!estado.equals("autenticacionfallida")) {
                    SkStatus.logInfo(result);
                    SkStatus.logInfo("<font color='red'><strong>Authentication failed, invalid password/expired/may logged-in on another device</strong></font>");
                    estado = "autenticacionfallida";
                    //udpListener.onAuthFailed();
                    return;
                }
            } else if (result.toLowerCase().contains("connected")) {
                if (!estado.equals("conectado")) {
                    //SkStatus.logInfo(result);
                    SkStatus.logInfo("<font color='#ff7e00'>UDP Connected Successfully</font>");
                    SkStatus.logInfo("<font color='#33964f'>You Have Internet Now</font>");
                    udpListener.onConnected();
                }
                estado = "conectado";
                while (estado.equals("conectado")) {
                    SkStatus.clearPingLogs();

                    try {
                        Thread.sleep(100); // Esperar 2 segundos
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    startTunnel();
                    try {
                        Thread.sleep(7000); // Esperar 2 segundos
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

            }



        }
    };

    private void setUdpProcess() {
        udpService = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    fileca = new File(dir, "zi.ca.crt");
                    ca_path = fileca.getAbsolutePath();
                    InetAddress inetAddress = InetAddress.getByName(udp_server);
                    udp_address = inetAddress.getHostAddress() + ":1-65000";
                    udp_reconect = String.valueOf((Integer.parseInt(udp_buffer) * 5) / 2);
                    String format = String.format("{\n  \"server\": \"%s\",\n  \"obfs\": \"%s\",\n  \"auth_str\": \"%s\",\n  \"up_mbps\": %s,\n  \"down_mbps\": %s,\n  \"retry\": %s,\n  \"retry_interval\": 1,\n  \"socks5\": {\n    \"listen\": \"%s\"\n  },\n  \"insecure\": true,\n  \"ca\": \"%s\",\n  \"recv_window_conn\": %s,\n  \"recv_window\": %s\n}", new Object[]{udp_address, udp_obfs, udp_auth, udp_up, udp_down, retry, udp_listen, ca_path, "196608", null});
                    fileConf = new File(dir, "udp.json");
                    if (!printToFile(fileca, "-----BEGIN CERTIFICATE-----\nMIIDizCCAnOgAwIBAgIUGxLl5Ou4dR1h3c9lUcaM5bp4ZBswDQYJKoZIhvcNAQEL\nBQAwVTELMAkGA1UEBhMCQ04xCzAJBgNVBAgMAkdEMQswCQYDVQQHDAJTWjEUMBIG\nA1UECgwLWklWUE4sIEluYy4xFjAUBgNVBAMMDVpJVlBOIFJvb3QgQ0EwHhcNMjMw\nMjExMDkwMjM1WhcNMzMwMjA4MDkwMjM1WjBVMQswCQYDVQQGEwJDTjELMAkGA1UE\nCAwCR0QxCzAJBgNVBAcMAlNaMRQwEgYDVQQKDAtaSVZQTiwgSW5jLjEWMBQGA1UE\nAwwNWklWUE4gUm9vdCBDQTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEB\nAMQsHTq2UD4WDOvNUFGQuKd0PEitgQzSh12qH9aJ5jnCtbWjqVNDRQSW0ietg4Po\nqOfKLOBvGOJcGkrYlAAynnwsufdkZd2Jj2+FAXloAbMBK5cjqRANfPJ7ns3S5zL2\nt2+Xv/O6H58NL5QksyIHb2Vcosfelwuvj5Lq+MvyqGZikce5IaykgjjV0OsrBnsC\neK4yAeoxsqVixGwmcJDLGOIJDGYcDdaElqJqFCyOjOhLLDymx9JbeOb3DpiRNFNN\nlwXi2rfvpnmpGNwNt9sclWAQTL3cfV4GsCovT02r1qxcAqqRE4U1nqMRqk0KfyQn\nUebOat/0jNJI9YxJByuVBK0CAwEAAaNTMFEwHQYDVR0OBBYEFGk91bjhFZfcKkpm\n5SxVkqnSGhXBMB8GA1UdIwQYMBaAFGk91bjhFZfcKkpm5SxVkqnSGhXBMA8GA1Ud\nEwEB/wQFMAMBAf8wDQYJKoZIhvcNAQELBQADggEBAEr4aeE0ib5/7neEcRWCE1pg\nw0j/958bdaSdQJJvYEpc7brCHhp5lmNJA+MjVcCXCL4/8KfuEcyGNPPSPo7wbuYJ\nO9jsJmQOklfyvlKGJschvc8AZ0E0AGdrgGam1KApjrb6Xly5bqgV4KPBQ7KttBVw\nwFfTm0yjD3nAjaSXi3I/MG+gMGnUXoTMZa3iS2pomBMHLdTksiujbbH7RP9mzPT3\n7UvyVmtw7eQFEjEYceVWHlhXCjL9gpcJiX/wu9XzREDpNCqY2R3zb+ZGYuQD0L5h\nzv0u1CF+Cfkkg8luxol+aWc+1ac/8TGLV1WOGj4FuEMfxQPXWFqhc8VEyxZ/r/w=\n-----END CERTIFICATE-----") || !printToFile(UDPTunnel.this.fileConf, format)) {
                        // detenerUdp();
                      //  udpListener.onError();
                        return;
                    }
                    File file = new File(context.getApplicationInfo().nativeLibraryDir, "libfarikudp.so");
                    String[] strArr = {file.getAbsolutePath(), "client", "--config", fileConf.getAbsolutePath()};
                    udpProcess = new ProcessBuilder(new String[0]).command(strArr).redirectErrorStream(true).start();
                    stream = new UDPStreamGobbler(udpProcess.getInputStream(), resultListener);
                    error = new UDPStreamGobbler(udpProcess.getErrorStream(), resultListener);
                    stream.start();
                    error.start();
                    udpProcess.waitFor();
                } catch (Exception e) {
                  //  SkStatus.logInfo("UDP Tunnel Error: " + e.toString());
                   // udpListener.onError();
                }

            }
        });
    }

    public void iniciarUdp() {
        try {
            if (udpService != null) {
                SkStatus.logInfo("Iniciando Servicio UDP");
                udpListener.onConnecting();
                udpService.start();
            }
        } catch (Exception e) {
            SkStatus.logInfo("Error: al iniciar udp");
        }

    }

    public void detenerUdp() {

        if (udpService != null) {
            SkStatus.logInfo("Deteniendo Servicio UDP");
            udpService.interrupt();
        }

        if (stream != null) {
            stream.setInterrupted(true);
            stream.interrupt();
        }

        if (error != null) {
            error.setInterrupted(true);
            error.interrupt();
        }

        if (udpProcess != null) {
            udpProcess.destroy();
        }
        Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() {
            public void run() {
                UDPTunnel.this.estado = "desconectado";
            }
        }, 1000);

    }

    public void reconectarUDP(){

        if (udpService.isAlive()) {
            udpService.interrupt();
            SkStatus.logInfo("Interrumpiendo UdpService");

        }else {
            try {
                Thread.sleep(5000);
                if (udpService != null) {
                    udpListener.onConnecting();
                    udpService.start();
                }else{
                    SkStatus.logInfo("UdpService es NULO");
                }
            } catch (InterruptedException e) {
                SkStatus.logInfo("No se puedo Iniciar UdpService");
            }

        }
    }

    private boolean printToFile(File file, String str) {
        try {
            PrintWriter printWriter = new PrintWriter(file);
            printWriter.println(str);
            printWriter.flush();
            printWriter.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Inet4Address getIPv4Addresses(InetAddress[] inetAddressArr) {
        for (InetAddress inetAddress : inetAddressArr) {
            if (inetAddress instanceof Inet4Address) {
                return (Inet4Address)inetAddress;
            }
        }
        return null;
    }


    public void startTunnel() {
        enviarDatagramas();
    }

    public void enviarDatagramas() {
        try {
            DatagramSocket socket = new DatagramSocket();
            String mensaje = "Conexión Enviada";
            byte[] sendData = mensaje.getBytes();
            InetAddress serverAddress = InetAddress.getByName(udp_server);
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverAddress, 22);
            socket.send(sendPacket);
            String packetData = new String(sendPacket.getData(), sendPacket.getOffset(), sendPacket.getLength());
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
            SkStatus.logInfo("Error al enviar Conexión");
        }
    }


}