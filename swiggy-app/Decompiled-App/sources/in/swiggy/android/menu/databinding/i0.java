package in.swiggy.android.menu.databinding;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 extends androidx.databinding.z {
    public long A;
    public final AppCompatImageView w;
    public final DLSLottieAnimationView x;
    public in.swiggy.android.menu.header.a0 y;
    public Boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        this.w = appCompatImageView;
        this.x = dLSLottieAnimationView;
        this.A = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
        appCompatImageView.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.menu.header.a0) obj);
            return true;
        }
        if (138 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.z = bool;
        synchronized (this) {
            this.A |= 128;
        }
        c(138);
        C();
    }

    public final void a0(in.swiggy.android.menu.header.a0 a0Var) {
        this.y = a0Var;
        synchronized (this) {
            this.A |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        in.swiggy.android.menu.header.w wVar;
        String str;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        float dimension;
        Resources resources;
        int i6;
        int i7;
        boolean z3;
        in.swiggy.android.menu.header.w wVar2;
        int i8;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.menu.header.a0 a0Var = this.y;
        Boolean bool = this.z;
        String str2 = null;
        if ((383 & j2) != 0) {
            if ((j2 & 321) == 0) {
                i7 = 0;
            } else {
                ObservableInt observableInt3 = a0Var != null ? a0Var.R : null;
                R(0, observableInt3);
                if (observableInt3 != null) {
                    i7 = observableInt3.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & 322) != 0) {
                ObservableBoolean observableBoolean = a0Var != null ? a0Var.M : null;
                R(1, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                z3 = !z2;
            } else {
                z2 = false;
                z3 = false;
            }
            if ((j2 & 324) != 0) {
                j3 = 352;
                ObservableInt observableInt4 = a0Var != null ? a0Var.P : null;
                R(2, observableInt4);
                i3 = observableInt4 != null ? observableInt4.b : 0;
                if ((j2 & 328) != 0) {
                    if (a0Var != null) {
                        observableInt2 = a0Var.Q;
                    } else {
                        observableInt2 = null;
                    }
                    j4 = 336;
                    R(3, observableInt2);
                    i4 = observableInt2 != null ? observableInt2.b : 0;
                    if ((j2 & 320) != 0 || a0Var == null) {
                        wVar2 = null;
                    } else {
                        wVar2 = a0Var.m0;
                    }
                    if ((j2 & j4) == 0) {
                        i8 = 0;
                    } else {
                        if (a0Var != null) {
                            observableInt = a0Var.O;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i8 = observableInt.b;
                        } else {
                            i8 = 0;
                        }
                    }
                    if ((j2 & j3) != 0) {
                        if (a0Var != null) {
                            observableField = a0Var.N;
                        } else {
                            observableField = null;
                        }
                        R(5, observableField);
                        if (observableField != null) {
                            str2 = (String) observableField.e();
                        }
                    }
                    wVar = wVar2;
                    str = str2;
                    z = z3;
                    i5 = i7;
                    i2 = i8;
                } else {
                    j4 = 336;
                }
                if ((j2 & 320) != 0) {
                    wVar2 = null;
                } else {
                    wVar2 = null;
                }
                if ((j2 & j4) == 0) {
                    i8 = 0;
                } else {
                    if (a0Var != null) {
                        observableInt = a0Var.O;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    } else {
                        i8 = 0;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.N;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    }
                }
                wVar = wVar2;
                str = str2;
                z = z3;
                i5 = i7;
                i2 = i8;
            } else {
                j3 = 352;
            }
            if ((j2 & 328) != 0) {
                if (a0Var != null) {
                    observableInt2 = a0Var.Q;
                } else {
                    observableInt2 = null;
                }
                j4 = 336;
                R(3, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j2 & 320) != 0) {
                    wVar2 = null;
                } else {
                    wVar2 = null;
                }
                if ((j2 & j4) == 0) {
                    i8 = 0;
                } else {
                    if (a0Var != null) {
                        observableInt = a0Var.O;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    } else {
                        i8 = 0;
                    }
                }
                if ((j2 & j3) != 0) {
                    if (a0Var != null) {
                        observableField = a0Var.N;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    }
                }
                wVar = wVar2;
                str = str2;
                z = z3;
                i5 = i7;
                i2 = i8;
            } else {
                j4 = 336;
            }
            if ((j2 & 320) != 0) {
                wVar2 = null;
            } else {
                wVar2 = null;
            }
            if ((j2 & j4) == 0) {
                i8 = 0;
            } else {
                if (a0Var != null) {
                    observableInt = a0Var.O;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    i8 = observableInt.b;
                } else {
                    i8 = 0;
                }
            }
            if ((j2 & j3) != 0) {
                if (a0Var != null) {
                    observableField = a0Var.N;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                }
            }
            wVar = wVar2;
            str = str2;
            z = z3;
            i5 = i7;
            i2 = i8;
        } else {
            j3 = 352;
            j4 = 336;
            wVar = null;
            str = null;
            z = false;
            z2 = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        long j5 = j2 & 384;
        if (j5 != 0) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j5 != 0) {
                j2 |= zG ? FileUtils.ONE_KB : 512L;
            }
            AppCompatImageView appCompatImageView = this.w;
            if (zG) {
                resources = appCompatImageView.getResources();
                i6 = in.swiggy.android.commonsui.ui.g.dimen_14dp;
            } else {
                resources = appCompatImageView.getResources();
                i6 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
            }
            dimension = resources.getDimension(i6);
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j2 & 384) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.w, dimension);
        }
        if ((j2 & 320) != 0) {
            com.facebook.appevents.c.o0(this.w, wVar);
            com.facebook.appevents.c.o0(this.x, wVar);
        }
        if ((j2 & 322) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((256 & j2) != 0) {
            if (androidx.databinding.z.p >= 4) {
                AppCompatImageView appCompatImageView2 = this.w;
                appCompatImageView2.setContentDescription(appCompatImageView2.getResources().getString(in.swiggy.android.menu.h.share));
            }
            AppCompatImageView appCompatImageView3 = this.w;
            com.facebook.appevents.c.W(appCompatImageView3, appCompatImageView3.getResources().getString(in.swiggy.android.menu.h.share), this.w.getResources().getString(in.swiggy.android.menu.h.accessibility_role_button), null, null, null);
            in.swiggy.android.mxn.bindingadapters.w.l(this.x, true);
        }
        if ((j2 & 324) != 0) {
            com.facebook.appevents.c.l0(this.x, i3);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.k0(this.x, i2);
        }
        if ((j2 & 328) != 0) {
            in.swiggy.android.network.interceptors.v.B(this.x, i4);
        }
        if ((j2 & 321) != 0) {
            kotlin.jvm.internal.m.j0(this.x, i5);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str, 0, 0, null, null, null, null, null, null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 256L;
        }
        C();
    }
}
