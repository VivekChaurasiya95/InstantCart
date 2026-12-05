package io.ktor.http.cio.internals;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f86173a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f86174c;

    /* JADX WARN: Multi-variable type inference failed */
    public a(char c2, List list, ArrayList arrayList) {
        list.getClass();
        this.f86173a = c2;
        this.b = list;
        this.f86174c = arrayList;
        a[] aVarArr = new a[256];
        for (int i2 = 0; i2 < 256; i2++) {
            Iterator it = this.f86174c.iterator();
            Object obj = null;
            boolean z = false;
            Object obj2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z) {
                        break;
                    }
                    obj = obj2;
                    break;
                } else {
                    Object next = it.next();
                    if (((a) next).f86173a == i2) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = next;
                    }
                }
            }
            aVarArr[i2] = obj;
        }
    }
}
