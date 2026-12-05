package in.swiggy.android.cappingsdk.data;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f30868a;

    public b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cappingsdk_sharedPref", 0);
        sharedPreferences.getClass();
        this.f30868a = sharedPreferences;
    }
}
