package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonapp.databinding.d5;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public static final SparseIntArray F;
    public final DlsTextView A;
    public in.swiggy.android.irctc.fragment.d B;
    public g0 C;
    public long D;
    public final View w;
    public final d5 x;
    public final IconTextView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        E = zVar;
        zVar.Q(4, new String[]{"layout_search_bar_item"}, new int[]{5}, new int[]{in.swiggy.android.commonapp.i.layout_search_bar_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.header_shadow, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, E, F);
        CardView cardView = (CardView) objArrX[4];
        View view2 = (View) objArrX[6];
        d5 d5Var = (d5) objArrX[5];
        IconTextView iconTextView = (IconTextView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = view2;
        this.x = d5Var;
        this.y = iconTextView;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.D = -1L;
        cardView.setTag(null);
        if (d5Var != null) {
            d5Var.f10148k = this;
        }
        ((LinearLayout) objArrX[0]).setTag(null);
        iconTextView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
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
            this.D |= 16;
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
        Z((in.swiggy.android.irctc.fragment.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.irctc.fragment.d dVar) {
        R(1, dVar);
        this.B = dVar;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0145  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:107:0x0158  */
    /* JADX WARN: Code duplicated, block: B:110:0x0169  */
    /* JADX WARN: Code duplicated, block: B:113:0x0192  */
    /* JADX WARN: Code duplicated, block: B:116:0x019d  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:78:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x010e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0118  */
    /* JADX WARN: Code duplicated, block: B:84:0x011f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0129  */
    /* JADX WARN: Code duplicated, block: B:91:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138  */
    /* JADX WARN: Code duplicated, block: B:98:0x013b A[PHI: r2
  0x013b: PHI (r2v4 long) = (r2v3 long), (r2v11 long) binds: [B:86:0x0124, B:95:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        int i2;
        in.swiggy.android.discovery.viewmodels.n nVarE8;
        boolean z;
        g0 g0Var;
        ObservableField observableField;
        String str;
        boolean z2;
        String str2;
        String string;
        long j4;
        int i3;
        long j5;
        long j6;
        ObservableField observableField2;
        boolean zIsEmpty;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.irctc.fragment.d dVar = this.B;
        long j7 = 55 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            ObservableBoolean observableBoolean = dVar != null ? dVar.R7 : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if ((j2 & 39) != 0) {
                j2 = z ? j2 | 128 : j2 | 64;
            }
            if ((j2 & 51) != 0) {
                j2 = z ? j2 | 512 : j2 | 256;
            }
            if ((j2 & 35) != 0) {
                j2 |= z ? 34816L : 17408L;
            }
            if ((j2 & 35) != 0) {
                dimension = this.A.getResources().getDimension(z ? in.swiggy.android.q.dimen_12dp : in.swiggy.android.q.dimen_0dp);
                i2 = z ? 8388611 : 17;
            } else {
                i2 = 0;
            }
            if ((j2 & 34) == 0 || dVar == null) {
                j3 = 38;
                nVarE8 = null;
                g0Var = null;
            } else {
                nVarE8 = dVar.e8();
                j3 = 38;
                g0Var = this.C;
                if (g0Var == null) {
                    g0Var = new g0(1);
                    this.C = g0Var;
                }
                g0Var.b = dVar;
            }
            if ((j2 & j3) != 0) {
                observableField = dVar != null ? dVar.a8 : null;
                R(2, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                    f2 = dimension;
                } else {
                    f2 = dimension;
                    str = null;
                }
            } else {
                f2 = dimension;
            }
            if ((j2 & 128) != 0) {
                if (dVar != null) {
                    observableField = dVar.a8;
                }
                R(2, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
                if (str != null) {
                    zIsEmpty = str.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z2 = !zIsEmpty;
            } else {
                z2 = false;
            }
            str2 = str;
            if ((512 & j2) == 0) {
                string = null;
            } else {
                if (dVar != null) {
                    observableField2 = dVar.Z7;
                } else {
                    observableField2 = null;
                }
                R(4, observableField2);
                if (observableField2 != null) {
                    string = (String) observableField2.e();
                } else {
                    string = null;
                }
            }
            j4 = j2 & 39;
            if (j4 == 0) {
                i3 = 0;
            } else {
                if (!z) {
                    z2 = false;
                }
                if (j4 != 0) {
                    if (z2) {
                        j6 = 8192;
                    } else {
                        j6 = 4096;
                    }
                    j2 |= j6;
                }
                if (z2) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            j5 = j2 & 51;
            if (j5 != 0) {
                string = null;
            } else if (!z) {
                string = this.A.getResources().getString(in.swiggy.android.w.food_on_train);
            }
            if ((34 & j2) != 0) {
                this.x.Z(nVarE8);
                com.facebook.appevents.c.o0(this.y, g0Var);
            }
            if ((32 & j2) != 0) {
                IconTextView iconTextView = this.y;
                com.facebook.appevents.c.W(iconTextView, iconTextView.getResources().getString(in.swiggy.android.w.home_back_button_content_description), this.y.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
            }
            if ((j2 & j3) != 0) {
                com.bumptech.glide.d.y0(this.z, str2);
            }
            if ((j2 & 39) != 0) {
                kotlin.jvm.internal.m.d(this.z, i3);
            }
            if ((j2 & 35) != 0) {
                kotlin.jvm.internal.m.i0(this.A, f2);
                this.A.setGravity(i2);
            }
            if (j5 != 0) {
                com.bumptech.glide.d.y0(this.A, string);
            }
            this.x.h();
        }
        j3 = 38;
        f2 = 0.0f;
        i2 = 0;
        nVarE8 = null;
        z = false;
        g0Var = null;
        observableField = null;
        str = null;
        if ((j2 & 128) != 0) {
            if (dVar != null) {
                observableField = dVar.a8;
            }
            R(2, observableField);
            if (observableField != null) {
                str = (String) observableField.e();
            }
            if (str != null) {
                zIsEmpty = str.isEmpty();
            } else {
                zIsEmpty = false;
            }
            z2 = !zIsEmpty;
        } else {
            z2 = false;
        }
        str2 = str;
        if ((512 & j2) == 0) {
            string = null;
        } else {
            if (dVar != null) {
                observableField2 = dVar.Z7;
            } else {
                observableField2 = null;
            }
            R(4, observableField2);
            if (observableField2 != null) {
                string = (String) observableField2.e();
            } else {
                string = null;
            }
        }
        j4 = j2 & 39;
        if (j4 == 0) {
            i3 = 0;
        } else {
            if (!z) {
                z2 = false;
            }
            if (j4 != 0) {
                if (z2) {
                    j6 = 8192;
                } else {
                    j6 = 4096;
                }
                j2 |= j6;
            }
            if (z2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
        }
        j5 = j2 & 51;
        if (j5 != 0) {
            string = null;
        } else if (!z) {
            string = this.A.getResources().getString(in.swiggy.android.w.food_on_train);
        }
        if ((34 & j2) != 0) {
            this.x.Z(nVarE8);
            com.facebook.appevents.c.o0(this.y, g0Var);
        }
        if ((32 & j2) != 0) {
            IconTextView iconTextView2 = this.y;
            com.facebook.appevents.c.W(iconTextView2, iconTextView2.getResources().getString(in.swiggy.android.w.home_back_button_content_description), this.y.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j2 & 39) != 0) {
            kotlin.jvm.internal.m.d(this.z, i3);
        }
        if ((j2 & 35) != 0) {
            kotlin.jvm.internal.m.i0(this.A, f2);
            this.A.setGravity(i2);
        }
        if (j5 != 0) {
            com.bumptech.glide.d.y0(this.A, string);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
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
            this.D = 32L;
        }
        this.x.t();
        C();
    }
}
