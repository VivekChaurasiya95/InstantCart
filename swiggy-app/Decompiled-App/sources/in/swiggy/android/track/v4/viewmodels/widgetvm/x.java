package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.savingswidget.model.c f67811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f67815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f67816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f67817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f67818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f67820m;
    public final HashMap n;
    public final ObservableField o;
    public final ObservableBoolean p;
    public final ObservableField q;
    public final ObservableBoolean r;
    public final ObservableField s;
    public final ObservableBoolean t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableBoolean w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableInt z;

    public x(in.swiggy.android.track.v4.data.savingswidget.model.c cVar, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mvvm.services.k kVar, int i2, String str, String str2, String str3, in.swiggy.android.analytics.interfaces.a aVar2) {
        long j2;
        cVar.getClass();
        aVar.getClass();
        cVar2.getClass();
        kVar.getClass();
        str2.getClass();
        str3.getClass();
        aVar2.getClass();
        this.f67811d = cVar;
        this.f67812e = aVar;
        this.f67813f = cVar2;
        this.f67814g = kVar;
        this.f67815h = i2;
        this.f67816i = str;
        this.f67817j = str2;
        this.f67818k = str3;
        this.f67819l = aVar2;
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.f67820m = iN;
        HashMap mapE = p0.e(new Pair("id", this.f67811d.f66583a));
        this.n = mapE;
        this.o = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.f(cVar2, iN, iN, this.f67811d.f66587f, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String str4 = this.f67811d.f66587f;
        this.p = new ObservableBoolean(!(str4 == null || str4.length() == 0));
        this.q = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.f(cVar2, iN, iN, this.f67811d.f66588g, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String str5 = this.f67811d.f66588g;
        this.r = new ObservableBoolean(!(str5 == null || str5.length() == 0));
        this.s = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.f(cVar2, kVar.q(), -1, this.f67811d.f66589h, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String str6 = this.f67811d.f66589h;
        this.t = new ObservableBoolean(!(str6 == null || str6.length() == 0));
        this.u = new ObservableField(R3());
        this.v = new ObservableField(this.f67811d.a());
        this.w = new ObservableBoolean(S3(this.f67811d));
        in.swiggy.android.track.v4.data.savingswidget.model.a aVar3 = this.f67811d.f66586e;
        if (aVar3 == null) {
            j2 = 0;
        } else {
            j2 = aVar3.b;
            if (j2 <= 0) {
                j2 = aVar3.f66580c;
            }
        }
        this.x = new ObservableField(Long.valueOf(j2));
        in.swiggy.android.track.v4.data.savingswidget.model.a aVar4 = this.f67811d.f66586e;
        this.y = new ObservableField(Long.valueOf(aVar4 != null ? aVar4.f66580c : 0L));
        in.swiggy.android.track.v4.data.savingswidget.model.a aVar5 = this.f67811d.f66586e;
        this.z = new ObservableInt(aVar5 != null ? aVar5.f66581d : 0);
    }

    public static boolean S3(in.swiggy.android.track.v4.data.savingswidget.model.c cVar) {
        cVar.getClass();
        in.swiggy.android.track.v4.data.savingswidget.model.a aVar = cVar.f66586e;
        return aVar != null && aVar.f66579a == 10 && aVar.f66580c > 0 && cVar.a().size() >= 2;
    }

    public final in.swiggy.android.dls.span.e R3() {
        String str;
        in.swiggy.android.track.v4.data.savingswidget.model.b bVar = (in.swiggy.android.track.v4.data.savingswidget.model.b) CollectionsKt.firstOrNull(this.f67811d.a());
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        eVar.i(bVar != null ? bVar.f66582a : this.f67811d.b);
        if (bVar == null || (str = bVar.b) == null) {
            str = this.f67811d.f66584c;
        }
        TextColor textColorC = (str == null || StringsKt.T(str)) ? null : in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
        if (textColorC != null) {
            eVar.b(textColorC);
        }
        return eVar;
    }

    public final void T3(in.swiggy.android.track.v4.data.savingswidget.model.c cVar) {
        long j2;
        cVar.getClass();
        if (cVar.equals(this.f67811d)) {
            return;
        }
        this.f67811d = cVar;
        String str = cVar.f66587f;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f67813f;
        int i2 = this.f67820m;
        HashMap map = this.n;
        this.o.f(in.swiggy.android.commons.utils.contextservice.c.f(cVar2, i2, i2, str, null, map, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String str2 = this.f67811d.f66587f;
        this.p.f(!(str2 == null || str2.length() == 0));
        String str3 = this.f67811d.f66588g;
        in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f67813f;
        int i3 = this.f67820m;
        this.q.f(in.swiggy.android.commons.utils.contextservice.c.f(cVar3, i3, i3, str3, null, map, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String str4 = this.f67811d.f66588g;
        this.r.f(!(str4 == null || str4.length() == 0));
        this.s.f(in.swiggy.android.commons.utils.contextservice.c.f(this.f67813f, this.f67814g.q(), -1, this.f67811d.f66589h, null, map, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String str5 = this.f67811d.f66589h;
        this.t.f(!(str5 == null || str5.length() == 0));
        this.u.f(R3());
        this.v.f(this.f67811d.a());
        this.w.f(S3(this.f67811d));
        in.swiggy.android.track.v4.data.savingswidget.model.a aVar = this.f67811d.f66586e;
        if (aVar == null) {
            j2 = 0;
        } else {
            j2 = aVar.b;
            if (j2 <= 0) {
                j2 = aVar.f66580c;
            }
        }
        this.x.f(Long.valueOf(j2));
        in.swiggy.android.track.v4.data.savingswidget.model.a aVar2 = this.f67811d.f66586e;
        this.y.f(Long.valueOf(aVar2 != null ? aVar2.f66580c : 0L));
        in.swiggy.android.track.v4.data.savingswidget.model.a aVar3 = this.f67811d.f66586e;
        this.z.f(aVar3 != null ? aVar3.f66581d : 0);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String impressionObjectName;
        String value;
        String context;
        T3(this.f67811d);
        AnalyticsData analyticsData = this.f67811d.f66591j;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.f67818k;
        }
        String str = screenName;
        AnalyticsData analyticsData2 = this.f67811d.f66591j;
        if (analyticsData2 == null || (impressionObjectName = analyticsData2.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-saving-widget";
        }
        String str2 = impressionObjectName;
        AnalyticsData analyticsData3 = this.f67811d.f66591j;
        if (analyticsData3 == null || (value = analyticsData3.getValue()) == null) {
            value = this.f67817j;
        }
        String str3 = value;
        AnalyticsData analyticsData4 = this.f67811d.f66591j;
        if (analyticsData4 == null || (context = analyticsData4.getContext()) == null) {
            context = "-";
        }
        String str4 = context;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.track.v4.data.savingswidget.model.c cVar = this.f67811d;
        String str5 = cVar.f66583a;
        AnalyticsData analyticsData5 = cVar.f66591j;
        Map<String, String> extraData = analyticsData5 != null ? analyticsData5.getExtraData() : null;
        aVar.getClass();
        LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67816i, str5, extraData);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f67819l;
        aVar2.a(aVar2.s(str, str2, str3, this.f67815h, str4, linkedHashMapE));
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.savingswidget.model.c) {
            T3((in.swiggy.android.track.v4.data.savingswidget.model.c) obj);
        }
    }
}
