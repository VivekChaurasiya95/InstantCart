package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5026a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5027c;

    public /* synthetic */ r0(int i2, Object obj, Object obj2) {
        this.f5026a = i2;
        this.b = obj;
        this.f5027c = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(androidx.compose.ui.input.pointer.v vVar, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f5026a;
        Object obj = this.f5027c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Object objK = kotlinx.coroutines.n.k(new CoreTextFieldKt$TextFieldCursorHandle$2$1$1(vVar, (q1) obj2, (androidx.compose.foundation.text.selection.p0) obj, null), dVar);
                return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
            default:
                Object objE = androidx.compose.foundation.gestures.k1.e(vVar, null, new t((androidx.compose.runtime.h1) obj2, (Function1) obj, 1), dVar, 7);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
        }
    }
}
