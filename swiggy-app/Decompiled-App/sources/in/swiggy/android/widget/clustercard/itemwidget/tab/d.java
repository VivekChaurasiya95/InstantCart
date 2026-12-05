package in.swiggy.android.widget.clustercard.itemwidget.tab;

import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.clustercard.itemwidget.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.mvvm.base.a {
    public static final int r = Color.rgb(84, 63, 166);
    public static final int s = Color.rgb(61, 65, 82);
    public static final int t = Color.rgb(216, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, 255);
    public static final TextStyleV2 u = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69395a;
    public final in.swiggy.android.tejas.im.itemscard.data.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f69396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f69397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f69398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f69399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f69400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f69402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f69403j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f69404k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f69405l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f69406m;
    public final ObservableInt n;
    public final ObservableField o;
    public boolean p;
    public final Lazy q;

    public d(int i2, in.swiggy.android.tejas.im.itemscard.data.b bVar, boolean z, k kVar, j jVar, w wVar, int i3, Function1 function1, in.swiggy.android.analytics.interfaces.a aVar, int i4) {
        bVar.getClass();
        kVar.getClass();
        jVar.getClass();
        aVar.getClass();
        this.f69395a = i2;
        this.b = bVar;
        this.f69396c = kVar;
        this.f69397d = jVar;
        this.f69398e = wVar;
        this.f69399f = i3;
        this.f69400g = function1;
        this.f69401h = aVar;
        this.f69402i = i4;
        this.f69403j = bVar.e().f();
        this.f69404k = new ObservableBoolean(z);
        this.f69405l = new ObservableField();
        this.f69406m = new ObservableField();
        this.n = new ObservableInt();
        this.o = new ObservableField(u);
        this.q = LazyKt.lazy(new s(this, 10));
    }

    public final void N(boolean z) {
        float f2;
        boolean z2;
        String strI;
        this.f69404k.f(z);
        in.swiggy.android.tejas.im.itemscard.data.b bVar = this.b;
        int iQ = z ? com.facebook.appevents.internal.e.Q(bVar.e().b(), -1) : com.facebook.appevents.internal.e.Q(bVar.e().g(), r);
        int iQ2 = z ? com.facebook.appevents.internal.e.Q(bVar.e().c(), 0) : com.facebook.appevents.internal.e.Q(bVar.e().h(), 0);
        String strB = null;
        int[] iArr = !z ? new int[]{Color.argb(127, Color.red(iQ2), Color.green(iQ2), Color.blue(iQ2)), Color.argb(25, Color.red(iQ2), Color.green(iQ2), Color.blue(iQ2)), 0} : null;
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_8dp;
        k kVar = this.f69396c;
        float fS = kVar.s(i2);
        float fS2 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        float fS3 = z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : kVar.s(in.swiggy.android.commonsui.ui.g.dimen_1dp);
        if (this.f69395a < ((Number) this.f69398e.invoke()).intValue()) {
            float f3 = fS3;
            z2 = true;
            f2 = f3;
        } else {
            f2 = fS3;
            z2 = false;
        }
        this.f69405l.f(new in.swiggy.android.widget.commons.tabs.a(iQ, iQ2, fS, fS2, f2, iArr, z2));
        this.n.f(z ? com.facebook.appevents.internal.e.Q(bVar.e().e(), s) : com.facebook.appevents.internal.e.Q(bVar.e().j(), t));
        this.o.f(u);
        if (z) {
            strI = bVar.e().d();
            if (strI == null) {
                strI = bVar.e().i();
            }
        } else {
            strI = bVar.e().i();
            if (strI == null) {
                strI = bVar.e().d();
            }
        }
        if (strI != null && !StringsKt.T(strI)) {
            strB = (x.x(strI, "http://", false) || x.x(strI, "https://", false)) ? strI : ((in.swiggy.android.dls.imageloading.h) this.q.getF87262a()).b(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), strI);
        }
        this.f69406m.f(strB);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void a(EventType eventType) {
        String clickObjectName;
        String str;
        Map<String, String> mapC;
        String screenName;
        in.swiggy.android.tejas.im.itemscard.data.b bVar = this.b;
        if (bVar.a() == null) {
            return;
        }
        if (c.f69394a[eventType.ordinal()] == 1) {
            AnalyticsData analyticsDataA = bVar.a();
            if (analyticsDataA != null) {
                clickObjectName = analyticsDataA.getImpressionObjectName();
                str = clickObjectName;
            } else {
                str = null;
            }
        } else {
            AnalyticsData analyticsDataA2 = bVar.a();
            if (analyticsDataA2 != null) {
                clickObjectName = analyticsDataA2.getClickObjectName();
                str = clickObjectName;
            } else {
                str = null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsDataA3 = bVar.a();
        if (analyticsDataA3 == null || (mapC = analyticsDataA3.getExtraData()) == null) {
            mapC = p0.c();
        }
        linkedHashMap.putAll(mapC);
        linkedHashMap.put("bl", "IM");
        linkedHashMap.put("vposw", String.valueOf(this.f69402i));
        AnalyticsData analyticsDataA4 = bVar.a();
        if (analyticsDataA4 == null || (screenName = analyticsDataA4.getScreenName()) == null) {
            screenName = "-";
        }
        String str2 = screenName;
        AnalyticsData analyticsDataA5 = bVar.a();
        in.swiggy.android.analytics.gtm.c cVarS = this.f69401h.s(str2, str, "-", this.f69395a, analyticsDataA5 != null ? analyticsDataA5.getContext() : null, linkedHashMap);
        EventType eventType2 = EventType.IMPRESSION;
        in.swiggy.android.analytics.interfaces.a aVar = this.f69401h;
        if (eventType == eventType2) {
            aVar.a(cVarS);
        } else {
            aVar.d(cVarS);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        N(this.f69404k.b);
        if (this.p) {
            return;
        }
        this.p = true;
        a(EventType.IMPRESSION);
    }
}
