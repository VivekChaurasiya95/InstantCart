package in.swiggy.android.discovery.utils;

import android.app.Activity;
import android.content.SharedPreferences;
import in.juspay.hypersdk.core.Constants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f43055a;

    public static final boolean a(SharedPreferences sharedPreferences, in.swiggy.android.differentialapps.b bVar) {
        sharedPreferences.getClass();
        bVar.getClass();
        f43055a = sharedPreferences;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return e((float) (jCurrentTimeMillis - d().getLong("in_app_review_last_taken", jCurrentTimeMillis)), false, bVar) || e((float) (jCurrentTimeMillis - d().getLong("in_app_review_food_rating_less_than_four", jCurrentTimeMillis)), false, bVar);
    }

    public static final boolean b(SharedPreferences sharedPreferences, boolean z, in.swiggy.android.differentialapps.b bVar, AppType appType) {
        sharedPreferences.getClass();
        bVar.getClass();
        appType.getClass();
        f43055a = sharedPreferences;
        if (com.bumptech.glide.d.c0(appType)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - (z ? d().getLong("in_app_review_last_taken_track_page", jCurrentTimeMillis) : d().getLong("in_app_review_last_taken", jCurrentTimeMillis));
        if (!z || com.facebook.appevents.j.O(d().getString("in_app_review_track_page_enable", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
            return e(j2, z, bVar);
        }
        return true;
    }

    public static final boolean c(com.google.android.play.core.review.b bVar, Activity activity, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.analytics.newrelic.b bVar3, in.swiggy.android.overlay.handler.b bVar4, boolean z, AppType appType) {
        activity.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        appType.getClass();
        f43055a = sharedPreferences;
        if (b(d(), z, bVar2, appType)) {
            return false;
        }
        if (bVar4.e() && !z) {
            OverlayType overlayType = OverlayType.IN_APP_RATING_OVERLAY;
            bVar4.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(bVar4.c(overlayType), z.c(0), overlayType, (Function0) new in.swiggy.android.compose.search.result.filters.v(bVar, activity, aVar, bVar3, sharedPreferences, 5), (Function0) new in.swiggy.android.discovery.fragment.c(26), true, (String) null, 192)), false);
            return true;
        }
        com.google.android.gms.tasks.q qVarB = bVar.b();
        qVarB.getClass();
        qVarB.addOnCompleteListener(new a(bVar3, bVar, activity, aVar, sharedPreferences, z));
        return true;
    }

    public static SharedPreferences d() {
        SharedPreferences sharedPreferences = f43055a;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l(Constants.KEY_ORIGIN_SHARED_PREF);
        throw null;
    }

    public static boolean e(float f2, boolean z, in.swiggy.android.differentialapps.b bVar) {
        float f3 = f2 / 8.64E7f;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return false;
        }
        bVar.getClass();
        return f3 < (z ? com.facebook.appevents.j.R(-1.0f, d().getString("in_app_review_hide_duration_track_page", "30")) : com.facebook.appevents.j.R(-1.0f, d().getString("in_app_review_hide_duration_home_page", "30")));
    }
}
