package in.swiggy.android.feature.menuprogressbar;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static MenuProgressBarState f49569a = MenuProgressBarState.DEFAULT;
    public static NudgeOfferDetails b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static NudgeOfferDetails f49570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f49571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static NudgeOfferDetails f49572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f49573f;

    public static NudgeOfferDetails a(SharedPreferences sharedPreferences) {
        String name;
        sharedPreferences.getClass();
        try {
            return (NudgeOfferDetails) m.t().a(sharedPreferences.getString("MenuProgressBarCacheData", ""), NudgeOfferDetails.class);
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.toString());
            return null;
        }
    }

    public static void b() {
        f49569a = MenuProgressBarState.DEFAULT;
        b = null;
        f49570c = null;
        f49571d = false;
        f49572e = null;
        f49573f = 0;
    }
}
