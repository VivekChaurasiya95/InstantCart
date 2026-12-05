package in.swiggy.android.discovery.pageviewmodels;

import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryViewModel$observeMatchState$1 extends FunctionReferenceImpl implements Function1<in.swiggy.matchhours_kit.state.f, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zU;
        in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
        fVar.getClass();
        k kVar = (k) this.receiver;
        if (fVar instanceof in.swiggy.matchhours_kit.state.b) {
            kVar.getClass();
            zU = false;
        } else {
            zU = Intrinsics.e(kVar.M4().w, IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL_IM_SIXES.INSTANCE) ? true : in.swiggy.android.dodineoutwidgets.di.a.u(fVar);
        }
        return Boolean.valueOf(zU);
    }
}
