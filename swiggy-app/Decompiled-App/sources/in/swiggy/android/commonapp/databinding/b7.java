package in.swiggy.android.commonapp.databinding;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b7 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31316a;
    public in.swiggy.android.discovery.splitpage.s b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayListA;
        AnalyticsData analytics;
        String link;
        AnalyticsData analytics2;
        switch (this.f31316a) {
            case 0:
                in.swiggy.android.discovery.splitpage.s sVar = this.b;
                CTA cta = sVar.W;
                BusinessLine businessLine = sVar.f42593g;
                if (cta == null || (analytics2 = cta.getAnalytics()) == null || (arrayListA = in.swiggy.android.widget.instamart.item.kit.a.a(businessLine, null, analytics2.getExtraData(), analytics2.getScreenName())) == null) {
                    HashMap mapP = androidx.compose.ui.unit.a.p("screenName", "instamart");
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mapP);
                    arrayListA = arrayList;
                }
                CTA cta2 = sVar.W;
                String link2 = cta2 != null ? cta2.getLink() : null;
                CTA cta3 = sVar.W;
                if (cta3 != null && (link = cta3.getLink()) != null && !kotlin.text.x.x(link, "swiggy://stores", false)) {
                    link2 = "swiggy://stores".concat(link);
                }
                if (link2 != null) {
                    in.swiggy.android.discovery.services.a aVar = sVar.D;
                    if (aVar == null) {
                        Intrinsics.l("clickActionNavigatorService");
                        throw null;
                    }
                    aVar.c(link2, arrayListA, null);
                    CTA cta4 = sVar.W;
                    if (cta4 != null && (analytics = cta4.getAnalytics()) != null) {
                        HashMap map = new HashMap();
                        Map<String, String> extraData = analytics.getExtraData();
                        if (extraData != null) {
                            map.putAll(extraData);
                        }
                        if (businessLine == BusinessLine.Instamart) {
                            dagger.a aVar2 = sVar.z;
                            if (aVar2 == null) {
                                Intrinsics.l("storeIdRepository");
                                throw null;
                            }
                            Object obj = aVar2.get();
                            obj.getClass();
                            map.put("storeId", String.valueOf(((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY)));
                            map.put("bl", "IM");
                        }
                        in.swiggy.android.analytics.interfaces.a aVar3 = sVar.H;
                        if (aVar3 == null) {
                            Intrinsics.l("swiggyEventHandler");
                            throw null;
                        }
                        if (aVar3 == null) {
                            Intrinsics.l("swiggyEventHandler");
                            throw null;
                        }
                        aVar3.d(aVar3.v(9999, analytics.getScreenName(), analytics.getClickObjectName(), "-", map));
                    }
                }
                return null;
            default:
                in.swiggy.android.discovery.services.a aVar4 = this.b.D;
                if (aVar4 != null) {
                    aVar4.m();
                    return null;
                }
                Intrinsics.l("clickActionNavigatorService");
                throw null;
        }
    }
}
