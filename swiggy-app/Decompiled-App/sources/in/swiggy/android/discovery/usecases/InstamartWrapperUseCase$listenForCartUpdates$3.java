package in.swiggy.android.discovery.usecases;

import android.os.Handler;
import android.text.Html;
import android.text.Spanned;
import androidx.databinding.ObservableField;
import in.swiggy.android.couponless_offers_kit.data.discount.CTA;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCartUpdates$3", f = "InstamartWrapperUseCase.kt", l = {276}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartWrapperUseCase$listenForCartUpdates$3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42726a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCartUpdates$3$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.InstamartWrapperUseCase$listenForCartUpdates$3$1", f = "InstamartWrapperUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lin/swiggy/android/commons/utils/l;", "Lin/swiggy/android/couponless_offers_kit/data/c;", "couponLessNudgeWrapperEvent", "", "<anonymous>", "(Lin/swiggy/android/commons/utils/l;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.commons.utils.l, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42727a;
        public final /* synthetic */ h1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h1 h1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = h1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f42727a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.commons.utils.l) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) this.f42727a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.couponless_offers_kit.data.c cVar = (in.swiggy.android.couponless_offers_kit.data.c) lVar.a();
            boolean z = cVar instanceof in.swiggy.android.couponless_offers_kit.data.a;
            h1 h1Var = this.b;
            if (z) {
                ((in.swiggy.android.imCart.crouton.h) h1Var.a().q.getF87262a()).c();
            } else if (cVar instanceof in.swiggy.android.couponless_offers_kit.data.b) {
                in.swiggy.android.imCart.crouton.f fVarA = h1Var.a();
                CouponLessCroutonData couponLessCroutonData = ((in.swiggy.android.couponless_offers_kit.data.b) cVar).f39087a;
                if (couponLessCroutonData != null) {
                    in.swiggy.android.imCart.crouton.h hVar = (in.swiggy.android.imCart.crouton.h) fVarA.q.getF87262a();
                    in.swiggy.dls.im.componentkit.croutons.cart.f fVar = (in.swiggy.dls.im.componentkit.croutons.cart.f) fVarA.t.s.b;
                    Spanned spannedFromHtml = null;
                    Double d2 = fVar != null ? fVar.f83516a : null;
                    hVar.o = couponLessCroutonData;
                    Lazy lazy = hVar.f52128m;
                    hVar.p = d2;
                    ObservableField observableField = hVar.f52125j;
                    String str2 = couponLessCroutonData.f39091d;
                    if (str2 == null) {
                        str2 = "";
                    }
                    observableField.f(str2);
                    String str3 = couponLessCroutonData.f39090c;
                    if (str3 == null) {
                        str3 = "";
                    }
                    ObservableField observableField2 = hVar.f52126k;
                    try {
                        spannedFromHtml = Html.fromHtml(str3, 0);
                    } catch (Exception unused) {
                    }
                    observableField2.f(spannedFromHtml);
                    ObservableField observableField3 = hVar.f52127l;
                    CTA cta = couponLessCroutonData.f39095h;
                    if (cta == null || (str = cta.f39088a) == null) {
                        str = "";
                    }
                    observableField3.f(str);
                    hVar.f52124i.f(true);
                    Integer num = couponLessCroutonData.f39093f;
                    int iIntValue = num != null ? num.intValue() : 5000;
                    Handler handler = (Handler) lazy.getF87262a();
                    in.swiggy.android.commonsui.swipeslider.e eVar = hVar.n;
                    handler.removeCallbacks(eVar);
                    ((Handler) lazy.getF87262a()).postDelayed(eVar, iIntValue);
                    String str4 = couponLessCroutonData.f39092e;
                    String str5 = str4 != null ? str4 : "";
                    HashMap map = hVar.q;
                    Integer num2 = (Integer) map.get(str5);
                    map.put(str5, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
                    in.swiggy.android.analytics.gtm.c cVarA = hVar.a("impression-couponless-mov-nudge");
                    if (cVarA != null) {
                        hVar.f52120e.a(cVarA);
                    }
                } else {
                    fVarA.getClass();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartWrapperUseCase$listenForCartUpdates$3(h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartWrapperUseCase$listenForCartUpdates$3(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartWrapperUseCase$listenForCartUpdates$3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42726a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            h1 h1Var = this.b;
            kotlinx.coroutines.flow.q0 q0Var = h1Var.f42838j.f39109c;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(h1Var, null);
            this.f42726a = 1;
            if (kotlinx.coroutines.flow.i.h(q0Var, anonymousClass1, this) == coroutineSingletons) {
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
