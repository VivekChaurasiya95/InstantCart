package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public HomeActivityViewModel$LaunchResponseHandlerV1$handleOnSuccess$3(o oVar) {
        super(2, oVar, o.class, "onVp9DecoderNotAvailable", "onVp9DecoderNotAvailable(II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        w wVar = ((o) this.receiver).f57853a;
        ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).a(((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).v(9999, "ux4-home-page", "decoder-not-available", "", p0.e(new Pair("maximum_width_available_for_vp9", String.valueOf(iIntValue)), new Pair("maximum_height_available_for_vp9", String.valueOf(iIntValue2)))));
        return Unit.f87273a;
    }
}
