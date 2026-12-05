package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.orderitemscallout.model.c f67728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f67729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f67730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThemeColorMode f67734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f67735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlinx.coroutines.flow.c0 f67736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f67737m;
    public u1 n;
    public boolean o;
    public boolean p;
    public String q;

    public k(in.swiggy.android.track.v4.data.orderitemscallout.model.c cVar, String str, String str2, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.track.v4.navigation.a aVar2, ThemeColorMode themeColorMode) {
        cVar.getClass();
        str.getClass();
        cVar2.getClass();
        aVar.getClass();
        aVar2.getClass();
        themeColorMode.getClass();
        this.f67728d = cVar;
        this.f67729e = str;
        this.f67730f = str2;
        this.f67731g = cVar2;
        this.f67732h = aVar;
        this.f67733i = aVar2;
        this.f67734j = themeColorMode;
        this.f67735k = new ObservableField();
        this.f67737m = new d(this, 2);
    }

    public static in.swiggy.android.dls.span.e S3(StylizedText stylizedText) {
        String body;
        if (stylizedText == null || (body = stylizedText.getBody()) == null || body.length() == 0) {
            return null;
        }
        in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
        return in.swiggy.android.track.utils.b.c(stylizedText);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
    public final void R3() {
        Pair pair;
        in.swiggy.android.dls.span.e eVarS3 = S3(this.f67728d.b);
        in.swiggy.dls.componentkit.orderitemscallout.e eVar = null;
        in.swiggy.android.dls.compose.superbutton.y yVar = null;
        in.swiggy.dls.componentkit.orderitemscallout.f fVar = eVarS3 == null ? null : new in.swiggy.dls.componentkit.orderitemscallout.f(eVarS3, S3(this.f67728d.f66554c));
        List<in.swiggy.android.track.v4.data.orderitemscallout.model.a> list = this.f67728d.f66555d;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
        for (in.swiggy.android.track.v4.data.orderitemscallout.model.a aVar : list) {
            in.swiggy.android.dls.span.e eVarS4 = S3(aVar.f66543a);
            in.swiggy.android.dls.span.e eVarS5 = S3(aVar.b);
            List<in.swiggy.android.track.v4.data.orderitemscallout.model.b> list2 = aVar.f66544c;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
            for (in.swiggy.android.track.v4.data.orderitemscallout.model.b bVar : list2) {
                String str = bVar.f66549d;
                if (str != null) {
                    switch (str) {
                        case "tick_filled_12":
                            pair = new Pair(Icon.GENERIC_TICK_FILLED_12DP, IconColor.COLOR_POSITIVE);
                            break;
                        case "tick_filled_16":
                            pair = new Pair(Icon.GENERIC_TICK_FILLED_16DP, IconColor.COLOR_POSITIVE);
                            break;
                        case "clear_dark_filled_12":
                            pair = new Pair(Icon.GENERIC_CLEAR_FILLED_12DP, IconColor.COLOR_NEGATIVE);
                            break;
                        case "clear_dark_filled_16":
                            pair = new Pair(Icon.GENERIC_CLEAR_FILLED_16DP, IconColor.COLOR_NEGATIVE);
                            break;
                        case "warning_filled_12":
                            pair = new Pair(Icon.GENERIC_CIRCULAR_WARNING_FILLED_12_DP, IconColor.COLOR_HIGHLIGHT);
                            break;
                        case "warning_filled_16":
                            pair = new Pair(Icon.GENERIC_CIRCULAR_WARNING_FILLED_16_DP, IconColor.COLOR_HIGHLIGHT);
                            break;
                        default:
                            pair = new Pair(null, null);
                            break;
                    }
                } else {
                    pair = new Pair(null, null);
                }
                Icon icon = (Icon) pair.f87263a;
                IconColor iconColor = (IconColor) pair.b;
                String str2 = bVar.f66547a;
                StylizedText stylizedText = bVar.b;
                in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
                arrayList2.add(new in.swiggy.dls.componentkit.orderitemscallout.c(str2, in.swiggy.android.track.utils.b.c(stylizedText), S3(bVar.f66548c), icon, iconColor, S3(bVar.f66551f), bVar.f66550e));
            }
            arrayList.add(new in.swiggy.dls.componentkit.orderitemscallout.a(eVarS4, eVarS5, arrayList2, aVar.f66545d));
        }
        in.swiggy.android.track.v4.data.orderitemscallout.model.f fVar2 = this.f67728d.f66556e;
        in.swiggy.dls.componentkit.orderitemscallout.g gVar = fVar2 == null ? null : new in.swiggy.dls.componentkit.orderitemscallout.g(S3(fVar2.f66564a), S3(fVar2.b), S3(fVar2.f66565c), fVar2.f66566d);
        in.swiggy.android.track.v4.data.orderitemscallout.model.e eVar2 = this.f67728d.f66557f;
        if (eVar2 != null) {
            in.swiggy.android.dls.span.e eVarS6 = S3(eVar2.f66562a);
            in.swiggy.android.tejas.feature.superbutton.model.a aVar2 = eVar2.b;
            if (aVar2 != null) {
                String text = aVar2.b().getText();
                if (text == null) {
                    text = "";
                }
                in.swiggy.android.foodcartcommons.services.c cVarB = in.swiggy.android.mxn.utils.a.b(aVar2.f());
                in.swiggy.android.dls.compose.superbutton.f fVarA = in.swiggy.android.mxn.utils.a.a(aVar2.e());
                yVar = new in.swiggy.android.dls.compose.superbutton.y(new in.swiggy.android.dls.compose.superbutton.o(null), cVarB, in.swiggy.android.dls.compose.superbutton.b.f44479c, fVarA, in.swiggy.android.mxn.utils.a.c(aVar2.d()), in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, text, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, new in.swiggy.android.payment.utility.placeorder.e(25, this, aVar2), 1792);
            }
            eVar = new in.swiggy.dls.componentkit.orderitemscallout.e(eVarS6, yVar);
        }
        this.f67735k.f(new in.swiggy.dls.componentkit.orderitemscallout.d(fVar, arrayList, gVar, eVar, this.f67734j));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.track.v4.data.orderitemscallout.model.e eVar;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar;
        String screenName;
        String impressionObjectName;
        String context;
        R3();
        if (!this.p) {
            AnalyticsData analyticsData = this.f67728d.f66559h;
            if ((analyticsData == null || (screenName = analyticsData.getScreenName()) == null) && (screenName = this.q) == null) {
                Intrinsics.l("screenName");
                throw null;
            }
            String str = screenName;
            AnalyticsData analyticsData2 = this.f67728d.f66559h;
            if (analyticsData2 == null || (impressionObjectName = analyticsData2.getImpressionObjectName()) == null) {
                impressionObjectName = "impression-callout-widget";
            }
            String str2 = impressionObjectName;
            AnalyticsData analyticsData3 = this.f67728d.f66559h;
            if (analyticsData3 == null || (context = analyticsData3.getContext()) == null) {
                context = "-";
            }
            String str3 = context;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            in.swiggy.android.track.v4.data.orderitemscallout.model.c cVar = this.f67728d;
            String str4 = cVar.f66553a;
            AnalyticsData analyticsData4 = cVar.f66559h;
            Map<String, String> extraData = analyticsData4 != null ? analyticsData4.getExtraData() : null;
            aVar2.getClass();
            LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67730f, str4, extraData);
            in.swiggy.android.analytics.interfaces.a aVar3 = this.f67732h;
            aVar3.a(aVar3.s(str, str2, this.f67729e, 9999, str3, linkedHashMapE));
            this.p = true;
        }
        if (this.o || (eVar = this.f67728d.f66557f) == null || (aVar = eVar.b) == null) {
            return;
        }
        String link = aVar.b().getLink();
        if (link == null) {
            link = "";
        }
        if (StringsKt.K(link, "rating-half-card", false)) {
            this.o = true;
            u1 u1Var = this.n;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.n = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new OrderItemsCalloutWidgetViewModel$scheduleAutoRatingNavigation$1(this, link, aVar, null), 3);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (!(obj instanceof in.swiggy.android.track.v4.data.orderitemscallout.model.c) || obj.equals(this.f67728d)) {
            return;
        }
        this.f67728d = (in.swiggy.android.track.v4.data.orderitemscallout.model.c) obj;
        R3();
    }
}
