package in.swiggy.android.swiggylynx.network.dns;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.dns.h;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import okhttp3.Dns;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends h {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f64921a;
    public String b;

    public e(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        this.f64921a = bVar;
    }

    @Override // in.swiggy.android.tejas.dns.h
    public final void b(String str) {
        str.getClass();
        this.b = str;
    }

    @Override // in.swiggy.android.tejas.dns.h
    public final void d(int i2, int i3, String str) {
        str.getClass();
        HashMap map = new HashMap();
        map.put("code", Integer.valueOf(i2));
        map.put("host", str);
        map.put("tries", Integer.valueOf(i3));
        String str2 = this.b;
        if (str2 != null) {
            map.put("hostname", str2);
        }
        this.f64921a.a("lynx_custom_dns_resolution", map);
    }

    @Override // in.swiggy.android.tejas.dns.h, okhttp3.Dns
    public final List lookup(String str) throws Exception {
        str.getClass();
        try {
            return Dns.SYSTEM.lookup(str);
        } catch (Exception e2) {
            w.l("SwiggyLynxDns", e2);
            if ((e2 instanceof NullPointerException) || (e2 instanceof UnknownHostException)) {
                return super.lookup(str);
            }
            throw e2;
        }
    }
}
