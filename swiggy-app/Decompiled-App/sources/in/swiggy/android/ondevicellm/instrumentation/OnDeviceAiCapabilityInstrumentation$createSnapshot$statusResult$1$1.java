package in.swiggy.android.ondevicellm.instrumentation;

import com.google.mlkit.genai.prompt.Generation;
import com.google.mlkit.genai.prompt.GenerativeModel;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.ondevicellm.instrumentation.OnDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1", f = "OnDeviceAiCapabilityInstrumentation.kt", l = {PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lcom/google/mlkit/genai/common/FeatureStatus;", "<anonymous>", "(Lkotlinx/coroutines/d0;)I"}, k = 3, mv = {2, 2, 0})
final class OnDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1 extends SuspendLambda implements Function2<d0, d<? super Integer>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61158a;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new OnDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1(2, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61158a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        GenerativeModel client = Generation.INSTANCE.getClient();
        this.f61158a = 1;
        Object objCheckStatus = client.checkStatus(this);
        return objCheckStatus == coroutineSingletons ? coroutineSingletons : objCheckStatus;
    }
}
