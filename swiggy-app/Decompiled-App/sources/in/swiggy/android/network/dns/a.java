package in.swiggy.android.network.dns;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.dns.h;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60206a;

    public a(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f60206a = bVar;
    }

    @Override // in.swiggy.android.tejas.dns.h
    public final void b(String str) {
        str.getClass();
        HashMap map = new HashMap();
        map.put("resolution_type", ComposeSessionReplayConstants.Modes.CUSTOM);
        this.f60206a.a("dns_resolution", map);
    }

    @Override // in.swiggy.android.tejas.dns.h
    public final void c(String str, UnknownHostException unknownHostException) {
        str.getClass();
        e(str, ComposeSessionReplayConstants.Modes.CUSTOM, unknownHostException);
    }

    @Override // in.swiggy.android.tejas.dns.h
    public final void d(int i2, int i3, String str) {
        str.getClass();
        HashMap map = new HashMap();
        map.put("code", Integer.valueOf(i2));
        map.put("host", str);
        map.put("tries", Integer.valueOf(i3));
        this.f60206a.a("custom_dns_resolution", map);
    }

    public final void e(String str, String str2, UnknownHostException unknownHostException) {
        HashMap mapS = com.airbnb.lottie.compose.a.s("host", str, "failure_type", "unknown_host");
        mapS.put("resolution_type", str2);
        String message = unknownHostException.getMessage();
        if (message == null) {
            message = "Unknown Error";
        }
        mapS.put("message", message);
        this.f60206a.a("dns_failure", mapS);
    }

    @Override // in.swiggy.android.tejas.dns.h, okhttp3.Dns
    public final List lookup(String str) throws Exception {
        str.getClass();
        try {
            List<InetAddress> listLookup = Dns.SYSTEM.lookup(str);
            HashMap map = new HashMap();
            map.put("resolution_type", "native");
            this.f60206a.a("dns_resolution", map);
            return listLookup;
        } catch (Exception e2) {
            if (e2 instanceof NullPointerException) {
                w.l("SwiggyAppDns", e2);
                return super.lookup(str);
            }
            if (e2 instanceof UnknownHostException) {
                e(str, "native", (UnknownHostException) e2);
                return super.lookup(str);
            }
            w.l("SwiggyAppDns", e2);
            throw e2;
        }
    }
}
