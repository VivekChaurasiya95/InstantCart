package in.swiggy.android.track.databinding;

import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 extends androidx.databinding.z implements in.swiggy.android.track.generated.callback.a {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.t B;
    public final in.swiggy.android.splash_revamped.databinding.c C;
    public long D;
    public final DlsTextView w;
    public final DlsIcon x;
    public final View y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.faq_divider, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, E);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        View view2 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = view2;
        this.z = constraintLayout;
        this.A = dlsTextView2;
        this.D = -1L;
        dlsTextView.setTag(null);
        dlsIcon.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        this.C = new in.swiggy.android.splash_revamped.databinding.c(this, 9);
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.track.v4.viewmodels.widgetvm.t) obj;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // in.swiggy.android.track.generated.callback.a
    public final Unit a() {
        in.swiggy.android.track.v4.viewmodels.widgetvm.r rVar;
        in.swiggy.android.track.v4.viewmodels.widgetvm.t tVar = this.B;
        if (tVar == null || (rVar = tVar.f67790j) == null) {
            return null;
        }
        rVar.invoke();
        return null;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        String str;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.t tVar = this.B;
        long j3 = 7 & j2;
        boolean z3 = false;
        SpannableStringBuilder spannableStringBuilder2 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || tVar == null) {
                z2 = false;
                str = null;
                spannableStringBuilder = null;
            } else {
                str = tVar.f67785e;
                z2 = tVar.f67788h;
                spannableStringBuilder = tVar.f67786f;
            }
            ObservableBoolean observableBoolean = tVar != null ? tVar.f67787g : null;
            R(0, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            z3 = z2;
            spannableStringBuilder2 = spannableStringBuilder;
        } else {
            z = false;
            str = null;
        }
        if ((6 & j2) != 0) {
            com.bumptech.glide.d.y0(this.w, spannableStringBuilder2);
            DlsTextView dlsTextView = this.w;
            dlsTextView.getClass();
            if (z3) {
                dlsTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            com.bumptech.glide.d.y0(this.A, str);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            in.swiggy.android.menu.header.s.F(this.x, z);
        }
        if ((j2 & 4) != 0) {
            com.facebook.appevents.c.o0(this.z, this.C);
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
            this.D = 4L;
        }
        C();
    }
}
