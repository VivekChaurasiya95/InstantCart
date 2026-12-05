package in.swiggy.android.widget.quick.item.compose.factory;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class QuickItemEmptyStateComposeViewModel$config$2 extends FunctionReferenceImpl implements Function0<g> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String value = ((h) this.receiver).f76518a.getValue("quicks_empty_state_config");
        if (value == null) {
            value = "{ \"title\": \"Uh Oh! You don’t have any food orders\", \"subtitle\": \"Order now to avail great discounts!\", \"ctaText\": \"Order Now\", \"ctaDeeplink\": \"swiggy://restaurantList\", \"imageId\": \"quicks/Bowl.avif\"}";
        }
        g gVarA = h.a(value);
        if (gVarA != null) {
            return gVarA;
        }
        g gVarA2 = h.a("{ \"title\": \"Uh Oh! You don’t have any food orders\", \"subtitle\": \"Order now to avail great discounts!\", \"ctaText\": \"Order Now\", \"ctaDeeplink\": \"swiggy://restaurantList\", \"imageId\": \"quicks/Bowl.avif\"}");
        if (gVarA2 != null) {
            return gVarA2;
        }
        defpackage.e.f("Required value was null.");
        return null;
    }
}
