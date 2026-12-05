package in.swiggy.dls.do_component_kit.floatingProgressWidget.ui;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$2$1", f = "FloatingProgressButtonWidget.kt", l = {188}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82901a;
    public final /* synthetic */ in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f82902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f82903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f82904e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$2$1(in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar, h1 h1Var, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f82902c = h1Var;
        this.f82903d = h1Var2;
        this.f82904e = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$2$1(this.b, this.f82902c, this.f82903d, this.f82904e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f82901a;
        h1 h1Var = this.f82903d;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar = this.b;
            Float f2 = aVar.f82892m;
            if (aVar.f82891l == null || f2 == null || f2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((Boolean) h1Var.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            long jFloatValue = (long) (f2.floatValue() * 1000.0f);
            this.f82901a = 1;
            if (n.l(jFloatValue, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (!((Boolean) h1Var.getValue()).booleanValue()) {
            h1 h1Var2 = this.f82904e;
            if (((Boolean) h1Var2.getValue()).booleanValue()) {
                h1Var2.setValue(Boolean.FALSE);
                ((Function0) this.f82902c.getValue()).invoke();
            }
        }
        return Unit.f87273a;
    }
}
