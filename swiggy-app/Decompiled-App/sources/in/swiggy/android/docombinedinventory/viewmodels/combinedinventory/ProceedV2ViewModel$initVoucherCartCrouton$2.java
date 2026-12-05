package in.swiggy.android.docombinedinventory.viewmodels.combinedinventory;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.ProceedV2ViewModel$initVoucherCartCrouton$2", f = "ProceedV2ViewModel.kt", l = {112}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ProceedV2ViewModel$initVoucherCartCrouton$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45755a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.ProceedV2ViewModel$initVoucherCartCrouton$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.ProceedV2ViewModel$initVoucherCartCrouton$2$1", f = "ProceedV2ViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0006\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "totalQuantitySavings", "Lkotlin/Pair;", "", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends Integer, ? extends Double>, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f45756a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f45756a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Pair) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.f45756a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.tejas.feature.restaurant.model.a aVar = (in.swiggy.android.tejas.feature.restaurant.model.a) in.swiggy.android.docombinedinventory.usecase.a.f45726c.f87960a.getValue();
            int iIntValue = ((Number) pair.f87263a).intValue();
            Number number = (Number) pair.b;
            double dDoubleValue = number.doubleValue();
            k kVar = this.b;
            kVar.S3(aVar, iIntValue, dDoubleValue);
            if (number.doubleValue() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && ((Number) pair.f87263a).intValue() != 0 && !kVar.o) {
                kVar.R3(pair, true);
                kVar.o = true;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProceedV2ViewModel$initVoucherCartCrouton$2(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ProceedV2ViewModel$initVoucherCartCrouton$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ProceedV2ViewModel$initVoucherCartCrouton$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45755a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            e0 e0Var = in.swiggy.android.docombinedinventory.usecase.a.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, null);
            this.f45755a = 1;
            if (kotlinx.coroutines.flow.i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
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
