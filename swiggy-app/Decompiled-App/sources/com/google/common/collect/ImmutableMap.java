package com.google.common.collect;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.Spliterator;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map.Entry[] f22945d = new Map.Entry[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient ImmutableSet f22946a;
    public transient ImmutableSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient ImmutableCollection f22947c;

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        @Override // com.google.common.collect.ImmutableMap
        public final ImmutableSet d() {
            return new ImmutableMapEntrySet<Object, Object>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableCollection
                /* JADX INFO: renamed from: h */
                public final t1 iterator() {
                    return new x0(((ImmutableEnumMap) IteratorBasedImmutableMap.this).f22935e.entrySet().iterator(), 1);
                }

                @Override // com.google.common.collect.ImmutableMapEntrySet
                public final ImmutableMap w() {
                    return IteratorBasedImmutableMap.this;
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap
        public final ImmutableSet e() {
            return new ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public final /* bridge */ /* synthetic */ Set entrySet() {
            return entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap
        public final ImmutableCollection f() {
            return new ImmutableMapValues(this);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public final Set keySet() {
            ImmutableSet immutableSet = this.b;
            if (immutableSet != null) {
                return immutableSet;
            }
            ImmutableSet immutableSetE = e();
            this.b = immutableSetE;
            return immutableSetE;
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public final /* bridge */ /* synthetic */ Collection values() {
            return values();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class SerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f22949a;
        public final Object[] b;

        public SerializedForm(ImmutableMap immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            t1 it = immutableMap.entrySet().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i2] = entry.getKey();
                objArr2[i2] = entry.getValue();
                i2++;
            }
            this.f22949a = objArr;
            this.b = objArr2;
        }

        public n0 a(int i2) {
            return new n0(i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object readResolve() {
            Object[] objArr = this.f22949a;
            boolean z = objArr instanceof ImmutableSet;
            Object[] objArr2 = this.b;
            if (!z) {
                n0 n0VarA = a(objArr.length);
                for (int i2 = 0; i2 < objArr.length; i2++) {
                    n0VarA.b(objArr[i2], objArr2[i2]);
                }
                return n0VarA.a();
            }
            ImmutableSet immutableSet = (ImmutableSet) objArr;
            n0 n0VarA2 = a(immutableSet.size());
            t1 it = immutableSet.iterator();
            t1 it2 = ((ImmutableCollection) objArr2).iterator();
            while (it.hasNext()) {
                n0VarA2.b(it.next(), it2.next());
            }
            return n0VarA2.a();
        }
    }

    public static n0 a(int i2) {
        com.google.android.play.core.appupdate.b.M(i2, "expectedSize");
        return new n0(i2);
    }

    public static IllegalArgumentException b(Object obj, String str, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ComposeSessionReplayConstants.Formats.COLON_SPACE + obj + " and " + obj2);
    }

    public static ImmutableMap c(Map map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            return (ImmutableMap) map;
        }
        if (map instanceof EnumMap) {
            EnumMap enumMap = new EnumMap((EnumMap) map);
            for (Map.Entry entry : enumMap.entrySet()) {
                com.google.android.play.core.appupdate.b.L(entry.getKey(), entry.getValue());
            }
            return ImmutableEnumMap.n(enumMap);
        }
        Map.Entry[] entryArr = (Map.Entry[]) s1.g(map.entrySet(), f22945d);
        int length = entryArr.length;
        if (length == 0) {
            return RegularImmutableMap.f22993h;
        }
        if (length != 1) {
            return RegularImmutableMap.o(entryArr.length, entryArr);
        }
        Map.Entry entry2 = entryArr[0];
        Objects.requireNonNull(entry2);
        return ImmutableBiMap.o(entry2.getKey(), entry2.getValue());
    }

    public static ImmutableMap k() {
        return RegularImmutableMap.f22993h;
    }

    public static ImmutableMap l(Object obj, Object obj2, Object obj3, Object obj4) {
        return RegularImmutableMap.o(2, new Map.Entry[]{new ImmutableMapEntry(obj, obj2), new ImmutableMapEntry(obj3, obj4)});
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract ImmutableSet d();

    public abstract ImmutableSet e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return in.swiggy.android.instamart_widgets.di.a.l(this, obj);
    }

    public abstract ImmutableCollection f();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final ImmutableSet entrySet() {
        ImmutableSet immutableSet = this.f22946a;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetD = d();
        this.f22946a = immutableSetD;
        return immutableSetD;
    }

    @Override // java.util.Map
    public int hashCode() {
        return in.swiggy.android.instamart_widgets.di.b.L(entrySet());
    }

    public t1 i() {
        return new p0(entrySet().iterator());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public Spliterator j() {
        return in.swiggy.android.dish.dishviewmodels.s.U(entrySet().spliterator(), new d(1));
    }

    @Override // java.util.Map
    public Set keySet() {
        ImmutableSet immutableSet = this.b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet immutableSetE = e();
        this.b = immutableSetE;
        return immutableSetE;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ImmutableCollection values() {
        ImmutableCollection immutableCollection = this.f22947c;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection immutableCollectionF = f();
        this.f22947c = immutableCollectionF;
        return immutableCollectionF;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return in.swiggy.android.instamart_widgets.di.a.R(this);
    }

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }
}
