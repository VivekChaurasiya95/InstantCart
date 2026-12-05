package com.google.android.gms.ads.internal.client;

import com.google.android.gms.internal.ads.zzbma;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c2 extends zzbma {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f20073a;

    @Override // com.google.android.gms.internal.ads.zzbmb
    public final void zzb(List list) {
        ArrayList arrayList;
        d2 d2Var = this.f20073a;
        synchronized (d2Var.f20076a) {
            d2Var.f20077c = false;
            d2Var.f20078d = true;
            arrayList = new ArrayList(d2Var.b);
            d2Var.b.clear();
        }
        d2.a(list);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            in.swiggy.android.mxn.ads.c cVar = ((in.swiggy.android.mxn.ads.a) arrayList.get(i2)).f58262a;
            in.swiggy.android.commons.utils.w.e("GoogleAdsManagerV2", "Google Ads SDK initialized successfully");
            cVar.f58267d = true;
            cVar.f58268e = false;
        }
    }
}
