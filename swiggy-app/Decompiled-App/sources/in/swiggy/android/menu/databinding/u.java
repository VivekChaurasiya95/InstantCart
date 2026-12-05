package in.swiggy.android.menu.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.menu.header.o0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public static final SparseIntArray E;
    public o0 A;
    public in.swiggy.android.menu.header.t B;
    public long C;
    public final View w;
    public final e0 x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        D = zVar;
        zVar.Q(0, new String[]{"menu_nearest_outlet_banner"}, new int[]{2}, new int[]{in.swiggy.android.menu.f.menu_nearest_outlet_banner});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.divider, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, D, E);
        View view2 = (View) objArrX[3];
        e0 e0Var = (e0) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = view2;
        this.x = e0Var;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.C = -1L;
        if (e0Var != null) {
            e0Var.f10148k = this;
        }
        constraintLayout.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 16;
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
            this.C |= 32;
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
        if (225 == i2) {
            a0((o0) obj);
            return true;
        }
        if (222 != i2) {
            return false;
        }
        Z((in.swiggy.android.menu.header.t) obj);
        return true;
    }

    public final void Z(in.swiggy.android.menu.header.t tVar) {
        this.B = tVar;
        synchronized (this) {
            this.C |= 128;
        }
        c(222);
        C();
    }

    public final void a0(o0 o0Var) {
        this.A = o0Var;
        synchronized (this) {
            this.C |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        TextColor textColor;
        String str;
        TextStyle textStyle;
        boolean z;
        boolean z2;
        boolean z3;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        o0 o0Var = this.A;
        in.swiggy.android.menu.header.t tVar = this.B;
        long j4 = 359 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            long j5 = j2 & 324;
            j3 = 352;
            if (j5 != 0) {
                str = o0Var != null ? o0Var.f55962h : null;
                boolean zIsEmpty = str != null ? str.isEmpty() : false;
                z = !zIsEmpty;
                if (j5 != 0) {
                    j2 = !zIsEmpty ? j2 | 4096 : j2 | 2048;
                }
            } else {
                z = false;
                str = null;
            }
            if ((j2 & 321) == 0) {
                textColor = null;
            } else {
                ObservableField observableField = o0Var != null ? o0Var.n : null;
                R(0, observableField);
                if (observableField != null) {
                    textColor = (TextColor) observableField.e();
                } else {
                    textColor = null;
                }
            }
            if ((j2 & 322) == 0) {
                textStyle = null;
            } else {
                ObservableField observableField2 = o0Var != null ? o0Var.o : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    textStyle = (TextStyle) observableField2.e();
                } else {
                    textStyle = null;
                }
            }
            long j6 = j2 & 352;
            if (j6 != 0) {
                ObservableInt observableInt = o0Var != null ? o0Var.t : null;
                R(5, observableInt);
                boolean z4 = (observableInt != null ? observableInt.b : 0) != 8;
                if (j6 != 0) {
                    j2 |= z4 ? FileUtils.ONE_KB : 512L;
                }
                ConstraintLayout constraintLayout = this.y;
                if (z4) {
                    resources = constraintLayout.getResources();
                    i2 = in.swiggy.android.mxn.i.dimen_32dp;
                } else {
                    resources = constraintLayout.getResources();
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                }
                dimension = resources.getDimension(i2);
            }
            f2 = dimension;
        } else {
            j3 = 352;
            f2 = 0.0f;
            textColor = null;
            str = null;
            textStyle = null;
            z = false;
        }
        long j7 = j2 & 400;
        if (j7 == 0) {
            z2 = false;
        } else {
            ObservableBoolean observableBoolean = tVar != null ? tVar.I : null;
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            } else {
                z2 = false;
            }
        }
        if ((4096 & j2) != 0) {
            in.swiggy.grouporder.a aVar = o0Var != null ? o0Var.f55961g : null;
            ObservableBoolean observableBoolean2 = aVar != null ? aVar.b : null;
            R(2, observableBoolean2);
            z3 = !(observableBoolean2 != null ? observableBoolean2.b : false);
        } else {
            z3 = false;
        }
        long j8 = j2 & 324;
        if (j8 == 0 || !z) {
            z3 = false;
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z2);
        }
        if ((384 & j2) != 0) {
            this.x.c0(tVar);
        }
        if ((256 & j2) != 0) {
            this.x.Z(Boolean.FALSE);
            this.x.a0(Boolean.TRUE);
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.y, f2);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.y, z3);
        }
        if ((320 & j2) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & 321) != 0) {
            com.facebook.appevents.c.e0(this.z, textColor);
        }
        if ((j2 & 322) != 0) {
            this.z.setTextStyle(textStyle);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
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
            this.C = 256L;
        }
        this.x.t();
        C();
    }
}
