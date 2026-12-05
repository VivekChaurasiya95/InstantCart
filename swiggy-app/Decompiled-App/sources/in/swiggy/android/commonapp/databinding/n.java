package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final AppCompatImageView w;
    public final TextInputEditText x;
    public in.swiggy.android.mvvm.viewmodels.account.i y;
    public final com.google.android.exoplayer2.text.cea.i z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_bar_container, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.layout_search_query, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_icon, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, B);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        TextInputEditText textInputEditText = (TextInputEditText) objArrX[1];
        this.w = appCompatImageView;
        this.x = textInputEditText;
        this.z = new com.google.android.exoplayer2.text.cea.i(this, 20);
        this.A = -1L;
        appCompatImageView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        textInputEditText.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mvvm.viewmodels.account.i) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mvvm.viewmodels.account.i iVar) {
        R(1, iVar);
        this.y = iVar;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.mvvm.viewmodels.account.e eVar;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.account.i iVar = this.y;
        long j3 = 7 & j2;
        boolean z = false;
        if (j3 != 0) {
            kotlinx.coroutines.flow.q0 q0Var = iVar != null ? iVar.Y1 : null;
            androidx.databinding.b0.a(this, 0, q0Var);
            str = q0Var != null ? (String) q0Var.getValue() : null;
            z = !(str != null ? str.isEmpty() : false);
            eVar = ((j2 & 6) == 0 || iVar == null) ? null : iVar.Z1;
        } else {
            eVar = null;
            str = null;
        }
        if ((6 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, eVar);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 4) != 0) {
            com.bumptech.glide.d.z0(this.x, null, this.z);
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
            this.A = 4L;
        }
        C();
    }
}
