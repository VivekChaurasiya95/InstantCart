package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.view.VegIndicator;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class k1 extends androidx.databinding.z {
    public static final SparseIntArray P;
    public final SwiggyTextView A;
    public final SwiggyTextView B;
    public final SwiggyTextView C;
    public final LinearLayout D;
    public final FrameLayout E;
    public final SwiggyTextView F;
    public final VegIndicator G;
    public final SwiggyTextView H;
    public final SwiggyTextView I;
    public final SwiggyTextView J;
    public final ConstraintLayout K;
    public final SwiggyImageView L;
    public final VegIndicator M;
    public final SwiggyTextView N;
    public long O;
    public final View w;
    public final SwiggyTextView x;
    public final LinearLayout y;
    public final SwiggyImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.restaurantImage, 18);
        sparseIntArray.put(in.swiggy.android.s.itemsContainer, 19);
        sparseIntArray.put(in.swiggy.android.s.bottomLine, 20);
        sparseIntArray.put(in.swiggy.android.s.addToCartButton, 21);
        sparseIntArray.put(in.swiggy.android.s.rightArrowIcon, 22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(androidx.databinding.g gVar, View view) {
        super(10, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 23, null, P);
        View view2 = (View) objArrX[20];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[17];
        LinearLayout linearLayout = (LinearLayout) objArrX[7];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[2];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[5];
        SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX[6];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[11];
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        this.w = view2;
        this.x = swiggyTextView;
        this.y = linearLayout;
        this.z = swiggyImageView;
        this.A = swiggyTextView2;
        this.B = swiggyTextView3;
        this.C = swiggyTextView4;
        this.D = linearLayout2;
        this.E = frameLayout;
        this.O = -1L;
        swiggyTextView.setTag(null);
        linearLayout.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        SwiggyTextView swiggyTextView5 = (SwiggyTextView) objArrX[10];
        this.F = swiggyTextView5;
        swiggyTextView5.setTag(null);
        VegIndicator vegIndicator = (VegIndicator) objArrX[12];
        this.G = vegIndicator;
        vegIndicator.setTag(null);
        SwiggyTextView swiggyTextView6 = (SwiggyTextView) objArrX[13];
        this.H = swiggyTextView6;
        swiggyTextView6.setTag(null);
        SwiggyTextView swiggyTextView7 = (SwiggyTextView) objArrX[14];
        this.I = swiggyTextView7;
        swiggyTextView7.setTag(null);
        SwiggyTextView swiggyTextView8 = (SwiggyTextView) objArrX[15];
        this.J = swiggyTextView8;
        swiggyTextView8.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[16];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX[4];
        this.L = swiggyImageView2;
        swiggyImageView2.setTag(null);
        VegIndicator vegIndicator2 = (VegIndicator) objArrX[8];
        this.M = vegIndicator2;
        vegIndicator2.setTag(null);
        SwiggyTextView swiggyTextView9 = (SwiggyTextView) objArrX[9];
        this.N = swiggyTextView9;
        swiggyTextView9.setTag(null);
        swiggyImageView.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyTextView3.setTag(null);
        swiggyTextView4.setTag(null);
        linearLayout2.setTag(null);
        frameLayout.setTag(null);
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
                if (obj != null) {
                    defpackage.e.c();
                    return false;
                }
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        if (obj != null) {
            defpackage.e.c();
            return false;
        }
        R(1, null);
        synchronized (this) {
            this.O |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        if ((2047 & j2) != 0) {
            if ((j2 & 1027) != 0) {
                R(0, null);
            }
            if ((j2 & 1030) != 0) {
                R(2, null);
            }
            if ((j2 & 1034) != 0) {
                R(3, null);
            }
            if ((j2 & 1042) != 0) {
                R(4, null);
            }
            if ((j2 & 1282) != 0) {
                R(8, null);
            }
            if ((j2 & 1058) != 0) {
                R(5, null);
            }
            if ((j2 & 1090) != 0) {
                R(6, null);
            }
            if ((j2 & 1154) != 0) {
                R(7, null);
            }
            if ((j2 & 1538) != 0) {
                R(9, null);
            }
        }
        if ((j2 & 1034) != 0) {
            com.bumptech.glide.d.y0(this.x, null);
        }
        if ((1090 & j2) != 0) {
            this.x.setTextColor(0);
        }
        if ((1026 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.y, 0);
            com.bumptech.glide.d.y0(this.F, null);
            kotlin.jvm.internal.m.e(this.F, null);
            VegIndicator vegIndicator = this.G;
            vegIndicator.setIsVeg(false);
            vegIndicator.setVisibility(0);
            com.bumptech.glide.d.y0(this.H, null);
            com.bumptech.glide.d.y0(this.I, null);
            kotlin.jvm.internal.m.e(this.I, null);
            com.facebook.appevents.c.o0(this.K, null);
            VegIndicator vegIndicator2 = this.M;
            vegIndicator2.setIsVeg(false);
            vegIndicator2.setVisibility(0);
            com.bumptech.glide.d.y0(this.N, null);
            kotlin.jvm.internal.m.d(this.D, 0);
        }
        if ((j2 & 1042) != 0) {
            com.bumptech.glide.d.y0(this.J, null);
        }
        if ((1538 & j2) != 0) {
            kotlin.jvm.internal.m.d(this.J, 0);
        }
        if ((j2 & 1282) != 0) {
            com.google.android.play.core.splitinstall.l.J(this.L, null, null, BucketKey$BucketKeyValue.MODERATE_HIGH);
        }
        if ((j2 & 1154) != 0) {
            com.google.android.play.core.splitinstall.l.D(this.z, 0);
        }
        if ((j2 & 1027) != 0) {
            com.bumptech.glide.d.y0(this.A, null);
        }
        if ((j2 & 1030) != 0) {
            com.bumptech.glide.d.y0(this.B, null);
        }
        if ((j2 & 1058) != 0) {
            com.bumptech.glide.d.y0(this.C, null);
        }
        if ((j2 & FileUtils.ONE_KB) != 0) {
            this.E.setLayerType(1, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.O != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = FileUtils.ONE_KB;
        }
        C();
    }
}
