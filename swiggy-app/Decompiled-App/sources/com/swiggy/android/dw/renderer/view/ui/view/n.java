package com.swiggy.android.dw.renderer.view.ui.view;

import android.widget.FrameLayout;
import kotlin.Unit;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f25762a;

    public n(q qVar) {
        this.f25762a = qVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        q qVar = this.f25762a;
        com.swiggy.android.dw.renderer.view.h hVar = qVar.f25765a;
        FrameLayout frameLayout = qVar.f25771h;
        if (zBooleanValue) {
            if (frameLayout != null) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.h(frameLayout, hVar.f25691a, true);
            }
            qVar.setVideoPlayerControlViews(true);
            if (!in.swiggy.android.widget.clustercard.di.a.u(hVar.f25691a)) {
                u1 u1Var = qVar.q;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                qVar.q = kotlinx.coroutines.n.w(qVar.f25768e, null, null, new VideoPlayerControlViews$removeOverlayAfterDuration$1(qVar, null), 3);
            }
        } else {
            if (frameLayout != null) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.h(frameLayout, hVar.f25691a, false);
            }
            qVar.setVideoPlayerControlViews(false);
            u1 u1Var2 = qVar.q;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
        }
        return Unit.f87273a;
    }
}
