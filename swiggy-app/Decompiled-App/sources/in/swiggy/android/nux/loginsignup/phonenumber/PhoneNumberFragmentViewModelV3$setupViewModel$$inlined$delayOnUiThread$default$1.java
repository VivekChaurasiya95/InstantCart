package in.swiggy.android.nux.loginsignup.phonenumber;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1", f = "PhoneNumberFragmentViewModelV3.kt", l = {138}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60765a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f60766c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1(kotlin.coroutines.d dVar, k kVar) {
        super(2, dVar);
        this.f60766c = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1 phoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1 = new PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1(dVar, this.f60766c);
        phoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1.b = obj;
        return phoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        k kVar = this.f60766c;
        in.swiggy.android.differentialapps.b bVar = kVar.e1;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60765a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = d0Var;
            this.f60765a = 1;
            if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        kVar.X1 = true;
        kVar.y1.f(true);
        kVar.x1.f(true);
        kVar.e2.f(Boolean.TRUE);
        kVar.f2.f(new b(1, ((in.swiggy.android.differentialapps.c) bVar).a().f41489c, ((in.swiggy.android.differentialapps.c) bVar).a().b, kVar.Z1 < 805.0f));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("OnboardingFlowType", "ExpressOnboarding");
        kVar.S3().a(kVar.S3().f(9999, "login", "impression-number-input", "-", JSONObjectInstrumentation.toString(jSONObject)));
        return Unit.f87273a;
    }
}
