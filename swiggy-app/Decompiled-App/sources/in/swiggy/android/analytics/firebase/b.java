package in.swiggy.android.analytics.firebase;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f29999a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f30001d;

    public final FirebaseAnalytics a() {
        if (this.f30000c) {
            return FirebaseAnalytics.getInstance(this.b);
        }
        return null;
    }

    public final void b(String str, Bundle bundle) {
        if (this.f30000c) {
            a().logEvent(str.replaceAll("-", "_"), bundle);
        }
    }

    public final void c() {
        in.swiggy.android.repositories.interfaces.a aVar = this.f29999a;
        if (this.f30000c) {
            a().setUserId(((in.swiggy.android.repositories.saveablecontexts.f) aVar).T() ? ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t() : "-");
            a().setUserProperty("email_id", "");
            a().setUserProperty("mobile_number", "");
            a().setUserProperty("app_version_code", ((in.swiggy.android.dependencyconfig.d) this.f30001d).e() + "");
        }
    }

    public final void d(String str, String str2) {
        if (this.f30000c) {
            a().setUserProperty(str, str2);
        }
    }
}
