package androidx.emoji.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.appcompat.app.v;
import androidx.appcompat.app.w;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import com.bumptech.glide.load.engine.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10546a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f10549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f10551g;

    public i(com.bumptech.glide.load.engine.executor.e eVar, com.bumptech.glide.load.engine.executor.e eVar2, com.bumptech.glide.load.engine.executor.e eVar3, com.bumptech.glide.load.engine.executor.e eVar4, q qVar, q qVar2) {
        this.f10551g = com.bumptech.glide.util.pool.d.a(150, new w(this));
        this.f10546a = eVar;
        this.b = eVar2;
        this.f10547c = eVar3;
        this.f10548d = eVar4;
        this.f10549e = qVar;
        this.f10550f = qVar2;
    }

    public void a() {
        this.f10551g = null;
        synchronized (this.f10548d) {
            try {
                ((Handler) this.f10549e).removeCallbacks(null);
                HandlerThread handlerThread = (HandlerThread) this.f10550f;
                if (handlerThread != null) {
                    handlerThread.quit();
                }
                this.f10549e = null;
                this.f10550f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(v vVar) {
        synchronized (this.f10548d) {
            try {
                if (((Handler) this.f10549e) == null) {
                    HandlerThread handlerThread = new HandlerThread("emojiCompat", 10);
                    this.f10550f = handlerThread;
                    handlerThread.start();
                    this.f10549e = new Handler(((HandlerThread) this.f10550f).getLooper());
                }
                ((Handler) this.f10549e).post(new h(0, this, vVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public androidx.core.provider.h c() {
        try {
            com.moengage.firebase.a aVar = (com.moengage.firebase.a) this.f10547c;
            Context context = (Context) this.f10546a;
            androidx.core.provider.d dVar = (androidx.core.provider.d) this.b;
            aVar.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{dVar}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            p pVarA = androidx.core.provider.c.a(context, Collections.unmodifiableList(arrayList));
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

    public i(Context context, androidx.core.provider.d dVar) {
        this.f10548d = new Object();
        in.swiggy.android.feature.logout.a.n(context, "Context cannot be null");
        this.f10546a = context.getApplicationContext();
        this.b = dVar;
        this.f10547c = j.f10552d;
    }
}
