package in.swiggy.android.imCart.utils;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.m;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f52488a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f52489c;

    public c(in.swiggy.android.analytics.newrelic.b bVar, k kVar, SharedPreferences sharedPreferences) {
        bVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        this.f52488a = bVar;
        this.b = kVar;
        this.f52489c = sharedPreferences;
    }

    public final void a(String str, m mVar, m mVar2) {
        str.getClass();
        mVar2.getClass();
        if (!j.O(this.f52489c.getString("store_id_logging_enabled", "true"), false) || l.w(mVar).isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t(PaymentConstants.Event.SCREEN, str);
        linkedHashMapT.put("old_ids", String.valueOf(mVar != null ? l.w(mVar) : null));
        linkedHashMapT.put("new_ids", l.w(mVar2).toString());
        this.f52488a.a("store-id-mismatch", linkedHashMapT);
    }
}
