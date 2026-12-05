package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class j2 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.viewmodelfactoryutils.f C;
    public in.swiggy.android.commonapp.databinding.k D;
    public long E;
    public final CardView w;
    public final View x;
    public final ImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.disc_error_frame_background, 6);
        sparseIntArray.put(in.swiggy.android.s.title_horizontal_guideline, 7);
        sparseIntArray.put(in.swiggy.android.s.message_vertical_start_guideline, 8);
        sparseIntArray.put(in.swiggy.android.s.message_vertical_end_guideline, 9);
        sparseIntArray.put(in.swiggy.android.s.half_guideline, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, F);
        CardView cardView = (CardView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[6];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = cardView;
        this.x = view2;
        this.y = imageView;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.E = -1L;
        cardView.setTag(null);
        constraintLayout.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
                this.E |= 2;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i3 == 5) {
            synchronized (this) {
                this.E |= 16;
            }
            return true;
        }
        if (i3 == 7) {
            synchronized (this) {
                this.E |= 32;
            }
            return true;
        }
        if (i3 != 9) {
            return false;
        }
        synchronized (this) {
            this.E |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
        R(0, fVar);
        this.C = fVar;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int iV3;
        String str;
        String str2;
        String str3;
        in.swiggy.android.commonapp.databinding.k kVar;
        synchronized (this) {
            j2 = this.E;
            j3 = 0;
            this.E = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.C;
        String str4 = null;
        if ((255 & j2) != 0) {
            str3 = ((j2 & 133) == 0 || fVar == null) ? null : fVar.f68432g;
            String str5 = ((j2 & 137) == 0 || fVar == null) ? null : fVar.f68433h;
            iV3 = ((j2 & 161) == j3 || fVar == null) ? 0 : fVar.V3();
            if ((j2 & 145) != j3) {
                j4 = 131;
                in.swiggy.android.commons.utils.e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    kVar = this.D;
                    if (kVar == null) {
                        j5 = 193;
                        kVar = new in.swiggy.android.commonapp.databinding.k(4);
                        this.D = kVar;
                    } else {
                        j5 = 193;
                    }
                    kVar.b = e0Var;
                }
                if ((j2 & j5) != j3 && fVar != null) {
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
                j4 = 131;
            }
            j5 = 193;
            kVar = null;
            if ((j2 & j5) != j3) {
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
            j4 = 131;
            j5 = 193;
            i2 = 0;
            iV3 = 0;
            str = null;
            str2 = null;
            str3 = null;
            kVar = null;
        }
        if ((j2 & 145) != j3) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((j2 & 161) != j3) {
            kotlin.jvm.internal.m.d(this.w, iV3);
        }
        if ((j2 & j4) != j3) {
            com.google.android.play.core.splitinstall.l.D(this.y, i2);
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & 137) != j3) {
            com.bumptech.glide.d.y0(this.A, str2);
        }
        if ((j2 & 133) != j3) {
            com.bumptech.glide.d.y0(this.B, str3);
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
