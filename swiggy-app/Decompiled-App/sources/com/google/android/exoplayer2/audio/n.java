package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17034a;
    public final /* synthetic */ in.swiggy.android.widget.compact.item.v2.compose.factory.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Exception f17035c;

    public /* synthetic */ n(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Exception exc, int i2) {
        this.f17034a = i2;
        this.b = jVar;
        this.f17035c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17034a;
        Exception exc = this.f17035c;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = this.b;
        switch (i2) {
            case 0:
                com.google.android.exoplayer2.b0 b0Var = (com.google.android.exoplayer2.b0) jVar.f69783c;
                int i3 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar = b0Var.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarG = vVar.g();
                vVar.i(aVarG, 1029, new com.google.android.exoplayer2.analytics.q(aVarG, exc, 2));
                break;
            default:
                com.google.android.exoplayer2.b0 b0Var2 = (com.google.android.exoplayer2.b0) jVar.f69783c;
                int i4 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar2 = b0Var2.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarG2 = vVar2.g();
                vVar2.i(aVarG2, 1014, new com.google.android.exoplayer2.analytics.q(aVarG2, exc, 0));
                break;
        }
    }
}
