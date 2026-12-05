package in.swiggy.android.instamart_widgets.databinding;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54521a;
    public in.swiggy.android.instamart_widgets.pdp.infocard.e b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Map<String, String> extraData;
        switch (this.f54521a) {
            case 0:
                in.swiggy.android.instamart_widgets.pdp.infocard.e eVar = this.b;
                if (!eVar.f54785h && !eVar.f54787j) {
                    ObservableBoolean observableBoolean = eVar.r;
                    observableBoolean.f(!observableBoolean.b);
                }
                return null;
            default:
                in.swiggy.android.instamart_widgets.pdp.infocard.e eVar2 = this.b;
                ObservableBoolean observableBoolean2 = eVar2.u;
                if (!eVar2.f54787j) {
                    observableBoolean2.f(!observableBoolean2.b);
                    boolean z = observableBoolean2.b;
                    ArrayList arrayList = eVar2.p;
                    List<in.swiggy.android.mvvm.base.a> listE0 = z ? CollectionsKt.E0(arrayList) : a0.k(CollectionsKt.W(0, arrayList));
                    for (in.swiggy.android.mvvm.base.a aVar : listE0) {
                        in.swiggy.android.instamart_widgets.pdp.content.c cVar = aVar instanceof in.swiggy.android.instamart_widgets.pdp.content.c ? (in.swiggy.android.instamart_widgets.pdp.content.c) aVar : null;
                        if (cVar != null) {
                            cVar.f54764j.f(z);
                        }
                    }
                    eVar2.o.f(listE0);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    AnalyticsData analyticsData = eVar2.f54782e;
                    if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                        linkedHashMap.putAll(extraData);
                    }
                    linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(eVar2.f54784g));
                    String str = (String) eVar2.n.b;
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put(EntityTileTextContainer.TITLE, str);
                    in.swiggy.android.analytics.interfaces.a aVar2 = eVar2.z;
                    if (aVar2 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.gtm.c cVarI = aVar2.i(eVar2.f54781d, "click-show-more", "-", "-", "-", linkedHashMap);
                    in.swiggy.android.analytics.interfaces.a aVar3 = eVar2.z;
                    if (aVar3 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    aVar3.d(cVarI);
                }
                return null;
        }
    }
}
