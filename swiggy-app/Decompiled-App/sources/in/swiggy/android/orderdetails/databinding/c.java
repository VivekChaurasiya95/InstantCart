package in.swiggy.android.orderdetails.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.camera.core.impl.utils.executor.i;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.track.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.orderdetails.viewmodel.d C;
    public final c1 D;
    public long E;
    public final ImageView w;
    public final ConstraintLayout x;
    public final ImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.orderdetails.f.decxAvatarContainer, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, null, F);
        ImageView imageView = (ImageView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        ImageView imageView2 = (ImageView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        this.w = imageView;
        this.x = constraintLayout;
        this.y = imageView2;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.E = -1L;
        imageView.setTag(null);
        constraintLayout.setTag(null);
        imageView2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        K(view);
        this.D = new c1(this, 13);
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
        this.C = (in.swiggy.android.orderdetails.viewmodel.d) obj;
        synchronized (this) {
            this.E |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strN;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.orderdetails.viewmodel.d dVar = this.C;
        long j3 = 3 & j2;
        if (j3 == 0 || dVar == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            strN = null;
        } else {
            in.swiggy.android.orderdetails.decx.b bVar = dVar.f61215a;
            str = bVar.f61182c;
            str3 = bVar.f61181a;
            str4 = bVar.f61185f;
            str5 = bVar.f61184e;
            str2 = bVar.b;
            strN = com.airbnb.lottie.compose.a.n(str3, ". ", str2, ". ", str);
        }
        if (j3 != 0) {
            ImageView imageView = this.w;
            i.I(com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.orderdetails.e.ic_decx_avatar_fallback), imageView, str5);
            ImageView imageView2 = this.y;
            i.I(com.bumptech.glide.e.q(imageView2.getContext(), in.swiggy.android.orderdetails.e.ic_decx_chevron), imageView2, str4);
            this.z.setText(str);
            this.A.setText(str2);
            this.B.setText(str3);
            if (z.p >= 4) {
                this.x.setContentDescription(strN);
            }
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.c.o0(this.x, this.D);
            ConstraintLayout constraintLayout = this.x;
            com.facebook.appevents.c.W(constraintLayout, null, constraintLayout.getResources().getString(n.accessibility_role_button), null, null, null);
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
            this.E = 2L;
        }
        C();
    }
}
