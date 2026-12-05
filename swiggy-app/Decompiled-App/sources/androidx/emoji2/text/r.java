package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10588a;
    public final androidx.core.provider.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.ui.fragment.e f10589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10590d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f10591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f10592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f10593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.discovery.viewmodels.l f10594h;

    public r(Context context, androidx.core.provider.d dVar) {
        in.swiggy.android.feature.logout.a.n(context, "Context cannot be null");
        this.f10588a = context.getApplicationContext();
        this.b = dVar;
        this.f10589c = s.f10595d;
    }

    @Override // androidx.emoji2.text.h
    public final void a(in.swiggy.android.discovery.viewmodels.l lVar) {
        synchronized (this.f10590d) {
            this.f10594h = lVar;
        }
        synchronized (this.f10590d) {
            try {
                if (this.f10594h == null) {
                    return;
                }
                if (this.f10592f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f10593g = threadPoolExecutor;
                    this.f10592f = threadPoolExecutor;
                }
                this.f10592f.execute(new androidx.activity.o(this, 21));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f10590d) {
            try {
                this.f10594h = null;
                Handler handler = this.f10591e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f10591e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f10593g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f10592f = null;
                this.f10593g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final androidx.core.provider.h c() {
        try {
            in.swiggy.android.commonsui.ui.fragment.e eVar = this.f10589c;
            Context context = this.f10588a;
            androidx.core.provider.d dVar = this.b;
            eVar.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{dVar}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVarA = androidx.core.provider.c.a(context, Collections.unmodifiableList(arrayList));
            int i2 = pVarA.f6494a;
            if (i2 != 0) {
                kotlinx.io.a.s(androidx.camera.camera2.internal.l.j(i2, "fetchFonts failed (", ")"));
                return null;
            }
            androidx.core.provider.h[] hVarArr = (androidx.core.provider.h[]) ((List) pVarA.b).get(0);
            if (hVarArr != null && hVarArr.length != 0) {
                return hVarArr[0];
            }
            kotlinx.io.a.s("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            retrofit2.b.c("provider not found", e2);
            return null;
        }
    }
}
