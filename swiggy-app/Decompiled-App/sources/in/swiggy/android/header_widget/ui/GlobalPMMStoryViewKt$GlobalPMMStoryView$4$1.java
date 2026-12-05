package in.swiggy.android.header_widget.ui;

import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.header_widget.ui.GlobalPMMStoryViewKt$GlobalPMMStoryView$4$1", f = "GlobalPMMStoryView.kt", l = {72}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GlobalPMMStoryViewKt$GlobalPMMStoryView$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51854a;
    public final /* synthetic */ in.swiggy.android.header_widget.data.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f51855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f51856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalPMMStoryViewKt$GlobalPMMStoryView$4$1(in.swiggy.android.header_widget.data.b bVar, Function1 function1, com.airbnb.lottie.compose.l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f51855c = function1;
        this.f51856d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GlobalPMMStoryViewKt$GlobalPMMStoryView$4$1(this.b, this.f51855c, this.f51856d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalPMMStoryViewKt$GlobalPMMStoryView$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51854a;
        Function1 function1 = this.f51855c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (StringsKt.T(this.b.f51807a)) {
                function1.invoke(CollapseReason.AUTO_COLLAPSE);
                return Unit.f87273a;
            }
            this.f51854a = 1;
            if (kotlinx.coroutines.n.l(10000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.compose.animation.core.s sVar = a0.f51858a;
        if (this.f51856d.getValue() == null) {
            function1.invoke(CollapseReason.AUTO_COLLAPSE);
        }
        return Unit.f87273a;
    }
}
