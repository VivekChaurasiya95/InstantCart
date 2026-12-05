package in.swiggy.android.searchresults.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.commonapp.databinding.k;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.searchresults.j;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray E;
    public in.swiggy.android.viewmodelfactoryutils.f A;
    public int B;
    public k C;
    public long D;
    public final DlsTextView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(j.action_row, 5);
        sparseIntArray.put(j.retryIcon, 6);
        sparseIntArray.put(j.message_vertical_start_guideline, 7);
        sparseIntArray.put(j.message_vertical_end_guideline, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, null, E);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.x = constraintLayout;
        this.y = dlsTextView2;
        this.z = dlsTextView3;
        this.D = -1L;
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i3 == 204) {
            synchronized (this) {
                this.D |= 4;
            }
            return true;
        }
        if (i3 == 45) {
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i3 == 7) {
            synchronized (this) {
                this.D |= 16;
            }
            return true;
        }
        if (i3 == 5) {
            synchronized (this) {
                this.D |= 32;
            }
            return true;
        }
        if (i3 != 9) {
            return false;
        }
        synchronized (this) {
            this.D |= 64;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (143 == i2) {
            this.B = ((Integer) obj).intValue();
            synchronized (this) {
                this.D |= 2;
            }
            c(143);
            C();
            return true;
        }
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
        R(0, fVar);
        this.A = fVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        k kVar;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        int i2 = this.B;
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.A;
        long j5 = 130 & j2;
        int iV3 = 0;
        if ((253 & j2) != 0) {
            str3 = ((j2 & 133) == 0 || fVar == null) ? null : fVar.f68432g;
            str = ((j2 & 137) == 0 || fVar == null) ? null : fVar.f68433h;
            if ((j2 & 145) != j3 && fVar != null) {
                iV3 = fVar.V3();
            }
            if ((j2 & 161) == j3) {
                j4 = 193;
                kVar = null;
            } else {
                e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    j4 = 193;
                    kVar = this.C;
                    if (kVar == null) {
                        kVar = new k(13);
                        this.C = kVar;
                    }
                    kVar.b = e0Var;
                } else {
                    j4 = 193;
                    kVar = null;
                }
            }
            str2 = ((j2 & j4) == j3 || fVar == null) ? null : fVar.f68434i;
        } else {
            j3 = 0;
            j4 = 193;
            str = null;
            str2 = null;
            str3 = null;
            kVar = null;
        }
        int i3 = iV3;
        if ((145 & j2) != j3) {
            m.d(this.w, i3);
        }
        if ((j2 & 161) != j3) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
        if ((j2 & j4) != j3) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if (j5 != 0) {
            m.j0(this.x, i2);
        }
        if ((j2 & 137) != j3) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & 133) != j3) {
            com.bumptech.glide.d.y0(this.z, str3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 128L;
        }
        C();
    }
}
