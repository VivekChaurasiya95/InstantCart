package in.swiggy.android.widget.compose.kit;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.compose.kit.PressScaleNode$restartPressCollection$1", f = "ComposeExt.kt", l = {Ed448PrivateKeyParameters.SIGNATURE_SIZE, 115}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PressScaleNode$restartPressCollection$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69837a;
    public final /* synthetic */ p0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PressScaleNode$restartPressCollection$1(p0 p0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = p0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PressScaleNode$restartPressCollection$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PressScaleNode$restartPressCollection$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        if (r6 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69837a;
        p0 p0Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            androidx.compose.animation.core.b bVar = p0Var.q;
            Float f2 = new Float(1.0f);
            this.f69837a = 1;
            if (bVar.f(f2, this) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        this.f69837a = 2;
        ArrayList arrayList = new ArrayList();
        kotlinx.coroutines.flow.j0 j0Var = p0Var.o.f3508a;
        com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(27, arrayList, p0Var);
        j0Var.getClass();
        Object objL = kotlinx.coroutines.flow.j0.l(j0Var, aVar, this);
        if (objL != obj2) {
            objL = Unit.f87273a;
        }
    }
}
