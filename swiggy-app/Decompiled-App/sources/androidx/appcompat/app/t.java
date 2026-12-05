package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f309a = new r(new s(0));
    public static int b = -100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static androidx.core.os.i f310c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static androidx.core.os.i f311d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f312e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f313f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.collection.h f314g = new androidx.collection.h(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f315h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f316i = new Object();

    public static boolean c(Context context) {
        if (f312e == null) {
            try {
                int i2 = AppLocalesMetadataHolderService.f228a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), s0.a() | 128).metaData;
                if (bundle != null) {
                    f312e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f312e = Boolean.FALSE;
            }
        }
        return f312e.booleanValue();
    }

    public static void f(n0 n0Var) {
        synchronized (f315h) {
            try {
                androidx.collection.h hVar = f314g;
                hVar.getClass();
                androidx.collection.f fVar = new androidx.collection.f(hVar);
                while (fVar.hasNext()) {
                    t tVar = (t) ((WeakReference) fVar.next()).get();
                    if (tVar == n0Var || tVar == null) {
                        fVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i2);

    public abstract void h(int i2);

    public abstract void i(View view);

    public abstract void j(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void k(CharSequence charSequence);

    public abstract androidx.appcompat.view.b m(androidx.appcompat.view.a aVar);
}
