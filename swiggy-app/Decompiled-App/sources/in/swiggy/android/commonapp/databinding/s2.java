package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class s2 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public in.swiggy.android.viewmodelfactoryutils.f B;
    public Boolean C;
    public k D;
    public long E;
    public final NormalButton w;
    public final ConstraintLayout x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.message_vertical_start_guideline, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.message_vertical_end_guideline, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, F);
        NormalButton normalButton = (NormalButton) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = normalButton;
        this.x = constraintLayout;
        this.y = appCompatImageView;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.E = -1L;
        normalButton.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 == 0) {
            synchronized (this) {
                this.E |= 1;
            }
            return true;
        }
        if (i3 == 49) {
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.E |= 16;
            }
            return true;
        }
        if (i3 == 5) {
            synchronized (this) {
                this.E |= 32;
            }
            return true;
        }
        if (i3 == 9) {
            synchronized (this) {
                this.E |= 64;
            }
            return true;
        }
        if (i3 != 7) {
            return false;
        }
        synchronized (this) {
            this.E |= 128;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
            R(0, fVar);
            this.B = fVar;
            synchronized (this) {
                this.E |= 1;
            }
            c(225);
            C();
            return true;
        }
        if (96 != i2) {
            return false;
        }
        this.C = (Boolean) obj;
        synchronized (this) {
            this.E |= 2;
        }
        c(96);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8 A[PHI: r2
  0x00d8: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:58:0x00c0, B:65:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        k kVar;
        int i2;
        int iV3;
        boolean z;
        int i3;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.B;
        Boolean bool = this.C;
        String str4 = null;
        int i4 = 0;
        if ((509 & j2) != 0) {
            str3 = ((j2 & 265) == 0 || fVar == null) ? null : fVar.f68432g;
            String str5 = ((j2 & 273) == 0 || fVar == null) ? null : fVar.f68433h;
            iV3 = ((j2 & 385) == j3 || fVar == null) ? 0 : fVar.V3();
            if ((j2 & 289) != j3) {
                j4 = 261;
                in.swiggy.android.commons.utils.e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    kVar = this.D;
                    if (kVar == null) {
                        kVar = new k(1);
                        this.D = kVar;
                    }
                    kVar.b = e0Var;
                }
                if ((j2 & 321) != j3 && fVar != null) {
                    str4 = fVar.f68434i;
                }
                if ((j2 & j4) != j3 || fVar == null) {
                    i2 = 0;
                } else {
                    i2 = fVar.f68431f;
                }
                str2 = str5;
                str = str4;
            } else {
                j4 = 261;
            }
            kVar = null;
            if ((j2 & 321) != j3) {
                str4 = fVar.f68434i;
            }
            if ((j2 & j4) != j3) {
                i2 = 0;
            } else {
                i2 = 0;
            }
            str2 = str5;
            str = str4;
        } else {
            j3 = 0;
            j4 = 261;
            str = null;
            str2 = null;
            str3 = null;
            kVar = null;
            i2 = 0;
            iV3 = 0;
        }
        long j5 = j2 & 258;
        if (j5 != j3) {
            z = bool != null;
            if (j5 != j3) {
                j2 = z ? j2 | 4096 : j2 | 2048;
            }
        } else {
            z = false;
        }
        long j6 = j2 & 4096;
        if (j6 != j3) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j6 != j3) {
                j2 |= zG ? FileUtils.ONE_KB : 512L;
            }
            if (zG) {
                i3 = 0;
            } else {
                i3 = 8;
            }
        } else {
            i3 = 0;
        }
        long j7 = j2 & 258;
        if (j7 != j3 && z) {
            i4 = i3;
        }
        int i5 = i4;
        if ((289 & j2) != j3) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((j2 & 321) != j3) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 385) != j3) {
            kotlin.jvm.internal.m.d(this.w, iV3);
        }
        if ((256 & j2) != j3) {
            this.w.setButtonSize(NormalButtonSize.Medium);
            this.w.setButtonType(ButtonType.Tertiary);
        }
        if (j7 != j3) {
            kotlin.jvm.internal.m.d(this.x, i5);
        }
        if ((j2 & j4) != j3) {
            com.google.android.play.core.splitinstall.l.D(this.y, i2);
        }
        if ((j2 & 273) != j3) {
            com.bumptech.glide.d.y0(this.z, str2);
        }
        if ((j2 & 265) != j3) {
            com.bumptech.glide.d.y0(this.A, str3);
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
            this.E = 256L;
        }
        C();
    }
}
