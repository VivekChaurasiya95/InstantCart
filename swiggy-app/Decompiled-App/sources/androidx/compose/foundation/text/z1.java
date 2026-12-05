package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5309a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z1(Object obj, int i2) {
        this.f5309a = i2;
        this.b = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f5309a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                androidx.compose.foundation.text.selection.p0 p0Var = (androidx.compose.foundation.text.selection.p0) obj;
                Object objE = androidx.compose.foundation.text.selection.y.e(vVar, p0Var.z, p0Var.y, dVar);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            default:
                Object objE2 = androidx.compose.foundation.gestures.k1.e(vVar, null, new androidx.compose.material.b2(10, (Function0) obj), dVar, 7);
                return objE2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE2 : Unit.f87273a;
        }
    }
}
