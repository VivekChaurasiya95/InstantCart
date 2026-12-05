package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ShoppingListSearchStateManager$updateAutoSuggestState$2$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = (in.swiggy.android.tejas.feature.search.suggestions.model.b) obj;
        String str = (String) obj2;
        HashMap map = (HashMap) obj3;
        bVar.getClass();
        str.getClass();
        ((SRPSourceScreen) obj4).getClass();
        f fVar = (f) this.receiver;
        fVar.getClass();
        CTA ctaP = bVar.p();
        if (ctaP != null) {
            String link = ctaP.getLink();
            if (link == null) {
                link = "";
            }
            String link2 = ctaP.getLink();
            if (link2 == null) {
                link2 = "";
            }
            if (StringsKt.K(link2, "swiggy://stores/instamart?v=1", false)) {
                String link3 = ctaP.getLink();
                String str2 = link3 != null ? link3 : "";
                if (StringsKt.K(str2, "swiggy://stores/go", false)) {
                    link = str2;
                } else {
                    link = l.p(str2, StringsKt.K(str2, "?", false) ? "&" : "?", "entryId=", str);
                }
            }
            String str3 = link;
            dagger.a aVar = fVar.f53248j;
            if (aVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            Object obj5 = aVar.get();
            obj5.getClass();
            k kVar = (k) obj5;
            String type = ctaP.getType();
            if (map == null) {
                map = new HashMap();
            }
            k.q(kVar, type, str3, null, a0.e(map), 4);
        }
        return Unit.f87273a;
    }
}
