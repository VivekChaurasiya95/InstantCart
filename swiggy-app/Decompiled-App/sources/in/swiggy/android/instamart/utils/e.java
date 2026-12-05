package in.swiggy.android.instamart.utils;

import android.content.SharedPreferences;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.componentkit.tabs.b f54189a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f54190c;

    public e(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.b = LazyKt.lazy(new d(sharedPreferences, 0));
        this.f54190c = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 21));
    }
}
