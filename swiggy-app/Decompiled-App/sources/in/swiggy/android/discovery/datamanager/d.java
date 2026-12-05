package in.swiggy.android.discovery.datamanager;

import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends in.swiggy.android.logging.listing.a {
    public static void f(in.swiggy.android.analytics.newrelic.b bVar, boolean z, boolean z2) {
        bVar.getClass();
        bVar.a("page_skeleton_failure", p0.i(new Pair("is_Location_Changed", Boolean.valueOf(z)), new Pair("is_App_Launch", Boolean.valueOf(z2)), new Pair("screen_name", "ux4-home-page")));
    }
}
