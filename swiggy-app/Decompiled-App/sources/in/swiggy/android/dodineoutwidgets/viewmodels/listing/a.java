package in.swiggy.android.dodineoutwidgets.viewmodels.listing;

import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.utils.k;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.do_component_kit.pagesection.model.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.landingkit.viewmodels.a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f46803a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f46804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f46805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f46806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f46807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f46808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f46809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f46810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function2 f46811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.compose.filterchip.c f46812k;

    public a(AnalyticsData analyticsData, List list) {
        Object next;
        String id;
        Object next2;
        this.f46803a = list;
        this.b = analyticsData;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Tab) next).isSelected());
        Tab tab = (Tab) next;
        if (tab == null || (id = tab.getId()) == null) {
            Tab tab2 = (Tab) CollectionsKt.firstOrNull(this.f46803a);
            id = tab2 != null ? tab2.getId() : null;
            if (id == null) {
                id = "";
            }
        }
        this.f46806e = id;
        this.f46808g = new ObservableInt(0);
        this.f46809h = new ObservableInt(0);
        Iterator it2 = this.f46803a.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.e(((Tab) next2).getId(), this.f46806e));
        Tab tab3 = (Tab) next2;
        this.f46810i = K0(tab3 == null ? (Tab) CollectionsKt.firstOrNull(this.f46803a) : tab3);
        this.f46812k = new in.swiggy.android.dls.compose.filterchip.c(this, 5);
        Iterator it3 = this.f46803a.iterator();
        int i2 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.e(((Tab) it3.next()).getId(), this.f46806e)) {
                break;
            } else {
                i2++;
            }
        }
        Integer numValueOf = i2 >= 0 ? Integer.valueOf(i2) : null;
        this.f46809h.f(numValueOf != null ? numValueOf.intValue() : 0);
    }

    public static String I0(String str, Function1 function1) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = (StringsKt.T(str) || str.equals("-")) ? new JSONObject() : new JSONObject(str);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
        }
        function1.invoke(jSONObject);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public static String K0(Tab tab) {
        String value;
        if (tab == null) {
            return "";
        }
        AnalyticsData analyticsData = tab.getAnalyticsData();
        if (analyticsData != null && (value = analyticsData.getValue()) != null) {
            if (StringsKt.T(value)) {
                value = null;
            }
            if (value != null) {
                return value;
            }
        }
        String title = tab.getTitle();
        String str = StringsKt.T(title) ? null : title;
        return str == null ? tab.getId() : str;
    }

    public final b F0() {
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        DlsFontV2 dlsFontV2B0;
        DlsFontV2 dlsFontV2B1;
        a aVar = this;
        b bVar = aVar.f46807f;
        if (bVar != null) {
            return bVar;
        }
        List list = aVar.f46803a;
        Tab tab = (Tab) CollectionsKt.firstOrNull(list);
        TextColor textColorC = e.c(tab != null ? tab.getParentBackgroundColor() : null, "color_background_secondary");
        if (textColorC == null) {
            textColorC = TextColor.COLOR_BACKGROUND_SECONDARY;
        }
        TextColor textColor = textColorC;
        c cVar = aVar.f46805d;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        float fD = k.d(20.0f, cVar);
        List<Tab> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (Tab tab2 : list2) {
            String id = tab2.getId();
            String title = tab2.getTitle();
            TextColor textColorC2 = e.c(tab2.getSelectedBgColor(), "text_color_highest_emphasis_inverse");
            TextColor textColorC3 = e.c(tab2.getUnselectedBgColor(), "color_background_secondary");
            TextColor textColorC4 = e.c(tab2.getSelectedTextColor(), "text_color_highest_emphasis_inverse");
            TextColor textColorC5 = e.c(tab2.getUnselectedTextColor(), "text_color_highest_emphasis");
            LabelFont titleSelectedFont = tab2.getTitleSelectedFont();
            if (titleSelectedFont == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(titleSelectedFont, null)) == null || (textStyleV2L0 = i.l0(dlsFontV2B1)) == null) {
                textStyleV2L0 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            }
            TextStyleV2 textStyleV2 = textStyleV2L0;
            LabelFont titleUnselectedFont = tab2.getTitleUnselectedFont();
            if (titleUnselectedFont == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(titleUnselectedFont, null)) == null || (textStyleV2L1 = i.l0(dlsFontV2B0)) == null) {
                textStyleV2L1 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            }
            in.swiggy.dls.do_component_kit.offerwidget.model.k kVar = new in.swiggy.dls.do_component_kit.offerwidget.model.k(textColorC2, textColorC3, textColorC4, textColorC5, textStyleV2, textStyleV2L1, null, null, null, null, null, null, null, 16320);
            CTA cta = tab2.getCta();
            arrayList.add(new in.swiggy.dls.do_component_kit.pagesection.model.a(id, title, kVar, cta != null ? cta.getLink() : null, new TabsViewModel$toNavTabData$1(3, aVar, a.class, "onTabClick", "onTabClick(Ljava/lang/String;Ljava/lang/String;I)V", 0)));
            aVar = this;
        }
        b bVar2 = new b(arrayList, new CornerRadius(Float.valueOf(fD), Float.valueOf(fD), Float.valueOf(fD), Float.valueOf(fD)), textColor, new TabsViewModel$asDataModel$1$2(1, this, a.class, "isTabSelected", "isTabSelected(Ljava/lang/String;)Z", 0));
        this.f46807f = bVar2;
        return bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        Object next;
        int iIntValue;
        String context;
        String screenName;
        String str;
        Integer position;
        List list = this.f46803a;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Tab) next).getId(), this.f46806e));
        Tab tab = (Tab) next;
        if (tab == null) {
            tab = (Tab) CollectionsKt.firstOrNull(list);
        }
        AnalyticsData analyticsData = tab != null ? tab.getAnalyticsData() : null;
        String strK0 = K0(tab);
        int i2 = this.f46809h.b;
        if (analyticsData == null || (position = analyticsData.getPosition()) == null) {
            iIntValue = i2 + 1;
        } else {
            if (position.intValue() <= 0) {
                position = null;
            }
            if (position != null) {
                iIntValue = position.intValue();
            } else {
                iIntValue = i2 + 1;
            }
        }
        int i3 = iIntValue;
        AnalyticsData analyticsData2 = this.b;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = analyticsData2 != null ? analyticsData2.getContext() : null;
        }
        String strI0 = I0(context, new in.swiggy.android.dodigitalmenu.navigator.b(this, 3));
        in.swiggy.android.analytics.interfaces.a aVar = this.f46804c;
        if (aVar == null) {
            Intrinsics.l("analyticsHandler");
            throw null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = analyticsData2 != null ? analyticsData2.getScreenName() : null;
        }
        if (analyticsData != null && (impressionObjectName = analyticsData.getImpressionObjectName()) != null) {
            str = impressionObjectName;
        } else if (analyticsData2 != null) {
            String impressionObjectName = analyticsData2.getImpressionObjectName();
            str = impressionObjectName;
        } else {
            str = null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(i3, screenName, str, strK0, strI0);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f46804c;
        if (aVar2 != null) {
            aVar2.a(cVarF);
        } else {
            Intrinsics.l("analyticsHandler");
            throw null;
        }
    }
}
