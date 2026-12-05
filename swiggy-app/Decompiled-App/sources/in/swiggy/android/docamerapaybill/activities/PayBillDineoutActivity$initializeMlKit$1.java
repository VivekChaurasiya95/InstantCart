package in.swiggy.android.docamerapaybill.activities;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.docamerapaybill.activities.PayBillDineoutActivity", f = "PayBillDineoutActivity.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "initializeMlKit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PayBillDineoutActivity$initializeMlKit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45375a;
    public final /* synthetic */ PayBillDineoutActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45376c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutActivity$initializeMlKit$1(PayBillDineoutActivity payBillDineoutActivity, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = payBillDineoutActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f45375a = obj;
        this.f45376c |= Integer.MIN_VALUE;
        return PayBillDineoutActivity.C0(this.b, this);
    }
}
