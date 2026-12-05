package in.swiggy.android.viewmodels;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.mvvm.base.a, in.swiggy.android.view.filtergroup.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68456a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f68457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f68458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FilterUiType f68459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f68460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f68461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l0 f68462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f68463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f68464j;

    public c(String str, List list, AnalyticsData analyticsData, boolean z, FilterUiType filterUiType, BusinessLine businessLine, Integer num, l0 l0Var) {
        str.getClass();
        list.getClass();
        filterUiType.getClass();
        businessLine.getClass();
        this.f68456a = str;
        this.b = list;
        this.f68457c = analyticsData;
        this.f68458d = z;
        this.f68459e = filterUiType;
        this.f68460f = businessLine;
        this.f68461g = num;
        this.f68462h = l0Var;
    }

    public final in.swiggy.android.dls.filterchip.dropdown.f a(Context context) {
        boolean z;
        View view;
        String string;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
        Iterator it = this.b.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it.next()).a().getSelected()) {
                i2++;
            }
        }
        String str = this.f68456a;
        BusinessLine businessLine = this.f68460f;
        if (i2 == 0) {
            DlsTextView dlsTextView = new DlsTextView(context, null);
            dlsTextView.setText(str);
            dlsTextView.setTextColor(textColor);
            dlsTextView.setTextStyleV2(textStyleV2);
            z = false;
            view = dlsTextView;
        } else {
            LinearLayout linearLayout = new LinearLayout(new ContextThemeWrapper(context, q.Theme_Swiggy_Storefront_Dark));
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_20dp);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout.setGravity(17);
            linearLayout.setOrientation(0);
            TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            Context context2 = linearLayout.getContext();
            context2.getClass();
            DlsTextView dlsTextView2 = new DlsTextView(context2, null);
            dlsTextView2.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize2));
            dlsTextView2.setGravity(17);
            dlsTextView2.setTextColor(textColor);
            dlsTextView2.setTextStyleV2(textStyleV3);
            dlsTextView2.setText(String.valueOf(i2));
            dlsTextView2.setBackground(businessLine == BusinessLine.Instamart ? context.getDrawable(in.swiggy.android.filters.e.filter_count_background_im) : context.getDrawable(in.swiggy.android.filters.e.filter_count_background));
            linearLayout.addView(dlsTextView2);
            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            DlsTextView dlsTextView3 = new DlsTextView(context, null);
            dlsTextView3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            z = false;
            dlsTextView3.setPadding(dimensionPixelSize3, 0, 0, 0);
            dlsTextView3.setText(str);
            FilterUiType filterUiType = FilterUiType.New;
            FilterUiType filterUiType2 = this.f68459e;
            if (filterUiType2 == filterUiType && businessLine == BusinessLine.Dineout) {
                textColor = TextColor.TEXT_COLOR_BUTTON_SELECTED;
            } else if (filterUiType2 == filterUiType) {
                textColor = TextColor.COLOR_PRIMARY;
            }
            dlsTextView3.setTextColor(textColor);
            dlsTextView3.setTextStyleV2(textStyleV2);
            linearLayout.addView(dlsTextView3);
            view = linearLayout;
        }
        boolean z2 = i2 > 0 ? true : z;
        if (b.f68455a[businessLine.ordinal()] == 1) {
            string = "";
        } else {
            in.swiggy.android.mvvm.services.k kVar = this.f68463i;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            string = kVar.getString(in.swiggy.android.filters.h.f50705rx);
        }
        in.swiggy.android.mvvm.services.k kVar2 = this.f68463i;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String strD = kVar2.d(in.swiggy.android.filters.h.sort_rx_list, string);
        in.swiggy.android.mvvm.services.k kVar3 = this.f68463i;
        if (kVar3 != null) {
            return new in.swiggy.android.dls.filterchip.dropdown.f(z2, view, new in.swiggy.android.dls.a(StringsKt.u0(strD).toString(), kVar3.getString(in.swiggy.android.filters.h.open_sorting_options)), true);
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final void b() {
        String context;
        AnalyticsData analyticsData = this.f68457c;
        Integer position = analyticsData.getPosition();
        c().d(c().s(analyticsData.getScreenName(), analyticsData.getClickObjectName(), analyticsData.getValue(), position != null ? position.intValue() : 9999, analyticsData.getContext(), analyticsData.getExtraData()));
        List list = this.b;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.tejas.feature.listing.facets.model.d) it.next()).a().getTitle());
        }
        analyticsData.getContext();
        try {
            String context2 = analyticsData.getContext();
            if (context2 == null) {
                context2 = "{}";
            }
            JSONObject jSONObject = new JSONObject(context2);
            jSONObject.put("filterElementArray", CollectionsKt.E0(arrayList).toString());
            context = JSONObjectInstrumentation.toString(jSONObject);
        } catch (Exception unused) {
            context = analyticsData.getContext();
        }
        String str = context;
        in.swiggy.android.analytics.interfaces.a aVarC = c();
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        Integer position2 = analyticsData.getPosition();
        c().a(aVarC.s(screenName, "impression-filter-dropdown-element", value, position2 != null ? position2.intValue() : 0, str, analyticsData.getExtraData()));
    }

    public final in.swiggy.android.analytics.interfaces.a c() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f68464j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final String getId() {
        return this.f68456a;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final com.facebook.appevents.codeless.i getState() {
        List list = this.b;
        List<in.swiggy.android.tejas.feature.listing.facets.model.d> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : list2) {
            arrayList.add(new in.swiggy.android.dls.filterchip.dropdown.e(dVar.a().getTitle(), dVar.a().getSelected(), list.indexOf(dVar)));
        }
        in.swiggy.android.dls.filterchip.dropdown.i iVar = new in.swiggy.android.dls.filterchip.dropdown.i(new ArrayList(), null);
        in.swiggy.android.mvvm.services.k kVar = this.f68463i;
        if (kVar != null) {
            return new in.swiggy.android.dls.filterchip.dropdown.g(iVar, arrayList, kVar.getString(in.swiggy.android.filters.h.apply_filter));
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final void i(com.facebook.appevents.codeless.i iVar) {
        String context;
        iVar.getClass();
        if (iVar instanceof in.swiggy.android.dls.filterchip.dropdown.g) {
            ArrayList arrayList = new ArrayList();
            for (in.swiggy.android.dls.filterchip.dropdown.e eVar : ((in.swiggy.android.dls.filterchip.dropdown.g) iVar).f45058c) {
                if (eVar.b) {
                    arrayList.add(((in.swiggy.android.tejas.feature.listing.facets.model.d) this.b.get(eVar.f45053c)).a());
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Facet) it.next()).getTitle());
            }
            AnalyticsData analyticsData = this.f68457c;
            analyticsData.getContext();
            try {
                String context2 = analyticsData.getContext();
                if (context2 == null) {
                    context2 = "{}";
                }
                JSONObject jSONObject = new JSONObject(context2);
                jSONObject.put("filterElementArray", CollectionsKt.E0(arrayList2).toString());
                context = JSONObjectInstrumentation.toString(jSONObject);
            } catch (Exception unused) {
                context = analyticsData.getContext();
            }
            String str = context;
            in.swiggy.android.analytics.interfaces.a aVarC = c();
            String screenName = analyticsData.getScreenName();
            String value = analyticsData.getValue();
            Integer position = analyticsData.getPosition();
            c().d(aVarC.s(screenName, "click-filter-dropdown-element", value, position != null ? position.intValue() : 0, str, analyticsData.getExtraData()));
            this.f68462h.invoke(arrayList);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        AnalyticsData analyticsData = this.f68457c;
        Integer position = analyticsData.getPosition();
        int iIntValue = position != null ? position.intValue() : 9999;
        in.swiggy.android.analytics.interfaces.a aVarC = c();
        String screenName = analyticsData.getScreenName();
        String impressionObjectName = analyticsData.getImpressionObjectName();
        String value = analyticsData.getValue();
        if (value == null) {
            value = "-";
        }
        String context = analyticsData.getContext();
        if (context == null) {
            context = "-";
        }
        c().a(aVarC.s(screenName, impressionObjectName, value, iIntValue, context, analyticsData.getExtraData()));
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final in.swiggy.android.dls.filterchip.dropdown.f j0(Context context) {
        context.getClass();
        return a(context);
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final boolean m() {
        return this.f68458d && this.f68459e != FilterUiType.New;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final com.facebook.appevents.codeless.i q0(com.facebook.appevents.codeless.i iVar) {
        iVar.getClass();
        return null;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final in.swiggy.android.dls.filterchip.dropdown.f q2(Context context, com.facebook.appevents.codeless.i iVar) {
        context.getClass();
        iVar.getClass();
        return a(context);
    }
}
