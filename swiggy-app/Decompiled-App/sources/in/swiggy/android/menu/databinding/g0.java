package in.swiggy.android.menu.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.menu.header.o0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final View w;
    public final DlsTextView x;
    public o0 y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menu.e.divider, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, B);
        View view2 = (View) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = view2;
        this.x = dlsTextView;
        this.A = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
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
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((o0) obj);
        return true;
    }

    public final void Z(o0 o0Var) {
        this.y = o0Var;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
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
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        o0 o0Var = this.y;
        long j4 = 63 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            long j5 = j2 & 52;
            j3 = 56;
            if (j5 != 0) {
                str = o0Var != null ? o0Var.f55962h : null;
                boolean zIsEmpty = str != null ? str.isEmpty() : false;
                z = !zIsEmpty;
                if (j5 != 0) {
                    j2 = !zIsEmpty ? j2 | 512 : j2 | 256;
                }
            } else {
                z = false;
                str = null;
            }
            if ((j2 & 49) == 0) {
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
            if ((j2 & 50) == 0) {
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
            long j6 = j2 & 56;
            if (j6 != 0) {
                ObservableInt observableInt = o0Var != null ? o0Var.t : null;
                R(3, observableInt);
                boolean z3 = (observableInt != null ? observableInt.b : 0) != 8;
                if (j6 != 0) {
                    j2 |= z3 ? 128L : 64L;
                }
                ConstraintLayout constraintLayout = this.z;
                if (z3) {
                    resources = constraintLayout.getResources();
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                } else {
                    resources = constraintLayout.getResources();
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                }
                dimension = resources.getDimension(i2);
            }
            f2 = dimension;
        } else {
            j3 = 56;
            f2 = 0.0f;
            textColor = null;
            str = null;
            textStyle = null;
            z = false;
        }
        if ((512 & j2) != 0) {
            in.swiggy.grouporder.a aVar = o0Var != null ? o0Var.f55961g : null;
            ObservableBoolean observableBoolean = aVar != null ? aVar.b : null;
            R(2, observableBoolean);
            z2 = !(observableBoolean != null ? observableBoolean.b : false);
        } else {
            z2 = false;
        }
        long j7 = j2 & 52;
        if (j7 != 0) {
            if (!z) {
                z2 = false;
            }
            if (j7 != 0) {
                j2 = z2 ? j2 | 2048 : j2 | FileUtils.ONE_KB;
            }
        } else {
            z2 = false;
        }
        long j8 = j2 & 52;
        boolean z4 = (j8 == 0 || !z2) ? false : ((j2 & 2048) == 0 || o0Var == null) ? false : o0Var.f55966l;
        if ((j2 & j3) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.z, f2);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.z, z4);
        }
        if ((48 & j2) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 49) != 0) {
            com.facebook.appevents.c.e0(this.x, textColor);
        }
        if ((j2 & 50) != 0) {
            this.x.setTextStyle(textStyle);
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
            this.A = 32L;
        }
        C();
    }
}
