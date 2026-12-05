package in.swiggy.android.dovoucher.usecase;

import androidx.databinding.ObservableInt;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dovoucher.models.VoucherItem;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dovoucher.usecase.VoucherCartSyncManager", f = "VoucherCartSyncManager.kt", l = {MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 224, 228}, m = "handleDecrement", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class VoucherCartSyncManager$handleDecrement$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableInt f47418a;
    public Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VoucherItem f47419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f47422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f47423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f47424h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoucherCartSyncManager$handleDecrement$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f47423g = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f47422f = obj;
        this.f47424h |= Integer.MIN_VALUE;
        return this.f47423g.e(null, null, null, this);
    }
}
