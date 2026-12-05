package in.swiggy.android.menu.databinding;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends androidx.databinding.z {
    public final AppCompatImageView w;
    public final DlsIcon x;
    public in.swiggy.android.menu.header.d0 y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        this.w = appCompatImageView;
        this.x = dlsIcon;
        this.z = -1L;
        appCompatImageView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsIcon.setTag(null);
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
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 16;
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
            this.z |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.d0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.d0 d0Var) {
        this.y = d0Var;
        synchronized (this) {
            this.z |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:76:0x013d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0148  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        boolean z;
        int i3;
        in.swiggy.android.menu.header.b0 b0Var;
        boolean zBooleanValue;
        in.swiggy.android.menu.header.b0 b0Var2;
        int i4;
        Integer num;
        int i5;
        IconColor iconColor;
        boolean zBooleanValue2;
        int i6;
        int i7;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.menu.header.d0 d0Var = this.y;
        if ((255 & j2) != 0) {
            if ((j2 & 192) == 0 || d0Var == null) {
                j5 = 208;
                zBooleanValue2 = false;
                zBooleanValue = false;
                b0Var = null;
                b0Var2 = null;
            } else {
                b0Var = d0Var.p1;
                zBooleanValue2 = ((Boolean) d0Var.e1.getF87262a()).booleanValue();
                j5 = 208;
                zBooleanValue = ((Boolean) d0Var.c1.getF87262a()).booleanValue();
                b0Var2 = d0Var.g1;
            }
            if ((j2 & 197) != 0) {
                j6 = 232;
                if (d0Var != null) {
                    observableInt3 = d0Var.X;
                    observableInt4 = d0Var.Y;
                } else {
                    observableInt3 = null;
                    observableInt4 = null;
                }
                R(0, observableInt3);
                R(2, observableInt4);
                i6 = observableInt3 != null ? observableInt3.b : 0;
                i4 = observableInt4 != null ? observableInt4.b : 0;
                if ((j2 & 194) != 0) {
                    if (d0Var != null) {
                        observableField2 = d0Var.y;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 194;
                    R(1, observableField2);
                    num = observableField2 != null ? (Integer) observableField2.e() : null;
                    if ((j2 & j6) != 0) {
                        if (d0Var != null) {
                            observableInt = d0Var.V;
                            observableInt2 = d0Var.W;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        j4 = 197;
                        R(3, observableInt);
                        R(5, observableInt2);
                        if (observableInt != null) {
                            i5 = observableInt.b;
                        } else {
                            i5 = 0;
                        }
                        i7 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j2 & j5) != 0) {
                            if (d0Var != null) {
                                observableField = d0Var.A;
                            } else {
                                observableField = null;
                            }
                            R(4, observableField);
                            if (observableField != null) {
                                boolean z2 = zBooleanValue2;
                                i3 = i6;
                                z = z2;
                                iconColor = (IconColor) observableField.e();
                                i2 = i7;
                            }
                            if ((j2 & j3) != 0 && androidx.databinding.z.p >= 21) {
                                this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                            }
                            if ((j2 & 192) != 0) {
                                com.facebook.appevents.c.z0(this.w, zBooleanValue);
                                AppCompatImageView appCompatImageView = this.w;
                                Haptic haptic = Haptic.Weak;
                                androidx.transition.h.S(appCompatImageView, haptic, b0Var);
                                com.facebook.appevents.c.z0(this.x, z);
                                androidx.transition.h.S(this.x, haptic, b0Var2);
                            }
                            if ((j2 & j6) != 0) {
                                in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                            }
                            if ((j2 & j5) != 0) {
                                com.facebook.appevents.c.d0(this.x, iconColor);
                            }
                            if ((j2 & j4) != 0) {
                                in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                            }
                        }
                        boolean z3 = zBooleanValue2;
                        i3 = i6;
                        z = z3;
                        i2 = i7;
                    } else {
                        j4 = 197;
                        i5 = 0;
                    }
                    if ((j2 & j5) != 0) {
                        if (d0Var != null) {
                            observableField = d0Var.A;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            boolean z4 = zBooleanValue2;
                            i3 = i6;
                            z = z4;
                            iconColor = (IconColor) observableField.e();
                            i2 = i7;
                        }
                        if ((j2 & j3) != 0) {
                            this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                        }
                        if ((j2 & 192) != 0) {
                            com.facebook.appevents.c.z0(this.w, zBooleanValue);
                            AppCompatImageView appCompatImageView2 = this.w;
                            Haptic haptic2 = Haptic.Weak;
                            androidx.transition.h.S(appCompatImageView2, haptic2, b0Var);
                            com.facebook.appevents.c.z0(this.x, z);
                            androidx.transition.h.S(this.x, haptic2, b0Var2);
                        }
                        if ((j2 & j6) != 0) {
                            in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                        }
                        if ((j2 & j5) != 0) {
                            com.facebook.appevents.c.d0(this.x, iconColor);
                        }
                        if ((j2 & j4) != 0) {
                            in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                        }
                    }
                    boolean z5 = zBooleanValue2;
                    i3 = i6;
                    z = z5;
                    i2 = i7;
                } else {
                    j3 = 194;
                }
                if ((j2 & j6) != 0) {
                    if (d0Var != null) {
                        observableInt = d0Var.V;
                        observableInt2 = d0Var.W;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    j4 = 197;
                    R(3, observableInt);
                    R(5, observableInt2);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (d0Var != null) {
                            observableField = d0Var.A;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            boolean z6 = zBooleanValue2;
                            i3 = i6;
                            z = z6;
                            iconColor = (IconColor) observableField.e();
                            i2 = i7;
                        }
                        if ((j2 & j3) != 0) {
                            this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                        }
                        if ((j2 & 192) != 0) {
                            com.facebook.appevents.c.z0(this.w, zBooleanValue);
                            AppCompatImageView appCompatImageView3 = this.w;
                            Haptic haptic3 = Haptic.Weak;
                            androidx.transition.h.S(appCompatImageView3, haptic3, b0Var);
                            com.facebook.appevents.c.z0(this.x, z);
                            androidx.transition.h.S(this.x, haptic3, b0Var2);
                        }
                        if ((j2 & j6) != 0) {
                            in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                        }
                        if ((j2 & j5) != 0) {
                            com.facebook.appevents.c.d0(this.x, iconColor);
                        }
                        if ((j2 & j4) != 0) {
                            in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                        }
                    }
                    boolean z7 = zBooleanValue2;
                    i3 = i6;
                    z = z7;
                    i2 = i7;
                } else {
                    j4 = 197;
                    i5 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (d0Var != null) {
                        observableField = d0Var.A;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        boolean z8 = zBooleanValue2;
                        i3 = i6;
                        z = z8;
                        iconColor = (IconColor) observableField.e();
                        i2 = i7;
                    }
                    if ((j2 & j3) != 0) {
                        this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                    }
                    if ((j2 & 192) != 0) {
                        com.facebook.appevents.c.z0(this.w, zBooleanValue);
                        AppCompatImageView appCompatImageView4 = this.w;
                        Haptic haptic4 = Haptic.Weak;
                        androidx.transition.h.S(appCompatImageView4, haptic4, b0Var);
                        com.facebook.appevents.c.z0(this.x, z);
                        androidx.transition.h.S(this.x, haptic4, b0Var2);
                    }
                    if ((j2 & j6) != 0) {
                        in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                    }
                    if ((j2 & j5) != 0) {
                        com.facebook.appevents.c.d0(this.x, iconColor);
                    }
                    if ((j2 & j4) != 0) {
                        in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                    }
                }
                boolean z9 = zBooleanValue2;
                i3 = i6;
                z = z9;
                i2 = i7;
            } else {
                j6 = 232;
                i6 = 0;
            }
            if ((j2 & 194) != 0) {
                if (d0Var != null) {
                    observableField2 = d0Var.y;
                } else {
                    observableField2 = null;
                }
                j3 = 194;
                R(1, observableField2);
                if (observableField2 != null) {
                }
                if ((j2 & j6) != 0) {
                    if (d0Var != null) {
                        observableInt = d0Var.V;
                        observableInt2 = d0Var.W;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    j4 = 197;
                    R(3, observableInt);
                    R(5, observableInt2);
                    if (observableInt != null) {
                        i5 = observableInt.b;
                    } else {
                        i5 = 0;
                    }
                    if (observableInt2 != null) {
                    }
                    if ((j2 & j5) != 0) {
                        if (d0Var != null) {
                            observableField = d0Var.A;
                        } else {
                            observableField = null;
                        }
                        R(4, observableField);
                        if (observableField != null) {
                            boolean z10 = zBooleanValue2;
                            i3 = i6;
                            z = z10;
                            iconColor = (IconColor) observableField.e();
                            i2 = i7;
                        }
                        if ((j2 & j3) != 0) {
                            this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                        }
                        if ((j2 & 192) != 0) {
                            com.facebook.appevents.c.z0(this.w, zBooleanValue);
                            AppCompatImageView appCompatImageView5 = this.w;
                            Haptic haptic5 = Haptic.Weak;
                            androidx.transition.h.S(appCompatImageView5, haptic5, b0Var);
                            com.facebook.appevents.c.z0(this.x, z);
                            androidx.transition.h.S(this.x, haptic5, b0Var2);
                        }
                        if ((j2 & j6) != 0) {
                            in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                        }
                        if ((j2 & j5) != 0) {
                            com.facebook.appevents.c.d0(this.x, iconColor);
                        }
                        if ((j2 & j4) != 0) {
                            in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                        }
                    }
                    boolean z11 = zBooleanValue2;
                    i3 = i6;
                    z = z11;
                    i2 = i7;
                } else {
                    j4 = 197;
                    i5 = 0;
                }
                if ((j2 & j5) != 0) {
                    if (d0Var != null) {
                        observableField = d0Var.A;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        boolean z12 = zBooleanValue2;
                        i3 = i6;
                        z = z12;
                        iconColor = (IconColor) observableField.e();
                        i2 = i7;
                    }
                    if ((j2 & j3) != 0) {
                        this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                    }
                    if ((j2 & 192) != 0) {
                        com.facebook.appevents.c.z0(this.w, zBooleanValue);
                        AppCompatImageView appCompatImageView6 = this.w;
                        Haptic haptic6 = Haptic.Weak;
                        androidx.transition.h.S(appCompatImageView6, haptic6, b0Var);
                        com.facebook.appevents.c.z0(this.x, z);
                        androidx.transition.h.S(this.x, haptic6, b0Var2);
                    }
                    if ((j2 & j6) != 0) {
                        in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                    }
                    if ((j2 & j5) != 0) {
                        com.facebook.appevents.c.d0(this.x, iconColor);
                    }
                    if ((j2 & j4) != 0) {
                        in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                    }
                }
                boolean z13 = zBooleanValue2;
                i3 = i6;
                z = z13;
                i2 = i7;
            } else {
                j3 = 194;
            }
            if ((j2 & j6) != 0) {
                if (d0Var != null) {
                    observableInt = d0Var.V;
                    observableInt2 = d0Var.W;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                j4 = 197;
                R(3, observableInt);
                R(5, observableInt2);
                if (observableInt != null) {
                    i5 = observableInt.b;
                } else {
                    i5 = 0;
                }
                if (observableInt2 != null) {
                }
                if ((j2 & j5) != 0) {
                    if (d0Var != null) {
                        observableField = d0Var.A;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        boolean z14 = zBooleanValue2;
                        i3 = i6;
                        z = z14;
                        iconColor = (IconColor) observableField.e();
                        i2 = i7;
                    }
                    if ((j2 & j3) != 0) {
                        this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                    }
                    if ((j2 & 192) != 0) {
                        com.facebook.appevents.c.z0(this.w, zBooleanValue);
                        AppCompatImageView appCompatImageView7 = this.w;
                        Haptic haptic7 = Haptic.Weak;
                        androidx.transition.h.S(appCompatImageView7, haptic7, b0Var);
                        com.facebook.appevents.c.z0(this.x, z);
                        androidx.transition.h.S(this.x, haptic7, b0Var2);
                    }
                    if ((j2 & j6) != 0) {
                        in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                    }
                    if ((j2 & j5) != 0) {
                        com.facebook.appevents.c.d0(this.x, iconColor);
                    }
                    if ((j2 & j4) != 0) {
                        in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                    }
                }
                boolean z15 = zBooleanValue2;
                i3 = i6;
                z = z15;
                i2 = i7;
            } else {
                j4 = 197;
                i5 = 0;
            }
            if ((j2 & j5) != 0) {
                if (d0Var != null) {
                    observableField = d0Var.A;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    boolean z16 = zBooleanValue2;
                    i3 = i6;
                    z = z16;
                    iconColor = (IconColor) observableField.e();
                    i2 = i7;
                }
                if ((j2 & j3) != 0) {
                    this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
                }
                if ((j2 & 192) != 0) {
                    com.facebook.appevents.c.z0(this.w, zBooleanValue);
                    AppCompatImageView appCompatImageView8 = this.w;
                    Haptic haptic8 = Haptic.Weak;
                    androidx.transition.h.S(appCompatImageView8, haptic8, b0Var);
                    com.facebook.appevents.c.z0(this.x, z);
                    androidx.transition.h.S(this.x, haptic8, b0Var2);
                }
                if ((j2 & j6) != 0) {
                    in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
                }
                if ((j2 & j5) != 0) {
                    com.facebook.appevents.c.d0(this.x, iconColor);
                }
                if ((j2 & j4) != 0) {
                    in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
                }
            }
            boolean z17 = zBooleanValue2;
            i3 = i6;
            z = z17;
            i2 = i7;
        } else {
            j3 = 194;
            j4 = 197;
            j5 = 208;
            j6 = 232;
            i2 = 0;
            z = false;
            i3 = 0;
            b0Var = null;
            zBooleanValue = false;
            b0Var2 = null;
            i4 = 0;
            num = null;
            i5 = 0;
        }
        iconColor = null;
        if ((j2 & j3) != 0) {
            this.w.setImageTintList(ColorStateList.valueOf(num.intValue()));
        }
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.z0(this.w, zBooleanValue);
            AppCompatImageView appCompatImageView9 = this.w;
            Haptic haptic9 = Haptic.Weak;
            androidx.transition.h.S(appCompatImageView9, haptic9, b0Var);
            com.facebook.appevents.c.z0(this.x, z);
            androidx.transition.h.S(this.x, haptic9, b0Var2);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.menu.adapter.h.h(this.w, i5, i2);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.d0(this.x, iconColor);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.menu.adapter.h.h(this.x, i3, i4);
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
            this.z = 128L;
        }
        C();
    }
}
