package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.source.c0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16911a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.source.u f16912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f16913d;

    public /* synthetic */ t(a aVar, com.google.android.exoplayer2.source.u uVar, c0 c0Var, int i2) {
        this.f16911a = i2;
        this.b = aVar;
        this.f16912c = uVar;
        this.f16913d = c0Var;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16911a;
        c0 c0Var = this.f16913d;
        com.google.android.exoplayer2.source.u uVar = this.f16912c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onLoadCanceled(aVar, uVar, c0Var);
                break;
            case 1:
                cVar.onLoadCompleted(aVar, uVar, c0Var);
                break;
            default:
                cVar.onLoadStarted(aVar, uVar, c0Var);
                break;
        }
    }
}
