package androidx.recyclerview.widget;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11454a;
    public Object b;

    public f2() {
        this.f11454a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public static int c(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            i4++;
            if (i4 == i3) {
                i5++;
                i4 = 0;
            } else if (i4 > i3) {
                i5++;
                i4 = 1;
            }
        }
        return i4 + 1 > i3 ? i5 + 1 : i5;
    }

    public void a() {
        int[] iArr = (int[]) this.f11454a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.b = null;
    }

    public void b(int i2) {
        int[] iArr = (int[]) this.f11454a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i2, 10) + 1];
            this.f11454a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i2 >= iArr.length) {
            int length = iArr.length;
            while (length <= i2) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f11454a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f11454a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public void d() {
        ((SparseIntArray) this.f11454a).clear();
    }

    public void e(int i2, int i3) {
        int[] iArr = (int[]) this.f11454a;
        if (iArr == null || i2 >= iArr.length) {
            return;
        }
        int i4 = i2 + i3;
        b(i4);
        int[] iArr2 = (int[]) this.f11454a;
        System.arraycopy(iArr2, i2, iArr2, i4, (iArr2.length - i2) - i3);
        Arrays.fill((int[]) this.f11454a, i2, i4, -1);
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.b).get(size);
            int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11360a;
            if (i5 >= i2) {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11360a = i5 + i3;
            }
        }
    }

    public void f(int i2, int i3) {
        int[] iArr = (int[]) this.f11454a;
        if (iArr == null || i2 >= iArr.length) {
            return;
        }
        int i4 = i2 + i3;
        b(i4);
        int[] iArr2 = (int[]) this.f11454a;
        System.arraycopy(iArr2, i4, iArr2, i2, (iArr2.length - i2) - i3);
        int[] iArr3 = (int[]) this.f11454a;
        Arrays.fill(iArr3, iArr3.length - i3, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.b).get(size);
            int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11360a;
            if (i5 >= i2) {
                if (i5 < i4) {
                    ((ArrayList) this.b).remove(size);
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11360a = i5 - i3;
                }
            }
        }
    }

    public f2(Executor executor, b bVar) {
        this.f11454a = executor;
        this.b = bVar;
    }
}
