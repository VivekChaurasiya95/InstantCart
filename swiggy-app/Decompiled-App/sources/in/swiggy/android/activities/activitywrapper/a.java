package in.swiggy.android.activities.activitywrapper;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import in.swiggy.android.commoninterfaces.c;
import in.swiggy.android.commoninterfaces.f;
import in.swiggy.android.commons.utils.w;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f29829a;

    public a(Activity activity) {
        activity.getClass();
        this.f29829a = new WeakReference(activity);
    }

    @Override // in.swiggy.android.commoninterfaces.f
    public final String R() {
        String name;
        try {
            ComponentCallbacks2 componentCallbacks2 = (Activity) this.f29829a.get();
            return (componentCallbacks2 != null && (componentCallbacks2 instanceof c)) ? ((c) componentCallbacks2).s() : "-";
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
            w.l(name, e2);
            return "-";
        }
    }
}
