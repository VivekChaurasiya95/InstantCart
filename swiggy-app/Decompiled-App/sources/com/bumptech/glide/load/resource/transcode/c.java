package com.bumptech.glide.load.resource.transcode;

import com.bumptech.glide.load.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f15489a;

    public c(int i2) {
        switch (i2) {
            case 1:
                this.f15489a = new ArrayList();
                break;
            case 2:
                this.f15489a = new ArrayList();
                break;
            case 3:
                this.f15489a = new ArrayList();
                break;
            default:
                this.f15489a = new ArrayList();
                break;
        }
    }

    public synchronized i a(Class cls) {
        int size = this.f15489a.size();
        for (int i2 = 0; i2 < size; i2++) {
            com.bumptech.glide.provider.d dVar = (com.bumptech.glide.provider.d) this.f15489a.get(i2);
            if (dVar.f15538a.isAssignableFrom(cls)) {
                return dVar.b;
            }
        }
        return null;
    }

    public synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (b bVar : this.f15489a) {
            if ((bVar.f15487a.isAssignableFrom(cls) && cls2.isAssignableFrom(bVar.b)) && !arrayList.contains(bVar.b)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }
}
