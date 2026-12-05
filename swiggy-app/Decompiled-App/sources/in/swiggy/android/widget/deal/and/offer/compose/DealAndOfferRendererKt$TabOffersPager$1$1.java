package in.swiggy.android.widget.deal.and.offer.compose;

import androidx.compose.foundation.pager.f0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.deal.and.offer.compose.kit.t;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.deal.and.offer.compose.DealAndOfferRendererKt$TabOffersPager$1$1", f = "DealAndOfferRenderer.kt", l = {538}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DealAndOfferRendererKt$TabOffersPager$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70027a;
    public final /* synthetic */ f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f70028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f70029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f70030e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealAndOfferRendererKt$TabOffersPager$1$1(f0 f0Var, ArrayList arrayList, y yVar, t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = f0Var;
        this.f70028c = arrayList;
        this.f70029d = yVar;
        this.f70030e = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DealAndOfferRendererKt$TabOffersPager$1$1(this.b, this.f70028c, this.f70029d, this.f70030e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DealAndOfferRendererKt$TabOffersPager$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f70027a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.pager.d(this.b, 10));
            p pVar = new p(this.f70028c, this.f70029d, this.f70030e, 1);
            this.f70027a = 1;
            if (f0VarY.collect(pVar, this) == coroutineSingletons) {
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
