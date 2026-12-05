package in.swiggy.android.viewmodels;

import android.content.Context;
import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.v;
import in.swiggy.android.dls.filterchip.inline.p;
import in.swiggy.android.dls.filterchip.inline.r;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public class h implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.view.filtergroup.d, in.swiggy.android.view.filtergroup.b, in.swiggy.android.view.filtergroup.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.e f68489a;
    public final in.swiggy.android.tejas.feature.listing.facets.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f68490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f68491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f68492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final UIType f68493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f68494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f68495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f68496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Facet f68497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f68498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f68499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AnalyticsData f68500m;
    public final v n;
    public boolean o;
    public boolean p;

    public h(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2, AnalyticsData analyticsData, boolean z, Function0 function0, boolean z2, UIType uIType) {
        Map<String, String> extraData;
        this.f68489a = eVar;
        this.b = dVar;
        this.f68490c = z;
        this.f68491d = function0;
        this.f68492e = z2;
        this.f68493f = uIType;
        Facet facetA = dVar.a();
        this.f68497j = facetA;
        this.f68498k = new ObservableBoolean(true);
        this.f68499l = facetA.getSelected();
        AnalyticsData analyticsData2 = dVar.getAnalyticsData();
        if (analyticsData2 != null) {
            analyticsData2.setPosition(Integer.valueOf(i2));
        }
        AnalyticsData analyticsData3 = dVar.getAnalyticsData();
        if (analyticsData3 != null) {
            AnalyticsData analyticsData4 = dVar.getAnalyticsData();
            Map<String, String> mapL = null;
            if ((analyticsData4 != null ? analyticsData4.getExtraData() : null) == null) {
                mapL = androidx.compose.ui.unit.a.q("parent_facet_id", eVar.j());
            } else {
                AnalyticsData analyticsData5 = dVar.getAnalyticsData();
                if (analyticsData5 != null && (extraData = analyticsData5.getExtraData()) != null) {
                    mapL = p0.l(extraData, new Pair("parent_facet_id", eVar.j()));
                }
            }
            analyticsData3.setExtraData(mapL);
        }
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2));
        }
        this.f68500m = analyticsData == null ? dVar.getAnalyticsData() : analyticsData;
        this.n = new v(28);
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String C0() {
        String strH = this.f68489a.h();
        return strH == null ? "" : strH;
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final boolean E3() {
        return this.f68498k.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsData = this.f68500m;
        cVar.f30022h = analyticsData != null ? analyticsData.getValue() : null;
        if (this.p) {
            cVar.f30021g = "click-facet-deselection";
        }
        return cVar;
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final void L() {
        this.f68498k.f(false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final boolean N0() {
        return this.o && this.f68492e;
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final boolean T0() {
        return com.google.android.play.core.appupdate.b.v0(a2()) && !this.f68489a.f();
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final p V(Context context) {
        String strP;
        context.getClass();
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.f68489a;
        String strI = eVar.i();
        UIType uIType = this.f68493f;
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar = this.b;
        if (strI == null || !com.google.android.play.core.appupdate.b.v0(strI) || (strP = eVar.p()) == null || !com.google.android.play.core.appupdate.b.v0(strP)) {
            return new p(new in.swiggy.android.dls.filterchip.inline.a(dVar.a().getTitle()), getId(), uIType == UIType.SWIGGY_AI ? in.swiggy.android.dls.filterchip.inline.UIType.SWIGGY_AI : in.swiggy.android.dls.filterchip.inline.UIType.DEFAULT, new g(0), 4);
        }
        String strP2 = dVar.a().getSelected() ? eVar.p() : eVar.i();
        String strQ = dVar.a().getSelected() ? eVar.q() : eVar.v();
        String title = dVar.a().getTitle();
        if (strP2 == null) {
            strP2 = "";
        }
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f68495h;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f68496i;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        r rVar = new r(strP2, new in.swiggy.android.dls.imageloading.a(aVarB, in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.PASSIVE, null, 2)), false, new in.swiggy.android.tejas.feature.tracking.a(28));
        String strF = in.swiggy.android.commons.utils.p.f(strQ);
        if (strF == null) {
            strF = "text_color_high_emphasis";
        }
        return new p(new in.swiggy.android.dls.filterchip.inline.b(title, rVar, "null", in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS)), getId(), uIType == UIType.SWIGGY_AI ? in.swiggy.android.dls.filterchip.inline.UIType.SWIGGY_AI : in.swiggy.android.dls.filterchip.inline.UIType.DEFAULT, new in.swiggy.android.tejas.feature.tracking.a(29), 4);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c Y1(in.swiggy.android.analytics.gtm.c cVar) {
        HighPriorityMetaData highPriorityMetaData;
        cVar.getClass();
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar = this.b;
        RequestContextMetadata contextMetadata = dVar.getContextMetadata();
        Map<String, String> extraParams = (contextMetadata == null || (highPriorityMetaData = contextMetadata.getHighPriorityMetaData()) == null) ? null : highPriorityMetaData.getExtraParams();
        if (extraParams == null) {
            extraParams = p0.c();
        }
        Map map = cVar.o;
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        linkedHashMap.putAll(extraParams);
        cVar.o = linkedHashMap;
        RequestContextMetadata contextMetadata2 = dVar.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData2 = contextMetadata2 != null ? contextMetadata2.getHighPriorityMetaData() : null;
        this.n.getClass();
        return v.n(cVar, highPriorityMetaData2, null);
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String a2() {
        String strL = this.f68489a.l();
        return strL == null ? "" : strL;
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final boolean d2() {
        return this.f68489a.f() && com.google.android.play.core.appupdate.b.v0(a2()) && com.google.android.play.core.appupdate.b.v0(l3()) && com.google.android.play.core.appupdate.b.v0(C0());
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String getId() {
        return Facet.b(this.b.a(), false, 2015).toString();
    }

    public String getItemId() {
        return getId();
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String getLabel() {
        return this.f68497j.getTitle();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean isChecked() {
        return this.f68499l;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f68494g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f68500m;
    }

    @Override // in.swiggy.android.view.filtergroup.b
    public final String l3() {
        String strS = this.f68489a.s();
        return strS == null ? "" : strS;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean m() {
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        this.o = true;
        if (this.b.a().getSelected()) {
            this.p = true;
        } else {
            this.p = false;
        }
        super.onClick();
        this.f68491d.invoke();
        this.o = false;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String r0() {
        return null;
    }
}
