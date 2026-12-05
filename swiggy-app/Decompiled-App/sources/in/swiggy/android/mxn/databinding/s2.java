package in.swiggy.android.mxn.databinding;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;

/* JADX INFO: loaded from: classes6.dex */
public final class s2 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.mxn.feature.stackedwidget.cta.a A;
    public in.swiggy.android.widget.commons.cardheader.b B;
    public long C;
    public final DlsTextView w;
    public final DlsIcon x;
    public final DlsIcon y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.chevron_container, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        DlsIcon dlsIcon2 = (DlsIcon) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = dlsIcon2;
        this.z = linearLayout;
        this.C = -1L;
        dlsTextView.setTag(null);
        dlsIcon.setTag(null);
        dlsIcon2.setTag(null);
        linearLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (3 == i2) {
            Z((in.swiggy.android.widget.commons.cardheader.b) obj);
            return true;
        }
        if (225 != i2) {
            return false;
        }
        a0((in.swiggy.android.mxn.feature.stackedwidget.cta.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.cardheader.b bVar) {
        this.B = bVar;
        synchronized (this) {
            this.C |= 1;
        }
        c(3);
        C();
    }

    public final void a0(in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar) {
        this.A = aVar;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        in.swiggy.android.mxn.bindingadapters.x xVar;
        Integer num;
        TextColor textColor;
        Integer num2;
        ThemeType themeType;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.widget.commons.cardheader.b bVar = this.B;
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar = this.A;
        long j3 = 7 & j2;
        if (j3 != 0) {
            if (bVar != null) {
                textColor = (TextColor) bVar.x.getF87262a();
                num2 = bVar.w;
            } else {
                textColor = null;
                num2 = null;
            }
            themeType = aVar != null ? aVar.u : null;
            str = ((j2 & 5) == 0 || bVar == null) ? null : bVar.s;
            if ((j2 & 6) == 0 || aVar == null) {
                xVar = null;
                num = null;
            } else {
                xVar = aVar.J;
                num = aVar.v;
            }
        } else {
            str = null;
            xVar = null;
            num = null;
            textColor = null;
            num2 = null;
            themeType = null;
        }
        if ((5 & j2) != r4) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if (j3 != 0) {
            DlsTextView dlsTextView = this.w;
            dlsTextView.getClass();
            if (themeType != null) {
                dlsTextView.C(themeType);
            }
            if (num2 != null) {
                dlsTextView.setTextColor(num2.intValue());
            } else if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
            androidx.camera.core.c.G(this.x, textColor, num2, themeType);
            androidx.camera.core.c.G(this.y, textColor, num2, themeType);
        }
        if ((j2 & 6) != 0) {
            LinearLayout linearLayout = this.z;
            linearLayout.getClass();
            linearLayout.setBackgroundTintList(num != null ? ColorStateList.valueOf(num.intValue()) : null);
            com.facebook.appevents.c.o0(this.z, xVar);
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
