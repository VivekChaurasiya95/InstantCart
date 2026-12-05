package in.swiggy.android.food.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public static final SparseIntArray A;
    public int w;
    public Boolean x;
    public final FrameLayout y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.food_text_loader, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, A);
        this.z = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.y = frameLayout;
        frameLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (96 == i2) {
            this.x = (Boolean) obj;
            synchronized (this) {
                this.z |= 1;
            }
            c(96);
            C();
            return true;
        }
        if (225 == i2) {
            return true;
        }
        if (115 != i2) {
            return false;
        }
        this.w = ((Integer) obj).intValue();
        synchronized (this) {
            this.z |= 4;
        }
        c(115);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0043 A[PHI: r0
  0x0043: PHI (r0v3 long) = (r0v2 long), (r0v8 long) binds: [B:16:0x002d, B:23:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        int i2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        Boolean bool = this.x;
        int i3 = this.w;
        long j3 = j2 & 9;
        int i4 = 0;
        if (j3 != 0) {
            z = bool != null;
            if (j3 != 0) {
                j2 = z ? j2 | 128 : j2 | 64;
            }
        } else {
            z = false;
        }
        long j4 = j2 & 128;
        if (j4 != 0) {
            boolean zG = z.G(bool);
            if (j4 != 0) {
                j2 |= zG ? 32L : 16L;
            }
            if (zG) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 0;
        }
        long j5 = 9 & j2;
        if (j5 != 0) {
            i4 = z ? i2 : 8;
        }
        if ((j2 & 12) != 0) {
            kotlin.jvm.internal.m.j0(this.y, i3);
        }
        if (j5 != 0) {
            kotlin.jvm.internal.m.d(this.y, i4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 8L;
        }
        C();
    }
}
