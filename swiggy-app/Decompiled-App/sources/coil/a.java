package coil;

import android.content.Context;
import in.swiggy.android.CommonAppApplication;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12981a = new a();
    public static g b;

    public static final g a(Context context) {
        g gVar = b;
        if (gVar != null) {
            return gVar;
        }
        synchronized (f12981a) {
            try {
                g gVar2 = b;
                if (gVar2 != null) {
                    return gVar2;
                }
                Object applicationContext = context.getApplicationContext();
                g gVarJ = null;
                e eVar = applicationContext instanceof e ? (e) applicationContext : null;
                if (eVar != null) {
                    Context baseContext = ((CommonAppApplication) eVar).getBaseContext();
                    baseContext.getClass();
                    gVarJ = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.J(baseContext);
                }
                if (gVarJ == null) {
                    gVarJ = new d(context).c();
                }
                b = gVarJ;
                return gVarJ;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
