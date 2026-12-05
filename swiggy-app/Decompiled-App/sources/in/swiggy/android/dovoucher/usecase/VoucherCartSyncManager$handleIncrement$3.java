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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$handleIncrement$3", f = "VoucherCartSyncManager.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherCartSyncManager$handleIncrement$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ObservableInt f47444a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f47445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DealInformation f47446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$handleIncrement$3(ObservableInt observableInt, int i2, Function1 function1, DealInformation dealInformation, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47444a = observableInt;
        this.b = i2;
        this.f47445c = function1;
        this.f47446d = dealInformation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCartSyncManager$handleIncrement$3(this.f47444a, this.b, this.f47445c, this.f47446d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartSyncManager$handleIncrement$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        int i2 = this.b;
        ObservableInt observableInt = this.f47444a;
        observableInt.f(i2);
        observableInt.b();
        Function1 function1 = this.f47445c;
        if (function1 == null) {
            return null;
        }
        DealInformation dealInformation = this.f47446d;
        function1.invoke(dealInformation != null ? dealInformation.getMaxWarning() : null);
        return Unit.f87273a;
    }
}
