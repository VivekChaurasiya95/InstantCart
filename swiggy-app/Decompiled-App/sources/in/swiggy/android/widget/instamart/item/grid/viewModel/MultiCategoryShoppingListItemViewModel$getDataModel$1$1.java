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
final /* synthetic */ class MultiCategoryShoppingListItemViewModel$getDataModel$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        s0 s0Var = (s0) this.receiver;
        s0Var.getClass();
        LinkedHashMap linkedHashMapI0 = s0Var.I0(EventType.CLICK);
        BusinessLine businessLine = BusinessLine.Instamart;
        Function0 function0 = s0Var.f74317h;
        ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
        String str = s0Var.f74314e;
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
        CTA ctaA = s0Var.f74311a.a();
        if (ctaA != null) {
            s0Var.f74312c.invoke(ctaA.getType(), ctaA.getLink(), null, arrayList2);
        }
        return Unit.f87273a;
    }
}
