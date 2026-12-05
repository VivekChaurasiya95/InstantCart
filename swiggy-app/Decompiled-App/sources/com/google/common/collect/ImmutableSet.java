package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    public static final /* synthetic */ int b = 0;

    public static abstract class CachingAsList<E> extends ImmutableSet<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient ImmutableList f22960c;

        @Override // com.google.common.collect.ImmutableCollection
        public ImmutableList a() {
            ImmutableList immutableList = this.f22960c;
            if (immutableList != null) {
                return immutableList;
            }
            ImmutableList immutableListV = v();
            this.f22960c = immutableListV;
            return immutableListV;
        }

        public ImmutableList v() {
            return new RegularImmutableAsList(this, toArray());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f22961a;

        public SerializedForm(Object[] objArr) {
            this.f22961a = objArr;
        }

        public Object readResolve() {
            return ImmutableSet.m(this.f22961a);
        }
    }

    public static int i(int i2) {
        int iMax = Math.max(i2, 2);
        if (iMax >= 751619276) {
            com.google.android.gms.dynamite.f.L(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static ImmutableSet j(Object[] objArr, int i2, int i3) {
        if (i2 == 0) {
            return RegularImmutableSet.f23000i;
        }
        if (i2 == 1) {
            return new SingletonImmutableSet(objArr[0]);
        }
        androidx.core.view.j1 u0Var = new u0(i3);
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            obj.getClass();
            u0Var = u0Var.a(obj);
        }
        return u0Var.j().c();
    }

    public static ImmutableSet k(int i2, Object... objArr) {
        int i3;
        RoundingMode roundingMode = RoundingMode.CEILING;
        if (i2 < 0) {
            com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.j(i2, "x (", ") must be >= 0"));
            return null;
        }
        int iSqrt = (int) Math.sqrt(i2);
        switch (com.google.common.math.b.f23110a[roundingMode.ordinal()]) {
            case 1:
                if (iSqrt * iSqrt != i2) {
                    kotlinx.io.a.C("mode was UNNECESSARY, but rounding was necessary");
                    return null;
                }
            case 2:
            case 3:
                return j(objArr, i2, Math.max(4, iSqrt));
            case 4:
            case 5:
                i3 = iSqrt * iSqrt;
                iSqrt += (~(~(i3 - i2))) >>> 31;
                return j(objArr, i2, Math.max(4, iSqrt));
            case 6:
            case 7:
            case 8:
                i3 = (iSqrt * iSqrt) + iSqrt;
                iSqrt += (~(~(i3 - i2))) >>> 31;
                return j(objArr, i2, Math.max(4, iSqrt));
            default:
                kotlinx.io.a.a();
                return null;
        }
    }

    public static ImmutableSet l(Collection collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet immutableSet = (ImmutableSet) collection;
            if (!immutableSet.g()) {
                return immutableSet;
            }
        } else if (collection instanceof EnumSet) {
            return ImmutableEnumSet.v(EnumSet.copyOf((EnumSet) collection));
        }
        Object[] array = collection.toArray();
        return collection instanceof Set ? j(array, array.length, array.length) : k(array.length, array);
    }

    public static ImmutableSet m(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? k(objArr.length, (Object[]) objArr.clone()) : new SingletonImmutableSet(objArr[0]);
        }
        return RegularImmutableSet.f23000i;
    }

    public static ImmutableSet o() {
        return RegularImmutableSet.f23000i;
    }

    public static ImmutableSet p(Object obj) {
        return new SingletonImmutableSet(obj);
    }

    public static ImmutableSet q(Object obj, Object obj2) {
        return j(new Object[]{obj, obj2}, 2, 2);
    }

    public static ImmutableSet r(Object obj, Object obj2, Object obj3) {
        return j(new Object[]{obj, obj2, obj3}, 3, 3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static ImmutableSet s(Object obj, Object obj2, Object obj3, Object obj4) {
        return j(new Object[]{obj, obj2, obj3, obj4}, 4, 4);
    }

    public static ImmutableSet t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return j(new Object[]{obj, obj2, obj3, obj4, obj5}, 5, 5);
    }

    public static ImmutableSet u(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        com.google.android.gms.dynamite.f.L(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return j(objArr2, length, length);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && n() && ((ImmutableSet) obj).n() && hashCode() != obj.hashCode()) {
            return false;
        }
        return in.swiggy.android.instamart_widgets.di.b.x(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return in.swiggy.android.instamart_widgets.di.b.L(this);
    }

    public boolean n() {
        return this instanceof ImmutableEnumSet;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(toArray(ImmutableCollection.f22933a));
    }
}
