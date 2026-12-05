package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final DlsTextView A;
    public final DlsTextView B;
    public final DlsTextView C;
    public in.swiggy.android.viewmodelfactoryutils.f D;
    public Boolean E;
    public in.swiggy.android.commonapp.databinding.k F;
    public long G;
    public final CardView w;
    public final ConstraintLayout x;
    public final View y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.disc_error_frame_background, 6);
        sparseIntArray.put(in.swiggy.android.nux.f.title_horizontal_guideline, 7);
        sparseIntArray.put(in.swiggy.android.nux.f.message_vertical_start_guideline, 8);
        sparseIntArray.put(in.swiggy.android.nux.f.message_vertical_end_guideline, 9);
        sparseIntArray.put(in.swiggy.android.nux.f.half_guideline, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, H);
        CardView cardView = (CardView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[6];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = cardView;
        this.x = constraintLayout;
        this.y = view2;
        this.z = imageView;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.C = dlsTextView3;
        this.G = -1L;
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
                this.G |= 1;
            }
            return true;
        }
        if (i3 == 49) {
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.G |= 8;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.G |= 16;
            }
            return true;
        }
        if (i3 == 5) {
            synchronized (this) {
                this.G |= 32;
            }
            return true;
        }
        if (i3 == 7) {
            synchronized (this) {
                this.G |= 64;
            }
            return true;
        }
        if (i3 != 9) {
            return false;
        }
        synchronized (this) {
            this.G |= 128;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.viewmodelfactoryutils.f) obj);
            return true;
        }
        if (96 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.G |= 2;
        }
        c(96);
        C();
    }

    public final void a0(in.swiggy.android.viewmodelfactoryutils.f fVar) {
        R(0, fVar);
        this.D = fVar;
        synchronized (this) {
            this.G |= 1;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4 A[PHI: r2
  0x00e4: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:60:0x00cc, B:67:0x00de] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        String str2;
        String str3;
        in.swiggy.android.commonapp.databinding.k kVar;
        int i2;
        int iV3;
        boolean z;
        int i3;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.D;
        Boolean bool = this.E;
        String str4 = null;
        int i4 = 0;
        if ((509 & j2) != 0) {
            str3 = ((j2 & 265) == 0 || fVar == null) ? null : fVar.f68432g;
            String str5 = ((j2 & 273) == 0 || fVar == null) ? null : fVar.f68433h;
            iV3 = ((j2 & 321) == j3 || fVar == null) ? 0 : fVar.V3();
            if ((j2 & 289) != j3) {
                j4 = 261;
                e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    kVar = this.F;
                    if (kVar == null) {
                        j5 = 385;
                        kVar = new in.swiggy.android.commonapp.databinding.k(9);
                        this.F = kVar;
                    } else {
                        j5 = 385;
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
                j4 = 261;
            }
            j5 = 385;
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
            j4 = 261;
            j5 = 385;
            str = null;
            str2 = null;
            str3 = null;
            kVar = null;
            i2 = 0;
            iV3 = 0;
        }
        long j6 = j2 & 258;
        if (j6 != j3) {
            z = bool != null;
            if (j6 != j3) {
                j2 = z ? j2 | 4096 : j2 | 2048;
            }
        } else {
            z = false;
        }
        long j7 = j2 & 4096;
        if (j7 != j3) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j7 != j3) {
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
        long j8 = 258 & j2;
        if (j8 != j3 && z) {
            i4 = i3;
        }
        int i5 = i4;
        if ((j2 & 289) != j3) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((j2 & 321) != j3) {
            kotlin.jvm.internal.m.d(this.w, iV3);
        }
        if (j8 != j3) {
            kotlin.jvm.internal.m.d(this.x, i5);
        }
        if ((j2 & j4) != j3) {
            com.google.android.play.core.splitinstall.l.D(this.z, i2);
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j2 & 273) != j3) {
            com.bumptech.glide.d.y0(this.B, str2);
        }
        if ((j2 & 265) != j3) {
            com.bumptech.glide.d.y0(this.C, str3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 256L;
        }
        C();
    }
}
