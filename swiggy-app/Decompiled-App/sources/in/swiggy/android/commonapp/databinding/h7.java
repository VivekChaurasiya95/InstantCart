package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.filters_kit.FilterUiType;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class h7 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z c1;
    public static final SparseIntArray e1;
    public final View A;
    public final v6 A0;
    public final View B;
    public final View C;
    public long C0;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public final View H;
    public final View I;
    public final View J;
    public final View K;
    public final View L;
    public final View M;
    public final View N;
    public final View O;
    public final View P;
    public final View Q;
    public final View R;
    public Boolean S;
    public Boolean T;
    public Boolean U;
    public FilterUiType V;
    public Boolean W;
    public Boolean X;
    public Boolean Y;
    public final FrameLayout Z;
    public final ShimmerFrameLayout c0;
    public final u6 p0;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(27);
        c1 = zVar;
        zVar.Q(2, new String[]{"split_card_item_collection_shimmer_layout", "split_card_item_collection_shimmer_layout_compact"}, new int[]{6, 7}, new int[]{in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout, in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout_compact});
        SparseIntArray sparseIntArray = new SparseIntArray();
        e1 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.status_bar, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.line, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box1, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box1t, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box2, 12);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box2t, 13);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box3, 14);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box3t, 15);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box4, 16);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box4t, 17);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box5, 18);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box5t, 19);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box6, 20);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box6t, 21);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box7, 22);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box7t, 23);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box8, 24);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box8t, 25);
        sparseIntArray.put(in.swiggy.android.commonapp.h.box9, 26);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 27, c1, e1);
        View view2 = (View) objArrX[10];
        View view3 = (View) objArrX[11];
        View view4 = (View) objArrX[12];
        View view5 = (View) objArrX[13];
        View view6 = (View) objArrX[14];
        View view7 = (View) objArrX[15];
        View view8 = (View) objArrX[16];
        View view9 = (View) objArrX[17];
        View view10 = (View) objArrX[18];
        View view11 = (View) objArrX[19];
        View view12 = (View) objArrX[20];
        View view13 = (View) objArrX[21];
        View view14 = (View) objArrX[22];
        View view15 = (View) objArrX[23];
        View view16 = (View) objArrX[24];
        View view17 = (View) objArrX[25];
        View view18 = (View) objArrX[26];
        View view19 = (View) objArrX[9];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        View view20 = (View) objArrX[8];
        View view21 = (View) objArrX[3];
        View view22 = (View) objArrX[4];
        View view23 = (View) objArrX[5];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = view9;
        this.E = view10;
        this.F = view11;
        this.G = view12;
        this.H = view13;
        this.I = view14;
        this.J = view15;
        this.K = view16;
        this.L = view17;
        this.M = view18;
        this.N = view19;
        this.O = view20;
        this.P = view21;
        this.Q = view22;
        this.R = view23;
        this.C0 = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.Z = frameLayout;
        frameLayout.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.c0 = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        u6 u6Var = (u6) objArrX[6];
        this.p0 = u6Var;
        if (u6Var != null) {
            u6Var.f10148k = this;
        }
        v6 v6Var = (v6) objArrX[7];
        this.A0 = v6Var;
        if (v6Var != null) {
            v6Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        view21.setTag(null);
        view22.setTag(null);
        view23.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.p0.J(lifecycleOwner);
        this.A0.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (105 == i2) {
            this.Y = (Boolean) obj;
            synchronized (this) {
                this.C0 |= 1;
            }
            c(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
            C();
            return true;
        }
        if (59 == i2) {
            Z((FilterUiType) obj);
            return true;
        }
        if (103 == i2) {
            this.X = (Boolean) obj;
            synchronized (this) {
                this.C0 |= 4;
            }
            c(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
            C();
            return true;
        }
        if (77 == i2) {
            a0((Boolean) obj);
            return true;
        }
        if (78 == i2) {
            c0((Boolean) obj);
            return true;
        }
        if (167 != i2) {
            if (223 != i2) {
                return false;
            }
            d0((Boolean) obj);
            return true;
        }
        this.U = (Boolean) obj;
        synchronized (this) {
            this.C0 |= 32;
        }
        c(167);
        C();
        return true;
    }

    public final void Z(FilterUiType filterUiType) {
        this.V = filterUiType;
        synchronized (this) {
            this.C0 |= 2;
        }
        c(59);
        C();
    }

    public final void a0(Boolean bool) {
        this.W = bool;
        synchronized (this) {
            this.C0 |= 8;
        }
        c(77);
        C();
    }

    public final void c0(Boolean bool) {
        this.T = bool;
        synchronized (this) {
            this.C0 |= 16;
        }
        c(78);
        C();
    }

    public final void d0(Boolean bool) {
        this.S = bool;
        synchronized (this) {
            this.C0 |= 64;
        }
        c(223);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        float dimension;
        int i2;
        boolean zG;
        boolean z3;
        boolean z4;
        synchronized (this) {
            j2 = this.C0;
            this.C0 = 0L;
        }
        Boolean bool = this.Y;
        FilterUiType filterUiType = this.V;
        Boolean bool2 = this.X;
        Boolean bool3 = this.W;
        Boolean bool4 = this.T;
        Boolean bool5 = this.U;
        Boolean bool6 = this.S;
        boolean z5 = false;
        boolean zG2 = (j2 & 129) != 0 ? androidx.databinding.z.G(bool) : false;
        long j3 = j2 & 194;
        if (j3 != 0) {
            z = filterUiType == FilterUiType.Old;
            z2 = filterUiType == FilterUiType.New;
            if (j3 != 0) {
                j2 |= z ? 2048L : FileUtils.ONE_KB;
            }
            if ((j2 & 194) != 0) {
                j2 |= z2 ? 131072L : 65536L;
            }
        } else {
            z = false;
            z2 = false;
        }
        long j4 = j2 & 132;
        if (j4 != 0) {
            boolean zG3 = androidx.databinding.z.G(bool2);
            if (j4 != 0) {
                j2 = zG3 ? j2 | 40960 : j2 | 20480;
            }
            i2 = zG3 ? 8 : 4;
            dimension = this.R.getResources().getDimension(zG3 ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.mxn.i.dimen_16dp);
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
        }
        long j5 = j2 & 148;
        if (j5 != 0) {
            zG = androidx.databinding.z.G(bool4);
            if (j5 != 0) {
                j2 = zG ? j2 | 512 : j2 | 256;
            }
        } else {
            zG = false;
        }
        boolean zG4 = (j2 & 160) != 0 ? androidx.databinding.z.G(bool5) : false;
        if ((j2 & 512) != 0) {
            boolean zG5 = androidx.databinding.z.G(bool2);
            if ((j2 & 132) != 0) {
                j2 = zG5 ? j2 | 40960 : j2 | 20480;
            }
            z3 = !zG5;
        } else {
            z3 = false;
        }
        boolean zG6 = (j2 & 133120) != 0 ? androidx.databinding.z.G(bool6) : false;
        long j6 = j2 & 148;
        if (j6 == 0 || !zG) {
            z3 = false;
        }
        long j7 = j2 & 194;
        if (j7 != 0) {
            z5 = z ? zG6 : false;
            z4 = z2 ? zG6 : false;
        } else {
            z4 = false;
        }
        if ((j2 & 160) != 0 && androidx.databinding.z.p >= 14) {
            this.Z.setFitsSystemWindows(zG4);
        }
        if ((j2 & 192) != 0) {
            kotlin.jvm.internal.m.e(this.Z, bool6);
        }
        if ((j2 & 129) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.c0, zG2);
            this.p0.a0(bool);
            this.A0.a0(bool);
        }
        if ((136 & j2) != 0) {
            this.p0.Z(bool3);
            this.A0.Z(bool3);
        }
        if (j7 != 0) {
            this.p0.c0(Boolean.valueOf(z5));
            this.A0.c0(Boolean.valueOf(z4));
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.P, z3);
            com.facebook.appevents.c.z0(this.Q, z3);
        }
        if ((j2 & 132) != 0) {
            kotlin.jvm.internal.m.d(this.R, i2);
            kotlin.jvm.internal.m.j0(this.R, dimension);
        }
        this.p0.h();
        this.A0.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C0 != 0) {
                    return true;
                }
                return this.p0.p() || this.A0.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C0 = 128L;
        }
        this.p0.t();
        this.A0.t();
        C();
    }
}
