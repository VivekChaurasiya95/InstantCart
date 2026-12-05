package com.swiggy.android.dw.renderer.view.ui.view;

import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.o1;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f25760a;

    public k(l lVar) {
        this.f25760a = lVar;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        l lVar = this.f25760a;
        c0 c0Var = lVar.D;
        o1 player = lVar.getPlayer();
        if (player != null) {
            player.v(!in.swiggy.android.widget.clustercard.di.a.u(lVar.B.f25691a));
        }
        o1 player2 = lVar.getPlayer();
        if ((player2 != null ? player2.H() : false) && i2 == 3) {
            q0 q0Var = (q0) c0Var;
            q0Var.getClass();
            q0Var.l(null, com.swiggy.android.dw.renderer.view.utils.analytics.i.f25803a);
            q0 q0Var2 = (q0) c0Var;
            q0Var2.getClass();
            q0Var2.l(null, com.swiggy.android.dw.renderer.view.utils.analytics.h.f25802a);
        } else {
            q0 q0Var3 = (q0) c0Var;
            q0Var3.getClass();
            q0Var3.l(null, com.swiggy.android.dw.renderer.view.utils.analytics.j.f25804a);
        }
        if (i2 == 2) {
            com.swiggy.android.dw.renderer.view.utils.analytics.k kVar = new com.swiggy.android.dw.renderer.view.utils.analytics.k(true);
            q0 q0Var4 = (q0) c0Var;
            q0Var4.getClass();
            q0Var4.l(null, kVar);
            return;
        }
        if (i2 == 3) {
            com.swiggy.android.dw.renderer.view.utils.analytics.k kVar2 = new com.swiggy.android.dw.renderer.view.utils.analytics.k(false);
            q0 q0Var5 = (q0) c0Var;
            q0Var5.getClass();
            q0Var5.l(null, kVar2);
            return;
        }
        if (i2 != 4) {
            return;
        }
        o1 player3 = lVar.getPlayer();
        com.swiggy.android.dw.renderer.view.utils.analytics.e eVar = new com.swiggy.android.dw.renderer.view.utils.analytics.e(player3 != null ? player3.getDuration() : 0L);
        q0 q0Var6 = (q0) c0Var;
        q0Var6.getClass();
        q0Var6.l(null, eVar);
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        l lVar = this.f25760a;
        c0 c0Var = lVar.D;
        o1 player = lVar.getPlayer();
        com.swiggy.android.dw.renderer.view.utils.analytics.d dVar = new com.swiggy.android.dw.renderer.view.utils.analytics.d(player != null ? player.getDuration() : 0L);
        q0 q0Var = (q0) c0Var;
        q0Var.getClass();
        q0Var.l(null, dVar);
    }
}
