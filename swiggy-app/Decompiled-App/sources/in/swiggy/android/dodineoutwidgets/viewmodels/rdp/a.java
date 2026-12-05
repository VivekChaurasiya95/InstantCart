package in.swiggy.android.dodineoutwidgets.viewmodels.rdp;

import android.graphics.Color;
import androidx.camera.core.impl.utils.executor.i;
import androidx.collection.d1;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.material.shape.m;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorData;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.b0;
import kotlin.collections.e0;
import kotlin.collections.f0;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.landingkit.viewmodels.a {
    public boolean A;
    public Function1 B;
    public u1 C;
    public Pair D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PageSectionNavigatorData f46853a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f46855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f46857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f46858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f46859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f46860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f46861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f46862k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f46863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.pagesection.model.b f46864m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableInt p;
    public final ObservableInt q;
    public final ObservableField r;
    public final ObservableInt s;
    public final ObservableInt t;
    public final ObservableField u;
    public final ArrayList v;
    public final ArrayList w;
    public final ObservableInt x;
    public final ObservableInt y;
    public final in.swiggy.android.dls.compose.filterchip.c z;

    public a(PageSectionNavigatorData pageSectionNavigatorData, int i2, String str, AnalyticsData analyticsData, String str2) {
        pageSectionNavigatorData.getClass();
        str.getClass();
        str2.getClass();
        this.f46853a = pageSectionNavigatorData;
        this.b = i2;
        this.f46854c = str;
        this.f46855d = analyticsData;
        this.f46856e = str2;
        this.f46858g = "";
        this.n = new ObservableInt(0);
        this.o = new ObservableInt(0);
        this.p = new ObservableInt(0);
        this.q = new ObservableInt(0);
        this.r = new ObservableField(TextColor.COLOR_BACKGROUND_PRIMARY);
        this.s = new ObservableInt();
        this.t = new ObservableInt();
        this.u = new ObservableField();
        this.v = new ArrayList(pageSectionNavigatorData.getNavSectionArrayList());
        this.w = new ArrayList();
        this.x = new ObservableInt(0);
        this.y = new ObservableInt(0);
        this.z = new in.swiggy.android.dls.compose.filterchip.c(this, 6);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public final in.swiggy.dls.do_component_kit.pagesection.model.b F0() {
        boolean z;
        TextColor textColorC;
        Integer numValueOf;
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        CornerRadius containerCornerRadius;
        CornerRadius containerCornerRadius2;
        CornerRadius containerCornerRadius3;
        CornerRadius containerCornerRadius4;
        SeparatorStyle top;
        SeparatorStyle top2;
        String color;
        CornerRadius containerCornerRadius5;
        CornerRadius containerCornerRadius6;
        CornerRadius containerCornerRadius7;
        CornerRadius containerCornerRadius8;
        Padding containerPadding;
        a aVar = this;
        in.swiggy.dls.do_component_kit.pagesection.model.b bVar = aVar.f46864m;
        if (bVar != null) {
            return bVar;
        }
        PageSectionNavigatorData pageSectionNavigatorData = aVar.f46853a;
        AutoscrollConfig autoscrollConfig = pageSectionNavigatorData.getAutoscrollConfig();
        if (autoscrollConfig != null) {
            z = autoscrollConfig.isEnabled();
        }
        aVar.f46857f = z;
        ContainerStyle containerStyle = pageSectionNavigatorData.getContainerStyle();
        if (containerStyle != null && (containerPadding = containerStyle.getContainerPadding()) != null) {
            aVar.n.f(com.google.android.play.core.appupdate.b.Q(containerPadding.getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) aVar.P0()).f31949a));
            aVar.o.f(com.google.android.play.core.appupdate.b.Q(containerPadding.getRight(), ((in.swiggy.android.commons.utils.contextservice.b) aVar.P0()).f31949a));
            aVar.p.f(com.google.android.play.core.appupdate.b.Q(containerPadding.getTop(), ((in.swiggy.android.commons.utils.contextservice.b) aVar.P0()).f31949a));
            aVar.q.f(com.google.android.play.core.appupdate.b.Q(containerPadding.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) aVar.P0()).f31949a));
        }
        if (aVar.f46859h) {
            textColorC = TextColor.COLOR_BACKGROUND_SECONDARY;
        } else {
            ContainerStyle containerStyle2 = pageSectionNavigatorData.getContainerStyle();
            String containerColor = containerStyle2 != null ? containerStyle2.getContainerColor() : null;
            textColorC = (containerColor == null || StringsKt.T(containerColor)) ? null : in.swiggy.android.dlsutils.e.c(containerColor, "text_color_high_emphasis");
            if (textColorC == null) {
                textColorC = TextColor.COLOR_BACKGROUND_PRIMARY;
            }
        }
        TextColor textColor = textColorC;
        aVar.r.f(textColor);
        ContainerStyle containerStyle3 = pageSectionNavigatorData.getContainerStyle();
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fD2 = (containerStyle3 == null || (containerCornerRadius8 = containerStyle3.getContainerCornerRadius()) == null) ? 0.0f : in.swiggy.android.utils.k.d(containerCornerRadius8.getTopLeft(), aVar.P0());
        ContainerStyle containerStyle4 = pageSectionNavigatorData.getContainerStyle();
        float fD3 = (containerStyle4 == null || (containerCornerRadius7 = containerStyle4.getContainerCornerRadius()) == null) ? 0.0f : in.swiggy.android.utils.k.d(containerCornerRadius7.getTopRight(), aVar.P0());
        ContainerStyle containerStyle5 = pageSectionNavigatorData.getContainerStyle();
        float fD4 = (containerStyle5 == null || (containerCornerRadius6 = containerStyle5.getContainerCornerRadius()) == null) ? 0.0f : in.swiggy.android.utils.k.d(containerCornerRadius6.getBottomRight(), aVar.P0());
        ContainerStyle containerStyle6 = pageSectionNavigatorData.getContainerStyle();
        float fD5 = (containerStyle6 == null || (containerCornerRadius5 = containerStyle6.getContainerCornerRadius()) == null) ? 0.0f : in.swiggy.android.utils.k.d(containerCornerRadius5.getBottomLeft(), aVar.P0());
        m mVar = new m();
        mVar.h(fD2);
        mVar.j(fD3, 0);
        mVar.d(fD5);
        mVar.f(fD4);
        aVar.u.f(mVar.a());
        SeparatorConfig separatorConfig = pageSectionNavigatorData.getSeparatorConfig();
        if (separatorConfig == null || (top2 = separatorConfig.getTop()) == null || (color = top2.getColor()) == null) {
            numValueOf = null;
        } else {
            in.swiggy.android.mvvm.services.k kVar = aVar.f46863l;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            int iA = kVar.a(in.swiggy.dls.componentkit.d.dls_ck_tertiary_black);
            try {
                iA = Color.parseColor(color);
            } catch (Exception unused) {
            }
            numValueOf = Integer.valueOf(iA);
        }
        if (numValueOf != null) {
            aVar.s.f(numValueOf.intValue());
        }
        SeparatorConfig separatorConfig2 = pageSectionNavigatorData.getSeparatorConfig();
        aVar.t.f(kotlin.math.c.b(in.swiggy.android.utils.k.d((separatorConfig2 == null || (top = separatorConfig2.getTop()) == null) ? 1.0f : top.getHeight(), aVar.P0())));
        ContainerStyle containerStyle7 = pageSectionNavigatorData.getContainerStyle();
        float fD6 = (containerStyle7 == null || (containerCornerRadius4 = containerStyle7.getContainerCornerRadius()) == null) ? 0.0f : in.swiggy.android.utils.k.d(containerCornerRadius4.getTopLeft(), aVar.P0());
        ContainerStyle containerStyle8 = pageSectionNavigatorData.getContainerStyle();
        float fD7 = (containerStyle8 == null || (containerCornerRadius3 = containerStyle8.getContainerCornerRadius()) == null) ? 0.0f : in.swiggy.android.utils.k.d(containerCornerRadius3.getTopRight(), aVar.P0());
        ContainerStyle containerStyle9 = pageSectionNavigatorData.getContainerStyle();
        float fD8 = (containerStyle9 == null || (containerCornerRadius2 = containerStyle9.getContainerCornerRadius()) == null) ? 0.0f : in.swiggy.android.utils.k.d(containerCornerRadius2.getBottomRight(), aVar.P0());
        ContainerStyle containerStyle10 = pageSectionNavigatorData.getContainerStyle();
        if (containerStyle10 != null && (containerCornerRadius = containerStyle10.getContainerCornerRadius()) != null) {
            fD = in.swiggy.android.utils.k.d(containerCornerRadius.getBottomLeft(), aVar.P0());
        }
        float f2 = fD;
        ArrayList arrayList = aVar.v;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TabEntity tabEntity = ((NavSection) it.next()).getTabEntity();
            if (tabEntity.getData().isSelected()) {
                aVar.f46858g = tabEntity.getData().getId();
            }
            String id = tabEntity.getData().getId();
            String title = tabEntity.getData().getTitle();
            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(tabEntity.getData().getSelectedBgColor(), "text_color_highest_emphasis_inverse");
            TextColor textColorC3 = aVar.f46859h ? TextColor.COLOR_BACKGROUND_SECONDARY : in.swiggy.android.dlsutils.e.c(tabEntity.getData().getUnselectedBgColor(), "color_background_secondary");
            TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(tabEntity.getData().getSelectedTextColor(), "text_color_highest_emphasis");
            TextColor textColorC5 = in.swiggy.android.dlsutils.e.c(tabEntity.getData().getUnselectedTextColor(), "text_color_highest_emphasis");
            LabelFont titleSelectedFont = tabEntity.getData().getTitleSelectedFont();
            if (titleSelectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, null)) == null || (textStyleV2L0 = i.l0(dlsFontV2B1)) == null) {
                textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            }
            TextStyleV2 textStyleV2 = textStyleV2L0;
            LabelFont titleUnselectedFont = tabEntity.getData().getTitleUnselectedFont();
            if (titleUnselectedFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, null)) == null || (textStyleV2L1 = i.l0(dlsFontV2B0)) == null) {
                textStyleV2L1 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            }
            in.swiggy.dls.do_component_kit.offerwidget.model.k kVar2 = new in.swiggy.dls.do_component_kit.offerwidget.model.k(textColorC2, textColorC3, textColorC4, textColorC5, textStyleV2, textStyleV2L1, null, null, null, null, null, null, null, 16320);
            CTA cta = tabEntity.getData().getCta();
            arrayList2.add(new in.swiggy.dls.do_component_kit.pagesection.model.a(id, title, kVar2, cta != null ? cta.getLink() : null, new PageSectionNavigatorViewModel$asDataModel$1$2$1(3, aVar, a.class, "onTabClick", "onTabClick(Ljava/lang/String;Ljava/lang/String;I)V", 0)));
            aVar = this;
        }
        in.swiggy.dls.do_component_kit.pagesection.model.b bVar2 = new in.swiggy.dls.do_component_kit.pagesection.model.b(arrayList2, new in.swiggy.dls.common_component_kit.model.CornerRadius(Float.valueOf(fD6), Float.valueOf(fD7), Float.valueOf(f2), Float.valueOf(fD8)), textColor, new PageSectionNavigatorViewModel$asDataModel$1$3(1, this, a.class, "isTabSelected", "isTabSelected(Ljava/lang/String;)Z", 0));
        this.f46864m = bVar2;
        return bVar2;
    }

    public final String I0(Integer num, String str) {
        String context;
        JSONObject jSONObject;
        Map<String, String> extraData;
        String str2 = this.f46854c;
        AnalyticsData analyticsData = this.f46855d;
        if (analyticsData != null) {
            try {
                context = analyticsData.getContext();
            } catch (JSONException unused) {
                String context2 = analyticsData != null ? analyticsData.getContext() : null;
                return context2 == null ? "" : context2;
            }
        } else {
            context = null;
        }
        if (context == null || StringsKt.T(context)) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = new JSONObject(analyticsData != null ? analyticsData.getContext() : null);
        }
        if (!StringsKt.T(str2)) {
            if (Intrinsics.e((analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : extraData.get("Source"), "DO-Event-Detail")) {
                String strOptString = jSONObject.optString("eid");
                strOptString.getClass();
                if (StringsKt.T(strOptString)) {
                    jSONObject.put("eid", str2);
                }
            } else {
                String strOptString2 = jSONObject.optString("rid");
                strOptString2.getClass();
                if (StringsKt.T(strOptString2)) {
                    jSONObject.put("rid", str2);
                }
            }
        }
        if (str != null && !StringsKt.T(str)) {
            String strOptString3 = jSONObject.optString("tabName");
            strOptString3.getClass();
            if (StringsKt.T(strOptString3)) {
                jSONObject.put("tabName", str);
            }
        }
        if (num != null && !jSONObject.has("position")) {
            jSONObject.put("position", num.intValue());
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public final void K0(int i2, IScrollAnchor iScrollAnchor) {
        iScrollAnchor.getClass();
        String scrollAnchorId = iScrollAnchor.getScrollAnchorId();
        if (scrollAnchorId != null) {
            ArrayList arrayList = this.w;
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(((Pair) it.next()).b, scrollAnchorId)) {
                        return;
                    }
                }
            }
            arrayList.add(new Pair(Integer.valueOf(i2), scrollAnchorId));
        }
    }

    public final in.swiggy.android.analytics.interfaces.a M0() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f46860i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("analyticsHandler");
        throw null;
    }

    public final in.swiggy.android.commons.utils.contextservice.c P0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f46862k;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final void Q0(String str) {
        String screenName;
        String impressionObjectName;
        Integer position;
        String value;
        Iterator it = this.v.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.e(((NavSection) it.next()).getTabEntity().getData().getId(), str)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        boolean zE = Intrinsics.e(this.f46858g, str);
        ObservableInt observableInt = this.y;
        boolean z = observableInt.b != i2;
        this.f46858g = str;
        if (!zE || z) {
            if (z) {
                in.swiggy.android.analytics.interfaces.a aVarM0 = M0();
                AnalyticsData analyticsData = this.f46855d;
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = this.f46856e;
                }
                String str2 = screenName;
                if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                    impressionObjectName = "nav_bar_item";
                }
                M0().a(aVarM0.i(str2, impressionObjectName, (analyticsData == null || (value = analyticsData.getValue()) == null) ? str : value, String.valueOf((analyticsData == null || (position = analyticsData.getPosition()) == null) ? i2 : position.intValue()), I0(Integer.valueOf(i2), str), analyticsData != null ? analyticsData.getExtraData() : null));
            }
            observableInt.f(i2);
            observableInt.b();
        }
    }

    public final void R0(int i2, boolean z) {
        if (!this.f46857f || this.A || i2 == -1) {
            return;
        }
        u1 u1Var = this.C;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.C = n.w(n.a(kotlinx.coroutines.internal.m.f88127a), null, null, new PageSectionNavigatorViewModel$setSelectedTabOptimized$1(this, z, i2, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d7 A[Catch: JSONException -> 0x00dd, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00dd, blocks: (B:26:0x00b0, B:28:0x00b6, B:30:0x00d7), top: B:62:0x00b0 }] */
    public final void T0() {
        String string;
        String screenName;
        String impressionObjectName;
        String value;
        Integer position;
        ArrayList arrayList = this.w;
        j0 j0VarL0 = CollectionsKt.L0(arrayList);
        int iA = kotlin.collections.o0.a(b0.q(j0VarL0, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = j0VarL0.iterator();
        while (true) {
            d1 d1Var = (d1) it;
            if (!((Iterator) d1Var.f2116c).hasNext()) {
                break;
            }
            IndexedValue indexedValue = (IndexedValue) d1Var.next();
            linkedHashMap.put(((Pair) indexedValue.b).b, Integer.valueOf(indexedValue.f87283a));
        }
        in.swiggy.android.dodigitalmenu.navigator.b bVar = new in.swiggy.android.dodigitalmenu.navigator.b(linkedHashMap, 5);
        ArrayList arrayList2 = this.v;
        arrayList2.getClass();
        f0.y(arrayList2, bVar, false);
        if (arrayList2.size() > 1) {
            e0.t(arrayList2, new androidx.camera.core.streamsharing.a(linkedHashMap, 6));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            Pair pair = (Pair) obj;
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.e(((NavSection) it2.next()).getTabEntity().getData().getId(), pair.b)) {
                        arrayList3.add(obj);
                        break;
                    }
                }
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList3);
        AnalyticsData analyticsData = this.f46855d;
        if (analyticsData != null) {
            try {
                String context = analyticsData.getContext();
                if (context != null) {
                    JSONObject jSONObject = new JSONObject(context);
                    jSONObject.put("nav_bar_list", CollectionsKt.b0(arrayList2, ", ", null, null, new u(26), 30));
                    string = JSONObjectInstrumentation.toString(jSONObject);
                    if (string == null) {
                        string = I0(null, null);
                    }
                } else {
                    string = I0(null, null);
                }
            } catch (JSONException unused) {
                if (analyticsData == null || (string = analyticsData.getContext()) == null) {
                    string = I0(null, null);
                }
            }
        } else {
            string = I0(null, null);
        }
        String str = string;
        in.swiggy.android.analytics.interfaces.a aVarM0 = M0();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.f46856e;
        }
        String str2 = screenName;
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            impressionObjectName = "nav_bar";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "nav_bar";
        }
        M0().a(aVarM0.s(str2, impressionObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.b : position.intValue(), str, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    public final void U0(int i2) {
        Object next;
        String str;
        if (!this.f46857f || this.A || i2 == -1) {
            return;
        }
        Iterator it = this.w.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Number) ((Pair) next).f87263a).intValue() != i2);
        Pair pair = (Pair) next;
        if (pair == null || (str = (String) pair.b) == null) {
            return;
        }
        Q0(str);
    }
}
