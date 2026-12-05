package in.swiggy.android.track.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.track.addressUpdate.handlers.APIFailureCase;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.track.addressUpdate.handlers.e A;
    public final DlsTextView B;
    public long C;
    public final AppCompatImageView w;
    public final ComposeView x;
    public final DlsTextView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.error_image_container, 5);
        sparseIntArray.put(in.swiggy.android.track.j.error_message_container, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        ComposeView composeView = (ComposeView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        this.w = appCompatImageView;
        this.x = composeView;
        this.y = dlsTextView;
        this.z = linearLayout;
        this.C = -1L;
        appCompatImageView.setTag(null);
        dlsTextView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.B = dlsTextView2;
        dlsTextView2.setTag(null);
        linearLayout.setTag(null);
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
        this.A = (in.swiggy.android.track.addressUpdate.handlers.e) obj;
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
        long j3;
        int i2;
        String string;
        in.swiggy.android.track.addressUpdate.handlers.c cVar;
        in.swiggy.android.track.addressUpdate.handlers.c cVar2;
        boolean z;
        String str;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.track.addressUpdate.handlers.e eVar = this.A;
        long j4 = 7 & j2;
        boolean z2 = false;
        String str2 = null;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || eVar == null) {
                z = false;
                string = null;
                str = null;
                cVar = null;
                cVar2 = null;
            } else {
                str = (String) eVar.o.getF87262a();
                cVar = new in.swiggy.android.track.addressUpdate.handlers.c(eVar, 3);
                APIFailureCase aPIFailureCaseS3 = eVar.S3();
                APIFailureCase aPIFailureCase = APIFailureCase.EDIT_ELIGIBILITY_API_FAILED;
                z = aPIFailureCaseS3 != aPIFailureCase;
                cVar2 = new in.swiggy.android.track.addressUpdate.handlers.c(eVar, 4);
                string = eVar.f66195e.getString(eVar.S3() == aPIFailureCase ? in.swiggy.android.track.n.retry : in.swiggy.android.track.n.okay);
            }
            ObservableInt observableInt = eVar != null ? (ObservableInt) eVar.q.getF87262a() : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            str2 = str;
            z2 = z;
        } else {
            j3 = 0;
            i2 = 0;
            string = null;
            cVar = null;
            cVar2 = null;
        }
        if ((6 & j2) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str2);
            com.facebook.appevents.c.o0(this.y, cVar);
            com.facebook.appevents.c.z0(this.y, z2);
            com.bumptech.glide.d.y0(this.B, string);
            com.facebook.appevents.c.o0(this.z, cVar2);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.X(this.z, i2);
        }
        if ((j2 & 4) != j3) {
            LinearLayout linearLayout = this.z;
            com.facebook.appevents.c.W(linearLayout, null, linearLayout.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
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
