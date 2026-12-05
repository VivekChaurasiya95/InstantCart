package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MultiCategoryYGTIViewModel$asDataModel$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String link;
        v0 v0Var = (v0) this.receiver;
        in.swiggy.android.tejas.im.analytics.b bVar = v0Var.f74329a;
        LinkedHashMap linkedHashMapI0 = v0Var.I0(EventType.CLICK);
        BusinessLine businessLine = BusinessLine.Instamart;
        Function0 function0 = v0Var.f74335h;
        ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
        String str = v0Var.f74332e;
        businessLine.getClass();
        HashMap map = new HashMap();
        map.putAll(linkedHashMapI0);
        if (str != null) {
            map.put("screenName", str);
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        in.swiggy.android.dagger.n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
        map.remove("storeId");
        arrayList2.add(map);
        CTA ctaA = bVar.a();
        if (ctaA != null && (link = ctaA.getLink()) != null) {
            if (kotlin.text.x.p(link, "instamart/wishlist", false)) {
                v0Var.f74330c.invoke(ctaA.getType(), link, new HashMap(), arrayList2);
            } else {
                kotlin.jvm.functions.c cVar = v0Var.o;
                String strH = bVar.c().h();
                if (strH == null) {
                    strH = "";
                }
                cVar.invoke(link, strH, arrayList2);
            }
        }
        return Unit.f87273a;
    }
}
