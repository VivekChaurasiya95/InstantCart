package in.swiggy.android.apputils;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f30313a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f30314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f30315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f30316e = kotlin.collections.x.U(new String[]{"DO-Event-srp", "DO-Event-presearch", "events_search", "explore", "DO-UpcomingBookings", "Do-Event-Home", "DO-Event-Detail", "DO-Event-CollectionDetails", "DO-Gallery", "presearch", "scenes_onboarding", "DoDigitalMenu"});

    public d0(dagger.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar2, SharedPreferences sharedPreferences) {
        this.f30313a = aVar;
        this.b = iFeatureFlags;
        this.f30314c = aVar2;
        this.f30315d = sharedPreferences;
    }

    public static ThemeColorMode a(d0 d0Var) {
        ThemeType themeTypeC = d0Var.c();
        themeTypeC.getClass();
        int i2 = in.swiggy.android.dlsutils.c.f45336a[themeTypeC.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? ThemeColorMode.Light : ThemeColorMode.DineoutDark;
        }
        return ThemeColorMode.DineoutLight;
    }

    public static int d(d0 d0Var, String str, BusinessLine businessLine) {
        return d0Var.e(businessLine, null, str) == ThemeType.DARK ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
    }

    public static /* synthetic */ ThemeType f(d0 d0Var, String str, BusinessLine businessLine, SearchEntryPoint searchEntryPoint, int i2) {
        if ((i2 & 2) != 0) {
            businessLine = null;
        }
        if ((i2 & 4) != 0) {
            searchEntryPoint = null;
        }
        return d0Var.e(businessLine, searchEntryPoint, str);
    }

    public final int b() {
        ThemeType themeTypeC = c();
        themeTypeC.getClass();
        int i2 = in.swiggy.android.dlsutils.c.f45336a[themeTypeC.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        }
        return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
    }

    public final ThemeType c() {
        return i() ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
    }

    public final ThemeType e(BusinessLine businessLine, SearchEntryPoint searchEntryPoint, String str) {
        if (businessLine != BusinessLine.Dineout && searchEntryPoint != SearchEntryPoint.DINEOUT) {
            in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.f30314c;
            if (!com.bumptech.glide.d.Z(dVar.a())) {
                Object obj = this.f30313a.get();
                obj.getClass();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj;
                if (com.bumptech.glide.d.Z(dVar.a()) || (com.facebook.appevents.j.O(this.b.getValue("and_dineout_scenes_revamp_enabled_v2"), false) && ((in.swiggy.android.discovery.datamanager.c) bVar).r())) {
                    return (CollectionsKt.N(this.f30316e, str) && (businessLine == BusinessLine.Events || searchEntryPoint == SearchEntryPoint.EVENTS || businessLine == BusinessLine.DigitalMenu)) ? ThemeType.DARK : ThemeType.LIGHT;
                }
                return ThemeType.LIGHT;
            }
        }
        return c();
    }

    public final ThemeType g(ThemeInfo themeInfo, BusinessLine businessLine) {
        businessLine.getClass();
        return businessLine == BusinessLine.Dineout ? c() : in.swiggy.android.widget.rxcards.viewmodels.rig.h.w(themeInfo);
    }

    public final boolean h() {
        return com.facebook.appevents.j.O(this.b.getValue("android_enable_dark_image_asset_suffix"), true);
    }

    public final boolean i() {
        Object obj = this.f30313a.get();
        obj.getClass();
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = (in.swiggy.android.discovery.pageskeleton.datamanager.b) obj;
        if (((in.swiggy.android.dependencyconfig.d) this.f30314c).f() ? in.swiggy.android.network.interceptors.v.t(this.f30315d, "geekstats_dineout_dark_xp_override", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) : false) {
            return true;
        }
        return ((in.swiggy.android.discovery.datamanager.c) bVar).s("dineoutDarkModeXpEnabled");
    }
}
