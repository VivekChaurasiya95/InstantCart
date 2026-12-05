package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f19669a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f19670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f19671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f19672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f19673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f19674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q0 f19675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f19676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l0 f19677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f19678k;

    public s(Context context, j jVar) {
        this.f19669a = context.getApplicationContext();
        jVar.getClass();
        this.f19670c = jVar;
        this.b = new ArrayList();
    }

    public static void d(j jVar, q qVar) {
        if (jVar != null) {
            jVar.C(qVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(q qVar) {
        qVar.getClass();
        this.f19670c.C(qVar);
        this.b.add(qVar);
        d(this.f19671d, qVar);
        d(this.f19672e, qVar);
        d(this.f19673f, qVar);
        d(this.f19674g, qVar);
        d(this.f19675h, qVar);
        d(this.f19676i, qVar);
        d(this.f19677j, qVar);
    }

    public final void b(j jVar) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return;
            }
            jVar.C((q) arrayList.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        j jVar = this.f19678k;
        if (jVar != null) {
            try {
                jVar.close();
            } finally {
                this.f19678k = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        j jVar = this.f19678k;
        if (jVar == null) {
            return null;
        }
        return jVar.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Map k() {
        j jVar = this.f19678k;
        return jVar == null ? Collections.EMPTY_MAP : jVar.k();
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) {
        j jVar = this.f19678k;
        jVar.getClass();
        return jVar.read(bArr, i2, i3);
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) {
        com.google.android.exoplayer2.util.c.i(this.f19678k == null);
        Uri uri = mVar.f19612a;
        String scheme = uri.getScheme();
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f19669a;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f19671d == null) {
                    z zVar = new z(false);
                    this.f19671d = zVar;
                    b(zVar);
                }
                this.f19678k = this.f19671d;
            } else {
                if (this.f19672e == null) {
                    b bVar = new b(context);
                    this.f19672e = bVar;
                    b(bVar);
                }
                this.f19678k = this.f19672e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f19672e == null) {
                b bVar2 = new b(context);
                this.f19672e = bVar2;
                b(bVar2);
            }
            this.f19678k = this.f19672e;
        } else if (FirebaseAnalytics.Param.CONTENT.equals(scheme)) {
            if (this.f19673f == null) {
                f fVar = new f(context);
                this.f19673f = fVar;
                b(fVar);
            }
            this.f19678k = this.f19673f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            j jVar = this.f19670c;
            if (zEquals) {
                if (this.f19674g == null) {
                    try {
                        j jVar2 = (j) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f19674g = jVar2;
                        b(jVar2);
                    } catch (ClassNotFoundException unused) {
                        LogInstrumentation.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e2) {
                        retrofit2.b.c("Error instantiating RTMP extension", e2);
                        return 0L;
                    }
                    if (this.f19674g == null) {
                        this.f19674g = jVar;
                    }
                }
                this.f19678k = this.f19674g;
            } else if ("udp".equals(scheme)) {
                if (this.f19675h == null) {
                    q0 q0Var = new q0(8000);
                    this.f19675h = q0Var;
                    b(q0Var);
                }
                this.f19678k = this.f19675h;
            } else if ("data".equals(scheme)) {
                if (this.f19676i == null) {
                    h hVar = new h(false);
                    this.f19676i = hVar;
                    b(hVar);
                }
                this.f19678k = this.f19676i;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f19677j == null) {
                    l0 l0Var = new l0(context);
                    this.f19677j = l0Var;
                    b(l0Var);
                }
                this.f19678k = this.f19677j;
            } else {
                this.f19678k = jVar;
            }
        }
        return this.f19678k.u(mVar);
    }
}
