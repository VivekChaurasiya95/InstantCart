package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzqb;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21387a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzgn.zzm f21388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f21389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f21390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.g f21391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.g f21392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c4 f21393h;

    public d4(c4 c4Var, String str, zzgn.zzm zzmVar, BitSet bitSet, BitSet bitSet2, androidx.collection.g gVar, androidx.collection.g gVar2) {
        this.f21393h = c4Var;
        this.f21387a = str;
        this.f21389d = bitSet;
        this.f21390e = bitSet2;
        this.f21391f = gVar;
        this.f21392g = new androidx.collection.g(0);
        for (Integer num : (androidx.collection.c) gVar2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) gVar2.get(num));
            this.f21392g.put(num, arrayList);
        }
        this.b = false;
        this.f21388c = zzmVar;
    }

    public final void a(c cVar) {
        f1 f1Var = (f1) this.f21393h.b;
        int iA = cVar.a();
        Boolean bool = cVar.f21357a;
        if (bool != null) {
            this.f21390e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = cVar.b;
        if (bool2 != null) {
            this.f21389d.set(iA, bool2.booleanValue());
        }
        if (cVar.f21358c != null) {
            Integer numValueOf = Integer.valueOf(iA);
            androidx.collection.g gVar = this.f21391f;
            Long l2 = (Long) gVar.get(numValueOf);
            long jLongValue = cVar.f21358c.longValue() / 1000;
            if (l2 == null || jLongValue > l2.longValue()) {
                gVar.put(Integer.valueOf(iA), Long.valueOf(jLongValue));
            }
        }
        if (cVar.f21359d != null) {
            Integer numValueOf2 = Integer.valueOf(iA);
            androidx.collection.g gVar2 = this.f21392g;
            List arrayList = (List) gVar2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                gVar2.put(Integer.valueOf(iA), arrayList);
            }
            if (cVar.f()) {
                arrayList.clear();
            }
            boolean zZza = zzqb.zza();
            String str = this.f21387a;
            if (zZza && f1Var.f21416g.I(str, t.n0) && cVar.e()) {
                arrayList.clear();
            }
            if (!zzqb.zza() || !f1Var.f21416g.I(str, t.n0)) {
                arrayList.add(Long.valueOf(cVar.f21359d.longValue() / 1000));
                return;
            }
            long jLongValue2 = cVar.f21359d.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    public d4(c4 c4Var, String str) {
        this.f21393h = c4Var;
        this.f21387a = str;
        this.b = true;
        this.f21389d = new BitSet();
        this.f21390e = new BitSet();
        this.f21391f = new androidx.collection.g(0);
        this.f21392g = new androidx.collection.g(0);
    }
}
