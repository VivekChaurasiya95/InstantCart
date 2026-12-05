package in.swiggy.android.swiggylynx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.commonsui.view.errorview.ErrorView;
import in.swiggy.android.commonsui.view.errorview.ErrorViewV2;
import in.swiggy.android.commonsui.view.toolbar.AdvancedToolbar;
import in.swiggy.android.swiggylynx.ui.fragment.n;
import in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends z {
    public static final SparseIntArray K;
    public final ErrorViewV2 A;
    public final ConstraintLayout B;
    public final ConstraintLayout C;
    public final FrameLayout D;
    public final View E;
    public final AdvancedToolbar F;
    public final FrameLayout G;
    public n H;
    public e I;
    public long J;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final ProgressBar y;
    public final ErrorView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.swiggylynx.e.header, 4);
        sparseIntArray.put(in.swiggy.android.swiggylynx.e.toolbar, 5);
        sparseIntArray.put(in.swiggy.android.swiggylynx.e.determinateBar, 6);
        sparseIntArray.put(in.swiggy.android.swiggylynx.e.errorContainer, 7);
        sparseIntArray.put(in.swiggy.android.swiggylynx.e.errorContainerV2, 8);
        sparseIntArray.put(in.swiggy.android.swiggylynx.e.cancel_icon, 9);
        sparseIntArray.put(in.swiggy.android.swiggylynx.e.cancel_icon_left, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 11, null, K);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[9];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[10];
        ProgressBar progressBar = (ProgressBar) objArrX[6];
        ErrorView errorView = (ErrorView) objArrX[7];
        ErrorViewV2 errorViewV2 = (ErrorViewV2) objArrX[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[4];
        FrameLayout frameLayout = (FrameLayout) objArrX[3];
        View view2 = (View) objArrX[1];
        AdvancedToolbar advancedToolbar = (AdvancedToolbar) objArrX[5];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[2];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = progressBar;
        this.z = errorView;
        this.A = errorViewV2;
        this.B = constraintLayout;
        this.C = constraintLayout2;
        this.D = frameLayout;
        this.E = view2;
        this.F = advancedToolbar;
        this.G = frameLayout2;
        this.J = -1L;
        constraintLayout.setTag(null);
        frameLayout.setTag(null);
        view2.setTag(null);
        frameLayout2.setTag(null);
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
                this.J |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((e) obj);
            return true;
        }
        if (119 != i2) {
            return false;
        }
        Z((n) obj);
        return true;
    }

    public final void Z(n nVar) {
        this.H = nVar;
        synchronized (this) {
            this.J |= 64;
        }
        c(119);
        C();
    }

    public final void a0(e eVar) {
        this.I = eVar;
        synchronized (this) {
            this.J |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        int i3;
        float f2;
        String str;
        boolean z;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        e eVar = this.I;
        n nVar = this.H;
        long j4 = 183 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            long j5 = j2 & 161;
            j3 = 176;
            if (j5 != 0) {
                ObservableField observableField = eVar != null ? eVar.q : null;
                R(0, observableField);
                boolean z2 = z.F(observableField != null ? (Integer) observableField.e() : null) == 0;
                if (j5 != 0) {
                    j2 |= z2 ? 512L : 256L;
                }
                dimension = this.G.getResources().getDimension(z2 ? in.swiggy.android.commonsui.ui.g.dimen_56dp : in.swiggy.android.commonsui.ui.g.dimen_0dp);
            }
            if ((j2 & 162) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = eVar != null ? eVar.H : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 164) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = eVar != null ? eVar.r : null;
                R(2, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 176) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt2 = eVar != null ? eVar.K : null;
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                } else {
                    i2 = 0;
                }
            }
            f2 = dimension;
        } else {
            j3 = 176;
            i2 = 0;
            i3 = 0;
            f2 = 0.0f;
            str = null;
        }
        long j6 = j2 & 200;
        if (j6 == 0) {
            z = false;
        } else {
            ObservableBoolean observableBoolean = nVar != null ? nVar.b : null;
            R(3, observableBoolean);
            if (observableBoolean != null) {
                z = observableBoolean.b;
            } else {
                z = false;
            }
        }
        if ((164 & j2) != 0) {
            m.e0(this.B, i3);
        }
        if (j6 != 0) {
            com.facebook.appevents.c.z0(this.D, z);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.k0(this.E, i2);
        }
        if ((j2 & 162) != 0) {
            View view = this.E;
            view.getClass();
            if (str != null) {
                view.setBackgroundColor(in.swiggy.android.instamart_widgets.di.b.W(str));
            }
        }
        if ((j2 & 161) != 0) {
            m.e0(this.G, f2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 128L;
        }
        C();
    }
}
