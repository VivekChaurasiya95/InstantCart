package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements b1 {
    private static final long serialVersionUID = 0;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object objO;
        objectInputStream.defaultReadObject();
        int i2 = objectInputStream.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException(androidx.camera.camera2.internal.l.i(i2, "Invalid key count "));
        }
        Map.Entry[] entryArr = new Map.Entry[4];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2) {
            Object object = objectInputStream.readObject();
            int i6 = objectInputStream.readInt();
            if (i6 <= 0) {
                throw new InvalidObjectException(androidx.camera.camera2.internal.l.i(i6, "Invalid value count "));
            }
            int i7 = ImmutableList.b;
            Object[] objArrCopyOf = new Object[4];
            int i8 = 0;
            int i9 = 0;
            while (i8 < i6) {
                Object object2 = objectInputStream.readObject();
                object2.getClass();
                int i10 = i9 + 1;
                if (objArrCopyOf.length < i10) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i10));
                }
                objArrCopyOf[i9] = object2;
                i8++;
                i9 = i10;
            }
            ImmutableList immutableListI = ImmutableList.i(i9, objArrCopyOf);
            int i11 = i5 + 1;
            if (i11 > entryArr.length) {
                entryArr = (Map.Entry[]) Arrays.copyOf(entryArr, in.swiggy.android.network.interceptors.v.l(entryArr.length, i11));
            }
            entryArr[i5] = new ImmutableMapEntry(object, immutableListI);
            i4 += i6;
            i3++;
            i5++;
        }
        try {
            if (i5 == 0) {
                objO = RegularImmutableMap.f22993h;
            } else if (i5 != 1) {
                objO = RegularImmutableMap.o(i5, entryArr);
            } else {
                Map.Entry entry = entryArr[0];
                Objects.requireNonNull(entry);
                objO = ImmutableBiMap.o(entry.getKey(), entry.getValue());
            }
            h1 h1Var = q0.f23078a;
            h1Var.getClass();
            try {
                ((Field) h1Var.f23046a).set(this, objO);
                h1 h1Var2 = q0.b;
                h1Var2.getClass();
                try {
                    ((Field) h1Var2.f23046a).set(this, Integer.valueOf(i4));
                } catch (IllegalAccessException e2) {
                    kotlinx.io.a.d(e2);
                }
            } catch (IllegalAccessException e3) {
                kotlinx.io.a.d(e3);
            }
        } catch (IllegalArgumentException e4) {
            throw ((InvalidObjectException) new InvalidObjectException(e4.getMessage()).initCause(e4));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        s1.h(this, objectOutputStream);
    }

    public final ImmutableList g(String str) {
        ImmutableList immutableList = (ImmutableList) this.map.get(str);
        if (immutableList != null) {
            return immutableList;
        }
        int i2 = ImmutableList.b;
        return RegularImmutableList.f22991d;
    }
}
