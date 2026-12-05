package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends io.ktor.client.plugins.api.c {
    public final void g0(List list) {
        Object[] objArr = (Object[]) e0();
        int length = objArr == null ? 0 : objArr.length;
        Object[] objArr2 = (Object[]) Array.newInstance(((Field) this.f85983c).getType().getComponentType(), list.size() + length);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            objArr2[length] = it.next();
            length++;
        }
        f0(objArr2);
    }

    public final void h0(Collection collection) {
        Object[] objArr = (Object[]) e0();
        int i2 = 0;
        Object[] objArr2 = (Object[]) Array.newInstance(((Field) this.f85983c).getType().getComponentType(), collection.size() + (objArr == null ? 0 : objArr.length));
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[i2] = it.next();
            i2++;
        }
        f0(objArr2);
    }
}
