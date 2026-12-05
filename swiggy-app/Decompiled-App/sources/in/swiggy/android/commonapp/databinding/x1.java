package in.swiggy.android.commonapp.databinding;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.button.FullWidthButton;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;

/* JADX INFO: loaded from: classes4.dex */
public final class x1 extends androidx.databinding.z {
    public final DlsTextView A;
    public in.swiggy.android.mvvm.viewmodels.u B;
    public long C;
    public final ImageView w;
    public final TextButton x;
    public final FullWidthButton y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, null);
        ImageView imageView = (ImageView) objArrX[1];
        TextButton textButton = (TextButton) objArrX[5];
        FullWidthButton fullWidthButton = (FullWidthButton) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = imageView;
        this.x = textButton;
        this.y = fullWidthButton;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.C = -1L;
        imageView.setTag(null);
        textButton.setTag(null);
        fullWidthButton.setTag(null);
        dlsTextView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView2.setTag(null);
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
        this.B = (in.swiggy.android.mvvm.viewmodels.u) obj;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        String str;
        in.swiggy.android.mvvm.viewmodels.t tVar;
        String str2;
        in.swiggy.android.dls.button.c cVar;
        String str3;
        LocationGPSFragmentDataHolder locationGPSFragmentDataHolder;
        in.swiggy.android.mvvm.viewmodels.t tVar2;
        int i3;
        String str4;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.u uVar = this.B;
        long j3 = j2 & 3;
        int i4 = 0;
        in.swiggy.android.mvvm.viewmodels.t tVar3 = null;
        String str5 = null;
        if (j3 != 0) {
            if (uVar != null) {
                tVar = new in.swiggy.android.mvvm.viewmodels.t(uVar, 2);
                tVar2 = new in.swiggy.android.mvvm.viewmodels.t(uVar, 0);
                cVar = (in.swiggy.android.dls.button.c) uVar.f58228i.getF87262a();
                locationGPSFragmentDataHolder = (LocationGPSFragmentDataHolder) uVar.f58224e.getValue(uVar, in.swiggy.android.mvvm.viewmodels.u.f58222j[0]);
            } else {
                locationGPSFragmentDataHolder = null;
                tVar = null;
                tVar2 = null;
                cVar = null;
            }
            if (locationGPSFragmentDataHolder != null) {
                str5 = locationGPSFragmentDataHolder.b;
                str3 = locationGPSFragmentDataHolder.f57179e;
                i3 = locationGPSFragmentDataHolder.f57177c;
                str4 = locationGPSFragmentDataHolder.f57176a;
            } else {
                i3 = 0;
                str4 = null;
                str3 = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str5);
            if (j3 != 0) {
                j2 |= zIsEmpty ? 8L : 4L;
            }
            in.swiggy.android.mvvm.viewmodels.t tVar4 = tVar2;
            str2 = str5;
            tVar3 = tVar4;
            str = str4;
            i2 = zIsEmpty ? 8 : 0;
            i4 = i3;
        } else {
            i2 = 0;
            str = null;
            tVar = null;
            str2 = null;
            cVar = null;
            str3 = null;
        }
        if ((3 & j2) != 0) {
            this.w.setImageResource(i4);
            com.facebook.appevents.c.o0(this.x, tVar3);
            com.bumptech.glide.d.y0(this.x, str3);
            this.y.setDataModel(cVar);
            com.facebook.appevents.c.o0(this.y, tVar);
            com.bumptech.glide.d.y0(this.z, str);
            com.bumptech.glide.d.y0(this.A, str2);
            kotlin.jvm.internal.m.d(this.A, i2);
        }
        if ((j2 & 2) != 0) {
            FullWidthButton fullWidthButton = this.y;
            com.facebook.appevents.c.W(fullWidthButton, null, fullWidthButton.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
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
            this.C = 2L;
        }
        C();
    }
}
