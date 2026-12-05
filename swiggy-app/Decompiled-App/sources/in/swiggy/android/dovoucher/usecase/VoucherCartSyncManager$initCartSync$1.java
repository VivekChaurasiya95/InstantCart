package in.swiggy.android.dovoucher.usecase;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$initCartSync$1", f = "VoucherCartSyncManager.kt", l = {50}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class VoucherCartSyncManager$initCartSync$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47462a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ObservableInt f47463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SkuData f47464d;

    /* JADX INFO: renamed from: in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$initCartSync$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager$initCartSync$1$1", f = "VoucherCartSyncManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Long, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f47465a;
        public final /* synthetic */ ObservableInt b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SkuData f47466c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(d dVar, ObservableInt observableInt, SkuData skuData, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f47465a = dVar;
            this.b = observableInt;
            this.f47466c = skuData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f47465a, this.b, this.f47466c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Long.valueOf(((Number) obj).longValue()), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f47465a.h(this.b, this.f47466c, null);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$initCartSync$1(d dVar, ObservableInt observableInt, SkuData skuData, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f47463c = observableInt;
        this.f47464d = skuData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new VoucherCartSyncManager$initCartSync$1(this.b, this.f47463c, this.f47464d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VoucherCartSyncManager$initCartSync$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47462a;
        if (i2 == 0) {
            l.b(obj);
            e0 e0Var = in.swiggy.android.docombinedinventory.usecase.a.f45728e;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f47463c, this.f47464d, null);
            this.f47462a = 1;
            if (i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
