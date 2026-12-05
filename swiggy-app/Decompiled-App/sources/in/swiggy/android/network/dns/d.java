package in.swiggy.android.network.dns;

import android.content.SharedPreferences;
import defpackage.w;
import in.swiggy.android.tejas.dns.DnsServer;
import in.swiggy.android.tejas.dns.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60210a;
    public final SharedPreferences b;

    public d(SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        sharedPreferences.getClass();
        this.f60210a = bVar;
        this.b = sharedPreferences;
    }

    public static void f(d dVar, String str, boolean z, String str2, Integer num, Integer num2, Long l2, int i2) {
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            num2 = null;
        }
        if ((i2 & 32) != 0) {
            l2 = null;
        }
        dVar.getClass();
        HashMap map = new HashMap();
        map.put("server", str);
        map.put("did_resolve", Boolean.valueOf(z));
        if (num != null) {
            map.put("code", Integer.valueOf(num.intValue()));
        }
        if (str2 != null) {
            map.put("host", str2);
        }
        if (num2 != null) {
            map.put("tries", Integer.valueOf(num2.intValue()));
        }
        if (l2 != null) {
            map.put("duration", Long.valueOf(l2.longValue()));
        }
        dVar.f60210a.a("priority_dns_resolution", map);
    }

    @Override // in.swiggy.android.tejas.dns.n
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        DnsServer[] dnsServerArrValues = DnsServer.values();
        int length = dnsServerArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            DnsServer dnsServer = dnsServerArrValues[i2];
            String str = "SwiggyAppDnsPrioritisedServerPoints-" + dnsServer.getIp();
            SharedPreferences sharedPreferences = this.b;
            long j2 = sharedPreferences.getLong(str, 0L);
            long j3 = sharedPreferences.getLong("SwiggyAppDnsPrioritisedServerResponseTime-" + dnsServer.getIp(), 0L);
            String str2 = "SwiggyAppDnsPrioritisedServerResponseTimeCount-" + dnsServer.getIp();
            DnsServer[] dnsServerArr = dnsServerArrValues;
            int i3 = length;
            long j4 = sharedPreferences.getLong(str2, 0L);
            arrayList.add(new c(dnsServer, j2, j4 == 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : j3 / j4));
            i2++;
            dnsServerArrValues = dnsServerArr;
            length = i3;
        }
        List listS0 = CollectionsKt.s0(kotlin.comparisons.a.a(new in.swiggy.android.mxn.feature.reels.analytics.a(11), new in.swiggy.android.mxn.feature.reels.analytics.a(12)), arrayList);
        ArrayList arrayList2 = new ArrayList(b0.q(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            arrayList2.add(((c) it.next()).a());
        }
        return arrayList2;
    }

    @Override // in.swiggy.android.tejas.dns.n
    public final void b(String str, DnsServer dnsServer, boolean z, long j2) {
        str.getClass();
        dnsServer.getClass();
        f(this, dnsServer.getIp(), z, str, null, null, Long.valueOf(j2), 24);
    }

    @Override // in.swiggy.android.tejas.dns.n
    public final void c(int i2, int i3, String str) {
        str.getClass();
        f(this, str, true, null, Integer.valueOf(i2), Integer.valueOf(i3), null, 32);
    }

    @Override // in.swiggy.android.tejas.dns.n
    public final void d(DnsServer dnsServer) {
        dnsServer.getClass();
        SharedPreferences sharedPreferences = this.b;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strK = w.k("SwiggyAppDnsPrioritisedServerPoints-", dnsServer.getIp());
        editorEdit.putLong(strK, sharedPreferences.getLong(strK, 0L) - 1);
        editorEdit.apply();
    }

    @Override // in.swiggy.android.tejas.dns.n
    public final void e(DnsServer dnsServer, long j2) {
        dnsServer.getClass();
        SharedPreferences sharedPreferences = this.b;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strK = w.k("SwiggyAppDnsPrioritisedServerResponseTimeCount-", dnsServer.getIp());
        long j3 = sharedPreferences.getLong(strK, 0L);
        boolean z = j3 > 100000000;
        editorEdit.putLong(strK, z ? 2L : 1 + j3);
        String strK2 = w.k("SwiggyAppDnsPrioritisedServerResponseTime-", dnsServer.getIp());
        long j4 = sharedPreferences.getLong(strK2, 0L);
        if (z) {
            editorEdit.putLong(strK2, (j4 / j3) + j2);
        } else {
            editorEdit.putLong(strK2, j4 + j2);
        }
        editorEdit.apply();
    }
}
