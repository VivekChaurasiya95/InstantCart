package androidx.compose.runtime.snapshots;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateSet;", "T", "Landroid/os/Parcelable;", "Landroidx/compose/runtime/snapshots/c0;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"BanParcelableUsage"})
public final class SnapshotStateSet<T> implements Parcelable, c0, Set<T>, RandomAccess, kotlin.jvm.internal.markers.f {

    @NotNull
    public static final Parcelable.Creator<SnapshotStateSet<Object>> CREATOR = new w(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g0 f6692a;

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.b) {
                g0 g0Var = this.f6692a;
                g0Var.getClass();
                g0 g0Var2 = (g0) m.h(g0Var);
                i2 = g0Var2.f6725d;
                bVar = g0Var2.f6724c;
            }
            bVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarA = bVar.a(obj);
            if (bVarA.equals(bVar)) {
                return false;
            }
            g0 g0Var3 = this.f6692a;
            g0Var3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = t.a((g0) m.w(g0Var3, this, fVarJ), i2, bVarA);
            }
            m.n(fVarJ, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.b) {
                g0 g0Var = this.f6692a;
                g0Var.getClass();
                g0 g0Var2 = (g0) m.h(g0Var);
                i2 = g0Var2.f6725d;
                bVar = g0Var2.f6724c;
            }
            bVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.c cVar = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.c(bVar);
            cVar.addAll(collection);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarB = cVar.b();
            if (bVarB.equals(bVar)) {
                return false;
            }
            g0 g0Var3 = this.f6692a;
            g0Var3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = t.a((g0) m.w(g0Var3, this, fVarJ), i2, bVarB);
            }
            m.n(fVarJ, this);
        } while (!zA);
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(e0 e0Var) {
        e0Var.b = this.f6692a;
        this.f6692a = (g0) e0Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final e0 c() {
        return this.f6692a;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        f fVarJ;
        g0 g0Var = this.f6692a;
        g0Var.getClass();
        synchronized (m.f6749c) {
            fVarJ = m.j();
            g0 g0Var2 = (g0) m.w(g0Var, this, fVarJ);
            synchronized (t.b) {
                g0Var2.f6724c = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b.f6504e;
                g0Var2.f6725d++;
            }
        }
        m.n(fVarJ, this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return t.d(this).f6724c.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return t.d(this).f6724c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return t.d(this).f6724c.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new f0(this, t.d(this).f6724c.iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.b) {
                g0 g0Var = this.f6692a;
                g0Var.getClass();
                g0 g0Var2 = (g0) m.h(g0Var);
                i2 = g0Var2.f6725d;
                bVar = g0Var2.f6724c;
            }
            bVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarB = bVar.b(obj);
            if (bVarB.equals(bVar)) {
                return false;
            }
            g0 g0Var3 = this.f6692a;
            g0Var3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = t.a((g0) m.w(g0Var3, this, fVarJ), i2, bVarB);
            }
            m.n(fVarJ, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.b) {
                g0 g0Var = this.f6692a;
                g0Var.getClass();
                g0 g0Var2 = (g0) m.h(g0Var);
                i2 = g0Var2.f6725d;
                bVar = g0Var2.f6724c;
            }
            bVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.c cVar = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.c(bVar);
            cVar.removeAll(collection);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarB = cVar.b();
            if (bVarB.equals(bVar)) {
                return false;
            }
            g0 g0Var3 = this.f6692a;
            g0Var3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = t.a((g0) m.w(g0Var3, this, fVarJ), i2, bVarB);
            }
            m.n(fVarJ, this);
        } while (!zA);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar;
        boolean zRetainAll;
        f fVarJ;
        boolean zA;
        do {
            synchronized (t.b) {
                g0 g0Var = this.f6692a;
                g0Var.getClass();
                g0 g0Var2 = (g0) m.h(g0Var);
                i2 = g0Var2.f6725d;
                bVar = g0Var2.f6724c;
            }
            if (bVar == null) {
                defpackage.e.f("No set to mutate");
                return false;
            }
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.c cVar = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.c(bVar);
            zRetainAll = cVar.retainAll(CollectionsKt.I0(collection));
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVarB = cVar.b();
            if (bVarB.equals(bVar)) {
                break;
            }
            g0 g0Var3 = this.f6692a;
            g0Var3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zA = t.a((g0) m.w(g0Var3, this, fVarJ), i2, bVarB);
            }
            m.n(fVarJ, this);
        } while (!zA);
        return zRetainAll;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return t.d(this).f6724c.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    public final String toString() {
        g0 g0Var = this.f6692a;
        g0Var.getClass();
        return "SnapshotStateSet(value=" + ((g0) m.h(g0Var)).f6724c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar = t.d(this).f6724c;
        parcel.writeInt(size());
        Iterator it = bVar.iterator();
        if (it.hasNext()) {
            parcel.writeValue(it.next());
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }
}
