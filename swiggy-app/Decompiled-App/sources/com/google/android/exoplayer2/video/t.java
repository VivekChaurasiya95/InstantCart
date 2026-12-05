package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.analytics.v;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19903a;
    public final /* synthetic */ in.swiggy.android.widget.horizontal.menu.item.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.decoder.d f19904c;

    public /* synthetic */ t(in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, com.google.android.exoplayer2.decoder.d dVar, int i2) {
        this.f19903a = i2;
        this.b = aVar;
        this.f19904c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19903a) {
            case 0:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = this.b;
                com.google.android.exoplayer2.decoder.d dVar = this.f19904c;
                synchronized (dVar) {
                }
                b0 b0Var = (b0) aVar.f73123c;
                int i2 = x.f19759a;
                v vVar = b0Var.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarE = vVar.e((h0) vVar.f16920d.f1070e);
                vVar.i(aVarE, 1020, new com.google.android.exoplayer2.analytics.m(aVarE, 3, dVar));
                break;
            default:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar2 = this.b;
                com.google.android.exoplayer2.decoder.d dVar2 = this.f19904c;
                b0 b0Var2 = (b0) aVar2.f73123c;
                int i3 = x.f19759a;
                v vVar2 = b0Var2.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarG = vVar2.g();
                vVar2.i(aVarG, 1015, new com.google.android.exoplayer2.analytics.m(aVarG, 0, dVar2));
                break;
        }
    }
}
