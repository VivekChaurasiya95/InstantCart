package com.swiggy.android.dw.renderer.view.ui.view;

import com.google.android.exoplayer2.ui.x0;
import com.google.android.exoplayer2.ui.y0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f25763a;

    public o(q qVar) {
        this.f25763a = qVar;
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubMove(y0 y0Var, long j2) {
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubStart(y0 y0Var, long j2) {
    }

    @Override // com.google.android.exoplayer2.ui.x0
    public final void onScrubStop(y0 y0Var, long j2, boolean z) {
        c0 c0Var = this.f25763a.f25766c;
        com.swiggy.android.dw.renderer.view.utils.analytics.f fVar = new com.swiggy.android.dw.renderer.view.utils.analytics.f(j2);
        q0 q0Var = (q0) c0Var;
        q0Var.getClass();
        q0Var.l(null, fVar);
    }
}
