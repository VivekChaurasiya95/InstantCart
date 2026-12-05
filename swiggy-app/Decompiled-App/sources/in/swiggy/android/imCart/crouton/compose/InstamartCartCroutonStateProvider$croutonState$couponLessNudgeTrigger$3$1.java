package in.swiggy.android.imCart.crouton.compose;

import in.swiggy.android.couponless_offers_kit.data.discount.CTA;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.crouton.compose.InstamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1", f = "InstamartCartCroutonStateProvider.kt", l = {147, 148, 149}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/imCart/crouton/compose/f;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52073a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f52074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f52075d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1(h hVar, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f52074c = hVar;
        this.f52075d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        InstamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1 instamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1 = new InstamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1(this.f52074c, this.f52075d, dVar);
        instamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1.b = obj;
        return instamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonStateProvider$croutonState$couponLessNudgeTrigger$3$1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
    
        if (r1.emit(r7, r16) == r2) goto L43;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52073a;
        d dVar = this.f52075d;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else if (i2 == 2) {
                l.b(obj);
                f fVar = new f(null, null, null, null, null, 63);
                this.b = null;
                this.f52073a = 3;
            } else {
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        CouponLessCroutonData couponLessCroutonData = ((c) dVar).f52083a;
        String str2 = couponLessCroutonData.f39090c;
        if (str2 == null) {
            str2 = "";
        }
        androidx.compose.ui.text.h hVarD = in.swiggy.android.widget.grid.rxcards.view.di.b.D(str2);
        CTA cta = couponLessCroutonData.f39095h;
        String str3 = cta != null ? cta.f39088a : null;
        String str4 = str3 != null ? str3 : "";
        String strConcat = (cta == null || (str = cta.b) == null) ? null : "swiggy://stores".concat(str);
        String str5 = couponLessCroutonData.f39091d;
        f fVar2 = new f(null, null, null, null, new in.swiggy.android.widget.cart.crouton.compose.kit.d(hVarD, str4, strConcat, str5 != null ? new in.swiggy.android.widget.cart.crouton.compose.kit.f(str5, (in.swiggy.android.dls.imageloading.a) ((Lazy) this.f52074c.f52100d.f73384d).getF87262a()) : null), 63);
        this.b = hVar;
        this.f52073a = 1;
        if (hVar.emit(fVar2, this) != coroutineSingletons) {
        }
        return coroutineSingletons;
        Integer num = ((c) dVar).f52083a.f39093f;
        int iIntValue = num != null ? num.intValue() : 5000;
        this.b = hVar;
        this.f52073a = 2;
        if (n.l(iIntValue, this) != coroutineSingletons) {
            f fVar3 = new f(null, null, null, null, null, 63);
            this.b = null;
            this.f52073a = 3;
        }
        return coroutineSingletons;
    }
}
