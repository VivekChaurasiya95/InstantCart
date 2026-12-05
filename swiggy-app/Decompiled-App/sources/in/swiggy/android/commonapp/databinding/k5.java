package in.swiggy.android.commonapp.databinding;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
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
public final class k5 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31325a;
    public in.swiggy.android.discovery.splitpage.i b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        AnalyticsData analytics;
        String link;
        AnalyticsData analytics2;
        switch (this.f31325a) {
            case 0:
                in.swiggy.android.discovery.splitpage.i iVar = this.b;
                iVar.getClass();
                HashMap map = new HashMap();
                map.put("screenName", "instamart");
                new ArrayList().add(map);
                in.swiggy.android.discovery.services.a aVar = iVar.t;
                if (aVar != null) {
                    aVar.m();
                    return null;
                }
                Intrinsics.l("clickActionNavigatorService");
                throw null;
            case 1:
                this.b.S3();
                return null;
            default:
                in.swiggy.android.discovery.splitpage.i iVar2 = this.b;
                BusinessLine businessLine = iVar2.f42537h;
                CTA cta = iVar2.A;
                if (cta == null || (analytics2 = cta.getAnalytics()) == null || (arrayList = in.swiggy.android.widget.instamart.item.kit.a.a(iVar2.f42537h, null, analytics2.getExtraData(), analytics2.getScreenName())) == null) {
                    HashMap mapP = androidx.compose.ui.unit.a.p("screenName", "instamart");
                    arrayList = new ArrayList();
                    arrayList.add(mapP);
                }
                CTA cta2 = iVar2.A;
                String link2 = cta2 != null ? cta2.getLink() : null;
                CTA cta3 = iVar2.A;
                boolean z = false;
                if (cta3 != null && (link = cta3.getLink()) != null && !kotlin.text.x.x(link, "swiggy://stores", false)) {
                    link2 = "swiggy://stores".concat(link);
                }
                if (link2 != null) {
                    IFeatureFlags iFeatureFlags = iVar2.w;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (in.swiggy.android.searchutils.c.l(iFeatureFlags) && businessLine != BusinessLine.Instamart) {
                        z = true;
                    }
                    if (z) {
                        link2 = in.swiggy.android.searchutils.c.h(link2, "is_pre_search_xp_enabled=" + z);
                    }
                    in.swiggy.android.discovery.services.a aVar2 = iVar2.t;
                    if (aVar2 == null) {
                        Intrinsics.l("clickActionNavigatorService");
                        throw null;
                    }
                    aVar2.c(link2, arrayList, null);
                    CTA cta4 = iVar2.A;
                    if (cta4 != null && (analytics = cta4.getAnalytics()) != null) {
                        HashMap map2 = new HashMap();
                        Map<String, String> extraData = analytics.getExtraData();
                        if (extraData != null) {
                            map2.putAll(extraData);
                        }
                        if (businessLine == BusinessLine.Instamart) {
                            dagger.a aVar3 = iVar2.x;
                            if (aVar3 == null) {
                                Intrinsics.l("storeIdRepository");
                                throw null;
                            }
                            Object obj = aVar3.get();
                            obj.getClass();
                            map2.put("storeId", String.valueOf(((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY)));
                            map2.put("bl", "IM");
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = iVar2.u;
                        if (aVar4 == null) {
                            Intrinsics.l("swiggyEventHandler");
                            throw null;
                        }
                        if (aVar4 == null) {
                            Intrinsics.l("swiggyEventHandler");
                            throw null;
                        }
                        aVar4.d(aVar4.v(9999, analytics.getScreenName(), analytics.getClickObjectName(), "-", map2));
                    }
                }
                return null;
        }
    }
}
