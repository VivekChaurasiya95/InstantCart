package com.google.android.exoplayer2.source.rtsp;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.source.d1;
import com.google.android.exoplayer2.upstream.h0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f18772a;
    public final h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d1 f18773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f18776f;

    public q(r rVar, t tVar, int i2, d dVar) {
        this.f18776f = rVar;
        this.f18772a = new p(rVar, tVar, i2, dVar);
        this.b = new h0(a1.i(55, i2, "ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper "));
        d1 d1Var = new d1(rVar.f18777a, null, null);
        this.f18773c = d1Var;
        d1Var.f18246f = rVar.f18778c;
    }

    public final void a() {
        if (this.f18774d) {
            return;
        }
        this.f18772a.b.f18722h = true;
        this.f18774d = true;
        r rVar = this.f18776f;
        ArrayList arrayList = rVar.f18780e;
        rVar.p = true;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            rVar.p &= ((q) arrayList.get(i2)).f18774d;
        }
    }
}
