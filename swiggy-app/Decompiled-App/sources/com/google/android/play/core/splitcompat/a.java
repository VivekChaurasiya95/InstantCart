package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.appcompat.app.u;
import com.facebook.appevents.j;
import com.google.android.gms.measurement.internal.v;
import com.google.android.gms.measurement.internal.w;
import com.google.android.gms.measurement.internal.x;
import com.google.android.play.core.appupdate.internal.l;
import com.google.android.play.core.splitinstall.internal.zzbh;
import com.google.android.play.core.splitinstall.m;
import com.google.android.play.core.splitinstall.n;
import com.google.android.play.core.splitinstall.zzo;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReference f22752e = new AtomicReference(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f22753a;
    public final com.google.android.play.core.splitinstall.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f22754c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.pushbase.a f22755d;

    public a(Context context) {
        try {
            this.f22753a = new c(context);
            this.f22755d = new com.moengage.pushbase.a(26);
            this.b = new com.google.android.play.core.splitinstall.h(context);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new zzbh(e2);
        }
    }

    public static boolean c(Context context, boolean z) {
        AtomicReference atomicReference;
        boolean z2;
        a aVar = new a(context);
        while (true) {
            atomicReference = f22752e;
            if (!atomicReference.compareAndSet(null, aVar)) {
                if (atomicReference.get() != null && atomicReference.get() != null) {
                    z2 = false;
                    break;
                }
            } else {
                z2 = true;
                break;
            }
        }
        a aVar2 = (a) atomicReference.get();
        if (z2) {
            zzo.INSTANCE.zzb(new com.google.android.play.core.splitinstall.internal.d(context, j.a0(), new com.google.android.play.core.splitinstall.internal.e(context, aVar2.f22753a), aVar2.f22753a));
            h hVar = new h(aVar2);
            AtomicReference atomicReference2 = m.f22823a;
            while (!atomicReference2.compareAndSet(null, hVar) && (atomicReference2.get() == null || atomicReference2.get() == null)) {
            }
            j.a0().execute(new u(context, 4));
        }
        try {
            aVar2.b(context, z);
            return true;
        } catch (Exception e2) {
            LogInstrumentation.e("SplitCompat", "Error installing additional splits", e2);
            return false;
        }
    }

    public final void a(HashSet hashSet) {
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            c cVar = this.f22753a;
            cVar.getClass();
            File file = new File(cVar.g(), "verified-splits");
            c.e(file);
            c.c(c.d(file, String.valueOf(str).concat(".apk")));
        }
        com.google.android.play.core.splitinstall.h hVar = this.b;
        hVar.getClass();
        synchronized (com.google.android.play.core.splitinstall.h.class) {
            hVar.f22783a.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", new HashSet()).apply();
        }
    }

    public final synchronized void b(Context context, boolean z) {
        com.google.android.play.core.splitinstall.internal.f xVar;
        try {
            if (z) {
                this.f22753a.b();
            } else {
                j.a0().execute(new u(this, 5));
            }
            String packageName = context.getPackageName();
            try {
                boolean z2 = false;
                String[] strArr = context.getPackageManager().getPackageInfo(packageName, 0).splitNames;
                List<String> arrayList = strArr == null ? new ArrayList() : Arrays.asList(strArr);
                HashSet<b> hashSetA = this.f22753a.a();
                Set setA = this.b.a();
                HashSet hashSet = new HashSet();
                Iterator it = hashSetA.iterator();
                while (it.hasNext()) {
                    String strB = ((b) it.next()).b();
                    if (arrayList.contains(strB) || setA.contains(n.b(strB))) {
                        hashSet.add(strB);
                        it.remove();
                    }
                }
                if (z) {
                    a(hashSet);
                } else if (!hashSet.isEmpty()) {
                    j.a0().execute(new androidx.camera.core.impl.utils.futures.j(this, hashSet, z2, 21));
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = hashSetA.iterator();
                while (it2.hasNext()) {
                    String strB2 = ((b) it2.next()).b();
                    if (!n.d(strB2)) {
                        hashSet2.add(strB2);
                    }
                }
                for (String str : arrayList) {
                    if (!n.d(str)) {
                        hashSet2.add(str);
                    }
                }
                HashSet<b> hashSet3 = new HashSet(hashSetA.size());
                for (b bVar : hashSetA) {
                    String strB3 = bVar.b();
                    l lVar = n.f22826c;
                    if (strB3.startsWith("config.") || hashSet2.contains(n.b(bVar.b()))) {
                        hashSet3.add(bVar);
                    }
                }
                g gVar = new g(this.f22753a);
                int i2 = 20;
                switch (Build.VERSION.SDK_INT) {
                    case 24:
                        xVar = new x(18);
                        break;
                    case 25:
                        xVar = new v(19);
                        break;
                    case 26:
                        xVar = new v(i2);
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        xVar = Build.VERSION.PREVIEW_SDK_INT == 0 ? new w(i2) : new com.google.android.material.shape.e(27);
                        break;
                    default:
                        break;
                }
                ClassLoader classLoader = context.getClassLoader();
                ZipFile zipFile = null;
                if (z) {
                    xVar.h(classLoader, gVar.a());
                } else {
                    Iterator it3 = hashSet3.iterator();
                    while (it3.hasNext()) {
                        b bVar2 = (b) it3.next();
                        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                        HashSet hashSet4 = new HashSet();
                        g.b(bVar2, new androidx.appcompat.view.f(gVar, bVar2, hashSet4, atomicBoolean));
                        if (!atomicBoolean.get()) {
                            hashSet4 = null;
                        }
                        if (hashSet4 == null) {
                            it3.remove();
                        } else {
                            xVar.h(classLoader, hashSet4);
                        }
                    }
                }
                HashSet hashSet5 = new HashSet();
                for (b bVar3 : hashSet3) {
                    try {
                        ZipFile zipFile2 = new ZipFile(bVar3.a());
                        try {
                            ZipEntry entry = zipFile2.getEntry("classes.dex");
                            zipFile2.close();
                            if (entry != null) {
                                c cVar = this.f22753a;
                                String strB4 = bVar3.b();
                                cVar.getClass();
                                File file = new File(cVar.g(), "dex");
                                c.e(file);
                                File fileD = c.d(file, strB4);
                                c.e(fileD);
                                if (!xVar.c(classLoader, fileD, bVar3.a(), z)) {
                                    LogInstrumentation.w("SplitCompat", "split was not installed ".concat(bVar3.a().toString()));
                                }
                            }
                            hashSet5.add(bVar3.a());
                        } catch (IOException e2) {
                            e = e2;
                            zipFile = zipFile2;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e3) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e3);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            throw e;
                        }
                    } catch (IOException e4) {
                        e = e4;
                    }
                }
                synchronized (this.f22755d) {
                    AssetManager assets = context.getAssets();
                    Iterator it4 = hashSet5.iterator();
                    while (it4.hasNext()) {
                        com.moengage.pushbase.a.Y(assets, (File) it4.next());
                    }
                }
                HashSet hashSet6 = new HashSet();
                for (b bVar4 : hashSet3) {
                    if (hashSet5.contains(bVar4.a())) {
                        LogInstrumentation.d("SplitCompat", "Split '" + bVar4.b() + "' installation emulated");
                        hashSet6.add(bVar4.b());
                    } else {
                        LogInstrumentation.d("SplitCompat", "Split '" + bVar4.b() + "' installation not emulated.");
                    }
                }
                synchronized (this.f22754c) {
                    this.f22754c.addAll(hashSet6);
                }
            } catch (PackageManager.NameNotFoundException e5) {
                throw new IOException("Cannot load data for application '" + packageName + "'", e5);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
