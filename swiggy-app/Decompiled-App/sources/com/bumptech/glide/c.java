package com.bumptech.glide;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.v;
import androidx.appcompat.app.w;
import androidx.compose.runtime.t0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.bumptech.glide.load.engine.q;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.mvvm.home.e1;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile c f14978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f14979i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.b f14980a;
    public final com.bumptech.glide.load.engine.cache.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f14981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.h f14982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.manager.l f14983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.material.shape.e f14984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f14985g = new ArrayList();

    public c(Context context, q qVar, com.bumptech.glide.load.engine.cache.f fVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar, com.bumptech.glide.load.engine.bitmap_recycle.h hVar, com.bumptech.glide.manager.l lVar, com.google.android.material.shape.e eVar, int i2, b bVar2, androidx.collection.g gVar, List list, List list2, u uVar, w wVar) {
        MemoryCategory memoryCategory = MemoryCategory.LOW;
        this.f14980a = bVar;
        this.f14982d = hVar;
        this.b = fVar;
        this.f14983e = lVar;
        this.f14984f = eVar;
        this.f14981c = new h(context, hVar, new t0(this, list2, uVar), new com.moengage.firebase.a(16), bVar2, gVar, list, qVar, wVar, i2);
    }

    public static c a(Context context) {
        if (f14978h == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    LogInstrumentation.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (IllegalAccessException e2) {
                kotlinx.io.a.l("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
                return null;
            } catch (InstantiationException e3) {
                kotlinx.io.a.l("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
                return null;
            } catch (NoSuchMethodException e4) {
                kotlinx.io.a.l("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
                return null;
            } catch (InvocationTargetException e5) {
                kotlinx.io.a.l("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e5);
                return null;
            }
            synchronized (c.class) {
                if (f14978h == null) {
                    if (f14979i) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f14979i = true;
                    try {
                        c(context, generatedAppGlideModule);
                        f14979i = false;
                    } catch (Throwable th) {
                        f14979i = false;
                        throw th;
                    }
                }
            }
        }
        return f14978h;
    }

    public static com.bumptech.glide.manager.l b(Context context) {
        e.h(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).f14983e;
    }

    public static void c(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        g gVar = new g();
        Context applicationContext = context.getApplicationContext();
        List listB = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.I()) {
            listB = new e1(applicationContext).B();
        }
        List list = listB;
        if (generatedAppGlideModule != null && !generatedAppGlideModule.l0().isEmpty()) {
            Set setL0 = generatedAppGlideModule.l0();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
                if (setL0.contains(okHttpGlideModule.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        LogInstrumentation.d("Glide", "AppGlideModule excludes manifest GlideModule: " + okHttpGlideModule);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                LogInstrumentation.d("Glide", "Discovered GlideModule from manifest: " + ((OkHttpGlideModule) it2.next()).getClass());
            }
        }
        gVar.n = generatedAppGlideModule != null ? generatedAppGlideModule.m0() : null;
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((OkHttpGlideModule) it3.next()).getClass();
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.e(applicationContext, gVar);
        }
        if (gVar.f15032g == null) {
            com.bumptech.glide.load.engine.executor.b bVar = new com.bumptech.glide.load.engine.executor.b();
            if (com.bumptech.glide.load.engine.executor.e.b == 0) {
                com.bumptech.glide.load.engine.executor.e.b = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i2 = com.bumptech.glide.load.engine.executor.e.b;
            if (TextUtils.isEmpty("source")) {
                com.google.gson.internal.c.t("Name must be non-null and non-empty, but given: source");
                return;
            }
            gVar.f15032g = new com.bumptech.glide.load.engine.executor.e(new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new com.bumptech.glide.load.engine.executor.c(bVar, "source", false)));
        }
        if (gVar.f15033h == null) {
            com.bumptech.glide.load.engine.executor.b bVar2 = new com.bumptech.glide.load.engine.executor.b();
            if (TextUtils.isEmpty("disk-cache")) {
                com.google.gson.internal.c.t("Name must be non-null and non-empty, but given: disk-cache");
                return;
            }
            gVar.f15033h = new com.bumptech.glide.load.engine.executor.e(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new com.bumptech.glide.load.engine.executor.c(bVar2, "disk-cache", true)));
        }
        if (gVar.o == null) {
            if (com.bumptech.glide.load.engine.executor.e.b == 0) {
                com.bumptech.glide.load.engine.executor.e.b = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i3 = com.bumptech.glide.load.engine.executor.e.b >= 4 ? 2 : 1;
            com.bumptech.glide.load.engine.executor.b bVar3 = new com.bumptech.glide.load.engine.executor.b();
            if (TextUtils.isEmpty("animation")) {
                com.google.gson.internal.c.t("Name must be non-null and non-empty, but given: animation");
                return;
            } else {
                gVar.o = new com.bumptech.glide.load.engine.executor.e(new ThreadPoolExecutor(i3, i3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new com.bumptech.glide.load.engine.executor.c(bVar3, "animation", true)));
            }
        }
        if (gVar.f15035j == null) {
            com.bumptech.glide.load.engine.cache.g gVar2 = new com.bumptech.glide.load.engine.cache.g(applicationContext);
            com.bumptech.glide.load.engine.cache.h hVar = new com.bumptech.glide.load.engine.cache.h();
            Context context2 = gVar2.f15191a;
            float f2 = gVar2.f15193d;
            ActivityManager activityManager = gVar2.b;
            int i4 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
            hVar.f15195c = i4;
            int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
            DisplayMetrics displayMetrics = (DisplayMetrics) gVar2.f15192c.f330a;
            float f3 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
            int iRound2 = Math.round(f3 * f2);
            int iRound3 = Math.round(f3 * 2.0f);
            int i5 = iRound - i4;
            int i6 = iRound3 + iRound2;
            if (i6 <= i5) {
                hVar.b = iRound3;
                hVar.f15194a = iRound2;
            } else {
                float f4 = i5 / (f2 + 2.0f);
                hVar.b = Math.round(f4 * 2.0f);
                hVar.f15194a = Math.round(f4 * f2);
            }
            if (Log.isLoggable("MemorySizeCalculator", 3)) {
                StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
                sb.append(Formatter.formatFileSize(context2, hVar.b));
                sb.append(", pool size: ");
                sb.append(Formatter.formatFileSize(context2, hVar.f15194a));
                sb.append(", byte array size: ");
                sb.append(Formatter.formatFileSize(context2, i4));
                sb.append(", memory class limited? ");
                sb.append(i6 > iRound);
                sb.append(", max size: ");
                sb.append(Formatter.formatFileSize(context2, iRound));
                sb.append(", memoryClass: ");
                sb.append(activityManager.getMemoryClass());
                sb.append(", isLowMemoryDevice: ");
                sb.append(activityManager.isLowRamDevice());
                LogInstrumentation.d("MemorySizeCalculator", sb.toString());
            }
            gVar.f15035j = hVar;
        }
        if (gVar.f15036k == null) {
            gVar.f15036k = new com.google.android.material.shape.e(15);
        }
        if (gVar.f15029d == null) {
            int i7 = gVar.f15035j.f15194a;
            if (i7 > 0) {
                gVar.f15029d = new com.bumptech.glide.load.engine.bitmap_recycle.i(i7);
            } else {
                gVar.f15029d = new in.swiggy.android.commonsui.ui.fragment.e(17);
            }
        }
        if (gVar.f15030e == null) {
            gVar.f15030e = new com.bumptech.glide.load.engine.bitmap_recycle.h(gVar.f15035j.f15195c);
        }
        if (gVar.f15031f == null) {
            gVar.f15031f = new com.bumptech.glide.load.engine.cache.f(gVar.f15035j.b);
        }
        if (gVar.f15034i == null) {
            gVar.f15034i = new e1(applicationContext, 19);
        }
        if (gVar.f15028c == null) {
            gVar.f15028c = new q(gVar.f15031f, gVar.f15034i, gVar.f15033h, gVar.f15032g, new com.bumptech.glide.load.engine.executor.e(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10000L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new com.bumptech.glide.load.engine.executor.c(new com.bumptech.glide.load.engine.executor.b(), "source-unlimited", false))), gVar.o);
        }
        List list2 = gVar.p;
        if (list2 == null) {
            gVar.p = Collections.EMPTY_LIST;
        } else {
            gVar.p = Collections.unmodifiableList(list2);
        }
        v vVar = gVar.b;
        vVar.getClass();
        w wVar = new w();
        wVar.f330a = Collections.unmodifiableMap(new HashMap((HashMap) vVar.b));
        c cVar = new c(applicationContext, gVar.f15028c, gVar.f15031f, gVar.f15029d, gVar.f15030e, new com.bumptech.glide.manager.l(gVar.n, wVar), gVar.f15036k, gVar.f15037l, gVar.f15038m, gVar.f15027a, gVar.p, list, generatedAppGlideModule, wVar);
        applicationContext.registerComponentCallbacks(cVar);
        f14978h = cVar;
    }

    public static o d(Context context) {
        return b(context).f(context);
    }

    public static o e(View view) {
        com.bumptech.glide.manager.l lVarB = b(view.getContext());
        lVarB.getClass();
        if (com.bumptech.glide.util.n.i()) {
            return lVarB.f(view.getContext().getApplicationContext());
        }
        e.h(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityA = com.bumptech.glide.manager.l.a(view.getContext());
        if (activityA == null) {
            return lVarB.f(view.getContext().getApplicationContext());
        }
        Fragment fragment = null;
        if (activityA instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityA;
            androidx.collection.g gVar = lVarB.f15506f;
            gVar.clear();
            com.bumptech.glide.manager.l.c(fragmentActivity.getSupportFragmentManager().getFragments(), gVar);
            View viewFindViewById = fragmentActivity.findViewById(R.id.content);
            while (!view.equals(viewFindViewById) && (fragment = (Fragment) gVar.get(view)) == null && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
            }
            gVar.clear();
            return fragment != null ? lVarB.g(fragment) : lVarB.h(fragmentActivity);
        }
        androidx.collection.g gVar2 = lVarB.f15507g;
        gVar2.clear();
        lVarB.b(activityA.getFragmentManager(), gVar2);
        View viewFindViewById2 = activityA.findViewById(R.id.content);
        android.app.Fragment fragment2 = null;
        while (!view.equals(viewFindViewById2) && (fragment2 = (android.app.Fragment) gVar2.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        gVar2.clear();
        if (fragment2 == null) {
            return lVarB.e(activityA);
        }
        if (fragment2.getActivity() == null) {
            com.google.gson.internal.c.t("You cannot start a load on a fragment before it is attached");
            return null;
        }
        if (com.bumptech.glide.util.n.i()) {
            return lVarB.f(fragment2.getActivity().getApplicationContext());
        }
        if (fragment2.getActivity() != null) {
            com.bumptech.glide.manager.f fVar = lVarB.f15509i;
            fragment2.getActivity();
            fVar.getClass();
        }
        return lVarB.d(fragment2.getActivity(), fragment2.getChildFragmentManager(), fragment2, fragment2.isVisible());
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        com.bumptech.glide.util.n.a();
        this.b.e(0L);
        this.f14980a.s();
        com.bumptech.glide.load.engine.bitmap_recycle.h hVar = this.f14982d;
        synchronized (hVar) {
            hVar.b(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        long j2;
        com.bumptech.glide.util.n.a();
        synchronized (this.f14985g) {
            try {
                Iterator it = this.f14985g.iterator();
                while (it.hasNext()) {
                    ((o) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.bumptech.glide.load.engine.cache.f fVar = this.b;
        fVar.getClass();
        if (i2 >= 40) {
            fVar.e(0L);
        } else if (i2 >= 20 || i2 == 15) {
            synchronized (fVar) {
                j2 = fVar.b;
            }
            fVar.e(j2 / 2);
        }
        this.f14980a.c(i2);
        com.bumptech.glide.load.engine.bitmap_recycle.h hVar = this.f14982d;
        synchronized (hVar) {
            try {
                if (i2 >= 40) {
                    synchronized (hVar) {
                        hVar.b(0);
                    }
                } else if (i2 >= 20 || i2 == 15) {
                    hVar.b(hVar.f15160e / 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
