package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> {
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;

    public ImmutableSetMultimap(ImmutableMap immutableMap, int i2) {
        super(immutableMap, i2);
        int i3 = ImmutableSet.b;
        this.emptySet = RegularImmutableSet.f23000i;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Object objO;
        Object objW;
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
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
            r0 r0Var = comparator == null ? new r0() : new w0(comparator);
            for (int i7 = 0; i7 < i6; i7++) {
                r0Var.b(objectInputStream.readObject());
            }
            ImmutableSet immutableSetJ = r0Var.J();
            if (immutableSetJ.size() != i6) {
                throw new InvalidObjectException(defpackage.w.j(object, "Duplicate key-value pairs exist for key "));
            }
            int i8 = i5 + 1;
            if (i8 > entryArr.length) {
                entryArr = (Map.Entry[]) Arrays.copyOf(entryArr, in.swiggy.android.network.interceptors.v.l(entryArr.length, i8));
            }
            entryArr[i5] = new ImmutableMapEntry(object, immutableSetJ);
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
                    h1 h1Var3 = v0.f23092a;
                    if (comparator == null) {
                        int i9 = ImmutableSet.b;
                        objW = RegularImmutableSet.f23000i;
                    } else {
                        objW = ImmutableSortedSet.w(comparator);
                    }
                    h1Var3.getClass();
                    try {
                        ((Field) h1Var3.f23046a).set(this, objW);
                    } catch (IllegalAccessException e2) {
                        kotlinx.io.a.d(e2);
                    }
                } catch (IllegalAccessException e3) {
                    kotlinx.io.a.d(e3);
                }
            } catch (IllegalAccessException e4) {
                kotlinx.io.a.d(e4);
            }
        } catch (IllegalArgumentException e5) {
            throw ((InvalidObjectException) new InvalidObjectException(e5.getMessage()).initCause(e5));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ImmutableSet<V> immutableSet = this.emptySet;
        objectOutputStream.writeObject(immutableSet instanceof ImmutableSortedSet ? ((ImmutableSortedSet) immutableSet).f22962d : null);
        s1.h(this, objectOutputStream);
    }
}
