package in.swiggy.android.dish.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends androidx.databinding.z {
    public static final SparseIntArray J;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final View C;
    public final DlsStrikethroughTextView D;
    public final AppCompatImageView E;
    public in.swiggy.android.dish.customisation.viewmodels.j F;
    public final ConstraintLayout G;
    public h1 H;
    public long I;
    public final DlsTextView w;
    public final DlsTextView x;
    public final View y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.horizontal_start_position, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, J);
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        View view2 = (View) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        View view3 = (View) objArrX[8];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[7];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = view2;
        this.z = dlsTextView3;
        this.A = appCompatImageView;
        this.B = dlsTextView4;
        this.C = view3;
        this.D = dlsStrikethroughTextView;
        this.E = appCompatImageView2;
        this.I = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        view2.setTag(null);
        dlsTextView3.setTag(null);
        appCompatImageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView4.setTag(null);
        view3.setTag(null);
        dlsStrikethroughTextView.setTag(null);
        appCompatImageView2.setTag(null);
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
                this.I |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 4;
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
            this.I |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.dish.customisation.viewmodels.j) obj;
        synchronized (this) {
            this.I |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        Spanned spanned;
        String str;
        h1 h1Var;
        String str2;
        int i2;
        float f2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ObservableField observableField;
        String str3;
        h1 h1Var2;
        boolean z6;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.j jVar = this.F;
        long j6 = 50;
        Spanned spanned2 = null;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = jVar != null ? jVar.q : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 50) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = jVar != null ? jVar.f43466m : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            long j7 = j2 & 48;
            if (j7 != 0) {
                j4 = 56;
                if (jVar != null) {
                    str3 = jVar.p;
                    h1Var2 = this.H;
                    if (h1Var2 == null) {
                        j5 = 52;
                        h1Var2 = new h1(15);
                        this.H = h1Var2;
                    } else {
                        j5 = 52;
                    }
                    h1Var2.b = jVar;
                    z6 = jVar.f43457d;
                    z3 = jVar.f43462i;
                } else {
                    j5 = 52;
                    str3 = null;
                    h1Var2 = null;
                    z6 = false;
                    z3 = false;
                }
                if (j7 != 0) {
                    j2 |= z3 ? 128L : 64L;
                }
                boolean z7 = !z6;
                float dimension = this.G.getResources().getDimension(z3 ? in.swiggy.android.dls.h.spacing_medium : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                z4 = !z3;
                if ((j2 & 48) != 0) {
                    j2 |= !z6 ? 512L : 256L;
                }
                h1Var = h1Var2;
                str = str3;
                z2 = z7;
                f2 = dimension;
            } else {
                j4 = 56;
                j5 = 52;
                str = null;
                h1Var = null;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            if ((j2 & j5) != 0) {
                ObservableField observableField2 = jVar != null ? jVar.o : null;
                j3 = 49;
                R(2, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
                if ((j2 & j4) != 0) {
                    if (jVar != null) {
                        observableField = jVar.n;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        spanned2 = (Spanned) observableField.e();
                    }
                }
                spanned = spanned2;
            } else {
                j3 = 49;
            }
            str2 = null;
            if ((j2 & j4) != 0) {
                if (jVar != null) {
                    observableField = jVar.n;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    spanned2 = (Spanned) observableField.e();
                }
            }
            spanned = spanned2;
        } else {
            j6 = 50;
            j3 = 49;
            j4 = 56;
            j5 = 52;
            spanned = null;
            str = null;
            h1Var = null;
            str2 = null;
            i2 = 0;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        long j8 = j2 & 48;
        if (j8 != 0) {
            z5 = z2 ? z4 : false;
        } else {
            z5 = false;
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if (j8 != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            com.facebook.appevents.c.z0(this.y, z5);
            com.facebook.appevents.c.o0(this.z, h1Var);
            com.facebook.appevents.c.z0(this.A, z3);
            kotlin.jvm.internal.m.j0(this.G, f2);
            com.facebook.appevents.c.z0(this.B, z4);
            com.facebook.appevents.c.z0(this.C, z4);
            com.facebook.appevents.c.z0(this.E, z4);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & j6) != 0) {
            this.A.setImageResource(i2);
            this.E.setImageResource(i2);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.B, spanned);
            com.bumptech.glide.d.y0(this.D, spanned);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 32L;
        }
        C();
    }
}
