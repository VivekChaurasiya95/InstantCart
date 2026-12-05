package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.datamodel.ToolTipClassification;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.tooltip.compose.kit.SpotlightDismissReason;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.views.c f53933a;
    public final in.swiggy.android.widget.compose.kit.b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f53934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f53935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f53936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f53937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f53938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f53939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ToolTipType f53940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f53941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f53942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlinx.coroutines.u1 f53943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.compose.ui.geometry.c f53944m;
    public boolean n;

    public z1(in.swiggy.android.track.views.c cVar, in.swiggy.android.widget.compose.kit.b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.instamart.repository.k kVar, String str, kotlinx.coroutines.d0 d0Var) {
        cVar.getClass();
        b2Var.getClass();
        aVar.getClass();
        kVar.getClass();
        str.getClass();
        d0Var.getClass();
        this.f53933a = cVar;
        this.b = b2Var;
        this.f53934c = aVar;
        this.f53935d = kVar;
        this.f53936e = str;
        this.f53937f = d0Var;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f53938g = q0VarA;
        this.f53939h = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f53940i = ToolTipType.NONE;
        this.f53942k = new LinkedHashMap();
    }

    public final void a(SpotlightDismissReason spotlightDismissReason) {
        spotlightDismissReason.getClass();
        kotlinx.coroutines.flow.q0 q0Var = this.f53938g;
        if (q0Var.getValue() == null) {
            return;
        }
        q0Var.k(null);
        if (spotlightDismissReason == SpotlightDismissReason.CONTENT_CLICK) {
            c(this.f53940i, true);
        }
        ToolTipType toolTipType = this.f53940i;
        in.swiggy.android.track.views.c cVar = this.f53933a;
        cVar.getClass();
        toolTipType.getClass();
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        SharedPreferences sharedPreferences = (SharedPreferences) cVar.f67897a;
        sharedPreferences.getClass();
        in.swiggy.android.instamart_tooltip_kit.u.f54443c.put(ToolTipClassification.INSTAMART, Boolean.FALSE);
        in.swiggy.android.instamart_tooltip_kit.o1.d(toolTipType, sharedPreferences, null);
        String str = this.f53941j;
        if (str != null) {
            this.b.f69854a.a(new in.swiggy.android.widget.compose.kit.x1(str, false));
        }
        this.f53941j = null;
        this.f53940i = ToolTipType.NONE;
    }

    public final void b() {
        if (this.n || this.f53942k.isEmpty()) {
            return;
        }
        kotlinx.coroutines.u1 u1Var = this.f53943l;
        if (u1Var == null || !u1Var.a()) {
            this.f53943l = kotlinx.coroutines.n.w(this.f53937f, null, null, new InstamartDiscoveryLandingTooltipHandler$scheduleTooltipShow$1(this, null), 3);
        }
    }

    public final void c(ToolTipType toolTipType, boolean z) {
        Pair pair;
        int i2 = y1.b[toolTipType.ordinal()];
        if (i2 == 1) {
            pair = new Pair("impression-handpicked-popup", "click-handpicked-popup");
        } else if (i2 == 2) {
            pair = new Pair("impression-gourmet-popup", "click-gourmet-popup");
        } else if (i2 == 3) {
            pair = new Pair("impression-maxxsaver-popup", "click-maxxsaver-popup");
        } else if (i2 != 4) {
            pair = i2 != 5 ? new Pair("impression-handpicked-popup", "click-handpicked-popup") : new Pair("impression-switch-info", "click-switch-info");
        } else {
            pair = new Pair("impression-dealrush-popup", "click-dealrush-popup");
        }
        String str = (String) pair.f87263a;
        String str2 = (String) pair.b;
        String strF = this.f53935d.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        AnalyticsData analyticsData = new AnalyticsData(this.f53936e, "-", null, str, str2, null, null, kotlin.collections.p0.e(new Pair("storeId", strF), new Pair("bl", "IM")), 100, null);
        String screenName = analyticsData.getScreenName();
        String clickObjectName = z ? analyticsData.getClickObjectName() : analyticsData.getImpressionObjectName();
        String value = analyticsData.getValue();
        String str3 = value == null ? "-" : value;
        String context = analyticsData.getContext();
        in.swiggy.android.analytics.gtm.c cVarS = this.f53934c.s(screenName, clickObjectName, str3, 9999, context == null ? "-" : context, analyticsData.getExtraData());
        in.swiggy.android.analytics.interfaces.a aVar = this.f53934c;
        if (z) {
            aVar.d(cVarS);
        } else {
            aVar.a(cVarS);
        }
    }
}
