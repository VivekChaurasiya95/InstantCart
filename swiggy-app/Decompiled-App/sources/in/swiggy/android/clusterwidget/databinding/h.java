package in.swiggy.android.clusterwidget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.clusterwidget.p;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends z {
    public static final SparseIntArray D;
    public Boolean A;
    public final ConstraintLayout B;
    public long C;
    public final AppCompatImageView w;
    public final NormalButton x;
    public final DlsTextView y;
    public in.swiggy.android.clusterwidget.datamodel.h z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(p.error_vertical_start_guideline, 4);
        sparseIntArray.put(p.error_vertical_end_guideline, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, D);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        NormalButton normalButton = (NormalButton) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = normalButton;
        this.y = dlsTextView;
        this.C = -1L;
        appCompatImageView.setTag(null);
        normalButton.setTag(null);
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (96 == i2) {
            this.A = (Boolean) obj;
            synchronized (this) {
                this.C |= 1;
            }
            c(96);
            C();
            return true;
        }
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.clusterwidget.datamodel.h) obj;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0072 A[PHI: r2
  0x0072: PHI (r2v2 long) = (r2v1 long), (r2v6 long) binds: [B:27:0x005b, B:34:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        int i2;
        boolean z2;
        String str;
        in.swiggy.android.clusterwidget.g gVar;
        int i3;
        in.swiggy.android.clusterwidget.g gVar2;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        Boolean bool = this.A;
        in.swiggy.android.clusterwidget.datamodel.h hVar = this.z;
        long j4 = j2 & 5;
        int i4 = 0;
        if (j4 != 0) {
            z = bool != null;
            if (j4 != 0) {
                j2 = z ? j2 | 64 : j2 | 32;
            }
        } else {
            z = false;
        }
        String str2 = null;
        if ((j2 & 6) != 0) {
            if (hVar != null) {
                String str3 = hVar.b;
                gVar2 = hVar.f31157c;
                i2 = hVar.f31156a;
                str2 = str3;
            } else {
                i2 = 0;
                gVar2 = null;
            }
            z2 = i2 != 0;
            gVar = gVar2;
            str = str2;
        } else {
            j3 = 0;
            i2 = 0;
            z2 = false;
            str = null;
            gVar = null;
        }
        long j5 = j2 & 64;
        if (j5 != j3) {
            boolean zG = z.G(bool);
            if (j5 != j3) {
                j2 |= zG ? 16L : 8L;
            }
            if (zG) {
                i3 = 0;
            } else {
                i3 = 8;
            }
        } else {
            i3 = 0;
        }
        long j6 = 5 & j2;
        if (j6 != j3) {
            i4 = z ? i3 : 8;
        }
        if ((j2 & 6) != j3) {
            l.D(this.w, i2);
            com.facebook.appevents.c.z0(this.w, z2);
            com.facebook.appevents.c.o0(this.x, gVar);
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & 4) != j3) {
            this.x.setButtonType(ButtonType.Primary);
        }
        if (j6 != j3) {
            m.d(this.B, i4);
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
            this.C = 4L;
        }
        C();
    }
}
