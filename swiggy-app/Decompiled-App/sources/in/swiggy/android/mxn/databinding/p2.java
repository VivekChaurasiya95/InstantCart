package in.swiggy.android.mxn.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes6.dex */
public final class p2 extends androidx.databinding.z {
    public y A;
    public long B;
    public final AppCompatImageView w;
    public final DlsTextView x;
    public in.swiggy.android.widget.commons.cardheader.b y;
    public final ConstraintLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = appCompatImageView;
        this.x = dlsTextView;
        this.B = -1L;
        appCompatImageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (3 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.commons.cardheader.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.b bVar) {
        this.y = bVar;
        synchronized (this) {
            this.B |= 1;
        }
        c(3);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        y yVar;
        TextColor textColor;
        String str;
        String str2;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.widget.commons.cardheader.b bVar = this.y;
        long j4 = j2 & 3;
        boolean z = false;
        LabelFont labelFont = null;
        if (j4 != 0) {
            if (bVar != null) {
                textColor = (TextColor) bVar.x.getF87262a();
                str = (String) bVar.t.getF87262a();
                str2 = bVar.s;
                yVar = this.A;
                if (yVar == null) {
                    yVar = new y(2);
                    this.A = yVar;
                }
                yVar.b = bVar;
            } else {
                yVar = null;
                textColor = null;
                str = null;
                str2 = null;
            }
            z = bVar != null;
            if (j4 != 0) {
                j2 = z ? j2 | 8 : j2 | 4;
            }
        } else {
            j3 = 0;
            yVar = null;
            textColor = null;
            str = null;
            str2 = null;
        }
        LabelFont labelFont2 = ((j2 & 8) == j3 || bVar == null) ? null : bVar.y;
        long j5 = j2 & 3;
        if (j5 != j3) {
            if (!z) {
                labelFont2 = LabelFont.DlsButtonBT4;
            }
            labelFont = labelFont2;
        }
        if (j5 != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.w, str);
            com.facebook.appevents.c.o0(this.z, yVar);
            com.bumptech.glide.d.y0(this.x, str2);
            in.swiggy.android.mvvm.bindingadapters.b.l0(this.x, labelFont);
            com.facebook.appevents.c.e0(this.x, textColor);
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
