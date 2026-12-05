package in.swiggy.android.foodcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.dls.button.NormalButton;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final SparseIntArray D;
    public final NormalButton A;
    public in.swiggy.android.commonapp.databinding.k B;
    public long C;
    public final FrameLayout w;
    public Boolean x;
    public Boolean y;
    public in.swiggy.android.viewmodelfactoryutils.f z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcommons.e.error_image, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, D);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = frameLayout;
        this.C = -1L;
        NormalButton normalButton = (NormalButton) objArrX[1];
        this.A = normalButton;
        normalButton.setTag(null);
        frameLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.C |= 1;
            }
            return true;
        }
        if (i3 != 5) {
            return false;
        }
        synchronized (this) {
            this.C |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (96 == i2) {
            this.y = (Boolean) obj;
            synchronized (this) {
                this.C |= 2;
            }
            c(96);
            C();
            return true;
        }
        if (223 == i2) {
            this.x = (Boolean) obj;
            synchronized (this) {
                this.C |= 4;
            }
            c(223);
            C();
            return true;
        }
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
        R(0, fVar);
        this.z = fVar;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[PHI: r2
  0x0069: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:27:0x0053, B:34:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0081 A[PHI: r2
  0x0081: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:39:0x006e, B:46:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        Boolean bool = this.y;
        Boolean bool2 = this.x;
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.z;
        long j3 = j2 & 22;
        int i4 = 0;
        if (j3 != 0) {
            z = bool != null;
            if (j3 != 0) {
                j2 = z ? j2 | 256 : j2 | 128;
            }
        } else {
            z = false;
        }
        in.swiggy.android.commonapp.databinding.k kVar = null;
        if ((j2 & 25) != 0) {
            e0 e0Var = fVar != null ? fVar.f68436k : null;
            if (e0Var != null) {
                kVar = this.B;
                if (kVar == null) {
                    kVar = new in.swiggy.android.commonapp.databinding.k(8);
                    this.B = kVar;
                }
                kVar.b = e0Var;
            }
        }
        long j4 = 256 & j2;
        if (j4 != 0) {
            boolean zG = z.G(bool);
            if (j4 != 0) {
                j2 |= zG ? 64L : 32L;
            }
            if (zG) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 0;
        }
        long j5 = j2 & 128;
        if (j5 != 0) {
            boolean zG2 = z.G(bool2);
            if (j5 != 0) {
                j2 |= zG2 ? FileUtils.ONE_KB : 512L;
            }
            i3 = zG2 ? 0 : 8;
        }
        long j6 = j2 & 22;
        if (j6 != 0) {
            i4 = z ? i2 : i3;
        }
        if ((j2 & 25) != 0) {
            com.facebook.appevents.c.o0(this.A, kVar);
        }
        if (j6 != 0) {
            m.d(this.w, i4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 16L;
        }
        C();
    }
}
