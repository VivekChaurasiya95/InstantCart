package in.swiggy.android.nux.loginsignup.giftreveal.fragment;

import in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GiftRevealFragment$initialiseGpsRequest$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public GiftRevealFragment$initialiseGpsRequest$1(in.swiggy.android.mvvm.aarch.a aVar) {
        super(1, aVar, e.class, "handleGpsDeviceOnRequest", "handleGpsDeviceOnRequest(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) ((e) this.receiver).w.getF87262a()).b(((Boolean) obj).booleanValue());
        return Unit.f87273a;
    }
}
