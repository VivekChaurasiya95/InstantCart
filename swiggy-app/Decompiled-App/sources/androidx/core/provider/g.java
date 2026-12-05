package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import androidx.collection.w;
import androidx.collection.z0;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f9825a = new w(16);
    public static final ThreadPoolExecutor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f9826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z0 f9827d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new androidx.camera.core.impl.utils.executor.e(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        f9826c = new Object();
        f9827d = new z0(0);
    }

    public static String a(int i2, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < list.size(); i3++) {
            sb.append(((d) list.get(i3)).f9819h);
            sb.append("-");
            sb.append(i2);
            if (i3 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static f b(String str, Context context, List list, int i2) {
        int i3;
        Typeface typefaceA;
        w wVar = f9825a;
        Trace.beginSection(com.bumptech.glide.d.E0("getFontSync"));
        try {
            Typeface typeface = (Typeface) wVar.get(str);
            if (typeface != null) {
                f fVar = new f(typeface);
                Trace.endSection();
                return fVar;
            }
            try {
                p pVarA = c.a(context, list);
                List list2 = (List) pVarA.b;
                int i4 = pVarA.f6494a;
                if (i4 == 0) {
                    h[] hVarArr = (h[]) list2.get(0);
                    if (hVarArr == null || hVarArr.length == 0) {
                        i3 = 1;
                    } else {
                        int length = hVarArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i3 = 0;
                                break;
                            }
                            int i6 = hVarArr[i5].f9832f;
                            if (i6 != 0) {
                                if (i6 >= 0) {
                                    i3 = i6;
                                    break;
                                }
                                i3 = -3;
                                break;
                            }
                            i5++;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        i3 = -3;
                        break;
                    }
                    i3 = -2;
                }
                if (i3 != 0) {
                    f fVar2 = new f(i3);
                    Trace.endSection();
                    return fVar2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    typefaceA = androidx.core.graphics.h.a(context, (h[]) list2.get(0), i2);
                } else {
                    com.facebook.appevents.c cVar = androidx.core.graphics.h.f9777a;
                    Trace.beginSection(com.bumptech.glide.d.E0("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceA = androidx.core.graphics.h.f9777a.m(context, list2, i2);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                if (typefaceA == null) {
                    f fVar3 = new f(-3);
                    Trace.endSection();
                    return fVar3;
                }
                wVar.put(str, typefaceA);
                f fVar4 = new f(typefaceA);
                Trace.endSection();
                return fVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                f fVar5 = new f(-1);
                Trace.endSection();
                return fVar5;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static Typeface c(Context context, List list, int i2, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar) {
        String strA = a(i2, list);
        Typeface typeface = (Typeface) f9825a.get(strA);
        if (typeface != null) {
            ((androidx.core.os.g) aVar.b).execute(new androidx.camera.core.impl.utils.futures.j(3, (i.c) aVar.f73254a, typeface));
            return typeface;
        }
        androidx.camera.core.processing.e eVar = new androidx.camera.core.processing.e(aVar, 1);
        synchronized (f9826c) {
            try {
                z0 z0Var = f9827d;
                ArrayList arrayList = (ArrayList) z0Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(eVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(eVar);
                z0Var.put(strA, arrayList2);
                e eVar2 = new e(strA, context, list, i2, 1);
                ThreadPoolExecutor threadPoolExecutor = b;
                androidx.camera.core.processing.e eVar3 = new androidx.camera.core.processing.e(strA, 2);
                Handler handler = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                j jVar = new j(0);
                jVar.b = eVar2;
                jVar.f9835c = eVar3;
                jVar.f9836d = handler;
                threadPoolExecutor.execute(jVar);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface d(Context context, d dVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, int i2, int i3) {
        i.c cVar = (i.c) aVar.f73254a;
        androidx.core.os.g gVar = (androidx.core.os.g) aVar.b;
        ArrayList arrayList = new ArrayList(1);
        int i4 = 0;
        Object obj = new Object[]{dVar}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        String strA = a(i2, Collections.unmodifiableList(arrayList));
        Typeface typeface = (Typeface) f9825a.get(strA);
        if (typeface != null) {
            gVar.execute(new androidx.camera.core.impl.utils.futures.j(3, cVar, typeface));
            return typeface;
        }
        if (i3 == -1) {
            ArrayList arrayList2 = new ArrayList(1);
            Object obj2 = new Object[]{dVar}[0];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
            f fVarB = b(strA, context, Collections.unmodifiableList(arrayList2), i2);
            aVar.L(fVarB);
            return fVarB.f9824a;
        }
        try {
            try {
                try {
                    f fVar = (f) b.submit(new e(strA, context, dVar, i2, 0)).get(i3, TimeUnit.MILLISECONDS);
                    aVar.L(fVar);
                    return fVar.f9824a;
                } catch (InterruptedException e2) {
                    throw e2;
                }
            } catch (ExecutionException e3) {
                throw new RuntimeException(e3);
            } catch (TimeoutException unused) {
                throw new InterruptedException("timeout");
            }
        } catch (InterruptedException unused2) {
            gVar.execute(new a(cVar, -3, i4));
            return null;
        }
    }
}
