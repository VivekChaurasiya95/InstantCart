package com.airbnb.lottie.animation.content;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13982a;
    public ArrayList b;

    public c(byte b, int i2) {
        this.f13982a = i2;
        switch (i2) {
            case 1:
                this.b = null;
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    public void a(com.caverock.androidsvg.j jVar) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        int i2 = 0;
        while (true) {
            int size = this.b.size();
            ArrayList arrayList = this.b;
            if (i2 >= size) {
                arrayList.add(jVar);
                return;
            } else {
                if (((com.caverock.androidsvg.j) arrayList.get(i2)).f15779a.b > jVar.f15779a.b) {
                    this.b.add(i2, jVar);
                    return;
                }
                i2++;
            }
        }
    }

    public void b(Object obj) {
        this.b.add(obj);
    }

    public void c(c cVar) {
        if (cVar.b == null) {
            return;
        }
        if (this.b == null) {
            this.b = new ArrayList(cVar.b.size());
        }
        Iterator it = cVar.b.iterator();
        while (it.hasNext()) {
            a((com.caverock.androidsvg.j) it.next());
        }
    }

    public void d(Object obj) {
        ArrayList arrayList = this.b;
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public void e(Path path) {
        ArrayList arrayList = this.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w wVar = (w) arrayList.get(size);
            Matrix matrix = com.airbnb.lottie.utils.k.f14569a;
            if (wVar != null && !wVar.f14069a) {
                com.airbnb.lottie.utils.k.a(path, wVar.f14071d.m() / 100.0f, wVar.f14072e.m() / 100.0f, wVar.f14073f.m() / 360.0f);
            }
        }
    }

    public String toString() {
        switch (this.f13982a) {
            case 1:
                if (this.b == null) {
                    return "";
                }
                StringBuilder sb = new StringBuilder();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    sb.append(((com.caverock.androidsvg.j) it.next()).toString());
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public c(int i2) {
        this.f13982a = 2;
        this.b = new ArrayList(i2);
    }
}
