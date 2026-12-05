package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.content.Context;
import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4CardKt$SwitchItemAddOverlay$3$1", f = "OpenItemV4Card.kt", l = {1008}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OpenItemV4CardKt$SwitchItemAddOverlay$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f72419a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f72420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f72421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4CardKt$SwitchItemAddOverlay$3$1(Context context, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f72420c = context;
        this.f72421d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OpenItemV4CardKt$SwitchItemAddOverlay$3$1(this.f72420c, this.f72421d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OpenItemV4CardKt$SwitchItemAddOverlay$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        h1 h1Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            float f2 = y.f72822c;
            h1 h1Var2 = this.f72421d;
            if (((com.airbnb.lottie.j) h1Var2.getValue()) == null) {
                this.f72419a = h1Var2;
                this.b = 1;
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(this));
                mVar.t();
                com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(this.f72420c, "https://instamart-media-assets.swiggy.com/IM-PD-Assets/Switch/Final%20%20Lottie/switch_item_add.lottie");
                d0VarK.b(new com.airbnb.lottie.compose.v(mVar, 6));
                d0VarK.a(new com.airbnb.lottie.compose.v(mVar, 7));
                Object objS = mVar.s();
                if (objS == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objS;
                h1Var = h1Var2;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        h1Var = this.f72419a;
        kotlin.l.b(obj);
        float f3 = y.f72822c;
        h1Var.setValue((com.airbnb.lottie.j) obj);
        return Unit.f87273a;
    }
}
