package in.swiggy.android.nux.loginsignup.phonenumber;

import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.serialization.json.z;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentViewModel$autoSubmitPhoneNumberIfApplicable$1", f = "PhoneNumberFragmentViewModel.kt", l = {338}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PhoneNumberFragmentViewModel$autoSubmitPhoneNumberIfApplicable$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60756a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f60757c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberFragmentViewModel$autoSubmitPhoneNumberIfApplicable$1(i iVar, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f60757c = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PhoneNumberFragmentViewModel$autoSubmitPhoneNumberIfApplicable$1(this.b, this.f60757c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PhoneNumberFragmentViewModel$autoSubmitPhoneNumberIfApplicable$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60756a;
        i iVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar = iVar.f60786e;
            String str = (String) iVar.C.b;
            aVar.getClass();
            z zVar = new z(o0.b(new Pair("mobile_number", kotlinx.serialization.json.m.c(str))));
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.b;
            aVar2.a(aVar2.q(aVar.f60645a, "impression-number-input", "-", "-", zVar.toString()));
            w.e("LoginSignupAnalyticsHan", "sendAutoCapturedPhoneNumberImpression: screenName: " + aVar.f60645a + ", objectName: impression-number-input, objectValue: -, pos: -, context: " + zVar);
            this.f60756a = 1;
            if (kotlinx.coroutines.n.l(this.f60757c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (iVar.O) {
            iVar.U3(true);
        } else {
            iVar.U3(false);
        }
        return Unit.f87273a;
    }
}
