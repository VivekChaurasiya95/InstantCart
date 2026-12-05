package in.swiggy.android.commonapp.databinding;

import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class v3 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public in.swiggy.android.feature.landing.viewmodel.k B;
    public long C;
    public final AppCompatImageView w;
    public final View x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.line, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        View view2 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = appCompatImageView;
        this.x = view2;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.C = -1L;
        appCompatImageView.setTag(null);
        constraintLayout.setTag(null);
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
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.feature.landing.viewmodel.k) obj;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        String str;
        SpannableStringBuilder spannableStringBuilder;
        in.swiggy.android.feature.landing.viewmodel.i iVar;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.feature.landing.viewmodel.k kVar = this.B;
        long j3 = 7 & j2;
        boolean z2 = false;
        in.swiggy.android.feature.landing.viewmodel.i iVar2 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || kVar == null) {
                z = false;
                str = null;
                iVar = null;
                spannableStringBuilder = null;
            } else {
                str = kVar.f49378e;
                iVar = kVar.f49383j;
                z = kVar.f49381h;
                spannableStringBuilder = kVar.f49379f;
            }
            ObservableBoolean observableBoolean = kVar != null ? kVar.f49380g : null;
            R(0, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            iVar2 = iVar;
        } else {
            z = false;
            str = null;
            spannableStringBuilder = null;
        }
        if (j3 != 0) {
            in.swiggy.android.menu.header.s.F(this.w, z2);
            com.facebook.appevents.c.z0(this.z, z2);
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.y, iVar2);
            DlsTextView dlsTextView = this.z;
            dlsTextView.getClass();
            if (z) {
                dlsTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            com.bumptech.glide.d.y0(this.z, spannableStringBuilder);
            com.bumptech.glide.d.y0(this.A, str);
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
