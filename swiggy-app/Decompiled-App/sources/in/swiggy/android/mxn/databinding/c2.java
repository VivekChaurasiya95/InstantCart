package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes6.dex */
public final class c2 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public in.swiggy.android.mxn.instamart.pathways.a A;
    public long B;
    public final MaterialTextView w;
    public final DLSLottieAnimationView x;
    public final MaterialTextView y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.sign, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, C);
        MaterialTextView materialTextView = (MaterialTextView) objArrX[4];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        MaterialTextView materialTextView2 = (MaterialTextView) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        this.w = materialTextView;
        this.x = dLSLottieAnimationView;
        this.y = materialTextView2;
        this.z = frameLayout;
        this.B = -1L;
        materialTextView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        materialTextView2.setTag(null);
        frameLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.mxn.instamart.pathways.a) obj;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        boolean z;
        String str2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.mxn.instamart.pathways.a aVar = this.A;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            str = null;
            z = false;
            str2 = null;
        } else {
            str = aVar.b;
            str2 = aVar.f59895c;
            z = aVar.f59894a;
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
            com.facebook.appevents.c.z0(this.x, z);
            com.bumptech.glide.d.y0(this.y, str);
            com.facebook.appevents.c.z0(this.z, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 2L;
        }
        C();
    }
}
