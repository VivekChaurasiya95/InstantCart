package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final View A;
    public long B;
    public final LinearLayout w;
    public final DlsTextView x;
    public final DlsTextView y;
    public in.swiggy.android.mxn.feature.home.textbox.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.headerContainer, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, C);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = linearLayout;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.B = -1L;
        View view2 = (View) objArrX[2];
        this.A = view2;
        view2.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        linearLayout2.setTag(null);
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
        this.z = (in.swiggy.android.mxn.feature.home.textbox.b) obj;
        synchronized (this) {
            this.B |= 1;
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
        TextStyle textStyle;
        String str2;
        TextColor textColor;
        TextColor textColor2;
        LabelFont labelFont;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        in.swiggy.android.mvvm.utils.e eVar;
        boolean z2;
        int i7;
        boolean z3;
        boolean z4;
        synchronized (this) {
            j2 = this.B;
            j3 = 0;
            this.B = 0L;
        }
        in.swiggy.android.mxn.feature.home.textbox.b bVar = this.z;
        long j4 = 3;
        long j5 = j2 & 3;
        in.swiggy.android.mvvm.utils.e eVar2 = null;
        String str3 = null;
        if (j5 != 0) {
            if (bVar != null) {
                str3 = bVar.p;
                z3 = bVar.t;
                z4 = bVar.v;
                i6 = bVar.q;
                textColor2 = bVar.o;
                labelFont = bVar.n;
                textStyle = bVar.s;
                str2 = bVar.f59048l;
                textColor = bVar.r;
                z2 = bVar.u;
                i7 = bVar.f59049m;
                eVar = bVar.w;
            } else {
                eVar = null;
                textStyle = null;
                str2 = null;
                textColor = null;
                textColor2 = null;
                labelFont = null;
                z2 = false;
                i7 = 0;
                z3 = false;
                z4 = false;
                i6 = 0;
            }
            if (j5 != 0) {
                j2 |= z3 ? 128L : 64L;
            }
            if ((j2 & j4) != j3) {
                j2 |= z4 ? 32L : 16L;
            }
            if ((j2 & j4) != j3) {
                j2 |= z2 ? 8L : 4L;
            }
            boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
            int i8 = z3 ? 17 : 8388611;
            int i9 = z4 ? 0 : 8;
            int i10 = z2 ? 17 : 8388611;
            z = !zIsEmpty;
            String str4 = str3;
            eVar2 = eVar;
            str = str4;
            i5 = i8;
            i2 = i10;
            i4 = i7;
            i3 = i9;
        } else {
            j3 = 0;
            j4 = 3;
            str = null;
            textStyle = null;
            str2 = null;
            textColor = null;
            textColor2 = null;
            labelFont = null;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.d(this.A, i3);
            in.swiggy.android.widget.griddishfirst.view.di.a.R(this.A, eVar2);
            com.facebook.appevents.c.z0(this.w, z);
            this.x.setMaxLines(i6);
            com.bumptech.glide.d.y0(this.x, str);
            this.x.setGravity(i2);
            this.x.setTextColor(textColor);
            this.x.setTextStyle(textStyle);
            this.y.setMaxLines(i4);
            com.bumptech.glide.d.y0(this.y, str2);
            this.y.setGravity(i5);
            com.facebook.appevents.c.e0(this.y, textColor2);
            in.swiggy.android.mvvm.bindingadapters.b.l0(this.y, labelFont);
            if (androidx.databinding.z.p >= 4) {
                this.y.setContentDescription(str2);
            }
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
