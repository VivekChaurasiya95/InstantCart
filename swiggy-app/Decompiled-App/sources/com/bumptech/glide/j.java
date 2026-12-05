package com.bumptech.glide;

import android.graphics.Bitmap;
import androidx.appcompat.app.w;
import androidx.work.impl.model.z;
import com.bumptech.glide.load.model.b0;
import com.bumptech.glide.load.model.v;
import com.bumptech.glide.load.model.x;
import com.bumptech.glide.load.model.y;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.model.m f15095a;
    public final com.bumptech.glide.load.resource.transcode.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.model.c f15096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.transcode.c f15097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.data.i f15098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.load.resource.transcode.c f15099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f15100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.foundation.text.input.internal.n f15101h = new androidx.compose.foundation.text.input.internal.n(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.bumptech.glide.provider.b f15102i = new com.bumptech.glide.provider.b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z f15103j;

    public j() {
        z zVar = new z(new androidx.core.util.d(20), new com.google.android.material.shape.e(17), new com.moengage.firebase.a(17));
        this.f15103j = zVar;
        b0 b0Var = new b0(zVar);
        androidx.work.impl.model.m mVar = new androidx.work.impl.model.m();
        mVar.b = new y(0);
        mVar.f12634a = b0Var;
        this.f15095a = mVar;
        this.b = new com.bumptech.glide.load.resource.transcode.c(1);
        this.f15096c = new androidx.work.impl.model.c(8);
        this.f15097d = new com.bumptech.glide.load.resource.transcode.c(2);
        this.f15098e = new com.bumptech.glide.load.data.i();
        this.f15099f = new com.bumptech.glide.load.resource.transcode.c(0);
        this.f15100g = new w(24);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        androidx.work.impl.model.c cVar = this.f15096c;
        synchronized (cVar) {
            try {
                ArrayList<String> arrayList2 = new ArrayList((ArrayList) cVar.f12620a);
                ((ArrayList) cVar.f12620a).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) cVar.f12620a).add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        ((ArrayList) cVar.f12620a).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, com.bumptech.glide.load.a aVar) {
        com.bumptech.glide.load.resource.transcode.c cVar = this.b;
        synchronized (cVar) {
            cVar.f15489a.add(new com.bumptech.glide.provider.a(cls, aVar));
        }
    }

    public final void b(Class cls, com.bumptech.glide.load.i iVar) {
        com.bumptech.glide.load.resource.transcode.c cVar = this.f15097d;
        synchronized (cVar) {
            cVar.f15489a.add(new com.bumptech.glide.provider.d(cls, iVar));
        }
    }

    public final void c(Class cls, Class cls2, com.bumptech.glide.load.model.w wVar) {
        androidx.work.impl.model.m mVar = this.f15095a;
        synchronized (mVar) {
            ((b0) mVar.f12634a).a(cls, cls2, wVar);
            ((y) mVar.b).f15382a.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, com.bumptech.glide.load.h hVar) {
        androidx.work.impl.model.c cVar = this.f15096c;
        synchronized (cVar) {
            cVar.i(str).add(new com.bumptech.glide.provider.c(cls, cls2, hVar));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        w wVar = this.f15100g;
        synchronized (wVar) {
            arrayList = (ArrayList) wVar.f330a;
        }
        if (arrayList.isEmpty()) {
            throw new Registry$MissingComponentException() { // from class: com.bumptech.glide.Registry$NoImageHeaderParserException
            };
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List listUnmodifiableList;
        androidx.work.impl.model.m mVar = this.f15095a;
        mVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (mVar) {
            x xVar = (x) ((y) mVar.b).f15382a.get(cls);
            listUnmodifiableList = xVar == null ? null : xVar.f15381a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(((b0) mVar.f12634a).c(cls));
                if (((x) ((y) mVar.b).f15382a.put(cls, new x(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException(obj);
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            v vVar = (v) listUnmodifiableList.get(i2);
            if (vVar.a(obj)) {
                if (z) {
                    arrayList = new ArrayList(size - i2);
                    z = false;
                }
                arrayList.add(vVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException(listUnmodifiableList, obj);
        }
        return arrayList;
    }

    public final com.bumptech.glide.load.data.f g(Object obj) {
        com.bumptech.glide.load.data.f fVarBuild;
        com.bumptech.glide.load.data.i iVar = this.f15098e;
        synchronized (iVar) {
            try {
                e.g(obj);
                com.bumptech.glide.load.data.e eVar = (com.bumptech.glide.load.data.e) ((HashMap) iVar.b).get(obj.getClass());
                if (eVar == null) {
                    for (com.bumptech.glide.load.data.e eVar2 : ((HashMap) iVar.b).values()) {
                        if (eVar2.a().isAssignableFrom(obj.getClass())) {
                            eVar = eVar2;
                            break;
                        }
                    }
                }
                if (eVar == null) {
                    eVar = com.bumptech.glide.load.data.i.f15114c;
                }
                fVarBuild = eVar.build(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVarBuild;
    }

    public final void h(Class cls, com.bumptech.glide.load.h hVar) {
        androidx.work.impl.model.c cVar = this.f15096c;
        synchronized (cVar) {
            cVar.i("legacy_prepend_all").add(0, new com.bumptech.glide.provider.c(cls, Bitmap.class, hVar));
        }
    }

    public final void i(com.bumptech.glide.load.data.e eVar) {
        com.bumptech.glide.load.data.i iVar = this.f15098e;
        synchronized (iVar) {
            ((HashMap) iVar.b).put(eVar.a(), eVar);
        }
    }

    public final void j(Class cls, Class cls2, com.bumptech.glide.load.resource.transcode.a aVar) {
        com.bumptech.glide.load.resource.transcode.c cVar = this.f15099f;
        synchronized (cVar) {
            cVar.f15489a.add(new com.bumptech.glide.load.resource.transcode.b(cls, cls2, aVar));
        }
    }

    public final void k(com.bumptech.glide.integration.okhttp3.b bVar) {
        ArrayList arrayListE;
        androidx.work.impl.model.m mVar = this.f15095a;
        synchronized (mVar) {
            b0 b0Var = (b0) mVar.f12634a;
            synchronized (b0Var) {
                arrayListE = b0Var.e();
                b0Var.a(com.bumptech.glide.load.model.m.class, InputStream.class, bVar);
            }
            Iterator it = arrayListE.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.model.w) it.next()).getClass();
            }
            ((y) mVar.b).f15382a.clear();
        }
    }
}
