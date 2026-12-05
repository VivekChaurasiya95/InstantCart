package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class g7 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z P;
    public static final SparseIntArray Q;
    public final t6 A;
    public final t6 B;
    public final t6 C;
    public final t6 D;
    public final t6 E;
    public final t6 F;
    public final t6 G;
    public final t6 H;
    public final t6 I;
    public Boolean J;
    public Boolean K;
    public Boolean L;
    public final FrameLayout M;
    public final ShimmerFrameLayout N;
    public long O;
    public final x6 w;
    public final y6 x;
    public final View y;
    public final t6 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(16);
        P = zVar;
        int i2 = in.swiggy.android.commonapp.i.split_card_horizontal_tab;
        zVar.Q(2, new String[]{"split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_horizontal_tab", "split_card_item_collection_shimmer_layout_ep_rb", "split_card_item_collection_shimmer_layout_ep_ymal"}, new int[]{3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{i2, i2, i2, i2, i2, i2, i2, i2, i2, i2, in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout_ep_rb, in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout_ep_ymal});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.status_bar, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(androidx.databinding.g gVar, View view) {
        super(12, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 16, P, Q);
        x6 x6Var = (x6) objArrX[13];
        y6 y6Var = (y6) objArrX[14];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        View view2 = (View) objArrX[15];
        t6 t6Var = (t6) objArrX[3];
        t6 t6Var2 = (t6) objArrX[12];
        t6 t6Var3 = (t6) objArrX[4];
        t6 t6Var4 = (t6) objArrX[5];
        t6 t6Var5 = (t6) objArrX[6];
        t6 t6Var6 = (t6) objArrX[7];
        t6 t6Var7 = (t6) objArrX[8];
        t6 t6Var8 = (t6) objArrX[9];
        t6 t6Var9 = (t6) objArrX[10];
        t6 t6Var10 = (t6) objArrX[11];
        this.w = x6Var;
        this.x = y6Var;
        this.y = view2;
        this.z = t6Var;
        this.A = t6Var2;
        this.B = t6Var3;
        this.C = t6Var4;
        this.D = t6Var5;
        this.E = t6Var6;
        this.F = t6Var7;
        this.G = t6Var8;
        this.H = t6Var9;
        this.I = t6Var10;
        this.O = -1L;
        if (x6Var != null) {
            x6Var.f10148k = this;
        }
        if (y6Var != null) {
            y6Var.f10148k = this;
        }
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.M = frameLayout;
        frameLayout.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.N = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        constraintLayout.setTag(null);
        if (t6Var != null) {
            t6Var.f10148k = this;
        }
        if (t6Var2 != null) {
            t6Var2.f10148k = this;
        }
        if (t6Var3 != null) {
            t6Var3.f10148k = this;
        }
        if (t6Var4 != null) {
            t6Var4.f10148k = this;
        }
        if (t6Var5 != null) {
            t6Var5.f10148k = this;
        }
        if (t6Var6 != null) {
            t6Var6.f10148k = this;
        }
        if (t6Var7 != null) {
            t6Var7.f10148k = this;
        }
        if (t6Var8 != null) {
            t6Var8.f10148k = this;
        }
        if (t6Var9 != null) {
            t6Var9.f10148k = this;
        }
        if (t6Var10 != null) {
            t6Var10.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2048;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (105 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (223 == i2) {
            c0((Boolean) obj);
            return true;
        }
        if (110 != i2) {
            return false;
        }
        a0((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.L = bool;
        synchronized (this) {
            this.O |= 4096;
        }
        c(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        C();
    }

    public final void a0(Boolean bool) {
        this.K = bool;
        synchronized (this) {
            this.O |= 16384;
        }
        c(110);
        C();
    }

    public final void c0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.O |= 8192;
        }
        c(223);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        Boolean bool = this.L;
        Boolean bool2 = this.J;
        Boolean bool3 = this.K;
        int i3 = 0;
        boolean zG = (j2 & 36864) != 0 ? androidx.databinding.z.G(bool) : false;
        long j3 = j2 & 49152;
        if (j3 != 0) {
            boolean zG2 = androidx.databinding.z.G(bool3);
            if (j3 != 0) {
                j2 |= zG2 ? 655360L : 327680L;
            }
            int i4 = zG2 ? 0 : 8;
            i2 = zG2 ? 8 : 0;
            i3 = i4;
        } else {
            i2 = 0;
        }
        if ((49152 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.w.f10142e, i3);
            kotlin.jvm.internal.m.d(this.x.f10142e, i2);
            this.z.Z(bool3);
            this.A.Z(bool3);
            this.B.Z(bool3);
            this.C.Z(bool3);
            this.D.Z(bool3);
            this.E.Z(bool3);
            this.F.Z(bool3);
            this.G.Z(bool3);
            this.H.Z(bool3);
            this.I.Z(bool3);
        }
        if ((j2 & 36864) != 0) {
            this.w.Z(bool);
            this.x.Z(bool);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.N, zG);
        }
        if ((j2 & 40960) != 0) {
            kotlin.jvm.internal.m.e(this.M, bool2);
        }
        this.z.h();
        this.B.h();
        this.C.h();
        this.D.h();
        this.E.h();
        this.F.h();
        this.G.h();
        this.H.h();
        this.I.h();
        this.A.h();
        this.w.h();
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.z.p() || this.B.p() || this.C.p() || this.D.p() || this.E.p() || this.F.p() || this.G.p() || this.H.p() || this.I.p() || this.A.p() || this.w.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 32768L;
        }
        this.z.t();
        this.B.t();
        this.C.t();
        this.D.t();
        this.E.t();
        this.F.t();
        this.G.t();
        this.H.t();
        this.I.t();
        this.A.t();
        this.w.t();
        this.x.t();
        C();
    }
}
