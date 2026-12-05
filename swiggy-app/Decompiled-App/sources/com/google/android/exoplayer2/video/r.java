package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.analytics.v;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19837a = 0;
    public final /* synthetic */ in.swiggy.android.widget.horizontal.menu.item.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f19838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19839d;

    public /* synthetic */ r(in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, int i2, long j2) {
        this.b = aVar;
        this.f19839d = i2;
        this.f19838c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f19837a;
        int i3 = this.f19839d;
        long j2 = this.f19838c;
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.b;
        switch (i2) {
            case 0:
                b0 b0Var = (b0) aVar.f73123c;
                int i4 = x.f19759a;
                v vVar = b0Var.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarE = vVar.e((h0) vVar.f16920d.f1070e);
                vVar.i(aVarE, 1018, new com.google.android.exoplayer2.analytics.p(aVarE, i3, j2));
                break;
            default:
                b0 b0Var2 = (b0) aVar.f73123c;
                int i5 = x.f19759a;
                v vVar2 = b0Var2.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarE2 = vVar2.e((h0) vVar2.f16920d.f1070e);
                vVar2.i(aVarE2, 1021, new com.google.android.exoplayer2.analytics.p(aVarE2, j2, i3));
                break;
        }
    }

    public /* synthetic */ r(in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, long j2, int i2) {
        this.b = aVar;
        this.f19838c = j2;
        this.f19839d = i2;
    }
}
