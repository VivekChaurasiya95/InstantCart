package defpackage;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WifiManager f88781a;
    public final WifiInfo b;

    public n0(Context context) {
        context.getClass();
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        WifiInfo connectionInfo = null;
        if (systemService == null) {
            c.s("null cannot be cast to non-null type android.net.wifi.WifiManager");
            throw null;
        }
        WifiManager wifiManager = (WifiManager) systemService;
        this.f88781a = wifiManager;
        try {
            connectionInfo = wifiManager.getConnectionInfo();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
        this.b = connectionInfo;
    }

    public final int a() {
        try {
            WifiInfo wifiInfo = this.b;
            if (wifiInfo != null) {
                return wifiInfo.getRssi();
            }
            return -1;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }

    public final String b() {
        try {
            WifiInfo wifiInfo = this.b;
            String ssid = wifiInfo != null ? wifiInfo.getSSID() : null;
            return ssid == null ? "" : ssid;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }

    public final String c() {
        try {
            WifiInfo wifiInfo = this.b;
            String bssid = wifiInfo != null ? wifiInfo.getBSSID() : null;
            return bssid == null ? "" : bssid;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }
}
