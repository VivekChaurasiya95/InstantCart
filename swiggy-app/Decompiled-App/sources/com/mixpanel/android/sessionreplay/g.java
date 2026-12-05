package com.mixpanel.android.sessionreplay;

import android.view.MotionEvent;
import androidx.compose.runtime.s0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements curtains.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23628a;

    public g(h hVar) {
        this.f23628a = hVar;
    }

    @Override // curtains.f
    public final curtains.d intercept(MotionEvent motionEvent, Function1 function1) {
        s0 s0Var = (s0) function1;
        motionEvent.getClass();
        motionEvent.getClass();
        h hVar = this.f23628a;
        if (hVar.f23640m) {
            com.mixpanel.android.sessionreplay.tracking.h hVar2 = hVar.n;
            hVar2.getClass();
            hVar2.b.onTouchEvent(motionEvent);
        }
        return (curtains.d) s0Var.invoke(motionEvent);
    }
}
