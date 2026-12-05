package in.swiggy.android.composer.feature.referral.ui.toing;

import android.view.View;
import app.rive.ViewModelInstance;
import in.swiggy.android.referral.k0;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.toing.ReferralMediaViewKt$RiveAndroidViewV3$3$1", f = "ReferralMediaView.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReferralMediaViewKt$RiveAndroidViewV3$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f38611a;
    public final /* synthetic */ MediaReferralData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewModelInstance f38612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f38613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f38614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f38615f;

    /* JADX INFO: renamed from: in.swiggy.android.composer.feature.referral.ui.toing.ReferralMediaViewKt$RiveAndroidViewV3$3$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.referral.ui.toing.ReferralMediaViewKt$RiveAndroidViewV3$3$1$1", f = "ReferralMediaView.kt", l = {470}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38616a;
        public final /* synthetic */ ViewModelInstance b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f38617c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ViewModelInstance viewModelInstance, View view, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = viewModelInstance;
            this.f38617c = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f38617c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f38616a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlinx.coroutines.flow.g<Unit> triggerFlow = this.b.getTriggerFlow("triggerHaptic");
                androidx.compose.material.k0 k0Var = new androidx.compose.material.k0(this.f38617c, 19);
                this.f38616a = 1;
                if (triggerFlow.collect(k0Var, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralMediaViewKt$RiveAndroidViewV3$3$1(MediaReferralData mediaReferralData, ViewModelInstance viewModelInstance, View view, k0 k0Var, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = mediaReferralData;
        this.f38612c = viewModelInstance;
        this.f38613d = view;
        this.f38614e = k0Var;
        this.f38615f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ReferralMediaViewKt$RiveAndroidViewV3$3$1 referralMediaViewKt$RiveAndroidViewV3$3$1 = new ReferralMediaViewKt$RiveAndroidViewV3$3$1(this.b, this.f38612c, this.f38613d, this.f38614e, this.f38615f, dVar);
        referralMediaViewKt$RiveAndroidViewV3$3$1.f38611a = obj;
        return referralMediaViewKt$RiveAndroidViewV3$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReferralMediaViewKt$RiveAndroidViewV3$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f38611a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1(this.f38612c, this.f38613d, null), 3);
        List<ReferralMediaCta> cta = this.b.getCta();
        if (cta != null) {
            for (ReferralMediaCta referralMediaCta : cta) {
                String key = referralMediaCta.getKey();
                if (key != null) {
                    kotlinx.coroutines.n.w(d0Var, null, null, new ReferralMediaViewKt$RiveAndroidViewV3$3$1$2$1$1(this.f38612c, key, this.f38614e, referralMediaCta, this.f38615f, null), 3);
                }
            }
        }
        return Unit.f87273a;
    }
}
