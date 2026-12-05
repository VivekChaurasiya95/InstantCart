package in.swiggy.android.couponlessoffers.usecases;

import com.appsflyer.attribution.RequestError;
import defpackage.e;
import in.swiggy.android.couponless_offers_kit.data.b;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.android.couponlessoffers.usecases.CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1", f = "CouponLessNudgeWrapperUseCase.kt", l = {37}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39105a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: in.swiggy.android.couponlessoffers.usecases.CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.couponlessoffers.usecases.CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1$1", f = "CouponLessNudgeWrapperUseCase.kt", l = {39, RequestError.NO_DEV_KEY}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "couponLessCroutonData", "Lin/swiggy/android/couponless_offers_kit/data/discount/CouponLessCroutonData;"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CouponLessCroutonData, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39106a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f39107c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, d dVar) {
            super(2, dVar);
            this.f39107c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f39107c, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CouponLessCroutonData) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
        
            if (kotlin.Unit.f87273a == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            if (kotlin.Unit.f87273a == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CouponLessCroutonData couponLessCroutonData = (CouponLessCroutonData) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f39106a;
            if (i2 == 0) {
                l.b(obj);
                a aVar = this.f39107c;
                if (couponLessCroutonData == null || !Intrinsics.e(couponLessCroutonData.f39094g, Boolean.TRUE)) {
                    q0 q0Var = aVar.b;
                    in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(new b(couponLessCroutonData));
                    this.b = null;
                    this.f39106a = 2;
                    q0Var.getClass();
                    q0Var.l(null, lVar);
                } else {
                    q0 q0Var2 = aVar.f39110d;
                    in.swiggy.android.commons.utils.l lVar2 = new in.swiggy.android.commons.utils.l(couponLessCroutonData);
                    this.b = null;
                    this.f39106a = 1;
                    q0Var2.getClass();
                    q0Var2.l(null, lVar2);
                }
            } else {
                if (i2 != 1 && i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CouponLessNudgeWrapperUseCase$listenForCouponLessOffersUpdates$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f39105a;
        if (i2 == 0) {
            l.b(obj);
            a aVar = this.b;
            j0 j0VarL = aVar.f39108a.L();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(aVar, null);
            this.f39105a = 1;
            if (i.h(j0VarL, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
