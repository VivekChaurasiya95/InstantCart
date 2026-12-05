package in.swiggy.android.mxn.databinding;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z C;
    public final View A;
    public long B;
    public in.swiggy.android.mxn.grid.viewmodels.n w;
    public final f0 x;
    public final LinearLayoutCompat y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        C = zVar;
        zVar.Q(0, new String[]{"grid_image_item"}, new int[]{3}, new int[]{in.swiggy.android.mxn.l.grid_image_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, C, null);
        this.B = -1L;
        f0 f0Var = (f0) objArrX[3];
        this.x = f0Var;
        if (f0Var != null) {
            f0Var.f10148k = this;
        }
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[0];
        this.y = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.z = dlsTextView;
        dlsTextView.setTag(null);
        View view2 = (View) objArrX[2];
        this.A = view2;
        view2.setTag(null);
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
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.w = (in.swiggy.android.mxn.grid.viewmodels.n) obj;
        synchronized (this) {
            this.B |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c4  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        TextColor textColor;
        String str;
        LabelFont labelFont;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        int i9;
        boolean z3;
        int i10;
        boolean z4;
        int i11;
        boolean z5;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.n nVar = this.w;
        String str2 = null;
        if ((63 & j2) != 0) {
            if ((j2 & 48) == 0 || nVar == null) {
                j5 = 56;
                j6 = 52;
                j7 = 50;
                j8 = 49;
                i4 = 0;
                i5 = 0;
                i10 = 0;
                i6 = 0;
                i7 = 0;
                z2 = false;
                i8 = 0;
                i9 = 0;
                textColor = null;
                labelFont = null;
            } else {
                i4 = nVar.o;
                i5 = nVar.m2;
                j5 = 56;
                textColor = nVar.o2;
                i10 = nVar.r2;
                j6 = 52;
                i6 = nVar.s2;
                i7 = nVar.p2;
                j7 = 50;
                labelFont = nVar.t2;
                z2 = nVar.v2;
                j8 = 49;
                i8 = nVar.u2;
                i9 = nVar.q2;
            }
            if ((j2 & j8) != 0) {
                j4 = 48;
                ObservableBoolean observableBoolean2 = nVar != null ? nVar.l2 : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                }
                if ((j2 & j7) != 0) {
                    if (nVar != null) {
                        observableBoolean = nVar.V1;
                    } else {
                        observableBoolean = null;
                    }
                    j3 = j2;
                    R(1, observableBoolean);
                    z4 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j3 & j6) == 0) {
                        i11 = 0;
                    } else {
                        if (nVar != null) {
                            observableInt = nVar.w2;
                        } else {
                            observableInt = null;
                        }
                        R(2, observableInt);
                        if (observableInt != null) {
                            i11 = observableInt.b;
                        } else {
                            i11 = 0;
                        }
                    }
                    if ((j3 & j5) != 0) {
                        if (nVar != null) {
                            observableField = nVar.n2;
                        } else {
                            observableField = null;
                        }
                        z5 = z4;
                        R(3, observableField);
                        if (observableField != null) {
                            str2 = (String) observableField.e();
                        }
                    } else {
                        z5 = z4;
                    }
                    i2 = i11;
                    i3 = i10;
                    str = str2;
                    z = z5;
                } else {
                    j3 = j2;
                }
                if ((j3 & j6) == 0) {
                    i11 = 0;
                } else {
                    if (nVar != null) {
                        observableInt = nVar.w2;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                        i11 = observableInt.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (nVar != null) {
                        observableField = nVar.n2;
                    } else {
                        observableField = null;
                    }
                    z5 = z4;
                    R(3, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    }
                } else {
                    z5 = z4;
                }
                i2 = i11;
                i3 = i10;
                str = str2;
                z = z5;
            } else {
                j4 = 48;
            }
            z3 = false;
            if ((j2 & j7) != 0) {
                if (nVar != null) {
                    observableBoolean = nVar.V1;
                } else {
                    observableBoolean = null;
                }
                j3 = j2;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j3 & j6) == 0) {
                    i11 = 0;
                } else {
                    if (nVar != null) {
                        observableInt = nVar.w2;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    if (observableInt != null) {
                        i11 = observableInt.b;
                    } else {
                        i11 = 0;
                    }
                }
                if ((j3 & j5) != 0) {
                    if (nVar != null) {
                        observableField = nVar.n2;
                    } else {
                        observableField = null;
                    }
                    z5 = z4;
                    R(3, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    }
                } else {
                    z5 = z4;
                }
                i2 = i11;
                i3 = i10;
                str = str2;
                z = z5;
            } else {
                j3 = j2;
            }
            if ((j3 & j6) == 0) {
                i11 = 0;
            } else {
                if (nVar != null) {
                    observableInt = nVar.w2;
                } else {
                    observableInt = null;
                }
                R(2, observableInt);
                if (observableInt != null) {
                    i11 = observableInt.b;
                } else {
                    i11 = 0;
                }
            }
            if ((j3 & j5) != 0) {
                if (nVar != null) {
                    observableField = nVar.n2;
                } else {
                    observableField = null;
                }
                z5 = z4;
                R(3, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                }
            } else {
                z5 = z4;
            }
            i2 = i11;
            i3 = i10;
            str = str2;
            z = z5;
        } else {
            j3 = j2;
            j4 = 48;
            j5 = 56;
            j6 = 52;
            j7 = 50;
            j8 = 49;
            textColor = null;
            str = null;
            labelFont = null;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            z2 = false;
            i8 = 0;
            i9 = 0;
            z3 = false;
        }
        if ((j3 & j4) != 0) {
            boolean z6 = z2;
            this.x.Z(nVar);
            kotlin.jvm.internal.m.i0(this.z, i3);
            kotlin.jvm.internal.m.j0(this.z, i7);
            kotlin.jvm.internal.m.f0(this.z, i6);
            kotlin.jvm.internal.m.e0(this.z, i9);
            this.z.setMaxLines(i8);
            in.swiggy.android.mvvm.bindingadapters.b.l0(this.z, labelFont);
            this.z.setMaxWidth(i5);
            this.z.setTextColor(textColor);
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.A, i4);
            View view = this.A;
            int i12 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            view.getClass();
            int i13 = z6 ? in.swiggy.android.dls.f.colorPrimary : in.swiggy.android.dls.f.colorPrimarySub;
            Resources.Theme theme = view.getContext().getTheme();
            theme.getClass();
            view.setBackgroundTintList(ColorStateList.valueOf(view.getContext().getColor(kotlin.jvm.internal.m.O(theme, i13))));
        }
        if ((j3 & j7) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.h(this.y, z);
        }
        if ((j3 & j5) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j3 & j8) != 0) {
            com.facebook.appevents.c.z0(this.z, z3);
        }
        if ((j3 & j6) != 0) {
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 32L;
        }
        this.x.t();
        C();
    }
}
