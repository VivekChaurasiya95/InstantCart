package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.engine.c0;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.bumptech.glide.load.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15395a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f15396c;

    public a(Resources resources, com.bumptech.glide.load.h hVar) {
        this.f15395a = 0;
        this.f15396c = resources;
        this.b = hVar;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, com.bumptech.glide.load.g gVar) {
        switch (this.f15395a) {
            case 0:
                return ((com.bumptech.glide.load.h) this.b).a(obj, gVar);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        boolean z;
        v vVar;
        com.bumptech.glide.util.e eVar;
        switch (this.f15395a) {
            case 0:
                c0 c0VarB = ((com.bumptech.glide.load.h) this.b).b(obj, i2, i3, gVar);
                Resources resources = (Resources) this.f15396c;
                if (c0VarB == null) {
                    return null;
                }
                return new d(resources, c0VarB);
            case 1:
                c0 c0VarC = ((com.bumptech.glide.load.resource.drawable.f) this.b).c((Uri) obj, gVar);
                if (c0VarC == null) {
                    return null;
                }
                return p.a((com.bumptech.glide.load.engine.bitmap_recycle.b) this.f15396c, (Drawable) ((com.bumptech.glide.load.resource.drawable.e) c0VarC).get(), i2, i3);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof v) {
                    vVar = (v) inputStream;
                    z = false;
                } else {
                    z = true;
                    vVar = new v(inputStream, (com.bumptech.glide.load.engine.bitmap_recycle.h) this.f15396c);
                }
                ArrayDeque arrayDeque = com.bumptech.glide.util.e.f15607c;
                synchronized (arrayDeque) {
                    eVar = (com.bumptech.glide.util.e) arrayDeque.poll();
                    break;
                }
                if (eVar == null) {
                    eVar = new com.bumptech.glide.util.e();
                }
                com.bumptech.glide.util.e eVar2 = eVar;
                eVar2.f15608a = vVar;
                com.bumptech.glide.util.k kVar = new com.bumptech.glide.util.k(eVar2);
                androidx.work.impl.model.c cVar = new androidx.work.impl.model.c(vVar, eVar2);
                try {
                    n nVar = (n) this.b;
                    d dVarA = nVar.a(new androidx.work.impl.model.z(kVar, nVar.f15427d, nVar.f15426c), i2, i3, gVar, cVar);
                    eVar2.b = null;
                    eVar2.f15608a = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(eVar2);
                        break;
                    }
                    return dVarA;
                } finally {
                    eVar2.b = null;
                    eVar2.f15608a = null;
                    ArrayDeque arrayDeque2 = com.bumptech.glide.util.e.f15607c;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(eVar2);
                        if (z) {
                            vVar.d();
                        }
                    }
                }
        }
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f15395a = i2;
        this.b = obj;
        this.f15396c = obj2;
    }
}
