package com.netfreemexico.sshservice.config;

public interface SettingsConstants
{

	// Geral
	public static final String
	AUTO_CLEAR_LOGS_KEY = "autoClearLogs",
	HIDE_LOG_KEY = "hideLog",
	MODO_DEBUG_KEY = "modeDebug",
	MODO_NOTURNO_KEY = "modeNight",
	BLOQUEAR_ROOT_KEY = "blockRoot",
	IDIOMA_KEY = "idioma",
	URL_KEY = "url",
	TETHERING_SUBNET = "tetherSubnet",
	DISABLE_DELAY_KEY = "disableDelaySSH",
	MAXIMO_THREADS_KEY = "numberMaxThreadSocks",
	SSH_COMPRESSION = "data_compression",
    WAKELOCK_KEY = "wakelock",
	//AUTO_PINGER = "auto_ping",
	NETWORK_SPEED = "speed_meter",

	FILTER_APPS = "filterApps",
	FILTER_BYPASS_MODE = "filterBypassMode",
	FILTER_APPS_LIST = "filterAppsList",

	PROXY_IP_KEY = "proxyRemoto",
	PROXY_PORTA_KEY = "proxyRemotoPorta",
	CUSTOM_PAYLOAD_KEY = "proxyPayload",
	PROXY_USAR_DEFAULT_PAYLOAD = "usarDefaultPayload",
	PROXY_USAR_AUTENTICACAO_KEY = "usarProxyAutenticacao"
	;

	public static final String
	CONFIG_PROTEGER_KEY = "protegerConfig",
	CONFIG_MENSAGEM_KEY = "mensagemConfig",
	CONFIG_VALIDADE_KEY = "validadeConfig",
	CONFIG_MENSAGEM_EXPORTAR_KEY = "mensagemConfigExport",
	CONFIG_INPUT_PASSWORD_KEY = "inputPassword",
    USERS_ONLINE_URL = "usersonlineurl",
    CHECKUSER_URL = "checkuserurl"
	;

	// Vpn
	public static final String
	DNSFORWARD_KEY = "dnsForward",
	DNSRESOLVER_KEY = "dnsResolver",
    DNSRESOLVER_KEY1 = "dnsResolver1",
    DNSRESOLVER_KEY2 = "dnsResolver2",
	BYPASS_KEY = "bypassKey",
	UDPFORWARD_KEY = "udpForward",
	UDPRESOLVER_KEY = "udpResolver";

	// SSH
	public static final String
	SERVIDOR_KEY = "sshServer",
	SERVIDOR_PORTA_KEY = "sshPort",
	USUARIO_KEY = "sshUser",
	SENHA_KEY = "sshPass",
	KEYPATH_KEY = "keyPath",
	CHAVE_KEY = "chaveKey",
	NAMESERVER_KEY = "serverNameKey",
	DNS_KEY = "dnsKey",
	PORTA_LOCAL_KEY = "sshPortaLocal",
	PINGER_KEY = "pingerSSH";
	//PINGER = "ping_server";
    
    //LOGIN
    public static final String
    LOGIN_NOMBRE = "loginnombre",
    LOGIN_CORREO = "logincorreo",
    LOGIN_PASS = "loginpass",
    LOGIN_FIREBASEID = "loginfirebaseid",
    LOGIN_TOKENID = "logintokenid",
    LOGIN_GOOGLEID = "logingoogleid",
    LOGIN_PHONE = "loginphone",
    LOGIN_IMAGEURL = "loginimageurl",
    LOGIN_TYPE = "logintype";

	public static final String
	PAYLOAD_DEFAULT = "CONNECT [host_port] [protocol][crlf][crlf]",
	CUSTOM_SNI = "sslSNI";
	// Tunnel Type
	public static final String
	TUNNELTYPE_KEY = "tunnelType",
	TUNNEL_TYPE_SSH_DIRECT = "sshDirect",
	TUNNEL_TYPE_SSH_PROXY = "sshProxy",
	TUNNEL_TYPE_SSH_SSLTUNNEL = "sshSslTunnel";
	;

	public static final String
			UDP_SERVER = "udpserver",
			UDP_AUTH = "udpauth",
			UDP_OBFS = "udpobfs",
			UDP_DOWN = "udpdown",
			UDP_UP = "udpup",
			RECONNECT_UDP = "reconectarudp",
			UDP_BUFFER = "udpbuffer",
    V2RAY_JSON = "v2rayjson";

	public static final int
			bTUNNEL_TYPE_SSH_DIRECT = 1,
			bTUNNEL_TYPE_SSH_PROXY = 2,
			bTUNNEL_TYPE_SSH_SSL = 3,
			bTUNNEL_TYPE_PAY_SSL = 4,
	        bTUNNEL_TYPE_SLOWDNS = 5,
            bTUNNEL_TYPE_UDP = 6,
            bTUNNEL_TYPE_V2RAY = 7;
    
    
}
