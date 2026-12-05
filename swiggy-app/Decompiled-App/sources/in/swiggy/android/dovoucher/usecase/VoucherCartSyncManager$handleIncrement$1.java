package in.swiggy.android.dovoucher.usecase;

import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DealInformation;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager", f = "VoucherCartSyncManager.kt", l = {PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, 116, 147, 154, 165}, m = "handleIncrement", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartSyncManager$handleIncrement$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableInt f47431a;
    public DealInformation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f47432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function1 f47433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f47434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f47435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VoucherItem f47436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f47438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f47440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f47441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f47442m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$handleIncrement$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f47441l = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f47440k = obj;
        this.f47442m |= Integer.MIN_VALUE;
        return this.f47441l.f(null, null, null, null, null, this);
    }
}
