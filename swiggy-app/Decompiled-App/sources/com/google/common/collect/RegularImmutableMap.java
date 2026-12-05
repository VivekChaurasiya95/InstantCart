package com.google.common.collect;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ImmutableMap f22993h = new RegularImmutableMap(ImmutableMap.f22945d, null, 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Map.Entry[] f22994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient ImmutableMapEntry[] f22995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f22996g;

    public static class BucketOverflowException extends Exception {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class KeySet<K> extends IndexedImmutableSet<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final RegularImmutableMap f22997d;

        public KeySet(RegularImmutableMap regularImmutableMap) {
            this.f22997d = regularImmutableMap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return this.f22997d.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean g() {
            return true;
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public final Object get(int i2) {
            return this.f22997d.f22994e[i2].getKey();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f22997d.f22994e.length;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Values<K, V> extends ImmutableList<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RegularImmutableMap f22998c;

        public Values(RegularImmutableMap regularImmutableMap) {
            this.f22998c = regularImmutableMap;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean g() {
            return true;
        }

        @Override // java.util.List
        public final Object get(int i2) {
            return this.f22998c.f22994e[i2].getValue();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f22998c.f22994e.length;
        }
    }

    public RegularImmutableMap(Map.Entry[] entryArr, ImmutableMapEntry[] immutableMapEntryArr, int i2) {
        this.f22994e = entryArr;
        this.f22995f = immutableMapEntryArr;
        this.f22996g = i2;
    }

    public static ImmutableMapEntry n(Object obj, Object obj2, ImmutableMapEntry immutableMapEntry) throws BucketOverflowException {
        int i2 = 0;
        while (immutableMapEntry != null) {
            if (immutableMapEntry.f22934a.equals(obj)) {
                throw ImmutableMap.b(immutableMapEntry, PayU3DS2Constants.KEY, obj + "=" + obj2);
            }
            i2++;
            if (i2 > 8) {
                throw new BucketOverflowException();
            }
            immutableMapEntry = immutableMapEntry.a();
        }
        return null;
    }

    public static ImmutableMap o(int i2, Map.Entry[] entryArr) {
        com.google.android.gms.dynamite.f.P(i2, entryArr.length);
        if (i2 == 0) {
            return f22993h;
        }
        try {
            return p(i2, entryArr);
        } catch (BucketOverflowException unused) {
            return JdkBackedImmutableMap.n(i2, entryArr);
        }
    }

    public static ImmutableMap p(int i2, Map.Entry[] entryArr) throws BucketOverflowException {
        Map.Entry[] entryArr2 = i2 == entryArr.length ? entryArr : new ImmutableMapEntry[i2];
        int iP = in.swiggy.android.feature.logout.a.p(i2);
        ImmutableMapEntry[] immutableMapEntryArr = new ImmutableMapEntry[iP];
        int i3 = iP - 1;
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            Map.Entry entry = entryArr[i4];
            Objects.requireNonNull(entry);
            Object key = entry.getKey();
            Object value = entry.getValue();
            com.google.android.play.core.appupdate.b.L(key, value);
            int iJ0 = in.swiggy.android.feature.logout.a.j0(key.hashCode()) & i3;
            ImmutableMapEntry immutableMapEntry = immutableMapEntryArr[iJ0];
            n(key, value, immutableMapEntry);
            ImmutableMapEntry immutableMapEntryR = immutableMapEntry == null ? r(entry, key, value) : new ImmutableMapEntry.NonTerminalImmutableMapEntry(key, value, immutableMapEntry);
            immutableMapEntryArr[iJ0] = immutableMapEntryR;
            entryArr2[i4] = immutableMapEntryR;
        }
        return new RegularImmutableMap(entryArr2, immutableMapEntryArr, i3);
    }

    public static Object q(Object obj, ImmutableMapEntry[] immutableMapEntryArr, int i2) {
        if (obj == null || immutableMapEntryArr == null) {
            return null;
        }
        for (ImmutableMapEntry immutableMapEntryA = immutableMapEntryArr[i2 & in.swiggy.android.feature.logout.a.j0(obj.hashCode())]; immutableMapEntryA != null; immutableMapEntryA = immutableMapEntryA.a()) {
            if (obj.equals(immutableMapEntryA.f22934a)) {
                return immutableMapEntryA.b;
            }
        }
        return null;
    }

    public static ImmutableMapEntry r(Map.Entry entry, Object obj, Object obj2) {
        if (entry instanceof ImmutableMapEntry) {
            ImmutableMapEntry immutableMapEntry = (ImmutableMapEntry) entry;
            if (immutableMapEntry.c()) {
                return immutableMapEntry;
            }
        }
        return new ImmutableMapEntry(obj, obj2);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet d() {
        Map.Entry[] entryArr = this.f22994e;
        return new ImmutableMapEntrySet.RegularEntrySet(this, ImmutableList.i(entryArr.length, entryArr));
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet e() {
        return new KeySet(this);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableCollection f() {
        return new Values(this);
    }

    @Override // java.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        for (Map.Entry entry : this.f22994e) {
            biConsumer.accept(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public final Object get(Object obj) {
        return q(obj, this.f22995f, this.f22996g);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f22994e.length;
    }
}
