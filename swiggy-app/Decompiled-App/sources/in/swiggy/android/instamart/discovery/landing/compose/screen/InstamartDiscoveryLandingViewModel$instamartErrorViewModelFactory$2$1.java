package in.swiggy.android.instamart.discovery.landing.compose.screen;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartDiscoveryLandingViewModel$instamartErrorViewModelFactory$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        g2 g2Var = (g2) this.receiver;
        g2Var.J = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) g2Var.r).f85010f.getValue()).f84864a;
        in.swiggy.android.commonapp_kit.feature.header.location.a.a(g2Var.s, true, BusinessLine.Instamart, 4);
        in.swiggy.android.analytics.interfaces.a aVar = g2Var.v;
        aVar.d(aVar.t(g2Var.f53716d.f33945h, "click-change-location", "-", 9999));
        return Unit.f87273a;
    }
}
