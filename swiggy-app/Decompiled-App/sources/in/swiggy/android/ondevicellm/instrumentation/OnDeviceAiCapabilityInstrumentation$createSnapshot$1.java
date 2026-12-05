package in.swiggy.android.ondevicellm.instrumentation;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.ondevicellm.instrumentation.OnDeviceAiCapabilityInstrumentation", f = "OnDeviceAiCapabilityInstrumentation.kt", l = {PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE}, m = "createSnapshot", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OnDeviceAiCapabilityInstrumentation$createSnapshot$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f61155a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61157d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61156c = obj;
        this.f61157d |= Integer.MIN_VALUE;
        return a.a(null, this);
    }
}
