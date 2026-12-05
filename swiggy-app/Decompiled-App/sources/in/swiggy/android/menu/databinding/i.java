package in.swiggy.android.menu.databinding;

import android.view.View;
import android.widget.PopupWindow;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends androidx.databinding.z {
    public final DLSLottieAnimationView w;
    public in.swiggy.android.menu.header.l0 x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = dLSLottieAnimationView;
        this.y = -1L;
        dLSLottieAnimationView.setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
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
            this.y |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.l0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.l0 l0Var) {
        this.x = l0Var;
        synchronized (this) {
            this.y |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9 A[PHI: r20
  0x00b9: PHI (r20v1 float) = (r20v0 float), (r20v2 float) binds: [B:7:0x001f, B:22:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        boolean z;
        int i3;
        float f2;
        String str;
        String str2;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.menu.header.l0 l0Var = this.x;
        long j4 = 127 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 == 0) {
            j3 = 104;
            i2 = 0;
            z = false;
            i3 = 0;
            f2 = fD;
            str = null;
        } else {
            if ((j2 & 112) != 0) {
                in.swiggy.android.menu.header.d0 d0VarJ4 = l0Var != null ? l0Var.j4() : null;
                ObservableField observableField = d0VarJ4 != null ? d0VarJ4.F : null;
                R(4, observableField);
                fD = androidx.databinding.z.D(observableField != null ? (Float) observableField.e() : null);
            }
            if ((111 & j2) != 0) {
                in.swiggy.android.menu.header.c cVarS3 = l0Var != null ? l0Var.S3() : null;
                if ((j2 & 97) == 0) {
                    str2 = null;
                } else {
                    ObservableField observableField2 = cVarS3 != null ? cVarS3.p : null;
                    R(0, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & 98) == 0) {
                    z = false;
                } else {
                    ObservableBoolean observableBoolean = cVarS3 != null ? cVarS3.s : null;
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 100) != 0) {
                    j3 = 104;
                    ObservableInt observableInt2 = cVarS3 != null ? cVarS3.q : null;
                    R(2, observableInt2);
                    if (observableInt2 != null) {
                        i3 = observableInt2.b;
                    }
                    if ((j2 & j3) == 0) {
                        i2 = 0;
                    } else {
                        if (cVarS3 != null) {
                            observableInt = cVarS3.r;
                        } else {
                            observableInt = null;
                        }
                        R(3, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    str = str2;
                    f2 = fD;
                } else {
                    j3 = 104;
                }
                i3 = 0;
                if ((j2 & j3) == 0) {
                    i2 = 0;
                } else {
                    if (cVarS3 != null) {
                        observableInt = cVarS3.r;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                    } else {
                        i2 = 0;
                    }
                }
                str = str2;
                f2 = fD;
            } else {
                j3 = 104;
                i2 = 0;
                z = false;
                i3 = 0;
                f2 = fD;
                str = null;
            }
        }
        if ((j2 & 100) != 0) {
            kotlin.jvm.internal.m.j0(this.w, i3);
        }
        if ((j2 & 112) != 0) {
            this.w.setAlpha(f2);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.k0(this.w, i2);
            com.facebook.appevents.c.l0(this.w, i2);
        }
        if ((j2 & 98) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.w;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            dLSLottieAnimationView.getClass();
            if (z) {
                dLSLottieAnimationView.setRepeatCount(-1);
                dLSLottieAnimationView.j();
            } else {
                dLSLottieAnimationView.setRepeatCount(0);
            }
        }
        if ((64 & j2) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.l(this.w, true);
        }
        if ((j2 & 97) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.w, str, -1, 0, null, null, null, null, null, null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 64L;
        }
        C();
    }
}
