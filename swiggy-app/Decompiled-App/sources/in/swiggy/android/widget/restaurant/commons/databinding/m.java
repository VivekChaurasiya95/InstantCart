package in.swiggy.android.widget.restaurant.commons.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends z {
    public static final SparseIntArray H;
    public final ConstraintLayout A;
    public final AppCompatImageView B;
    public final DlsTextView C;
    public final AppCompatImageView D;
    public final DlsTextView E;
    public in.swiggy.android.widget.restaurant.commons.k F;
    public long G;
    public final DlsTextView w;
    public final View x;
    public final View y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.restaurant.commons.e.dummy_view, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, H);
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        View view2 = (View) objArrX[8];
        View view3 = (View) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        this.w = dlsTextView;
        this.x = view2;
        this.y = view3;
        this.z = frameLayout;
        this.A = constraintLayout;
        this.B = appCompatImageView;
        this.C = dlsTextView2;
        this.D = appCompatImageView2;
        this.E = dlsTextView3;
        this.G = -1L;
        dlsTextView.setTag(null);
        view3.setTag(null);
        frameLayout.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView3.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.F = kVar;
        synchronized (this) {
            this.G |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        String str;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        float dimension;
        String str2;
        int iG;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        String str3;
        Resources resources;
        int i6;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.F;
        long j6 = 63 & j2;
        float dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            if ((j2 & 49) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = kVar != null ? kVar.i0 : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            long j7 = j2 & 48;
            if (j7 != 0) {
                if (kVar != null) {
                    iG = kVar.g();
                    j3 = 56;
                    mVar = kVar.u;
                    str2 = kVar.s;
                    j4 = 52;
                    i4 = kVar.h0;
                    str3 = kVar.n;
                } else {
                    j3 = 56;
                    j4 = 52;
                    mVar = null;
                    str2 = null;
                    str3 = null;
                    i4 = 0;
                    iG = 0;
                }
                z3 = mVar != null ? mVar.f77228j : false;
                if (j7 != 0) {
                    j2 |= z3 ? 128L : 64L;
                }
                z2 = (str3 != null ? str3.length() : 0) > 0;
                if ((j2 & 48) != 0) {
                    j2 |= z2 ? 512L : 256L;
                }
                AppCompatImageView appCompatImageView = this.D;
                if (z2) {
                    resources = appCompatImageView.getResources();
                    j5 = 50;
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_4dp;
                } else {
                    j5 = 50;
                    resources = appCompatImageView.getResources();
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_1dp;
                }
                dimension = resources.getDimension(i6);
            } else {
                j3 = 56;
                j4 = 52;
                j5 = 50;
                dimension = 0.0f;
                str2 = null;
                z2 = false;
                z3 = false;
                i4 = 0;
                iG = 0;
            }
            if ((j2 & j5) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = kVar != null ? kVar.F : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            long j8 = j2 & j4;
            if (j8 != 0) {
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.j0 : null;
                R(2, observableBoolean2);
                z4 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j8 != 0) {
                    j2 |= z4 ? 2048L : FileUtils.ONE_KB;
                }
                dimension2 = this.A.getResources().getDimension(z4 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else {
                z4 = false;
            }
            if ((j2 & j3) == 0) {
                float f3 = dimension;
                str = str2;
                f2 = dimension2;
                dimension2 = f3;
                i5 = iG;
                i2 = 0;
            } else {
                ObservableInt observableInt2 = kVar != null ? kVar.E : null;
                R(3, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                    float f4 = dimension;
                    str = str2;
                    f2 = dimension2;
                    dimension2 = f4;
                    i5 = iG;
                } else {
                    float f5 = dimension;
                    str = str2;
                    f2 = dimension2;
                    dimension2 = f5;
                    i5 = iG;
                    i2 = 0;
                }
            }
        } else {
            j3 = 56;
            j4 = 52;
            j5 = 50;
            f2 = 0.0f;
            str = null;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            z3 = false;
            i4 = 0;
            i5 = 0;
            z4 = false;
        }
        long j9 = j2 & 48;
        if (j9 != 0) {
            z5 = z3 ? z2 : false;
        } else {
            z5 = false;
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            kotlin.jvm.internal.m.c0(i4, this.z);
            com.bumptech.glide.d.y0(this.C, str);
            com.facebook.appevents.c.z0(this.C, z2);
            kotlin.jvm.internal.m.i0(this.D, dimension2);
            com.facebook.appevents.c.z0(this.D, z3);
            com.facebook.appevents.c.i0(this.D, i5);
            com.facebook.appevents.c.z0(this.E, z5);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.y, z4);
            kotlin.jvm.internal.m.i0(this.A, f2);
        }
        if ((j2 & 49) != 0) {
            com.facebook.appevents.c.z0(this.B, z);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.l0(this.D, i2);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.k0(this.D, i3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 32L;
        }
        C();
    }
}
