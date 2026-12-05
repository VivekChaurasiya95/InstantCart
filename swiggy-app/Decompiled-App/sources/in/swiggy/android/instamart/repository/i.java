package in.swiggy.android.instamart.repository;

import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f54082a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f54083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f54087g;

    public i(dagger.a aVar) {
        aVar.getClass();
        this.f54082a = aVar;
        this.b = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 9));
        this.f54083c = new LinkedHashMap();
    }

    public final boolean a() {
        return com.facebook.appevents.j.O((String) b().get("INCOGNITO_CART_TOGGLE"), false);
    }

    public final LinkedHashMap b() {
        String strValueOf = String.valueOf(this.f54084d);
        LinkedHashMap linkedHashMap = this.f54083c;
        linkedHashMap.put("CONFETTI_SEEN_SUPER_MOV", strValueOf);
        linkedHashMap.put("CONFETTI_SEEN_BFO_COUPON_APPLIED", String.valueOf(this.f54085e));
        linkedHashMap.put("MAX_SAVER_MOV_LOTTIE_SEEN", String.valueOf(this.f54086f));
        return linkedHashMap;
    }

    public final void c(Map map) {
        map.getClass();
        boolean zBooleanValue = ((Boolean) this.b.getF87262a()).booleanValue();
        LinkedHashMap linkedHashMap = this.f54083c;
        if (!zBooleanValue) {
            linkedHashMap.clear();
        }
        linkedHashMap.putAll(map);
        this.f54084d = com.facebook.appevents.j.O((String) linkedHashMap.get("CONFETTI_SEEN_SUPER_MOV"), false) || this.f54084d;
        this.f54085e = com.facebook.appevents.j.O((String) linkedHashMap.get("CONFETTI_SEEN_BFO_COUPON_APPLIED"), false) || this.f54085e;
        this.f54086f = com.facebook.appevents.j.O((String) linkedHashMap.get("MAX_SAVER_MOV_LOTTIE_SEEN"), false) || this.f54086f;
    }

    public final void d(Long l2) {
        ((SharedPreferences) this.f54082a.get()).edit().putLong("PREF_CART_LAST_UPDATED_TS", l2.longValue()).apply();
    }

    public final void e(String str, boolean z) {
        Object obj = this.f54082a.get();
        obj.getClass();
        com.facebook.appevents.internal.e.P((SharedPreferences) obj, str, Boolean.valueOf(z));
    }
}
