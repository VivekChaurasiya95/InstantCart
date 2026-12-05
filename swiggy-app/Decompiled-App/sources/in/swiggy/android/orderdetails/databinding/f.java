package in.swiggy.android.orderdetails.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.commonapp.databinding.k;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public in.swiggy.android.viewmodelfactoryutils.f A;
    public k B;
    public long C;
    public final NormalButton w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final ImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, null);
        NormalButton normalButton = (NormalButton) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = normalButton;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = imageView;
        this.C = -1L;
        normalButton.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        imageView.setTag(null);
        constraintLayout.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i3 == 49) {
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.C |= 4;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.C |= 8;
            }
            return true;
        }
        if (i3 == 9) {
            synchronized (this) {
                this.C |= 16;
            }
            return true;
        }
        if (i3 != 5) {
            return false;
        }
        synchronized (this) {
            this.C |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.viewmodelfactoryutils.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.viewmodelfactoryutils.f fVar) {
        R(0, fVar);
        this.A = fVar;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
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
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.A;
        String str4 = null;
        if ((127 & j2) != 0) {
            str3 = ((j2 & 69) == 0 || fVar == null) ? null : fVar.f68432g;
            str2 = ((j2 & 73) == 0 || fVar == null) ? null : fVar.f68433h;
            if ((j2 & 97) == j3) {
                j4 = 67;
                kVar = null;
            } else {
                e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    j4 = 67;
                    kVar = this.B;
                    if (kVar == null) {
                        kVar = new k(10);
                        this.B = kVar;
                    }
                    kVar.b = e0Var;
                } else {
                    j4 = 67;
                    kVar = null;
                }
            }
            if ((j2 & 81) != j3 && fVar != null) {
                str4 = fVar.f68434i;
            }
            if ((j2 & j4) == j3 || fVar == null) {
                str = str4;
            } else {
                i2 = fVar.f68431f;
                str = str4;
            }
            if ((j2 & 81) != j3) {
                com.bumptech.glide.d.y0(this.w, str);
            }
            if ((j2 & 97) != j3) {
                com.facebook.appevents.c.o0(this.w, kVar);
            }
            if ((64 & j2) != j3) {
                this.w.setButtonType(ButtonType.Primary);
            }
            if ((j2 & 73) != j3) {
                com.bumptech.glide.d.y0(this.x, str2);
            }
            if ((j2 & 69) != j3) {
                com.bumptech.glide.d.y0(this.y, str3);
            }
            if ((j2 & j4) != j3) {
                l.D(this.z, i2);
            }
        }
        j3 = 0;
        j4 = 67;
        str = null;
        str2 = null;
        str3 = null;
        kVar = null;
        i2 = 0;
        if ((j2 & 81) != j3) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if ((j2 & 97) != j3) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((64 & j2) != j3) {
            this.w.setButtonType(ButtonType.Primary);
        }
        if ((j2 & 73) != j3) {
            com.bumptech.glide.d.y0(this.x, str2);
        }
        if ((j2 & 69) != j3) {
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if ((j2 & j4) != j3) {
            l.D(this.z, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 64L;
        }
        C();
    }
}
