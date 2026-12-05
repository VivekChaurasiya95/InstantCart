package in.swiggy.android.widget.cart.crouton.compose;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.AppearAnimatables", f = "CartCroutonAppearLayer.kt", l = {57, 72, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE}, m = "playAppear", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AppearAnimatables$playAppear$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.unit.d f69049a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f69050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppearAnimatables$playAppear$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f69050c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f69051d |= Integer.MIN_VALUE;
        return this.f69050c.a(null, this);
    }
}
