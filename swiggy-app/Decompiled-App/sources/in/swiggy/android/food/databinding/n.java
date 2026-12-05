package in.swiggy.android.food.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.pageviewmodels.y;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public final NormalButton C;
    public in.swiggy.android.commonapp.databinding.k D;
    public long E;
    public final FrameLayout w;
    public in.swiggy.android.viewmodelfactoryutils.f x;
    public y y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.food.d.error_image, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, F);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = frameLayout;
        this.E = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.z = linearLayout;
        linearLayout.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.A = dlsTextView;
        dlsTextView.setTag(null);
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.B = dlsTextView2;
        dlsTextView2.setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[4];
        this.C = normalButton;
        normalButton.setTag(null);
        frameLayout.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.E |= 4;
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
                this.E |= 8;
            }
            return true;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.E |= 128;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.E |= 256;
            }
            return true;
        }
        if (i3 != 5) {
            return false;
        }
        synchronized (this) {
            this.E |= 512;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
            R(1, fVar);
            this.x = fVar;
            synchronized (this) {
                this.E |= 2;
            }
            c(225);
            C();
            return true;
        }
        if (96 == i2) {
            return true;
        }
        if (223 == i2) {
            return true;
        }
        if (64 != i2) {
            return false;
        }
        this.y = (y) obj;
        synchronized (this) {
            this.E |= 64;
        }
        c(64);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.commonapp.databinding.k kVar;
        String str;
        String str2;
        long j3;
        int i2;
        boolean z;
        boolean z2;
        boolean zG;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.x;
        y yVar = this.y;
        if ((1922 & j2) != 0) {
            str = ((j2 & 1154) == 0 || fVar == null) ? null : fVar.f68432g;
            str2 = ((j2 & 1282) == 0 || fVar == null) ? null : fVar.f68433h;
            if ((j2 & 1538) == 0) {
                kVar = null;
            } else {
                e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    kVar = this.D;
                    if (kVar == null) {
                        kVar = new in.swiggy.android.commonapp.databinding.k(5);
                        this.D = kVar;
                    }
                    kVar.b = e0Var;
                } else {
                    kVar = null;
                }
            }
        } else {
            kVar = null;
            str = null;
            str2 = null;
        }
        if ((j2 & 1101) != r4) {
            long j4 = j2 & 1100;
            j3 = 1538;
            if (j4 != r4) {
                boolean z3 = yVar != null ? yVar.Y4 : false;
                z = !z3;
                if (j4 != r4) {
                    j2 = !z3 ? j2 | 16384 : j2 | 8192;
                }
            } else {
                z = false;
            }
            if ((j2 & 1089) == 0) {
                i2 = 0;
            } else {
                f0 f0Var = yVar != null ? yVar.f50974m : null;
                ObservableInt observableInt = f0Var != null ? (ObservableInt) f0Var.q.getF87262a() : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j3 = 1538;
            i2 = 0;
            z = false;
        }
        if ((j2 & 16384) != r4) {
            ObservableBoolean observableBoolean = yVar != null ? yVar.s6 : null;
            R(3, observableBoolean);
            z2 = !(observableBoolean != null ? observableBoolean.b : false);
        } else {
            z2 = false;
        }
        long j5 = j2 & 1100;
        if (j5 != r4) {
            if (!z) {
                z2 = false;
            }
            if (j5 != r4) {
                j2 = z2 ? j2 | 4096 : j2 | 2048;
            }
        } else {
            z2 = false;
        }
        if ((j2 & 4096) != r4) {
            ObservableField observableField = yVar != null ? yVar.U5 : null;
            R(2, observableField);
            zG = z.G(observableField != null ? (Boolean) observableField.e() : null);
        } else {
            zG = false;
        }
        long j6 = j2 & 1100;
        boolean z4 = (j6 == r4 || !z2) ? false : zG;
        if ((j2 & 1089) != r4) {
            kotlin.jvm.internal.m.j0(this.z, i2);
        }
        if ((1154 & j2) != r4) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j2 & 1282) != r4) {
            com.bumptech.glide.d.y0(this.B, str2);
        }
        if ((j2 & j3) != r4) {
            com.facebook.appevents.c.o0(this.C, kVar);
        }
        if (j6 != r4) {
            com.facebook.appevents.c.z0(this.w, z4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = FileUtils.ONE_KB;
        }
        C();
    }
}
