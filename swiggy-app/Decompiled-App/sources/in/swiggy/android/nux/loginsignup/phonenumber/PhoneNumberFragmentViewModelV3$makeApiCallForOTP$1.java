package in.swiggy.android.nux.loginsignup.phonenumber;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.exceptions.HttpConnectionErrorException;
import in.swiggy.android.nux.onboarding.q;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.commons.error.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentViewModelV3$makeApiCallForOTP$1", f = "PhoneNumberFragmentViewModelV3.kt", l = {548}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PhoneNumberFragmentViewModelV3$makeApiCallForOTP$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60761a;
    public final /* synthetic */ in.swiggy.android.tejas.coroutineUtils.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f60763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f60764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberFragmentViewModelV3$makeApiCallForOTP$1(in.swiggy.android.tejas.coroutineUtils.e eVar, String str, k kVar, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
        this.f60762c = str;
        this.f60763d = kVar;
        this.f60764e = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PhoneNumberFragmentViewModelV3$makeApiCallForOTP$1(this.b, this.f60762c, this.f60763d, this.f60764e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PhoneNumberFragmentViewModelV3$makeApiCallForOTP$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60761a;
        String str = this.f60762c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.g gVarB = this.b.b(new in.swiggy.android.tejas.feature.otprequest.models.a(str));
            this.f60761a = 1;
            obj = kotlinx.coroutines.flow.i.t(gVarB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        k kVar = this.f60763d;
        ObservableBoolean observableBoolean = kVar.g1;
        ObservableField observableField = kVar.D;
        in.swiggy.android.mvvm.services.k kVar2 = kVar.f60787f;
        observableBoolean.f(false);
        if (fVar instanceof in.swiggy.android.tejas.g) {
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            s sVarA = gVar.a();
            r rVar = sVarA instanceof r ? (r) sVarA : null;
            Throwable thA = rVar != null ? rVar.a() : null;
            HttpConnectionErrorException httpConnectionErrorException = thA instanceof HttpConnectionErrorException ? (HttpConnectionErrorException) thA : null;
            if (httpConnectionErrorException == null || httpConnectionErrorException.b != 400) {
                s sVarA2 = gVar.a();
                r rVar2 = sVarA2 instanceof r ? (r) sVarA2 : null;
                Throwable thA2 = rVar2 != null ? rVar2.a() : null;
                HttpConnectionErrorException httpConnectionErrorException2 = thA2 instanceof HttpConnectionErrorException ? (HttpConnectionErrorException) thA2 : null;
                if (httpConnectionErrorException2 == null || httpConnectionErrorException2.b != 999) {
                    observableField.f(kVar2.getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again_later));
                } else {
                    observableField.f(kVar2.getString(in.swiggy.android.nux_kit.c.session_expired_on_login));
                }
            } else {
                observableField.f(kVar2.getString(in.swiggy.android.nux_kit.c.invalid_mobile_number));
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            if (((in.swiggy.android.tejas.commons.api.models.b) hVar.c()).h()) {
                kVar.R.setValue(new in.swiggy.android.commons.utils.l(new q(str, this.f60764e)));
            } else {
                String statusMessage = ((in.swiggy.android.tejas.commons.api.models.b) hVar.c()).getStatusMessage();
                Integer statusCode = ((in.swiggy.android.tejas.commons.api.models.b) hVar.c()).getStatusCode();
                if (statusCode != null && statusCode.intValue() == 400) {
                    string = kVar2.getString(in.swiggy.android.nux_kit.c.invalid_mobile_number);
                } else {
                    string = (statusCode != null && statusCode.intValue() == 9) ? kVar2.getString(in.swiggy.android.nux_kit.c.verification_limit_exceeded_try_later) : kVar2.getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again_later);
                }
                if (statusMessage == null) {
                    statusMessage = string;
                }
                observableField.f(statusMessage);
            }
        }
        return Unit.f87273a;
    }
}
