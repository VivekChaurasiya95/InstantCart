package in.swiggy.android.fragments.dynamicWidget;

import in.swiggy.android.fragments.p004dynamicwidget.DynamicWidgetDismissType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment$initVideoBanner$4$onPlayerStateChanged$2$1", f = "DynamicWidgetFragment.kt", l = {845}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetFragment$initVideoBanner$4$onPlayerStateChanged$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51386a;
    public final /* synthetic */ DynamicWidgetFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f51387c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetFragment$initVideoBanner$4$onPlayerStateChanged$2$1(DynamicWidgetFragment dynamicWidgetFragment, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = dynamicWidgetFragment;
        this.f51387c = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetFragment$initVideoBanner$4$onPlayerStateChanged$2$1(this.b, this.f51387c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetFragment$initVideoBanner$4$onPlayerStateChanged$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51386a;
        DynamicWidgetFragment dynamicWidgetFragment = this.b;
        if (i2 == 0) {
            l.b(obj);
            long millis = dynamicWidgetFragment.H2.toMillis(this.f51387c);
            this.f51386a = 1;
            if (n.l(millis, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        dynamicWidgetFragment.x1(DynamicWidgetDismissType.AUTO_DISMISS);
        return Unit.f87273a;
    }
}
