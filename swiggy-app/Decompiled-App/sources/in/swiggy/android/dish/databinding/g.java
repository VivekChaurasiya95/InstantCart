package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dash.databinding.h1;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends androidx.databinding.z {
    public in.swiggy.android.dish.dishviewmodels.l0 A;
    public h1 B;
    public long C;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = appCompatImageView3;
        this.z = constraintLayout;
        this.C = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout.setTag(null);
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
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
        Z((in.swiggy.android.dish.dishviewmodels.l0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dish.dishviewmodels.l0 l0Var) {
        this.A = l0Var;
        synchronized (this) {
            this.C |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x014b  */
    /* JADX WARN: Code duplicated, block: B:106:0x014e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0156  */
    /* JADX WARN: Code duplicated, block: B:110:0x0159  */
    /* JADX WARN: Code duplicated, block: B:112:0x015d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0167  */
    /* JADX WARN: Code duplicated, block: B:118:0x016c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0189  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x012d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0130  */
    /* JADX WARN: Code duplicated, block: B:98:0x0138  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        String str;
        String str2;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        long j7;
        String str3;
        h1 h1Var;
        boolean z4;
        float dimension;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        Resources resources;
        int i8;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.l0 l0Var = this.A;
        long j8 = 511 & j2;
        float dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 385) != 0) {
                ObservableField observableField = l0Var != null ? l0Var.n : null;
                R(0, observableField);
                str3 = observableField != null ? (String) observableField.e() : null;
                z4 = !(str3 != null ? str3.isEmpty() : false);
            } else {
                z4 = false;
                str3 = null;
            }
            long j9 = j2 & 386;
            if (j9 != 0) {
                ObservableField observableField2 = l0Var != null ? l0Var.f43620m : null;
                R(1, observableField2);
                str2 = observableField2 != null ? (String) observableField2.e() : null;
                boolean zIsEmpty = str2 != null ? str2.isEmpty() : false;
                z = !zIsEmpty;
                if (j9 != 0) {
                    j2 |= !zIsEmpty ? 4096L : 2048L;
                }
                j4 = 448;
                AppCompatImageView appCompatImageView = this.y;
                if (zIsEmpty) {
                    resources = appCompatImageView.getResources();
                    i8 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                } else {
                    resources = appCompatImageView.getResources();
                    i8 = in.swiggy.android.dls.h.spacing_xx_small;
                }
                dimension = resources.getDimension(i8);
            } else {
                j4 = 448;
                dimension = 0.0f;
                str2 = null;
                z = false;
            }
            long j10 = j2 & 388;
            if (j10 != 0) {
                ObservableField observableField3 = l0Var != null ? l0Var.f43619l : null;
                j5 = 416;
                R(2, observableField3);
                str = observableField3 != null ? (String) observableField3.e() : null;
                boolean zIsEmpty2 = str != null ? str.isEmpty() : false;
                z3 = !zIsEmpty2;
                if (j10 != 0) {
                    j2 |= !zIsEmpty2 ? FileUtils.ONE_KB : 512L;
                }
                dimension2 = this.y.getResources().getDimension(!zIsEmpty2 ? in.swiggy.android.dls.h.spacing_xx_small : in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else {
                j5 = 416;
                str = null;
                z3 = false;
            }
            if ((j2 & 384) == 0 || l0Var == null) {
                h1Var = null;
            } else {
                h1Var = this.B;
                if (h1Var == null) {
                    h1Var = new h1(16);
                    this.B = h1Var;
                }
                h1Var.b = l0Var;
            }
            if ((j2 & 392) != 0) {
                ObservableInt observableInt4 = l0Var != null ? l0Var.p : null;
                j6 = 400;
                R(3, observableInt4);
                i4 = observableInt4 != null ? observableInt4.b : 0;
                if ((j2 & j6) != 0) {
                    if (l0Var != null) {
                        observableInt3 = l0Var.r;
                    } else {
                        observableInt3 = null;
                    }
                    R(4, observableInt3);
                    if (observableInt3 != null) {
                        i5 = observableInt3.b;
                    } else {
                        i5 = 0;
                    }
                    i6 = i5 / 2;
                } else {
                    i5 = 0;
                    i6 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (l0Var != null) {
                        observableInt2 = l0Var.q;
                    } else {
                        observableInt2 = null;
                    }
                    R(5, observableInt2);
                    if (observableInt2 != null) {
                        i2 = observableInt2.b;
                    } else {
                        i2 = 0;
                    }
                    i7 = i2 / 2;
                } else {
                    i2 = 0;
                    i7 = 0;
                }
                if ((j2 & j4) != 0) {
                    if (l0Var != null) {
                        observableInt = l0Var.o;
                    } else {
                        observableInt = null;
                    }
                    j3 = 384;
                    R(6, observableInt);
                    if (observableInt != null) {
                        j7 = j2;
                        i3 = observableInt.b;
                    }
                    f2 = dimension;
                    z2 = z4;
                } else {
                    j3 = 384;
                }
                j7 = j2;
                i3 = 0;
                f2 = dimension;
                z2 = z4;
            } else {
                j6 = 400;
            }
            if ((j2 & j6) != 0) {
                if (l0Var != null) {
                    observableInt3 = l0Var.r;
                } else {
                    observableInt3 = null;
                }
                R(4, observableInt3);
                if (observableInt3 != null) {
                    i5 = observableInt3.b;
                } else {
                    i5 = 0;
                }
                i6 = i5 / 2;
            } else {
                i5 = 0;
                i6 = 0;
            }
            if ((j2 & j5) != 0) {
                if (l0Var != null) {
                    observableInt2 = l0Var.q;
                } else {
                    observableInt2 = null;
                }
                R(5, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                } else {
                    i2 = 0;
                }
                i7 = i2 / 2;
            } else {
                i2 = 0;
                i7 = 0;
            }
            if ((j2 & j4) != 0) {
                if (l0Var != null) {
                    observableInt = l0Var.o;
                } else {
                    observableInt = null;
                }
                j3 = 384;
                R(6, observableInt);
                if (observableInt != null) {
                    j7 = j2;
                    i3 = observableInt.b;
                }
                f2 = dimension;
                z2 = z4;
            } else {
                j3 = 384;
            }
            j7 = j2;
            i3 = 0;
            f2 = dimension;
            z2 = z4;
        } else {
            j3 = 384;
            j4 = 448;
            j5 = 416;
            j6 = 400;
            dimension2 = 0.0f;
            f2 = 0.0f;
            str = null;
            str2 = null;
            z = false;
            i2 = 0;
            i3 = 0;
            z2 = false;
            i4 = 0;
            z3 = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            j7 = j2;
            str3 = null;
            h1Var = null;
        }
        if ((j7 & j5) != 0) {
            kotlin.jvm.internal.m.d0(this.w, i2);
            kotlin.jvm.internal.m.d0(this.x, i7);
            kotlin.jvm.internal.m.c0(i2, this.z);
        }
        if ((j7 & j6) != 0) {
            kotlin.jvm.internal.m.l0(this.w, i6);
            kotlin.jvm.internal.m.l0(this.x, i6);
            kotlin.jvm.internal.m.k0(i5, this.z);
        }
        if ((j7 & 388) != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.google.android.play.core.splitinstall.l.N(this.w, str, BucketKey$BucketKeyValue.AGGRESSIVE);
            kotlin.jvm.internal.m.i0(this.y, dimension2);
        }
        if ((j7 & 386) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
            com.google.android.play.core.splitinstall.l.N(this.x, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
            kotlin.jvm.internal.m.j0(this.y, f2);
        }
        if ((j7 & j4) != 0) {
            kotlin.jvm.internal.m.d0(this.y, i3);
        }
        if ((j7 & 392) != 0) {
            kotlin.jvm.internal.m.l0(this.y, i4);
        }
        if ((j7 & 385) != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
            com.google.android.play.core.splitinstall.l.N(this.y, str3, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j7 & j3) != 0) {
            com.facebook.appevents.c.o0(this.z, h1Var);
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
            this.C = 256L;
        }
        C();
    }
}
