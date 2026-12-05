package in.swiggy.android.swiggylynx.utils;

import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f66058a = new LinkedHashMap();

    public static Drawable a() {
        WeakReference weakReference = (WeakReference) f66058a.get("brand_of_the_day");
        if (weakReference != null) {
            return (Drawable) weakReference.get();
        }
        return null;
    }

    public static boolean b() {
        WeakReference weakReference = (WeakReference) f66058a.get("brand_of_the_day");
        return (weakReference != null ? (Drawable) weakReference.get() : null) != null;
    }
}
