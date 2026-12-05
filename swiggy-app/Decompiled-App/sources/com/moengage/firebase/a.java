package com.moengage.firebase;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import androidx.databinding.d0;
import androidx.databinding.e;
import androidx.databinding.y;
import androidx.profileinstaller.c;
import com.bumptech.glide.b;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.bitmap.z;
import com.bumptech.glide.manager.f;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.u;
import com.google.android.gms.dynamite.d;
import com.google.android.play.integrity.internal.i;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.data.userattributes.j;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h, e, c, b, com.bumptech.glide.util.pool.a, a0, f, com.bumptech.glide.util.pool.c, u, d, i {
    public static a b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24614a;

    public /* synthetic */ a(int i2) {
        this.f24614a = i2;
    }

    public static com.facebook.internal.e e() {
        return new com.facebook.internal.e(null, p0.e(new Pair(2, null), new Pair(4, null), new Pair(9, null), new Pair(17, null), new Pair(341, null)), p0.e(new Pair(102, null), new Pair(190, null), new Pair(412, null)), null, null, null);
    }

    public static String l(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    public static HashMap n(JSONObject jSONObject) {
        int iOptInt;
        HashSet hashSet;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(FirebaseAnalytics.Param.ITEMS);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    hashSet = null;
                } else {
                    hashSet = new HashSet();
                    int length2 = jSONArrayOptJSONArray2.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        int iOptInt2 = jSONArrayOptJSONArray2.optInt(i3);
                        if (iOptInt2 != 0) {
                            hashSet.add(Integer.valueOf(iOptInt2));
                        }
                    }
                }
                map.put(Integer.valueOf(iOptInt), hashSet);
            }
        }
        return map;
    }

    public static void q(int i2, Throwable th, j jVar, Function0 function0, int i3) {
        Lazy lazy = g.f24176c;
        if ((i3 & 1) != 0) {
            i2 = 5;
        }
        int i4 = i2;
        if ((i3 & 2) != 0) {
            th = null;
        }
        Throwable th2 = th;
        Function0 fVar = jVar;
        if ((i3 & 4) != 0) {
            fVar = new com.moengage.core.internal.lifecycle.f(23);
        }
        HashSet<com.moengage.core.internal.logger.d> hashSet = ((com.moengage.core.internal.logger.a) g.f24176c.getF87262a()).f24172a;
        try {
            if (hashSet.isEmpty()) {
                return;
            }
            for (com.moengage.core.internal.logger.d dVar : hashSet) {
                if (dVar.b(i4)) {
                    dVar.a(i4, "", (String) function0.invoke(), (List) fVar.invoke(), th2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static com.moengage.campaigns.core.internal.repository.b r(Context context, t tVar) {
        tVar.getClass();
        context.getClass();
        return (com.moengage.campaigns.core.internal.repository.b) com.moengage.campaigns.core.internal.repository.b.f23898d.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.g(context, tVar, 1));
    }

    @Override // com.google.android.play.integrity.internal.k
    public Object a() {
        return new com.google.android.material.shape.e(26);
    }

    @Override // com.bumptech.glide.util.pool.a
    public Object b() {
        try {
            return new com.bumptech.glide.load.engine.cache.i(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    @Override // com.bumptech.glide.b
    public com.bumptech.glide.request.g build() {
        return new com.bumptech.glide.request.g();
    }

    public synchronized com.facebook.internal.e c() {
        com.facebook.internal.e eVar;
        try {
            if (com.facebook.internal.e.f16274e == null) {
                com.facebook.internal.e.f16274e = e();
            }
            eVar = com.facebook.internal.e.f16274e;
            eVar.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return eVar;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.a0
    public void d(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new z((ByteBuffer) obj));
    }

    @Override // com.google.android.gms.common.api.internal.u
    public Exception getException(Status status) {
        return com.facebook.appevents.f.t(status);
    }

    @Override // com.bumptech.glide.util.pool.c
    public void h(Object obj) {
        ((List) obj).clear();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:9:0x0021 A[DONT_INVERT, PHI: r5
  0x0021: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:5:0x001a, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.dynamite.d
    public com.bumptech.glide.load.engine.cache.h i(Context context, String str, com.google.android.gms.dynamite.c cVar) {
        int i2 = -1;
        switch (this.f24614a) {
            case 23:
                com.bumptech.glide.load.engine.cache.h hVar = new com.bumptech.glide.load.engine.cache.h();
                int iK = cVar.k(context, str);
                hVar.f15194a = iK;
                if (iK != 0) {
                    hVar.f15195c = -1;
                } else {
                    int iC = cVar.c(context, str, true);
                    hVar.b = iC;
                    if (iC != 0) {
                        hVar.f15195c = 1;
                    }
                }
                return hVar;
            default:
                com.bumptech.glide.load.engine.cache.h hVar2 = new com.bumptech.glide.load.engine.cache.h();
                hVar2.f15194a = cVar.k(context, str);
                int iC2 = cVar.c(context, str, true);
                hVar2.b = iC2;
                int i3 = hVar2.f15194a;
                if (i3 == 0) {
                    i3 = 0;
                    if (iC2 == 0) {
                        i2 = 0;
                    } else if (iC2 >= i3) {
                        i2 = 1;
                    }
                } else if (iC2 >= i3) {
                    i2 = 1;
                }
                hVar2.f15195c = i2;
                return hVar2;
        }
    }

    @Override // com.bumptech.glide.load.resource.bitmap.a0
    public void j(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new z((ByteBuffer) obj));
    }

    public synchronized com.facebook.internal.e k() {
        o oVarB = q.b(k.b());
        if (oVarB == null) {
            return com.facebook.internal.e.f16273d.c();
        }
        return oVarB.f16312d;
    }

    @Override // androidx.databinding.e
    public d0 m(androidx.databinding.z zVar, int i2, ReferenceQueue referenceQueue) {
        return new y(zVar, i2, referenceQueue).f10139a;
    }

    public void o(Context context, Map map) {
        com.moengage.pushbase.internal.o oVar;
        context.getClass();
        try {
            com.moengage.pushbase.internal.o oVar2 = com.moengage.pushbase.internal.o.f24705a;
            if (oVar2 == null) {
                synchronized (com.moengage.pushbase.internal.o.class) {
                    try {
                        oVar = com.moengage.pushbase.internal.o.f24705a;
                        if (oVar == null) {
                            oVar = new com.moengage.pushbase.internal.o();
                        }
                        com.moengage.pushbase.internal.o.f24705a = oVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                oVar2 = oVar;
            }
            oVar2.d(context, map);
        } catch (Exception e2) {
            Lazy lazy = g.f24176c;
            q(1, e2, null, new com.moengage.core.internal.storage.preference.a(this, 15), 4);
        }
    }

    public void p(Context context, String str) {
        context.getClass();
        str.getClass();
        t tVar = com.moengage.core.internal.q.f24491c;
        if (tVar == null) {
            Lazy lazy = g.f24176c;
            q(0, null, null, new com.moengage.core.internal.storage.c(this, 24), 7);
        } else {
            com.moengage.firebase.internal.b bVar = (com.moengage.firebase.internal.b) com.moengage.firebase.internal.d.f24618a.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 12));
            bVar.f24616a.c().f(new androidx.work.impl.i(bVar, str, context, "App", 4));
        }
    }

    public String toString() {
        switch (this.f24614a) {
            case 1:
                return "CompositionErrorContext";
            case 28:
                return "JavascriptConfig(isJavascriptEnabled=true)";
            default:
                return super.toString();
        }
    }

    @Override // androidx.profileinstaller.c
    public void f() {
    }

    @Override // androidx.profileinstaller.c
    public void g(int i2, Object obj) {
    }
}
