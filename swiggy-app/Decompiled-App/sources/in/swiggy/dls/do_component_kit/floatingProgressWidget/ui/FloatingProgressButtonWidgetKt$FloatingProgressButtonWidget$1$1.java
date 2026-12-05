package in.swiggy.dls.do_component_kit.floatingProgressWidget.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.u2;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.do_component_kit.floatingProgressWidget.ui.FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1", f = "FloatingProgressButtonWidget.kt", l = {164}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f82896a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a f82897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f82898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f82899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f82900f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1(in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar, h1 h1Var, h1 h1Var2, u2 u2Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f82897c = aVar;
        this.f82898d = h1Var;
        this.f82899e = h1Var2;
        this.f82900f = u2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1 floatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1 = new FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1(this.f82897c, this.f82898d, this.f82899e, this.f82900f, dVar);
        floatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1.b = obj;
        return floatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingProgressButtonWidgetKt$FloatingProgressButtonWidget$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005d -> B:22:0x0060). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f82896a;
        h1 h1Var = this.f82898d;
        u2 u2Var = this.f82900f;
        h1 h1Var2 = this.f82899e;
        if (i2 == 0) {
            l.b(obj);
            if (this.f82897c.f82881a <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || ((Boolean) h1Var2.getValue()).booleanValue()) {
                if (!((Boolean) h1Var2.getValue()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                return Unit.f87273a;
            }
            if (u2Var.i() > 0 || !n.u(d0Var) || ((Boolean) h1Var2.getValue()).booleanValue()) {
                if (!((Boolean) h1Var2.getValue()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                return Unit.f87273a;
            }
            this.b = d0Var;
            this.f82896a = 1;
            if (n.l(100L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        if (!((Boolean) h1Var2.getValue()).booleanValue()) {
            u2Var.j(u2Var.i() - 100);
        }
        if (u2Var.i() > 0) {
        }
        if (!((Boolean) h1Var2.getValue()).booleanValue()) {
            ((Function0) h1Var.getValue()).invoke();
        }
        return Unit.f87273a;
    }
}
