package androidx.camera.core;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.camera2.Camera2Config$DefaultProvider;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.QuirkSettingsLoader$MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object f1877l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final SparseArray f1878m = new SparseArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f1879a = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a(1);
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f1880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f1881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f1882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.camera.camera2.internal.r f1883f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.camera.camera2.internal.e f1884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.camera.camera2.internal.f1 f1885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i1 f1886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.concurrent.futures.m f1887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CameraX$InternalInitState f1888k;

    /* JADX WARN: Code restructure failed: missing block: B:157:0x028d, code lost:
    
        r6 = r0;
        r0 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s(Context context) {
        Camera2Config$DefaultProvider camera2Config$DefaultProvider;
        Object objE;
        Object objE2;
        Object objE3;
        i1 t1Var;
        androidx.concurrent.futures.m mVar;
        boolean z = true;
        this.f1888k = CameraX$InternalInitState.UNINITIALIZED;
        for (Context contextO = in.swiggy.android.notificationkit.processors.b.o(context); (contextO instanceof ContextWrapper) && !(contextO instanceof Application); contextO = ((ContextWrapper) contextO).getBaseContext()) {
        }
        try {
            Context contextO2 = in.swiggy.android.notificationkit.processors.b.o(context);
            Bundle bundle = contextO2.getPackageManager().getServiceInfo(new ComponentName(contextO2, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string == null) {
                in.swiggy.android.instamart_widgets.di.b.u("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                camera2Config$DefaultProvider = null;
            } else {
                camera2Config$DefaultProvider = (Camera2Config$DefaultProvider) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            in.swiggy.android.instamart_widgets.di.b.v("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
        } catch (ClassNotFoundException e3) {
            e = e3;
            in.swiggy.android.instamart_widgets.di.b.v("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
        } catch (IllegalAccessException e4) {
            e = e4;
            in.swiggy.android.instamart_widgets.di.b.v("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
        } catch (InstantiationException e5) {
            e = e5;
            in.swiggy.android.instamart_widgets.di.b.v("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
        } catch (NoSuchMethodException e6) {
            e = e6;
            in.swiggy.android.instamart_widgets.di.b.v("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
        } catch (NullPointerException e7) {
            e = e7;
            in.swiggy.android.instamart_widgets.di.b.v("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
        } catch (InvocationTargetException e8) {
            e = e8;
            in.swiggy.android.instamart_widgets.di.b.v("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
        }
        if (camera2Config$DefaultProvider == null) {
            defpackage.e.f("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            throw null;
        }
        u cameraXConfig = camera2Config$DefaultProvider.getCameraXConfig();
        this.f1880c = cameraXConfig;
        try {
            objE = cameraXConfig.f1942a.e(u.f1941k);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        androidx.camera.core.impl.d1 d1VarH = (androidx.camera.core.impl.d1) objE;
        if (d1VarH != null) {
            in.swiggy.android.instamart_widgets.di.b.s("CameraX", "QuirkSettings from CameraXConfig: " + d1VarH);
        } else {
            try {
                Bundle bundle2 = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) QuirkSettingsLoader$MetadataHolderService.class), 640).metaData;
                if (bundle2 == null) {
                    in.swiggy.android.instamart_widgets.di.b.h0("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
                    d1VarH = null;
                } else {
                    d1VarH = in.swiggy.android.menu.header.s.h(context, bundle2);
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                in.swiggy.android.instamart_widgets.di.b.s("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            }
            in.swiggy.android.instamart_widgets.di.b.s("CameraX", "QuirkSettings from app metadata: " + d1VarH);
        }
        if (d1VarH == null) {
            d1VarH = androidx.camera.core.impl.e1.b;
            in.swiggy.android.instamart_widgets.di.b.s("CameraX", "QuirkSettings by default: " + d1VarH);
        }
        androidx.camera.core.impl.w0 w0Var = androidx.camera.core.impl.e1.f1445c.f1446a;
        synchronized (w0Var.f1638c) {
            try {
                if (!Objects.equals(((AtomicReference) w0Var.f1639d).getAndSet(d1VarH), d1VarH)) {
                    int i2 = w0Var.b + 1;
                    w0Var.b = i2;
                    if (!w0Var.f1637a) {
                        w0Var.f1637a = true;
                        Iterator it = ((CopyOnWriteArraySet) w0Var.f1641f).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ((androidx.camera.core.impl.q1) it.next()).a(i2);
                            } else {
                                synchronized (w0Var.f1638c) {
                                    if (w0Var.b == i2) {
                                        break;
                                    }
                                    Iterator it2 = ((CopyOnWriteArraySet) w0Var.f1641f).iterator();
                                    int i3 = w0Var.b;
                                }
                            }
                        }
                        w0Var.f1637a = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            objE2 = this.f1880c.f1942a.e(u.f1935e);
        } catch (IllegalArgumentException unused3) {
            objE2 = null;
        }
        Executor executor = (Executor) objE2;
        try {
            objE3 = this.f1880c.f1942a.e(u.f1936f);
        } catch (IllegalArgumentException unused4) {
            objE3 = null;
        }
        Handler handler = (Handler) objE3;
        this.f1881d = executor == null ? new o() : executor;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            handlerThread.start();
            this.f1882e = com.facebook.appevents.internal.e.k(handlerThread.getLooper());
        } else {
            this.f1882e = handler;
        }
        Integer num = (Integer) this.f1880c.i(u.f1937g, null);
        synchronized (f1877l) {
            try {
                if (num != null) {
                    in.swiggy.android.feature.logout.a.k(num.intValue(), 3, 6, "minLogLevel");
                    SparseArray sparseArray = f1878m;
                    sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? ((Integer) sparseArray.get(num.intValue())).intValue() + 1 : 1));
                    if (sparseArray.size() == 0 || sparseArray.get(3) != null) {
                        in.swiggy.android.instamart_widgets.di.b.f54523a = 3;
                    } else if (sparseArray.get(4) != null) {
                        in.swiggy.android.instamart_widgets.di.b.f54523a = 4;
                    } else if (sparseArray.get(5) != null) {
                        in.swiggy.android.instamart_widgets.di.b.f54523a = 5;
                    } else if (sparseArray.get(6) != null) {
                        in.swiggy.android.instamart_widgets.di.b.f54523a = 6;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        androidx.camera.core.impl.a1 a1Var = this.f1880c.f1942a;
        androidx.camera.core.impl.c cVar = u.f1940j;
        Object objE4 = i1.f1337a;
        try {
            objE4 = a1Var.e(cVar);
        } catch (IllegalArgumentException unused5) {
        }
        i1 i1Var = (i1) objE4;
        Objects.requireNonNull(i1Var);
        long jA = i1Var.a();
        if (i1Var instanceof androidx.camera.core.impl.y) {
            switch (((androidx.camera.core.impl.y) i1Var).b) {
                case 0:
                    t1Var = new androidx.camera.core.impl.y(jA, 0);
                    break;
                default:
                    t1Var = new androidx.camera.core.impl.y(jA, 1);
                    break;
            }
        } else {
            t1Var = new androidx.camera.core.impl.t1(jA, i1Var);
        }
        this.f1886i = t1Var;
        synchronized (this.b) {
            if (this.f1888k != CameraX$InternalInitState.UNINITIALIZED) {
                z = false;
            }
            in.swiggy.android.feature.logout.a.o(z, "CameraX.initInternal() should only be called once per instance");
            this.f1888k = CameraX$InternalInitState.INITIALIZING;
            androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
            jVar.f8881c = new androidx.concurrent.futures.o();
            mVar = new androidx.concurrent.futures.m(jVar);
            jVar.b = mVar;
            jVar.f8880a = androidx.camera.camera2.internal.l.class;
            try {
                Executor executor2 = this.f1881d;
                try {
                    executor2.execute(new r(this, context, executor2, 1, jVar, SystemClock.elapsedRealtime()));
                    jVar.f8880a = "CameraX initInternal";
                } catch (Exception e9) {
                    e = e9;
                    this = this;
                    mVar.a(e);
                }
            } catch (Exception e10) {
                e = e10;
            }
        }
        this.f1887j = mVar;
    }
}
