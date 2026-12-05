package in.swiggy.android.databinding;

import android.text.TextUtils;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.dialog.OfferAlertConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends androidx.databinding.z {
    public final DlsTextView A;
    public in.swiggy.android.fragments.combinedinventory.b B;
    public long C;
    public final DlsIcon w;
    public final NormalButton x;
    public final DlsTextView y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        NormalButton normalButton = (NormalButton) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = dlsIcon;
        this.x = normalButton;
        this.y = dlsTextView;
        this.z = constraintLayout;
        this.A = dlsTextView2;
        this.C = -1L;
        dlsIcon.setTag(null);
        normalButton.setTag(null);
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
        this.B = (in.swiggy.android.fragments.combinedinventory.b) obj;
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
        String str;
        String str2;
        in.swiggy.android.fragments.combinedinventory.a aVar;
        ButtonType buttonType;
        String str3;
        OfferAlertConfig offerAlertConfig;
        in.swiggy.android.fragments.combinedinventory.a aVar2;
        in.swiggy.android.dls.button.c cVar;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.fragments.combinedinventory.b bVar = this.B;
        long j3 = j2 & 3;
        int i2 = 0;
        in.swiggy.android.fragments.combinedinventory.a aVar3 = null;
        String str4 = null;
        if (j3 != 0) {
            if (bVar != null) {
                aVar2 = new in.swiggy.android.fragments.combinedinventory.a(bVar, 2);
                aVar = new in.swiggy.android.fragments.combinedinventory.a(bVar, 0);
                cVar = (in.swiggy.android.dls.button.c) bVar.f51378g.getF87262a();
                offerAlertConfig = (OfferAlertConfig) bVar.f51375d.getValue(bVar, in.swiggy.android.fragments.combinedinventory.b.f51374h[0]);
            } else {
                offerAlertConfig = null;
                aVar2 = null;
                aVar = null;
                cVar = null;
            }
            if (cVar != null) {
                str3 = cVar.b;
                buttonType = cVar.f44025a;
            } else {
                buttonType = null;
                str3 = null;
            }
            if (offerAlertConfig != null) {
                str4 = offerAlertConfig.b;
                str = offerAlertConfig.f82649a;
            } else {
                str = null;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str4);
            if (j3 != 0) {
                j2 |= zIsEmpty ? 8L : 4L;
            }
            i2 = zIsEmpty ? 8 : 0;
            str2 = str4;
            aVar3 = aVar2;
        } else {
            str = null;
            str2 = null;
            aVar = null;
            buttonType = null;
            str3 = null;
        }
        if ((3 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, aVar3);
            com.facebook.appevents.c.o0(this.x, aVar);
            com.bumptech.glide.d.y0(this.x, str3);
            this.x.setButtonType(buttonType);
            coil3.network.g.Y(this.y, str);
            kotlin.jvm.internal.m.d(this.A, i2);
            coil3.network.g.Y(this.A, str2);
        }
        if ((j2 & 2) != 0) {
            this.x.setButtonSize(NormalButtonSize.Medium);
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
