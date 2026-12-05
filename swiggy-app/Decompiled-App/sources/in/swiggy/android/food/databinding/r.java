package in.swiggy.android.food.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.pageviewmodels.u;
import in.swiggy.android.food.pageviewmodels.y;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends z {
    public y A;
    public in.swiggy.android.feature.landing.viewmodel.m B;
    public Boolean C;
    public in.swiggy.android.commonapp.databinding.k D;
    public long E;
    public final NormalButton w;
    public final ImageView x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        NormalButton normalButton = (NormalButton) objArrX[3];
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = normalButton;
        this.x = imageView;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.E = -1L;
        normalButton.setTag(null);
        imageView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 == 0) {
                synchronized (this) {
                    this.E |= 1;
                }
                return true;
            }
            if (i3 == 204) {
                synchronized (this) {
                    this.E |= 32;
                }
                return true;
            }
            if (i3 != 4) {
                return false;
            }
            synchronized (this) {
                this.E |= 64;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            c0((in.swiggy.android.feature.landing.viewmodel.m) obj);
            return true;
        }
        if (109 == i2) {
            a0((Boolean) obj);
            return true;
        }
        if (64 != i2) {
            return false;
        }
        Z((y) obj);
        return true;
    }

    public final void Z(y yVar) {
        this.A = yVar;
        synchronized (this) {
            this.E |= 16;
        }
        c(64);
        C();
    }

    public final void a0(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.E |= 8;
        }
        c(109);
        C();
    }

    public final void c0(in.swiggy.android.feature.landing.viewmodel.m mVar) {
        R(0, mVar);
        this.B = mVar;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac A[PHI: r2
  0x00ac: PHI (r2v1 long) = (r2v0 long), (r2v8 long) binds: [B:42:0x0094, B:49:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        Boolean bool;
        String str2;
        in.swiggy.android.commonapp.databinding.k kVar;
        int i2;
        boolean z;
        u uVar;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.feature.landing.viewmodel.m mVar = this.B;
        Boolean bool2 = this.C;
        y yVar = this.A;
        f0 f0Var = null;
        if ((227 & j2) != 0) {
            str2 = ((j2 & 161) == 0 || mVar == null) ? null : mVar.f68432g;
            str = ((j2 & 129) == 0 || mVar == null) ? null : (String) mVar.u.getF87262a();
            if ((j2 & 131) != j3) {
                ObservableField observableField = mVar != null ? mVar.f68438m : null;
                j4 = 193;
                R(1, observableField);
                if (observableField != null) {
                    bool = (Boolean) observableField.e();
                }
                if ((j2 & j4) == j3) {
                    kVar = null;
                } else {
                    if (mVar != null) {
                        uVar = mVar.f68437l;
                    } else {
                        uVar = null;
                    }
                    if (uVar != null) {
                        kVar = this.D;
                        if (kVar == null) {
                            kVar = new in.swiggy.android.commonapp.databinding.k(6);
                            this.D = kVar;
                        }
                        kVar.b = uVar;
                    } else {
                        kVar = null;
                    }
                }
            } else {
                j4 = 193;
            }
            bool = null;
            if ((j2 & j4) == j3) {
                kVar = null;
            } else {
                if (mVar != null) {
                    uVar = mVar.f68437l;
                } else {
                    uVar = null;
                }
                if (uVar != null) {
                    kVar = this.D;
                    if (kVar == null) {
                        kVar = new in.swiggy.android.commonapp.databinding.k(6);
                        this.D = kVar;
                    }
                    kVar.b = uVar;
                } else {
                    kVar = null;
                }
            }
        } else {
            j3 = 0;
            j4 = 193;
            str = null;
            bool = null;
            str2 = null;
            kVar = null;
        }
        long j5 = j2 & 136;
        if (j5 != j3) {
            boolean zG = z.G(bool2);
            if (j5 != j3) {
                j2 |= zG ? 512L : 256L;
            }
            if (zG) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 0;
        }
        long j6 = j2 & 148;
        if (j6 != j3) {
            f0 f0Var2 = yVar != null ? yVar.f50974m : null;
            ObservableBoolean observableBoolean = f0Var2 != null ? f0Var2.r : null;
            R(2, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if (j6 != j3) {
                j2 = z ? j2 | 2048 : j2 | FileUtils.ONE_KB;
            }
            f0Var = f0Var2;
        } else {
            z = false;
        }
        long j7 = j2 & 148;
        int iA = (j7 == j3 || z) ? 0 : ((j2 & FileUtils.ONE_KB) == j3 || f0Var == null) ? 0 : f0Var.a();
        if ((128 & j2) != j3) {
            this.w.setButtonType(ButtonType.Tertiary);
        }
        if ((j2 & 131) != j3) {
            kotlin.jvm.internal.m.e(this.w, bool);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((j2 & 129) != j3) {
            com.google.android.play.core.splitinstall.l.K(this.x, str, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & 136) != j3) {
            kotlin.jvm.internal.m.d(this.y, i2);
        }
        if (j7 != j3) {
            kotlin.jvm.internal.m.j0(this.y, iA);
        }
        if ((j2 & 161) != j3) {
            com.bumptech.glide.d.y0(this.z, str2);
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
            this.E = 128L;
        }
        C();
    }
}
