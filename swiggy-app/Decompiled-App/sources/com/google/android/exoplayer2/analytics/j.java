package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.source.c0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16890a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f16891c;

    public /* synthetic */ j(a aVar, c0 c0Var, int i2) {
        this.f16890a = i2;
        this.b = aVar;
        this.f16891c = c0Var;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16890a;
        c0 c0Var = this.f16891c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onDownstreamFormatChanged(aVar, c0Var);
                break;
            default:
                cVar.onUpstreamDiscarded(aVar, c0Var);
                break;
        }
    }
}
