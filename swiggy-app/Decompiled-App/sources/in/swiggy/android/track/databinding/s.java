package in.swiggy.android.track.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends androidx.databinding.z {
    public in.swiggy.android.track.v4.viewmodels.widgetvm.f A;
    public final LinearLayout B;
    public final LinearLayout C;
    public long D;
    public final ImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final ImageView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        ImageView imageView2 = (ImageView) objArrX[2];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = imageView2;
        this.D = -1L;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[1];
        this.B = linearLayout2;
        linearLayout2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrX[4];
        this.C = linearLayout3;
        linearLayout3.setTag(null);
        imageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        imageView2.setTag(null);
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
        Z((in.swiggy.android.track.v4.viewmodels.widgetvm.f) obj);
        return true;
    }

    public final void Z(in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar) {
        this.A = fVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        in.swiggy.android.dls.span.e eVar;
        String str;
        in.swiggy.android.dls.span.e eVar2;
        String str2;
        boolean z2;
        boolean z3;
        boolean z4;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.f fVar = this.A;
        long j3 = j2 & 3;
        if (j3 == 0 || fVar == null) {
            z = false;
            eVar = null;
            str = null;
            eVar2 = null;
            str2 = null;
            z2 = false;
            z3 = false;
            z4 = false;
        } else {
            eVar = fVar.f67690a;
            z = fVar.f67693e;
            str = fVar.f67692d;
            z3 = fVar.f67696h;
            eVar2 = fVar.f67691c;
            str2 = fVar.b;
            z4 = fVar.f67694f;
            z2 = fVar.f67695g;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.B, z);
            com.facebook.appevents.c.z0(this.C, z2);
            com.facebook.appevents.c.z0(this.w, z3);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.x, eVar2);
            com.facebook.appevents.c.z0(this.y, z);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.y, eVar);
            com.facebook.appevents.c.z0(this.z, z4);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.z, str2);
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
            this.D = 2L;
        }
        C();
    }
}
