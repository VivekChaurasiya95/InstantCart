package in.swiggy.android.dovoucher.usecase;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$handleIncrement$5", f = "VoucherCartSyncManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherCartSyncManager$handleIncrement$5 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObservableInt f47451a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f47452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f47453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f47454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DealInformation f47455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f47456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f47457h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$handleIncrement$5(ObservableInt observableInt, int i2, int i3, Integer num, Function1 function1, DealInformation dealInformation, Integer num2, Function1 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47451a = observableInt;
        this.b = i2;
        this.f47452c = i3;
        this.f47453d = num;
        this.f47454e = function1;
        this.f47455f = dealInformation;
        this.f47456g = num2;
        this.f47457h = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCartSyncManager$handleIncrement$5(this.f47451a, this.b, this.f47452c, this.f47453d, this.f47454e, this.f47455f, this.f47456g, this.f47457h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartSyncManager$handleIncrement$5) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        Integer num;
        Function1 function2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        ObservableInt observableInt = this.f47451a;
        int i2 = this.b;
        observableInt.f(i2);
        observableInt.b();
        int i3 = this.f47452c;
        DealInformation dealInformation = this.f47455f;
        if (i3 == 0 && (num = this.f47453d) != null && num != null && i2 == num.intValue() && (function2 = this.f47454e) != null) {
            function2.invoke(dealInformation != null ? dealInformation.getMinWarning() : null);
        }
        Integer num2 = this.f47456g;
        if (num2 != null && i2 >= num2.intValue() && (function1 = this.f47457h) != null) {
            function1.invoke(dealInformation != null ? dealInformation.getMaxWarning() : null);
        }
        return Unit.f87273a;
    }
}
