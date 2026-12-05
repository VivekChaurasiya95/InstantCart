package androidx.compose.runtime.snapshots;

import java.util.ListIterator;
import kotlin.collections.s0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements ListIterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6727a = 1;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6728c;

    public h0(s0 s0Var, int i2) {
        this.f6728c = s0Var;
        this.b = s0Var.f87349a.listIterator(kotlin.collections.g0.F(i2, s0Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f6727a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                ListIterator listIterator = (ListIterator) this.b;
                listIterator.add(obj);
                listIterator.previous();
                return;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f6727a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((Ref$IntRef) obj).f87427a < ((i0) this.f6728c).f6735d - 1;
            default:
                return ((ListIterator) obj).hasPrevious();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        int i2 = this.f6727a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((Ref$IntRef) obj).f87427a >= 0;
            default:
                return ((ListIterator) obj).hasNext();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.f6727a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj;
                int i3 = ref$IntRef.f87427a + 1;
                i0 i0Var = (i0) this.f6728c;
                q.a(i3, i0Var.f6735d);
                ref$IntRef.f87427a = i3;
                return i0Var.get(i3);
            default:
                return ((ListIterator) obj).previous();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int i2 = this.f6727a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((Ref$IntRef) obj).f87427a + 1;
            default:
                return (((s0) this.f6728c).size() - 1) - ((ListIterator) obj).previousIndex();
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.f6727a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj;
                int i3 = ref$IntRef.f87427a;
                i0 i0Var = (i0) this.f6728c;
                q.a(i3, i0Var.f6735d);
                ref$IntRef.f87427a = i3 - 1;
                return i0Var.get(i3);
            default:
                return ((ListIterator) obj).next();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i2 = this.f6727a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((Ref$IntRef) obj).f87427a;
            default:
                return (((s0) this.f6728c).size() - 1) - ((ListIterator) obj).nextIndex();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f6727a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                ((ListIterator) this.b).remove();
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f6727a) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                ((ListIterator) this.b).set(obj);
                return;
        }
    }

    public h0(Ref$IntRef ref$IntRef, i0 i0Var) {
        this.b = ref$IntRef;
        this.f6728c = i0Var;
    }
}
