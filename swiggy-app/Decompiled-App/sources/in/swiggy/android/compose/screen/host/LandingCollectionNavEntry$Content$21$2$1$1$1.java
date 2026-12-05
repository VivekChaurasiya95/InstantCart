package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionNavEntry$Content$21$2$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.profileinstaller.a aVar = ((j1) this.receiver).A0;
        in.swiggy.android.contextualtriggerkit.models.a aVar2 = ((s5) ((kotlinx.coroutines.flow.q0) aVar.f11314g).getValue()).f35554a;
        if (aVar2 != null) {
            String str = aVar2.f39072l;
            in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) aVar.f11313f;
            String str2 = aVar.b;
            String str3 = StringsKt.T(str) ? "-" : str;
            String strP = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.P(aVar2.v);
            String str4 = aVar2.f39073m;
            aVar3.k(new in.swiggy.android.analytics.attribution.b(str2, (String) null, (String) null, "contextual_trigger", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str3, strP, null, null, StringsKt.T(str) ? "null" : str, StringsKt.T(str4) ? "null" : str4, null, null, null, 14595), 32));
            ((in.swiggy.android.contextualtriggerkit.interfaces.a) aVar.f11312e).c().invoke();
        }
        return Unit.f87273a;
    }
}
