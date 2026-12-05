package in.swiggy.android.widget.page.section.navigator.compose.factory;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dlsutils.e;
import in.swiggy.android.listingkit.interfaces.x;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.NavSection;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.page.section.navigator.compose.kit.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76033a;
    public final PageSectionNavigatorData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f76036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f76037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThemeColorMode f76038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f76039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f76040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f76041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f76042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f76043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f76044m;

    public b(String str, PageSectionNavigatorData pageSectionNavigatorData, String str2, in.swiggy.android.analytics.interfaces.a aVar, AnalyticsData analyticsData, int i2, ThemeColorMode themeColorMode, String str3, x xVar, Function0 function0) {
        Object next;
        TextStyleV2 textStyleV2H;
        pageSectionNavigatorData.getClass();
        aVar.getClass();
        themeColorMode.getClass();
        str3.getClass();
        this.f76033a = str;
        this.b = pageSectionNavigatorData;
        this.f76034c = str2;
        this.f76035d = aVar;
        this.f76036e = analyticsData;
        this.f76037f = i2;
        this.f76038g = themeColorMode;
        this.f76039h = str3;
        this.f76040i = xVar;
        this.f76041j = function0;
        ArrayList<NavSection> navSectionArrayList = pageSectionNavigatorData.getNavSectionArrayList();
        ArrayList<Tab> arrayList = new ArrayList(b0.q(navSectionArrayList, 10));
        Iterator<T> it = navSectionArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(((NavSection) it.next()).getTabEntity().getData());
        }
        this.f76043l = arrayList;
        PageSectionNavigatorData pageSectionNavigatorData2 = this.b;
        ContainerStyle containerStyle = pageSectionNavigatorData2.getContainerStyle();
        CornerRadius containerCornerRadius = containerStyle != null ? containerStyle.getContainerCornerRadius() : null;
        ContainerStyle containerStyle2 = pageSectionNavigatorData2.getContainerStyle();
        Padding containerPadding = containerStyle2 != null ? containerStyle2.getContainerPadding() : null;
        SeparatorConfig separatorConfig = pageSectionNavigatorData2.getSeparatorConfig();
        SeparatorStyle top = separatorConfig != null ? separatorConfig.getTop() : null;
        String str4 = this.f76033a;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (Tab tab : arrayList) {
            String id = tab.getId();
            String title = tab.getTitle();
            CTA cta = tab.getCta();
            String link = cta != null ? cta.getLink() : null;
            TextColor textColorC = e.c(tab.getSelectedBgColor(), "text_color_highest_emphasis_inverse");
            PageSectionNavigatorData pageSectionNavigatorData3 = pageSectionNavigatorData2;
            TextColor textColorC2 = e.c(tab.getUnselectedBgColor(), "color_background_secondary");
            TextColor textColorC3 = e.c(tab.getSelectedTextColor(), "text_color_highest_emphasis");
            ArrayList arrayList3 = arrayList;
            TextColor textColorC4 = e.c(tab.getUnselectedTextColor(), "text_color_highest_emphasis");
            LabelFont titleSelectedFont = tab.getTitleSelectedFont();
            TextStyleV2 textStyleV2H2 = (titleSelectedFont == null || (textStyleV2H2 = h(titleSelectedFont)) == null) ? TextStyleV2.BODY2_NEUTRAL_BOLD : textStyleV2H2;
            LabelFont titleUnselectedFont = tab.getTitleUnselectedFont();
            arrayList2.add(new in.swiggy.android.widget.page.section.navigator.compose.kit.c(id, title, link, textColorC, textColorC2, textColorC3, textColorC4, textStyleV2H2, (titleUnselectedFont == null || (textStyleV2H = h(titleUnselectedFont)) == null) ? TextStyleV2.BODY2_NEUTRAL_REGULAR : textStyleV2H));
            pageSectionNavigatorData2 = pageSectionNavigatorData3;
            arrayList = arrayList3;
        }
        PageSectionNavigatorData pageSectionNavigatorData4 = pageSectionNavigatorData2;
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((Tab) next).isSelected());
        Tab tab2 = (Tab) next;
        String id2 = tab2 != null ? tab2.getId() : null;
        ContainerStyle containerStyle3 = pageSectionNavigatorData4.getContainerStyle();
        String containerColor = containerStyle3 != null ? containerStyle3.getContainerColor() : null;
        TextColor textColorC5 = (containerColor == null || StringsKt.T(containerColor)) ? null : e.c(containerColor, "text_color_high_emphasis");
        this.f76044m = i.d(i.a(new in.swiggy.android.widget.page.section.navigator.compose.kit.e(str4, arrayList2, id2, textColorC5 == null ? TextColor.COLOR_BACKGROUND_PRIMARY : textColorC5, new in.swiggy.android.widget.page.section.navigator.compose.kit.a(containerCornerRadius != null ? containerCornerRadius.getTopLeft() : 0.0f, containerCornerRadius != null ? containerCornerRadius.getTopRight() : 0.0f, containerCornerRadius != null ? containerCornerRadius.getBottomRight() : 0.0f, containerCornerRadius != null ? containerCornerRadius.getBottomLeft() : 0.0f), new in.swiggy.android.widget.page.section.navigator.compose.kit.b(containerPadding != null ? containerPadding.getLeft() : 0.0f, containerPadding != null ? containerPadding.getTop() : 0.0f, containerPadding != null ? containerPadding.getRight() : 0.0f, containerPadding != null ? containerPadding.getBottom() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), top != null ? top.getColor() : null, top != null ? top.getHeight() : 1.0f, this.f76038g)));
    }

    public static TextStyleV2 h(LabelFont labelFont) {
        Object failure;
        try {
            k kVar = Result.b;
            failure = androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(labelFont, null));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (TextStyleV2) (failure instanceof Result.Failure ? null : failure);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76044m;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String screenName;
        String clickObjectName;
        Integer position;
        String value;
        bVar.getClass();
        if ((bVar instanceof d) && ((Boolean) this.f76041j.invoke()).booleanValue()) {
            x xVar = this.f76040i;
            if (xVar != null) {
                if (!xVar.a()) {
                    return;
                } else {
                    in.swiggy.android.listingkit.interfaces.k.v(xVar, "deeplink", ((d) bVar).b, null, 4);
                }
            }
            d dVar = (d) bVar;
            int i2 = dVar.f76061c;
            String str = dVar.f76060a;
            AnalyticsData analyticsData = this.f76036e;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = this.f76039h;
            }
            String str2 = screenName;
            if (StringsKt.T(str2)) {
                return;
            }
            if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                clickObjectName = "nav_bar_item";
            }
            this.f76035d.d(this.f76035d.i(str2, clickObjectName, (analyticsData == null || (value = analyticsData.getValue()) == null) ? str : value, String.valueOf((analyticsData == null || (position = analyticsData.getPosition()) == null) ? i2 : position.intValue()), g(Integer.valueOf(i2), str), analyticsData != null ? analyticsData.getExtraData() : null));
        }
    }

    public final String g(Integer num, String str) {
        String context;
        JSONObject jSONObject;
        Map<String, String> extraData;
        String str2 = this.f76034c;
        AnalyticsData analyticsData = this.f76036e;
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
            String str3 = Intrinsics.e((analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? null : extraData.get("Source"), "DO-Event-Detail") ? "eid" : "rid";
            String strOptString = jSONObject.optString(str3);
            strOptString.getClass();
            if (StringsKt.T(strOptString)) {
                jSONObject.put(str3, str2);
            }
        }
        if (str != null && !StringsKt.T(str)) {
            String strOptString2 = jSONObject.optString("tabName");
            strOptString2.getClass();
            if (StringsKt.T(strOptString2)) {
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

    /* JADX WARN: Code duplicated, block: B:47:0x008d A[Catch: JSONException -> 0x0092, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0092, blocks: (B:38:0x005a, B:40:0x0060, B:42:0x007f, B:43:0x0084, B:47:0x008d), top: B:57:0x005a }] */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String screenName;
        String string;
        Integer position;
        String value;
        String impressionObjectName;
        if (this.f76042k || !((Boolean) this.f76041j.invoke()).booleanValue()) {
            return;
        }
        AnalyticsData analyticsData = this.f76036e;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.f76039h;
        }
        String str = screenName;
        if (StringsKt.T(str)) {
            return;
        }
        String str2 = (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) ? "nav_bar" : impressionObjectName;
        String str3 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "nav_bar" : value;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.f76037f : position.intValue();
        if (analyticsData != null) {
            try {
                String context = analyticsData.getContext();
                if (context == null) {
                    string = g(null, null);
                } else {
                    JSONObject jSONObjectPut = new JSONObject(context).put("nav_bar_list", CollectionsKt.b0(this.f76043l, ", ", null, null, new a(0), 30));
                    string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
                    if (string == null) {
                        string = g(null, null);
                    }
                }
            } catch (JSONException unused) {
                if (analyticsData == null || (string = analyticsData.getContext()) == null) {
                    string = g(null, null);
                }
            }
        } else {
            string = g(null, null);
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.f76035d.s(str, str2, str3, iIntValue, string, analyticsData != null ? analyticsData.getExtraData() : null);
        cVarS.getClass();
        this.f76035d.a(cVarS);
        this.f76042k = true;
    }
}
