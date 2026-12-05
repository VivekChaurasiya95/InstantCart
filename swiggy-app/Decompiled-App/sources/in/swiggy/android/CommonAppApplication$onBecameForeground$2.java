package in.swiggy.android;

import android.os.Bundle;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.CommonAppApplication$onBecameForeground$2", f = "CommonAppApplication.kt", l = {973}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CommonAppApplication$onBecameForeground$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29236a;
    public final /* synthetic */ CommonAppApplication b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAppApplication$onBecameForeground$2(CommonAppApplication commonAppApplication, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = commonAppApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CommonAppApplication$onBecameForeground$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommonAppApplication$onBecameForeground$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommonAppApplication commonAppApplication = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29236a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                Bundle bundle = new Bundle();
                bundle.putString("page_name", in.swiggy.android.analytics.gtm.b.b);
                bundle.putString("timestamp", String.valueOf(Calendar.getInstance().getTimeInMillis()));
                dagger.a aVar = commonAppApplication.f29223i;
                if (aVar == null) {
                    Intrinsics.l("mLocationContext");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                bundle.putString("lat", String.valueOf(com.bumptech.glide.e.t((in.swiggy.koordinates.compass.core.b) obj2)));
                dagger.a aVar2 = commonAppApplication.f29223i;
                if (aVar2 == null) {
                    Intrinsics.l("mLocationContext");
                    throw null;
                }
                Object obj3 = aVar2.get();
                obj3.getClass();
                bundle.putString("lng", String.valueOf(com.bumptech.glide.e.u((in.swiggy.koordinates.compass.core.b) obj3)));
                String str = in.swiggy.android.analytics.gtm.b.b;
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) commonAppApplication.o().get();
                if (!com.bumptech.glide.d.e0(str) || str.equals("-")) {
                    str = "ux4-home-page";
                }
                ((in.swiggy.android.analytics.interfaces.a) commonAppApplication.o().get()).a(aVar3.t(str, "app-foreground", "-", 9999));
                CoroutineContext coroutineContextPlus = in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().w2());
                CommonAppApplication$onBecameForeground$2$invokeSuspend$$inlined$uiWith$1 commonAppApplication$onBecameForeground$2$invokeSuspend$$inlined$uiWith$1 = new CommonAppApplication$onBecameForeground$2$invokeSuspend$$inlined$uiWith$1(commonAppApplication, null);
                this.f29236a = 1;
                if (kotlinx.coroutines.n.D(coroutineContextPlus, commonAppApplication$onBecameForeground$2$invokeSuspend$$inlined$uiWith$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (Exception e2) {
            String str2 = CommonAppApplication.c0;
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", e2);
        }
        return Unit.f87273a;
    }
}
