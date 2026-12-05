package in.swiggy.android.feature.fingerprint;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f48829a;
    public String b;

    public final void a() {
        SharedPreferences sharedPreferences = this.f48829a;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        if (sharedPreferences != null) {
            com.facebook.appevents.internal.e.P(sharedPreferences, "fingerprint_event_id", Integer.valueOf(sharedPreferences.getInt("fingerprint_event_id", 1) + 1));
        } else {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
    }
}
