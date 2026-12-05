package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.ui.input.pointer.PointerEventPass;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.addbutton.AddItemButtonV2Kt$AddItemButtonV2Impl$1$1$1", f = "AddItemButtonV2.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {1, 6, 0})
final class AddItemButtonV2Kt$AddItemButtonV2Impl$1$1$1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f44071c;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AddItemButtonV2Kt$AddItemButtonV2Impl$1$1$1 addItemButtonV2Kt$AddItemButtonV2Impl$1$1$1 = new AddItemButtonV2Kt$AddItemButtonV2Impl$1$1$1(2, dVar);
        addItemButtonV2Kt$AddItemButtonV2Impl$1$1$1.f44071c = obj;
        return addItemButtonV2Kt$AddItemButtonV2Impl$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddItemButtonV2Kt$AddItemButtonV2Impl$1$1$1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        if (r6 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.g0 g0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f44071c;
            PointerEventPass pointerEventPass = PointerEventPass.Final;
            this.f44071c = g0Var;
            this.b = 1;
            if (k1.a(g0Var, false, pointerEventPass, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f44071c;
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) obj;
        if (qVar != null && !qVar.l()) {
            qVar.a();
        }
        return Unit.f87273a;
        PointerEventPass pointerEventPass2 = PointerEventPass.Final;
        this.f44071c = null;
        this.b = 2;
        obj = k1.j(g0Var, pointerEventPass2, this);
    }
}
