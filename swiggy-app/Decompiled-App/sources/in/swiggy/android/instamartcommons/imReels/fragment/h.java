package in.swiggy.android.instamartcommons.imReels.fragment;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.instamartcommons.imReels.model.ImReelsFragmentBundle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.im.reels.ImReelWidgetEntity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends androidx.viewpager2.widget.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f55162a;
    public final in.swiggy.android.instamartcommons.imReels.adapter.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamartcommons.imReels.player.d f55163c;

    public h(k kVar, in.swiggy.android.instamartcommons.imReels.adapter.c cVar, in.swiggy.android.instamartcommons.imReels.player.d dVar) {
        kVar.getClass();
        cVar.getClass();
        dVar.getClass();
        this.f55162a = kVar;
        this.b = cVar;
        this.f55163c = dVar;
    }

    @Override // androidx.viewpager2.widget.j
    public final void a(int i2) {
        this.f55163c.getClass();
    }

    @Override // androidx.viewpager2.widget.j
    public final void b(int i2, float f2, int i3) {
        this.f55162a.K.f(i2 + f2);
    }

    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
        AnalyticsData analyticsDataA;
        AnalyticsData analyticsData;
        ArrayList arrayList;
        ArrayList arrayList2;
        this.b.f55128h = i2;
        k kVar = this.f55162a;
        kVar.J.f(i2);
        ObservableArrayList observableArrayList = kVar.B;
        in.swiggy.android.instamartcommons.imReels.model.a aVar = (in.swiggy.android.instamartcommons.imReels.model.a) CollectionsKt.W(i2, observableArrayList);
        if (aVar != null) {
            ImReelWidgetEntity imReelWidgetEntity = aVar.f55179d;
            if (kVar.U3(aVar.f55177a, ImReelsViewModel$ReelAnalyticsEvent.IMPRESSION) && (analyticsDataA = imReelWidgetEntity.getData().a()) != null) {
                Map<String, String> extraData = analyticsDataA.getExtraData();
                LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                linkedHashMap.put("bl", "IM");
                ImReelsFragmentBundle imReelsFragmentBundleV3 = kVar.V3();
                if (imReelsFragmentBundleV3 != null && (arrayList2 = imReelsFragmentBundleV3.f55176a) != null) {
                    String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList2);
                    strC.getClass();
                }
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) kVar.W3().get();
                String screenName = analyticsDataA.getScreenName();
                String impressionObjectName = analyticsDataA.getImpressionObjectName();
                if (impressionObjectName == null) {
                    impressionObjectName = "impression-video";
                }
                int i3 = i2 + 1;
                aVar2.a(aVar2.v(i3, screenName, impressionObjectName, analyticsDataA.getValue(), linkedHashMap));
                GridEntity gridEntityB = imReelWidgetEntity.getData().b();
                if (gridEntityB != null && (analyticsData = gridEntityB.getAnalyticsData()) != null) {
                    Map<String, String> extraData2 = analyticsData.getExtraData();
                    LinkedHashMap linkedHashMap2 = extraData2 != null ? new LinkedHashMap(extraData2) : new LinkedHashMap();
                    linkedHashMap2.put("bl", "IM");
                    ImReelsFragmentBundle imReelsFragmentBundleV4 = kVar.V3();
                    if (imReelsFragmentBundleV4 != null && (arrayList = imReelsFragmentBundleV4.f55176a) != null) {
                        String strC2 = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList);
                        strC2.getClass();
                    }
                    in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) kVar.W3().get();
                    String screenName2 = analyticsData.getScreenName();
                    String impressionObjectName2 = analyticsData.getImpressionObjectName();
                    if (impressionObjectName2 == null) {
                        impressionObjectName2 = "impression-menu-widget";
                    }
                    aVar3.a(aVar3.v(i3, screenName2, impressionObjectName2, analyticsData.getValue(), linkedHashMap2));
                }
            }
        }
        boolean z = kVar.G;
        in.swiggy.android.instamartcommons.imReels.player.d dVar = this.f55163c;
        dVar.c(i2, z);
        dVar.c(i2 + 1, false);
        dVar.d(i2 - 1);
        dVar.d(i2 + 2);
        if (i2 < observableArrayList.size() - 2 || observableArrayList.isEmpty() || !kVar.N || kVar.O) {
            return;
        }
        kVar.Z3();
    }
}
