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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$handleIncrement$4", f = "VoucherCartSyncManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherCartSyncManager$handleIncrement$4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObservableInt f47447a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f47448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f47449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DealInformation f47450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$handleIncrement$4(ObservableInt observableInt, int i2, Integer num, Function1 function1, DealInformation dealInformation, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47447a = observableInt;
        this.b = i2;
        this.f47448c = num;
        this.f47449d = function1;
        this.f47450e = dealInformation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCartSyncManager$handleIncrement$4(this.f47447a, this.b, this.f47448c, this.f47449d, this.f47450e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartSyncManager$handleIncrement$4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        ObservableInt observableInt = this.f47447a;
        int i2 = this.b;
        observableInt.f(i2);
        observableInt.b();
        Integer num = this.f47448c;
        if (num != null && i2 >= num.intValue() && (function1 = this.f47449d) != null) {
            DealInformation dealInformation = this.f47450e;
            function1.invoke(dealInformation != null ? dealInformation.getMaxWarning() : null);
        }
        return Unit.f87273a;
    }
}
