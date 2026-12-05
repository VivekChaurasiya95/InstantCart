package in.swiggy.android.overlays;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlays.NewOverlayCroutonUIService", f = "NewOverlayCroutonUIService.kt", l = {PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "animateAndShow", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NewOverlayCroutonUIService$animateAndShow$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.dynamicanimation.animation.h f61340a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f61341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f61342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f61343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61344f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewOverlayCroutonUIService$animateAndShow$1(b bVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f61343e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61342d = obj;
        this.f61344f |= Integer.MIN_VALUE;
        return this.f61343e.b(this);
    }
}
