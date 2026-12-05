package in.swiggy.android.menu.databinding;

import android.view.View;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends androidx.databinding.z {
    public final DLSLottieAnimationView w;
    public in.swiggy.android.menu.header.h0 x;
    public final ConstraintLayout y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        this.w = dLSLottieAnimationView;
        this.z = -1L;
        dLSLottieAnimationView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 8;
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
            this.z |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.h0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.h0 h0Var) {
        this.x = h0Var;
        synchronized (this) {
            this.z |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00da  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        int i2;
        int i3;
        float f2;
        String str;
        DLSLottieAnimationView dLSLottieAnimationView;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.menu.header.h0 h0Var = this.x;
        long j4 = 127 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            if ((j2 & 112) != 0) {
                in.swiggy.android.menu.header.d0 d0VarY3 = h0Var != null ? h0Var.Y3() : null;
                ObservableField observableField2 = d0VarY3 != null ? d0VarY3.F : null;
                R(4, observableField2);
                fD = androidx.databinding.z.D(observableField2 != null ? (Float) observableField2.e() : null);
            }
            if ((j2 & 97) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = h0Var != null ? h0Var.x1 : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 98) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = h0Var != null ? h0Var.g1 : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 100) != 0) {
                j3 = 104;
                ObservableInt observableInt2 = h0Var != null ? h0Var.p1 : null;
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                }
                if ((j2 & j3) == 0) {
                    if (h0Var != null) {
                        observableField = h0Var.e1;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        f2 = fD;
                    }
                }
                if ((j2 & 100) != 0) {
                    com.facebook.appevents.c.l0(this.w, i3);
                    com.facebook.appevents.c.k0(this.w, i3);
                }
                if ((j2 & 97) != 0) {
                    dLSLottieAnimationView = this.w;
                    PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
                    dLSLottieAnimationView.getClass();
                    if (z) {
                        dLSLottieAnimationView.setRepeatCount(-1);
                        dLSLottieAnimationView.j();
                    } else {
                        dLSLottieAnimationView.setRepeatCount(0);
                    }
                }
                if ((j2 & 98) != 0) {
                    kotlin.jvm.internal.m.j0(this.w, i2);
                }
                if ((64 & j2) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.l(this.w, true);
                }
                if ((j2 & j3) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.v(this.w, str, -1, 0, null, null, null, null, null, null, null, null);
                }
                if ((j2 & 112) != 0) {
                    this.y.setAlpha(f2);
                }
            }
            j3 = 104;
            i3 = 0;
            if ((j2 & j3) == 0) {
                if (h0Var != null) {
                    observableField = h0Var.e1;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                    f2 = fD;
                }
            }
            if ((j2 & 100) != 0) {
                com.facebook.appevents.c.l0(this.w, i3);
                com.facebook.appevents.c.k0(this.w, i3);
            }
            if ((j2 & 97) != 0) {
                dLSLottieAnimationView = this.w;
                PopupWindow popupWindow2 = in.swiggy.android.menu.adapter.h.f55660a;
                dLSLottieAnimationView.getClass();
                if (z) {
                    dLSLottieAnimationView.setRepeatCount(-1);
                    dLSLottieAnimationView.j();
                } else {
                    dLSLottieAnimationView.setRepeatCount(0);
                }
            }
            if ((j2 & 98) != 0) {
                kotlin.jvm.internal.m.j0(this.w, i2);
            }
            if ((64 & j2) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.l(this.w, true);
            }
            if ((j2 & j3) != 0) {
                in.swiggy.android.commonsui.bindingadapters.u.v(this.w, str, -1, 0, null, null, null, null, null, null, null, null);
            }
            if ((j2 & 112) != 0) {
                this.y.setAlpha(f2);
            }
        }
        j3 = 104;
        z = false;
        i2 = 0;
        i3 = 0;
        f2 = fD;
        str = null;
        if ((j2 & 100) != 0) {
            com.facebook.appevents.c.l0(this.w, i3);
            com.facebook.appevents.c.k0(this.w, i3);
        }
        if ((j2 & 97) != 0) {
            dLSLottieAnimationView = this.w;
            PopupWindow popupWindow3 = in.swiggy.android.menu.adapter.h.f55660a;
            dLSLottieAnimationView.getClass();
            if (z) {
                dLSLottieAnimationView.setRepeatCount(-1);
                dLSLottieAnimationView.j();
            } else {
                dLSLottieAnimationView.setRepeatCount(0);
            }
        }
        if ((j2 & 98) != 0) {
            kotlin.jvm.internal.m.j0(this.w, i2);
        }
        if ((64 & j2) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.l(this.w, true);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.w, str, -1, 0, null, null, null, null, null, null, null, null);
        }
        if ((j2 & 112) != 0) {
            this.y.setAlpha(f2);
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
            this.z = 64L;
        }
        C();
    }
}
