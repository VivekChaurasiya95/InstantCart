package androidx.compose.runtime.snapshots;

import androidx.collection.l0;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements ListIterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6790a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6793e;

    public y(SnapshotStateList snapshotStateList, int i2) {
        this.f6790a = 0;
        this.f6793e = snapshotStateList;
        this.b = i2 - 1;
        this.f6791c = -1;
        this.f6792d = q.f(snapshotStateList);
    }

    public void a() {
        if (q.f((SnapshotStateList) this.f6793e) == this.f6792d) {
            return;
        }
        defpackage.e.h();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f6790a) {
            case 0:
                a();
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f6793e;
                snapshotStateList.add(this.b + 1, obj);
                this.f6791c = -1;
                this.b++;
                this.f6792d = q.f(snapshotStateList);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6790a) {
            case 0:
                return this.b < ((SnapshotStateList) this.f6793e).size() - 1;
            default:
                return this.b < this.f6792d;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f6790a) {
            case 0:
                return this.b >= 0;
            default:
                return this.b > this.f6791c;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.f6790a;
        Object obj = this.f6793e;
        switch (i2) {
            case 0:
                a();
                int i3 = this.b + 1;
                this.f6791c = i3;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                q.a(i3, snapshotStateList.size());
                Object obj2 = snapshotStateList.get(i3);
                this.b = i3;
                return obj2;
            default:
                l0 l0Var = ((androidx.compose.ui.node.r) obj).f7871a;
                int i4 = this.b;
                this.b = i4 + 1;
                Object objF = l0Var.f(i4);
                objF.getClass();
                return (androidx.compose.ui.p) objF;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f6790a) {
            case 0:
                return this.b + 1;
            default:
                return this.b - this.f6791c;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.f6790a;
        Object obj = this.f6793e;
        switch (i2) {
            case 0:
                a();
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                q.a(this.b, snapshotStateList.size());
                int i3 = this.b;
                this.f6791c = i3;
                Object obj2 = snapshotStateList.get(i3);
                this.b--;
                return obj2;
            default:
                l0 l0Var = ((androidx.compose.ui.node.r) obj).f7871a;
                int i4 = this.b - 1;
                this.b = i4;
                Object objF = l0Var.f(i4);
                objF.getClass();
                return (androidx.compose.ui.p) objF;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f6790a) {
            case 0:
                return this.b;
            default:
                return (this.b - this.f6791c) - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f6790a) {
            case 0:
                a();
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f6793e;
                snapshotStateList.remove(this.f6791c);
                this.b--;
                this.f6791c = -1;
                this.f6792d = q.f(snapshotStateList);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f6790a) {
            case 0:
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f6793e;
                a();
                int i2 = this.f6791c;
                if (i2 < 0) {
                    defpackage.e.f("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    snapshotStateList.set(i2, obj);
                    this.f6792d = q.f(snapshotStateList);
                    return;
                }
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(androidx.compose.ui.node.r rVar, int i2, int i3) {
        this(rVar, (i3 & 1) != 0 ? 0 : i2, 0, rVar.f7871a.b);
        this.f6790a = 1;
    }

    public y(androidx.compose.ui.node.r rVar, int i2, int i3, int i4) {
        this.f6790a = 1;
        this.f6793e = rVar;
        this.b = i2;
        this.f6791c = i3;
        this.f6792d = i4;
    }
}
