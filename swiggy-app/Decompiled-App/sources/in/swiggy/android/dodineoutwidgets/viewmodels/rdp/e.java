package in.swiggy.android.dodineoutwidgets.viewmodels.rdp;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.landingkit.viewmodels.a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInfoWidgetData f46875a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f46877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f46879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f46880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i f46881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f46882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f46883j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f46884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.discovery.services.d f46885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d0 f46886m;

    public e(TextInfoWidgetData textInfoWidgetData, AnalyticsData analyticsData, int i2, BusinessLine businessLine, String str) {
        textInfoWidgetData.getClass();
        businessLine.getClass();
        str.getClass();
        this.f46875a = textInfoWidgetData;
        this.b = analyticsData;
        this.f46876c = i2;
        this.f46877d = businessLine;
        this.f46878e = str;
    }

    public final in.swiggy.android.dls.imageloading.e F0(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        j jVar = this.f46880g;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, BusinessLine.Dineout, null, null, false, false, 958);
        i iVar = this.f46881h;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        g gVarC = i.c(iVar, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC);
    }

    public final k I0() {
        k kVar = this.f46879f;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a K0() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f46883j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final int M0(ThemeType themeType, String str, int i2) {
        int i3;
        if (this.f46877d != BusinessLine.Dineout) {
            return com.facebook.appevents.internal.e.Q(str, i2);
        }
        if (!in.swiggy.android.dlsutils.e.i(str)) {
            return (str == null || StringsKt.T(str)) ? i2 : com.facebook.appevents.internal.e.Q(str, i2);
        }
        int iF = in.swiggy.android.dlsutils.e.f(str, "button_background_primary");
        k kVarI0 = I0();
        int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i4 == 1) {
            i3 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i3 = q.Theme_Swiggy_Dineout_Light;
        }
        return kVarI0.t(iF, i3);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        Integer position;
        in.swiggy.android.analytics.interfaces.a aVarK0 = K0();
        AnalyticsData analyticsData = this.b;
        K0().a(aVarK0.t(analyticsData != null ? analyticsData.getScreenName() : null, analyticsData != null ? analyticsData.getImpressionObjectName() : null, analyticsData != null ? analyticsData.getValue() : null, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? -1 : position.intValue()));
    }
}
