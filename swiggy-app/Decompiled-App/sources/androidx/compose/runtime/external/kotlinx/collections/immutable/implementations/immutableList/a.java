package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements ListIterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6447a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6448c;

    public /* synthetic */ a(int i2, int i3, int i4) {
        this.f6447a = i4;
        this.b = i2;
        this.f6448c = i3;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        switch (this.f6447a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f6447a) {
            case 0:
                return this.b < this.f6448c;
            default:
                return this.b < this.f6448c;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f6447a) {
            case 0:
                return this.b > 0;
            default:
                return this.b > 0;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f6447a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i2;
        switch (this.f6447a) {
            case 0:
                i2 = this.b;
                break;
            default:
                i2 = this.b;
                break;
        }
        return i2 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        switch (this.f6447a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        switch (this.f6447a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
