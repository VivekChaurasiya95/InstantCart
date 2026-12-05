package in.swiggy.android.menu.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends androidx.databinding.z {
    public final ConstraintLayout A;
    public long B;
    public final ImageView w;
    public final DlsIcon x;
    public final DlsTextView y;
    public in.swiggy.android.menu.header.h0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
        ImageView imageView = (ImageView) objArrX[1];
        DlsIcon dlsIcon = (DlsIcon) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = dlsIcon;
        this.y = dlsTextView;
        this.B = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView.setTag(null);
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
                this.B |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 16;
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
            this.B |= 32;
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
        this.z = h0Var;
        synchronized (this) {
            this.B |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        TextColor textColor;
        IconColor iconColor;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        long j5;
        boolean z3;
        ObservableBoolean observableBoolean;
        boolean z4;
        ObservableInt observableInt;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.menu.header.h0 h0Var = this.z;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt2 = h0Var != null ? h0Var.m2 : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                } else {
                    i2 = 0;
                }
            }
            long j6 = j2 & 210;
            if (j6 != 0) {
                ObservableBoolean observableBoolean2 = h0Var != null ? h0Var.p2 : null;
                R(1, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j6 != 0) {
                    j2 = z ? j2 | 512 : j2 | 256;
                }
            } else {
                z = false;
            }
            if ((j2 & 196) != 0) {
                ObservableField observableField2 = h0Var != null ? h0Var.n2 : null;
                j4 = 224;
                R(2, observableField2);
                if (observableField2 != null) {
                    textColor = (TextColor) observableField2.e();
                }
                if ((j2 & 200) == 0) {
                    iconColor = null;
                } else {
                    if (h0Var != null) {
                        observableField = h0Var.o2;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        iconColor = (IconColor) observableField.e();
                    } else {
                        iconColor = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (h0Var != null) {
                        observableInt = h0Var.Y1;
                    } else {
                        observableInt = null;
                    }
                    j3 = 200;
                    R(5, observableInt);
                    i3 = observableInt != null ? observableInt.b : 0;
                    if ((j2 & 512) != 0) {
                        if (h0Var != null) {
                            observableBoolean = h0Var.X1;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z4 = observableBoolean.b;
                        } else {
                            z4 = false;
                        }
                        z2 = !z4;
                    } else {
                        z2 = false;
                    }
                    j5 = j2 & 210;
                    if (j5 == 0 && z) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    if ((j2 & j4) != 0) {
                        in.swiggy.android.network.interceptors.v.A(this.A, i3);
                    }
                    if ((j2 & 193) != 0) {
                        this.w.setImageResource(i2);
                    }
                    if (j5 != 0) {
                        com.facebook.appevents.c.z0(this.w, z3);
                        com.facebook.appevents.c.z0(this.x, z3);
                        com.facebook.appevents.c.z0(this.y, z3);
                    }
                    if ((j2 & j3) != 0) {
                        com.facebook.appevents.c.d0(this.x, iconColor);
                    }
                    if ((j2 & 196) != 0) {
                        in.swiggy.android.commonsui.bindingadapters.u.n(this.y, textColor);
                    }
                }
                j3 = 200;
            } else {
                j4 = 224;
            }
            textColor = null;
            if ((j2 & 200) == 0) {
                iconColor = null;
            } else {
                if (h0Var != null) {
                    observableField = h0Var.o2;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    iconColor = (IconColor) observableField.e();
                } else {
                    iconColor = null;
                }
            }
            if ((j2 & j4) != 0) {
                if (h0Var != null) {
                    observableInt = h0Var.Y1;
                } else {
                    observableInt = null;
                }
                j3 = 200;
                R(5, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 512) != 0) {
                    if (h0Var != null) {
                        observableBoolean = h0Var.X1;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    z2 = !z4;
                } else {
                    z2 = false;
                }
                j5 = j2 & 210;
                if (j5 == 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if ((j2 & j4) != 0) {
                    in.swiggy.android.network.interceptors.v.A(this.A, i3);
                }
                if ((j2 & 193) != 0) {
                    this.w.setImageResource(i2);
                }
                if (j5 != 0) {
                    com.facebook.appevents.c.z0(this.w, z3);
                    com.facebook.appevents.c.z0(this.x, z3);
                    com.facebook.appevents.c.z0(this.y, z3);
                }
                if ((j2 & j3) != 0) {
                    com.facebook.appevents.c.d0(this.x, iconColor);
                }
                if ((j2 & 196) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.n(this.y, textColor);
                }
            }
            j3 = 200;
        } else {
            j3 = 200;
            j4 = 224;
            textColor = null;
            iconColor = null;
            z = false;
            i2 = 0;
        }
        if ((j2 & 512) != 0) {
            if (h0Var != null) {
                observableBoolean = h0Var.X1;
            } else {
                observableBoolean = null;
            }
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z4 = observableBoolean.b;
            } else {
                z4 = false;
            }
            z2 = !z4;
        } else {
            z2 = false;
        }
        j5 = j2 & 210;
        if (j5 == 0) {
            z3 = false;
        } else {
            z3 = false;
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.A, i3);
        }
        if ((j2 & 193) != 0) {
            this.w.setImageResource(i2);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0(this.w, z3);
            com.facebook.appevents.c.z0(this.x, z3);
            com.facebook.appevents.c.z0(this.y, z3);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.d0(this.x, iconColor);
        }
        if ((j2 & 196) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.y, textColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 128L;
        }
        C();
    }
}
