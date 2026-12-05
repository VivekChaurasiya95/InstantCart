package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25670a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f25671c;

    public /* synthetic */ x(long j2, Function1 function1, int i2) {
        this.f25670a = i2;
        this.b = j2;
        this.f25671c = function1;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        switch (this.f25670a) {
            case 0:
                Object objE = k1.e(vVar, null, new w(this.b, vVar, this.f25671c, 0), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            default:
                Object objF = androidx.compose.foundation.gestures.w.f(vVar, null, new androidx.compose.foundation.text.b(this.b, vVar, this.f25671c, 3), dVar, 7);
                return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f87273a;
        }
    }
}
