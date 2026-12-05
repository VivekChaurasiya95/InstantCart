package androidx.navigation3.runtime;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.c0;
import androidx.compose.runtime.snapshots.e0;
import androidx.compose.runtime.snapshots.y;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g(with = androidx.navigation3.runtime.serialization.a.class)
public final class f<T extends ComposeHostRoute> implements List<T>, c0, RandomAccess, kotlin.jvm.internal.markers.c {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SnapshotStateList f11132a;

    public f(SnapshotStateList snapshotStateList) {
        this.f11132a = snapshotStateList;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        return this.f11132a.add((ComposeHostRoute) obj);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return this.f11132a.addAll(i2, collection);
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(e0 e0Var) {
        this.f11132a.b(e0Var);
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final e0 c() {
        return this.f11132a.f6691a;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f11132a.clear();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof ComposeHostRoute)) {
            return false;
        }
        return this.f11132a.contains((ComposeHostRoute) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f11132a.containsAll(collection);
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final e0 f(e0 e0Var, e0 e0Var2, e0 e0Var3) {
        this.f11132a.getClass();
        return null;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return (ComposeHostRoute) this.f11132a.get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof ComposeHostRoute)) {
            return -1;
        }
        return this.f11132a.indexOf((ComposeHostRoute) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f11132a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f11132a.listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof ComposeHostRoute)) {
            return -1;
        }
        return this.f11132a.lastIndexOf((ComposeHostRoute) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        SnapshotStateList snapshotStateList = this.f11132a;
        snapshotStateList.getClass();
        return new y(snapshotStateList, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof ComposeHostRoute)) {
            return false;
        }
        return this.f11132a.remove((ComposeHostRoute) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f11132a.removeAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f11132a.retainAll(collection);
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        return (ComposeHostRoute) this.f11132a.set(i2, (ComposeHostRoute) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f11132a.size();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return this.f11132a.subList(i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return this.f11132a.addAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return kotlin.jvm.internal.g.b(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        this.f11132a.add(i2, (ComposeHostRoute) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.f11132a.listIterator();
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        return (ComposeHostRoute) this.f11132a.remove(i2);
    }
}
