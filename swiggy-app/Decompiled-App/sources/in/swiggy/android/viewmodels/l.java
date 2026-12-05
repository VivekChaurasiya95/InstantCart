package in.swiggy.android.viewmodels;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.gson.JsonObject;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements in.swiggy.android.mvvm.base.a, in.swiggy.android.view.filtergroup.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f68506a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f68507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f68508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FilterUiType f68509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f68510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f68511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f68512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f68513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f68514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f68515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public n f68516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f68517m;

    public l(List list, AnalyticsData analyticsData, Map map, boolean z, FilterUiType filterUiType, BusinessLine businessLine, boolean z2, Function1 function1, boolean z3, int i2) {
        z = (i2 & 8) != 0 ? false : z;
        z2 = (i2 & 64) != 0 ? false : z2;
        z3 = (i2 & 256) != 0 ? false : z3;
        filterUiType.getClass();
        businessLine.getClass();
        this.f68506a = list;
        this.b = analyticsData;
        this.f68507c = map;
        this.f68508d = z;
        this.f68509e = filterUiType;
        this.f68510f = businessLine;
        this.f68511g = z2;
        this.f68512h = function1;
        this.f68513i = z3;
    }

    public final in.swiggy.android.dls.filterchip.dropdown.f a(Context context) {
        String string;
        boolean z;
        View view;
        String strI;
        n nVar = this.f68516l;
        BusinessLine businessLine = this.f68510f;
        if (nVar == null || (string = nVar.i()) == null) {
            string = k.f68505a[businessLine.ordinal()] == 1 ? d().getString(in.swiggy.android.filters.h.sort_by_search_cap) : d().getString(in.swiggy.android.filters.h.sort_by_search);
        }
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
        DlsTextView dlsTextView = new DlsTextView(context, null);
        dlsTextView.setText(string);
        if (this.f68509e == FilterUiType.New && this.f68517m) {
            textColor = businessLine == BusinessLine.Dineout ? TextColor.TEXT_COLOR_BUTTON_SELECTED : TextColor.COLOR_PRIMARY;
        }
        dlsTextView.setTextColor(textColor);
        dlsTextView.setTextStyleV2(textStyleV2);
        if (businessLine == BusinessLine.Instamart && this.f68511g && !this.f68517m) {
            AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
            appCompatImageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            appCompatImageView.setImageResource(in.swiggy.android.dls.i.dls_ic_chevron_down_12dp);
            z = false;
            appCompatImageView.setPadding(context.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_8dp), 0, 0, 0);
            appCompatImageView.setImageTintList(ColorStateList.valueOf(androidx.camera.core.c.D(context, in.swiggy.android.dls.f.textColorHighEmphasis)));
            LinearLayout linearLayout = new LinearLayout(context, null);
            linearLayout.setOrientation(0);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            linearLayout.setGravity(17);
            linearLayout.addView(dlsTextView);
            linearLayout.addView(appCompatImageView);
            view = linearLayout;
        } else {
            z = true;
            view = dlsTextView;
        }
        boolean z2 = this.f68517m;
        businessLine.getClass();
        String string2 = k.f68505a[businessLine.ordinal()] == 1 ? "" : d().getString(in.swiggy.android.filters.h.f50705rx);
        String strD = d().d(in.swiggy.android.filters.h.sort_rx_list, string2);
        n nVar2 = this.f68516l;
        if (nVar2 != null && (strI = nVar2.i()) != null) {
            strD = strI;
        }
        if (this.f68517m) {
            strD = w.m(d().d(in.swiggy.android.filters.h.rx_sorted_by, string2), " ", strD);
        }
        return new in.swiggy.android.dls.filterchip.dropdown.f(z2, view, new in.swiggy.android.dls.a(StringsKt.u0(strD).toString(), d().getString(in.swiggy.android.filters.h.open_sorting_options)), z);
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final void b() {
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
            Integer position = analyticsData.getPosition();
            c().d(c().s(analyticsData.getScreenName(), analyticsData.getClickObjectName(), analyticsData.getValue(), position != null ? position.intValue() : 9999, analyticsData.getContext(), this.f68507c));
        }
    }

    public final in.swiggy.android.analytics.interfaces.a c() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f68515k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k d() {
        in.swiggy.android.mvvm.services.k kVar = this.f68514j;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final String getId() {
        return "sort";
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final com.facebook.appevents.codeless.i getState() {
        Object next;
        List list = this.f68506a;
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new in.swiggy.android.dls.filterchip.dropdown.j(((n) it.next()).i()));
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (((n) next).h()) {
                return new in.swiggy.android.dls.filterchip.dropdown.h(new in.swiggy.android.dls.filterchip.dropdown.i(arrayList, Integer.valueOf(list.indexOf((n) next))));
            }
        }
        next = null;
        return new in.swiggy.android.dls.filterchip.dropdown.h(new in.swiggy.android.dls.filterchip.dropdown.i(arrayList, Integer.valueOf(list.indexOf((n) next))));
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final void i(com.facebook.appevents.codeless.i iVar) {
        Integer num;
        String string;
        iVar.getClass();
        if ((iVar instanceof in.swiggy.android.dls.filterchip.dropdown.h) && (num = ((in.swiggy.android.dls.filterchip.dropdown.h) iVar).b.b) != null) {
            int iIntValue = num.intValue();
            n nVar = (n) this.f68506a.get(iIntValue);
            int i2 = iIntValue + 1;
            AnalyticsData analyticsDataB = nVar.b();
            if (analyticsDataB == null) {
                AnalyticsData analyticsData = this.b;
                if (analyticsData != null) {
                    String string2 = d().getString(in.swiggy.android.filters.h.sort);
                    String strI = nVar.i();
                    try {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("facetName", string2);
                        jsonObject.addProperty("facetValue", strI);
                        string = jsonObject.toString();
                        string.getClass();
                    } catch (JSONException e2) {
                        in.swiggy.android.commons.utils.w.g(e2.getMessage());
                        string = "-";
                    }
                    analyticsDataB = analyticsData.copyWithModifiedValue(string);
                } else {
                    analyticsDataB = null;
                }
            }
            if (analyticsDataB != null) {
                in.swiggy.android.analytics.gtm.c cVarS = c().s(analyticsDataB.getScreenName(), analyticsDataB.getClickObjectName(), analyticsDataB.getValue(), i2, analyticsDataB.getContext(), this.f68507c);
                if (this.f68513i) {
                    c().b(cVarS);
                }
                c().d(cVarS);
            }
            this.f68512h.invoke(nVar);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Object next;
        Iterator it = this.f68506a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            n nVar = (n) next;
            if (nVar.h()) {
                List listJ = a0.j("none", "relevance", "default");
                String strE = nVar.e();
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = strE.toLowerCase(locale);
                lowerCase.getClass();
                if (!listJ.contains(lowerCase)) {
                    break;
                }
            }
        }
        n nVar2 = (n) next;
        this.f68516l = nVar2;
        this.f68517m = nVar2 != null;
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null) {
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
            c().a(aVarC.s(screenName, impressionObjectName, value, iIntValue, context == null ? "-" : context, this.f68507c));
        }
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final in.swiggy.android.dls.filterchip.dropdown.f j0(Context context) {
        context.getClass();
        return a(context);
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final boolean m() {
        return this.f68508d && this.f68509e != FilterUiType.New;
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
