package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", f = "CoreTextField.kt", l = {346}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4522a;
    public final /* synthetic */ androidx.compose.foundation.relocation.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.y f4523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f4524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m2 f4525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.input.r f4526f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(androidx.compose.foundation.relocation.c cVar, androidx.compose.ui.text.input.y yVar, i1 i1Var, m2 m2Var, androidx.compose.ui.text.input.r rVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f4523c = yVar;
        this.f4524d = i1Var;
        this.f4525e = m2Var;
        this.f4526f = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(this.b, this.f4523c, this.f4524d, this.f4525e, this.f4526f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.geometry.c cVarB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f4522a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            p1 p1Var = this.f4524d.f4756a;
            androidx.compose.ui.text.x0 x0Var = this.f4525e.f4920a;
            this.f4522a = 1;
            int iB = this.f4526f.b(androidx.compose.ui.text.a1.e(this.f4523c.b));
            if (iB < x0Var.f8700a.f8684a.b.length()) {
                cVarB = x0Var.b(iB);
            } else {
                cVarB = iB != 0 ? x0Var.b(iB - 1) : new androidx.compose.ui.geometry.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, (int) (u1.a(p1Var.b, p1Var.f5011g, p1Var.f5012h, u1.f5252a, 1) & 4294967295L));
            }
            Object objA = this.b.a(cVarB, this);
            if (objA != coroutineSingletons) {
                objA = Unit.f87273a;
            }
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
