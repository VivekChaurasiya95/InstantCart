package androidx.compose.runtime.snapshots;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.s1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00060\u0005j\u0002`\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateList;", "T", "Landroid/os/Parcelable;", "Landroidx/compose/runtime/snapshots/c0;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"BanParcelableUsage"})
public final class SnapshotStateList<T> implements Parcelable, c0, List<T>, RandomAccess, kotlin.jvm.internal.markers.c {

    @NotNull
    public static final Parcelable.Creator<SnapshotStateList<Object>> CREATOR = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f6691a;

    public SnapshotStateList(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar) {
        f fVarJ = m.j();
        z zVar = new z(fVarJ.g(), cVar);
        if (!(fVarJ instanceof a)) {
            zVar.b = new z(1L, cVar);
        }
        this.f6691a = zVar;
    }

    public final void a(int i2, int i3) {
        int i4;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i4 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.g gVarD = cVar.d();
            gVarD.subList(i2, i3).clear();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarA = gVarD.a();
            if (Intrinsics.e(cVarA, cVar)) {
                return;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i4, cVarA, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i2 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarB = cVar.b(obj);
            if (cVarB.equals(cVar)) {
                return false;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i2, cVarB, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i2 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarC = cVar.c(collection);
            if (Intrinsics.e(cVarC, cVar)) {
                return false;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i2, cVarC, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(e0 e0Var) {
        e0Var.b = this.f6691a;
        this.f6691a = (z) e0Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final e0 c() {
        return this.f6691a;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        f fVarJ;
        z zVar = this.f6691a;
        zVar.getClass();
        synchronized (m.f6749c) {
            fVarJ = m.j();
            z zVar2 = (z) m.w(zVar, this, fVarJ);
            synchronized (q.f6759a) {
                zVar2.f6794c = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.j.b;
                zVar2.f6795d++;
                zVar2.f6796e++;
            }
        }
        m.n(fVarJ, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return q.e(this).f6794c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return q.e(this).f6794c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return q.e(this).f6794c.get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return q.e(this).f6794c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return q.e(this).f6794c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return q.e(this).f6794c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new y(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i2 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            int iIndexOf = cVar.indexOf(obj);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarH = iIndexOf != -1 ? cVar.h(iIndexOf) : cVar;
            if (cVarH.equals(cVar)) {
                return false;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i2, cVarH, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i2 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarF = cVar.f(new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b(0, collection));
            if (Intrinsics.e(cVarF, cVar)) {
                return false;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i2, cVarF, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return q.h(this, new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        Object obj2 = get(i2);
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i3 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarI = cVar.i(i2, obj);
            if (cVarI.equals(cVar)) {
                break;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i3, cVarI, false);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return q.e(this).f6794c.size();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (!(i2 >= 0 && i2 <= i3 && i3 <= size())) {
            s1.a("fromIndex or toIndex are out of bounds");
        }
        return new i0(this, i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    public final String toString() {
        z zVar = this.f6691a;
        zVar.getClass();
        return "SnapshotStateList(value=" + ((z) m.h(zVar)).f6794c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar = q.e(this).f6794c;
        int size = cVar.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            parcel.writeValue(cVar.get(i3));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new y(this, i2);
    }

    public SnapshotStateList() {
        this(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.j.b);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i3 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarA = cVar.a(i2, obj);
            if (cVarA.equals(cVar)) {
                return;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i3, cVarA, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return q.h(this, new androidx.compose.foundation.lazy.b0(i2, collection, 2));
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        int i3;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        f fVarJ;
        boolean zB;
        Object obj = get(i2);
        do {
            synchronized (q.f6759a) {
                z zVar = this.f6691a;
                zVar.getClass();
                z zVar2 = (z) m.h(zVar);
                i3 = zVar2.f6795d;
                cVar = zVar2.f6794c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarH = cVar.h(i2);
            if (cVarH.equals(cVar)) {
                break;
            }
            z zVar3 = this.f6691a;
            zVar3.getClass();
            synchronized (m.f6749c) {
                fVarJ = m.j();
                zB = q.b((z) m.w(zVar3, this, fVarJ), i3, cVarH, true);
            }
            m.n(fVarJ, this);
        } while (!zB);
        return obj;
    }
}
