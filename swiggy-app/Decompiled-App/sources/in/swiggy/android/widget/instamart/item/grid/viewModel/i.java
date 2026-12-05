package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74220a;
    public final /* synthetic */ k b;

    public /* synthetic */ i(k kVar, int i2) {
        this.f74220a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String link;
        int i2 = this.f74220a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                LinkedHashMap linkedHashMapF0 = kVar.F0(EventType.CLICK);
                BusinessLine businessLine = BusinessLine.Instamart;
                Function0 function0 = kVar.f74233h;
                ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
                String str = kVar.f74230e;
                businessLine.getClass();
                HashMap map = new HashMap();
                map.putAll(linkedHashMapF0);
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
                CTA action = kVar.f74227a.getAction();
                if (action != null && (link = action.getLink()) != null) {
                    kVar.f74228c.invoke(link, arrayList2);
                }
                return Unit.f87273a;
            case 1:
                return Float.valueOf(kVar.f74235j.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_72dp));
            case 2:
                return in.swiggy.android.commonsui.utils.dls.i.c(kVar.f74235j.f74129g, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
            default:
                in.swiggy.android.commonsui.utils.dls.j jVar = kVar.f74235j.f74128f;
                BusinessLine businessLine2 = BusinessLine.Instamart;
                Lazy lazy = kVar.f74237l;
                return in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLine2, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 1010);
        }
    }
}
