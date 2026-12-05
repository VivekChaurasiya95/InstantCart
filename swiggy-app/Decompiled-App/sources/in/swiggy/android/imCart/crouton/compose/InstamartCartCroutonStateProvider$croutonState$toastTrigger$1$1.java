package in.swiggy.android.imCart.crouton.compose;

import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$toastTrigger$1$1", f = "InstamartCartCroutonStateProvider.kt", l = {Ed448PrivateKeyParameters.SIGNATURE_SIZE, 116, 117}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/imCart/crouton/compose/f;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonStateProvider$croutonState$toastTrigger$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52078a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OfferToastInfo f52079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f52080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonStateProvider$croutonState$toastTrigger$1$1(OfferToastInfo offerToastInfo, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52079c = offerToastInfo;
        this.f52080d = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartCartCroutonStateProvider$croutonState$toastTrigger$1$1 instamartCartCroutonStateProvider$croutonState$toastTrigger$1$1 = new InstamartCartCroutonStateProvider$croutonState$toastTrigger$1$1(this.f52079c, this.f52080d, dVar);
        instamartCartCroutonStateProvider$croutonState$toastTrigger$1$1.b = obj;
        return instamartCartCroutonStateProvider$croutonState$toastTrigger$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonStateProvider$croutonState$toastTrigger$1$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (r0.emit(r5, r14) == r1) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jIntValue;
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52078a;
        if (i2 == 0) {
            l.b(obj);
            f fVar = new f(null, null, this.f52079c, null, null, 243);
            this.b = hVar;
            this.f52078a = 1;
            if (hVar.emit(fVar, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            f fVar2 = new f(null, null, null, null, null, 243);
            this.b = null;
            this.f52078a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        OfferToastInfo offerToastInfo = this.f52079c;
        if (offerToastInfo.getType() != OfferToastType.INVALID) {
            if (offerToastInfo.getType() == OfferToastType.SHOPPING_LIST_TOAST) {
                jIntValue = 4000;
            } else {
                Integer timeout = offerToastInfo.getTimeout();
                jIntValue = (timeout != null ? timeout.intValue() : 4L) * 1000;
            }
            this.b = hVar;
            this.f52078a = 2;
            if (n.l(jIntValue, this) != coroutineSingletons) {
                f fVar3 = new f(null, null, null, null, null, 243);
                this.b = null;
                this.f52078a = 3;
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
