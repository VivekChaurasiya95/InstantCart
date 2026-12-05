package in.swiggy.android.commonapp_kit.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.commonsui.ui.fragment.h;
import in.swiggy.android.commonsui.ui.fragment.i;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyImageView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends z {
    public final NormalButton A;
    public i B;
    public e C;
    public long D;
    public final SwiggyImageView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final NormalButton z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, null);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        NormalButton normalButton = (NormalButton) objArrX[5];
        NormalButton normalButton2 = (NormalButton) objArrX[4];
        this.w = swiggyImageView;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = normalButton;
        this.A = normalButton2;
        this.D = -1L;
        swiggyImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ((CardView) objArrX[0]).setTag(null);
        normalButton.setTag(null);
        normalButton2.setTag(null);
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (i) obj;
        synchronized (this) {
            this.D |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        CharSequence charSequence;
        h hVar;
        String str2;
        h hVar2;
        String str3;
        e eVar;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        i iVar = this.B;
        long j4 = 7 & j2;
        int i2 = 0;
        e eVar2 = null;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || iVar == null) {
                eVar = null;
                str = null;
                charSequence = null;
                hVar = null;
                str2 = null;
                hVar2 = null;
                str3 = null;
            } else {
                charSequence = iVar.b;
                hVar = iVar.u;
                str2 = iVar.f32444d;
                hVar2 = iVar.v;
                str3 = iVar.f32445e;
                eVar = this.C;
                if (eVar == null) {
                    eVar = new e(0);
                    this.C = eVar;
                }
                eVar.b = iVar;
                str = iVar.f32443c;
            }
            ObservableInt observableInt = iVar != null ? iVar.f32446f : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            eVar2 = eVar;
        } else {
            j3 = 0;
            str = null;
            charSequence = null;
            hVar = null;
            str2 = null;
            hVar2 = null;
            str3 = null;
        }
        if ((6 & j2) != j3) {
            com.facebook.appevents.c.o0(this.w, eVar2);
            com.bumptech.glide.d.y0(this.x, charSequence);
            com.bumptech.glide.d.y0(this.y, str);
            com.bumptech.glide.d.y0(this.z, str3);
            com.facebook.appevents.c.o0(this.z, hVar2);
            com.bumptech.glide.d.y0(this.A, str2);
            com.facebook.appevents.c.o0(this.A, hVar);
        }
        if ((j2 & 4) != j3) {
            SwiggyImageView swiggyImageView = this.w;
            com.facebook.appevents.c.W(swiggyImageView, swiggyImageView.getResources().getString(n.close), this.w.getResources().getString(n.button), null, null, null);
            this.z.setButtonType(ButtonType.Secondary);
            this.A.setButtonType(ButtonType.Primary);
        }
        if (j4 != 0) {
            m.d(this.z, i2);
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
