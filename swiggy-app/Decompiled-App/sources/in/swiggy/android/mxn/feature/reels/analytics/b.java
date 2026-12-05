package in.swiggy.android.mxn.feature.reels.analytics;

import defpackage.w;
import in.swiggy.android.menupage.viewmodel.q;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59124a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public b(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        str.getClass();
        aVar.getClass();
        this.f59124a = str;
        this.b = aVar;
    }

    public final void a(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        str3.getClass();
        String strM = w.m(str, "~", str2);
        Map mapG = p0.g(new Pair("video_id", str3), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str4), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str5), new Pair("veg_mode_state", str6), new Pair("filter_applied", str7), new Pair("filter_state", str8));
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        aVar.d(aVar.s(this.f59124a, "click-swiggy-bites-video-back", strM, i2, "-", mapG));
    }

    public final void b(String str, int i2, String str2, long j2, long j3, boolean z, String str3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        str.getClass();
        str2.getClass();
        Map mapG = p0.g(new Pair("reel_id", str2), new Pair("source", str3), new Pair("offer_id", CollectionsKt.b0(arrayList, ",", null, null, new q(29), 30)), new Pair("offer_title", CollectionsKt.b0(arrayList2, ",", null, null, new a(0), 30)), new Pair("offer_deal_category", CollectionsKt.b0(arrayList3, ",", null, null, new a(1), 30)), new Pair("render_flag", String.valueOf(z)), new Pair("watched_time", String.valueOf(j2 / 1000)), new Pair("reel_time", String.valueOf(j3 / 1000)));
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        aVar.a(aVar.s(this.f59124a, "reels_exit", str, i2, "-", mapG));
    }

    public final void c(String str, String str2, int i2, String str3, long j2, long j3, String str4, String str5, String str6, String str7, String str8) {
        str3.getClass();
        str4.getClass();
        String strM = w.m(str, "~", str2);
        Map mapG = p0.g(new Pair("video_id", str3), new Pair("watched_time", String.valueOf(j2 / 1000)), new Pair("total_video_duration", String.valueOf(j3 / 1000)), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, str4), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str5), new Pair("veg_mode_state", str6), new Pair("filter_applied", str7), new Pair("filter_state", str8));
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        aVar.a(aVar.s(this.f59124a, "impression-swiggy-bites-video", strM, i2, "-", mapG));
    }
}
