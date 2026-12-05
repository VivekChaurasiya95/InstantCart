package in.swiggy.android.cappingsdk.periodic.data;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f30969a;

    public a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("periodic_frequency_capping", 0);
        sharedPreferences.getClass();
        this.f30969a = sharedPreferences;
    }
}
