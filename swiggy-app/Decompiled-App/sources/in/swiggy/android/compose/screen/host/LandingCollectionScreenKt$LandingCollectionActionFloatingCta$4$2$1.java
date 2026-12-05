package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionScreenKt$LandingCollectionActionFloatingCta$4$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.tejas.feature.restaurant.model.a aVar;
        CTA ctaB;
        String link;
        in.swiggy.android.compose.screen.host.usecase.b bVar = (in.swiggy.android.compose.screen.host.usecase.b) this.receiver;
        in.swiggy.android.compose.screen.host.usecase.a aVar2 = (in.swiggy.android.compose.screen.host.usecase.a) bVar.f35741g.getValue();
        if (aVar2 != null && (ctaB = (aVar = aVar2.f35735a).b()) != null && (link = ctaB.getLink()) != null) {
            bVar.f35738d.f69854a.a(new in.swiggy.android.widget.compose.kit.h1("deeplink", link, null, null, null, null, null, null, 252));
            in.swiggy.android.analytics.interfaces.a aVar3 = bVar.f35736a;
            aVar3.d(aVar3.f(9999, bVar.f35739e.b.U, "click-landing-page-floating-CTA", "-", bVar.f35743i));
            in.swiggy.android.analytics.impl.a aVar4 = bVar.b;
            String str = bVar.f35740f;
            String strD = aVar.d();
            aVar4.getClass();
            try {
                ((in.swiggy.android.analytics.thirdparty.a) aVar4.b()).getClass();
                ((in.swiggy.android.analytics.thirdparty.a) aVar4.b()).g(str, strD);
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
        }
        return Unit.f87273a;
    }
}
