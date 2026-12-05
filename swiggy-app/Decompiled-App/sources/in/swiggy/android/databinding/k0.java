package in.swiggy.android.databinding;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mndutils.model.LiteModeConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends androidx.databinding.z {
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.mvvm.viewmodels.s C;
    public long D;
    public final DlsIcon w;
    public final ImageView x;
    public final NormalButton y;
    public final NormalButton z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        ImageView imageView = (ImageView) objArrX[1];
        NormalButton normalButton = (NormalButton) objArrX[6];
        NormalButton normalButton2 = (NormalButton) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        this.w = dlsIcon;
        this.x = imageView;
        this.y = normalButton;
        this.z = normalButton2;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.D = -1L;
        dlsIcon.setTag(null);
        imageView.setTag(null);
        normalButton.setTag(null);
        normalButton2.setTag(null);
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
        this.C = (in.swiggy.android.mvvm.viewmodels.s) obj;
        synchronized (this) {
            this.D |= 1;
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
        String str;
        ButtonType buttonType;
        String str2;
        String str3;
        in.swiggy.android.mvvm.viewmodels.r rVar;
        in.swiggy.android.mvvm.viewmodels.r rVar2;
        ButtonType buttonType2;
        String str4;
        LiteModeConfig liteModeConfigR3;
        in.swiggy.android.dls.button.c cVar;
        in.swiggy.android.dls.button.c cVar2;
        in.swiggy.android.mvvm.viewmodels.r rVar3;
        int i3;
        String str5;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.s sVar = this.C;
        long j4 = 3;
        long j5 = j2 & 3;
        int i4 = 0;
        in.swiggy.android.mvvm.viewmodels.r rVar4 = null;
        String str6 = null;
        if (j5 != 0) {
            if (sVar != null) {
                rVar = new in.swiggy.android.mvvm.viewmodels.r(sVar, 4);
                rVar2 = new in.swiggy.android.mvvm.viewmodels.r(sVar, 3);
                cVar = (in.swiggy.android.dls.button.c) sVar.f58201i.getF87262a();
                cVar2 = (in.swiggy.android.dls.button.c) sVar.f58202j.getF87262a();
                rVar3 = new in.swiggy.android.mvvm.viewmodels.r(sVar, 2);
                liteModeConfigR3 = sVar.R3();
            } else {
                liteModeConfigR3 = null;
                rVar = null;
                rVar2 = null;
                cVar = null;
                cVar2 = null;
                rVar3 = null;
            }
            if (cVar != null) {
                str = cVar.b;
                buttonType = cVar.f44025a;
            } else {
                str = null;
                buttonType = null;
            }
            if (cVar2 != null) {
                buttonType2 = cVar2.f44025a;
                str4 = cVar2.b;
            } else {
                buttonType2 = null;
                str4 = null;
            }
            if (liteModeConfigR3 != null) {
                str6 = liteModeConfigR3.b;
                i3 = liteModeConfigR3.f57190f;
                str5 = liteModeConfigR3.f57186a;
            } else {
                i3 = 0;
                str5 = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str6);
            if (j5 != 0) {
                j2 |= zIsEmpty ? 8L : 4L;
            }
            i4 = zIsEmpty ? 8 : 0;
            int i5 = i3;
            str2 = str5;
            i2 = i4;
            i4 = i5;
            str3 = str6;
            rVar4 = rVar3;
        } else {
            j3 = 0;
            j4 = 3;
            i2 = 0;
            str = null;
            buttonType = null;
            str2 = null;
            str3 = null;
            rVar = null;
            rVar2 = null;
            buttonType2 = null;
            str4 = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.o0(this.w, rVar4);
            this.x.setImageResource(i4);
            com.bumptech.glide.d.y0(this.y, str4);
            this.y.setButtonType(buttonType2);
            com.facebook.appevents.c.o0(this.y, rVar2);
            com.bumptech.glide.d.y0(this.z, str);
            this.z.setButtonType(buttonType);
            com.facebook.appevents.c.o0(this.z, rVar);
            coil3.network.g.Y(this.A, str2);
            coil3.network.g.Y(this.B, str3);
            kotlin.jvm.internal.m.d(this.B, i2);
        }
        if ((j2 & 2) != j3) {
            NormalButton normalButton = this.y;
            NormalButtonSize normalButtonSize = NormalButtonSize.Medium;
            normalButton.setButtonSize(normalButtonSize);
            this.z.setButtonSize(normalButtonSize);
            NormalButton normalButton2 = this.z;
            com.facebook.appevents.c.W(normalButton2, null, normalButton2.getResources().getString(in.swiggy.android.w.accessibility_role_button), null, null, null);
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
