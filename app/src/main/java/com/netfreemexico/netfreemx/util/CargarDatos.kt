package com.netfreemexico.netfreemx.util

import android.app.Activity
import android.content.Context
import android.content.SharedPreferences
import com.netfreemexico.netfreemx.listener.OnDataSaved
import com.netfreemexico.sshservice.config.Settings

class CargarDatos {
    fun saveDataBackground(
        activity: Activity,
        context: Context?,
        pos1: Int,
        listener: OnDataSaved
    ) {
        Thread {
            try {
                val mConfig = Settings(context)
                val prefs: SharedPreferences = mConfig.prefsPrivate
                val edit = prefs.edit()
                val config = ConfigUtil(context)
                val isservercustom =
                    config.serversArray.getJSONObject(pos1).getBoolean("isCustomServer")
                val ssh_server = config.serversArray.getJSONObject(pos1).getString("ServerIP")
                val remote_proxy = config.serversArray.getJSONObject(pos1).getString("ProxyIP")
                val proxy_port = config.serversArray.getJSONObject(pos1).getString("ProxyPort")
                val ssh_user = config.serversArray.getJSONObject(pos1).getString("ServerUser")
                val ssh_pass = config.serversArray.getJSONObject(pos1).getString("ServerPass")
                val ssh_port = config.serversArray.getJSONObject(pos1).getString("ServerPort")
                val ssl_port = config.serversArray.getJSONObject(pos1).getString("SSLPort")
                val payload = config.serversArray.getJSONObject(pos1).getString("Payload")
                val sni = config.serversArray.getJSONObject(pos1).getString("SNI")
                val chaveKey = config.serversArray.getJSONObject(pos1).getString("Slowchave")
                val serverNameKey = config.serversArray.getJSONObject(pos1).getString("Nameserver")
                val dnsKey = config.serversArray.getJSONObject(pos1).getString("Slowdns")
                val usersurl = config.serversArray.getJSONObject(pos1).getString("UsersOnlineURL")
                val checkuserurl = config.serversArray.getJSONObject(pos1).getString("CheckUserURL")
                if (isservercustom) {
                    edit.putString(Settings.USUARIO_KEY, ssh_user)
                    edit.putString(Settings.SENHA_KEY, ssh_pass)
                } else {
                    edit.putString(Settings.USUARIO_KEY, Utils.gettoken(context))
                    edit.putString(Settings.SENHA_KEY, Utils.gettoken(context))
                }
                edit.putString(Settings.SERVIDOR_KEY, ssh_server)
                edit.putString(Settings.PROXY_IP_KEY, remote_proxy)
                edit.putString(Settings.PROXY_PORTA_KEY, proxy_port)
                edit.putString(Settings.USERS_ONLINE_URL, usersurl)
                edit.putString(Settings.CHECKUSER_URL, checkuserurl)
                val sslType = config.serversArray.getJSONObject(pos1).getBoolean("isSSL")
                val sslpayload = config.serversArray.getJSONObject(pos1).getBoolean("isPayloadSSL")
                val inject = config.serversArray.getJSONObject(pos1).getBoolean("isInject")
                val direct = config.serversArray.getJSONObject(pos1).getBoolean("isDirect")
                val slow = config.serversArray.getJSONObject(pos1).getBoolean("isSlow")
                //SSH DIRECT
                if (direct) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_DIRECT)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply()
                    prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply()
                    prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                }

                //SSH PROXY
                if (inject) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_PROXY)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply()
                    prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply()
                    prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                }


                //SSH SSL
                if (sslType) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, true).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_SSL)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssl_port).apply()
                    prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply()
                    prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                    prefs.edit().putString(Settings.CUSTOM_SNI, sni).apply()
                }
                //SSL PAYLOAD
                if (sslpayload) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_PAY_SSL)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssl_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                    prefs.edit().putString(Settings.CUSTOM_SNI, sni).apply()
                }


                //SLOW DIRECT
                if (slow) {
                    prefs.edit().putString(Settings.CHAVE_KEY, chaveKey).apply()
                    prefs.edit().putString(Settings.NAMESERVER_KEY, serverNameKey).apply()
                    prefs.edit().putString(Settings.DNS_KEY, dnsKey).apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply()
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, true).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SLOWDNS)
                        .apply()
                }
                edit.putInt("LastSelectedServer", pos1)
                edit.apply()
                activity.runOnUiThread { listener.onSaved() }
            } catch (e: Exception) {
                activity.runOnUiThread { listener.onError(e) }
                //Toasty.error(context,e.getMessage(), Toast.LENGTH_LONG, true).show();
            }
        }.start()
    }

    fun loadDataBackground(context: Context?) {
        Thread {
            try {
                val mConfig = Settings(context)
                val prefs: SharedPreferences = mConfig.prefsPrivate
                val edit = prefs.edit()
                val config = ConfigUtil(context)
                val pos1 = prefs.getInt("LastSelectedServer", 0)
                val isservercustom =
                    config.serversArray.getJSONObject(pos1).getBoolean("isCustomServer")
                val ssh_server = config.serversArray.getJSONObject(pos1).getString("ServerIP")
                val remote_proxy = config.serversArray.getJSONObject(pos1).getString("ProxyIP")
                val proxy_port = config.serversArray.getJSONObject(pos1).getString("ProxyPort")
                val ssh_user = config.serversArray.getJSONObject(pos1).getString("ServerUser")
                val ssh_pass = config.serversArray.getJSONObject(pos1).getString("ServerPass")
                val ssh_port = config.serversArray.getJSONObject(pos1).getString("ServerPort")
                val ssl_port = config.serversArray.getJSONObject(pos1).getString("SSLPort")
                val payload = config.serversArray.getJSONObject(pos1).getString("Payload")
                val sni = config.serversArray.getJSONObject(pos1).getString("SNI")
                val chaveKey = config.serversArray.getJSONObject(pos1).getString("Slowchave")
                val serverNameKey = config.serversArray.getJSONObject(pos1).getString("Nameserver")
                val dnsKey = config.serversArray.getJSONObject(pos1).getString("Slowdns")
                val usersurl = config.serversArray.getJSONObject(pos1).getString("UsersOnlineURL")
                val checkuserurl = config.serversArray.getJSONObject(pos1).getString("CheckUserURL")
                if (isservercustom) {
                    edit.putString(Settings.USUARIO_KEY, ssh_user)
                    edit.putString(Settings.SENHA_KEY, ssh_pass)
                } else {
                    edit.putString(Settings.USUARIO_KEY, Utils.gettoken(context))
                    edit.putString(Settings.SENHA_KEY, Utils.gettoken(context))
                }
                edit.putString(Settings.SERVIDOR_KEY, ssh_server)
                edit.putString(Settings.PROXY_IP_KEY, remote_proxy)
                edit.putString(Settings.PROXY_PORTA_KEY, proxy_port)
                edit.putString(Settings.USERS_ONLINE_URL, usersurl)
                edit.putString(Settings.CHECKUSER_URL, checkuserurl)
                val sslType = config.serversArray.getJSONObject(pos1).getBoolean("isSSL")
                val sslpayload = config.serversArray.getJSONObject(pos1).getBoolean("isPayloadSSL")
                val inject = config.serversArray.getJSONObject(pos1).getBoolean("isInject")
                val direct = config.serversArray.getJSONObject(pos1).getBoolean("isDirect")
                val slow = config.serversArray.getJSONObject(pos1).getBoolean("isSlow")
                //SSH DIRECT
                if (direct) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_DIRECT)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply()
                    prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply()
                    prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                }

                //SSH PROXY
                if (inject) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_PROXY)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply()
                    prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply()
                    prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                }


                //SSH SSL
                if (sslType) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, true).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SSH_SSL)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssl_port).apply()
                    prefs.edit().putString(Settings.PROXY_IP_KEY, remote_proxy).apply()
                    prefs.edit().putString(Settings.PROXY_PORTA_KEY, proxy_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                    prefs.edit().putString(Settings.CUSTOM_SNI, sni).apply()
                }
                //SSL PAYLOAD
                if (sslpayload) {
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, false).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_PAY_SSL)
                        .apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssl_port).apply()
                    prefs.edit().putString(Settings.CUSTOM_PAYLOAD_KEY, payload).apply()
                    prefs.edit().putString(Settings.CUSTOM_SNI, sni).apply()
                }


                //SLOW DIRECT
                if (slow) {
                    prefs.edit().putString(Settings.CHAVE_KEY, chaveKey).apply()
                    prefs.edit().putString(Settings.NAMESERVER_KEY, serverNameKey).apply()
                    prefs.edit().putString(Settings.DNS_KEY, dnsKey).apply()
                    prefs.edit().putString(Settings.SERVIDOR_KEY, ssh_server).apply()
                    prefs.edit().putString(Settings.SERVIDOR_PORTA_KEY, ssh_port).apply()
                    prefs.edit().putBoolean(Settings.PROXY_USAR_DEFAULT_PAYLOAD, true).apply()
                    prefs.edit().putInt(Settings.TUNNELTYPE_KEY, Settings.bTUNNEL_TYPE_SLOWDNS)
                        .apply()
                }
                edit.apply()
            } catch (e: Exception) {
                //Toasty.error(context,e.getMessage(), Toast.LENGTH_LONG, true).show();
            }
        }.start()
    }
}