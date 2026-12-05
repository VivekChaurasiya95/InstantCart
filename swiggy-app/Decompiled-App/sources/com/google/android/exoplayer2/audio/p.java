package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17038a;
    public final /* synthetic */ in.swiggy.android.widget.compact.item.v2.compose.factory.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.decoder.d f17039c;

    public /* synthetic */ p(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, com.google.android.exoplayer2.decoder.d dVar, int i2) {
        this.f17038a = i2;
        this.b = jVar;
        this.f17039c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17038a) {
            case 0:
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.b;
                com.google.android.exoplayer2.decoder.d dVar = this.f17039c;
                com.google.android.exoplayer2.b0 b0Var = (com.google.android.exoplayer2.b0) jVar.f69783c;
                int i2 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar = b0Var.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarG = vVar.g();
                vVar.i(aVarG, 1007, new com.google.android.exoplayer2.analytics.m(aVarG, 2, dVar));
                break;
            default:
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = this.b;
                com.google.android.exoplayer2.decoder.d dVar2 = this.f17039c;
                synchronized (dVar2) {
                }
                com.google.android.exoplayer2.b0 b0Var2 = (com.google.android.exoplayer2.b0) jVar2.f69783c;
                int i3 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar2 = b0Var2.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarE = vVar2.e((com.google.android.exoplayer2.source.h0) vVar2.f16920d.f1070e);
                vVar2.i(aVarE, 1013, new com.google.android.exoplayer2.analytics.m(aVarE, 1, dVar2));
                break;
        }
    }
}
