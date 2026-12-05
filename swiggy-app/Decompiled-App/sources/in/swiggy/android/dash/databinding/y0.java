package in.swiggy.android.dash.databinding;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 extends x0 {
    public static final SparseIntArray H;
    public com.example.widget_inline_filters.databinding.b F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.subtitle_layout, 8);
        sparseIntArray.put(in.swiggy.android.dash.h.rrn_layout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public y0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, H);
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        super(gVar, view, imageView, constraintLayout, dlsTextView, dlsTextView2, dlsTextView3, (TextView) objArrX[4], (DlsTextView) objArrX[2], (View) objArrX[3]);
        this.G = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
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
        this.E = (in.swiggy.android.dash.orderdetails.refund.g) obj;
        synchronized (this) {
            this.G |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        String title;
        String str;
        com.example.widget_inline_filters.databinding.b bVar;
        ColorDrawable colorDrawable;
        boolean z2;
        int i2;
        String str2;
        SpannableString spannableStringA;
        boolean z3;
        boolean z4;
        boolean z5;
        long j4;
        MovementMethod linkMovementMethod;
        boolean z6;
        in.swiggy.android.tejas.feature.order.refund.b.a.C0121b c0121b;
        boolean z7;
        boolean z8;
        synchronized (this) {
            j2 = this.G;
            j3 = 0;
            this.G = 0L;
        }
        in.swiggy.android.dash.orderdetails.refund.g gVar = this.E;
        long j5 = 3;
        long j6 = j2 & 3;
        if (j6 != 0) {
            if (gVar != null) {
                str2 = gVar.f40876j;
                spannableStringA = gVar.a();
                z7 = gVar.b;
                boolean z9 = gVar.f40875i;
                boolean z10 = gVar.f40874h;
                c0121b = gVar.f40868a;
                str = gVar.f40879m;
                bVar = this.F;
                if (bVar == null) {
                    bVar = new com.example.widget_inline_filters.databinding.b(28);
                    this.F = bVar;
                }
                bVar.b = gVar;
                colorDrawable = gVar.f40877k;
                z6 = gVar.n;
                z8 = z10;
                z5 = z9;
                z4 = z7;
            } else {
                z6 = false;
                c0121b = null;
                str = null;
                bVar = null;
                colorDrawable = null;
                str2 = null;
                spannableStringA = null;
                z7 = false;
                z4 = false;
                z5 = false;
                z8 = false;
            }
            if (j6 != 0) {
                j2 |= z8 ? 8L : 4L;
            }
            int length = str2 != null ? str2.length() : 0;
            z3 = !z7;
            int iN = androidx.databinding.z.n(this.w, z8 ? in.swiggy.android.dash.e.guava_green100 : in.swiggy.android.dash.e.refund_timeline_inactive);
            title = c0121b != null ? c0121b.getTitle() : null;
            boolean z11 = length > 0;
            z2 = z6;
            z = z11;
            i2 = iN;
        } else {
            j3 = 0;
            j5 = 3;
            z = false;
            title = null;
            str = null;
            bVar = null;
            colorDrawable = null;
            z2 = false;
            i2 = 0;
            str2 = null;
            spannableStringA = null;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        long j7 = j2 & 2;
        if (j7 != j3) {
            long j8 = j2;
            linkMovementMethod = LinkMovementMethod.getInstance();
            j4 = j8;
        } else {
            j4 = j2;
            linkMovementMethod = null;
        }
        if ((j4 & j5) != j3) {
            if (androidx.databinding.z.p >= 21) {
                this.w.setImageTintList(ColorStateList.valueOf(i2));
            }
            com.facebook.appevents.c.o0(this.y, bVar);
            com.google.android.gms.common.wrappers.b.e(this.y, z5);
            com.bumptech.glide.d.y0(this.z, str2);
            com.google.android.gms.common.wrappers.b.e(this.z, z);
            com.bumptech.glide.d.y0(this.A, str);
            com.google.android.gms.common.wrappers.b.e(this.A, z4);
            com.bumptech.glide.d.y0(this.B, spannableStringA);
            com.google.android.gms.common.wrappers.b.e(this.B, z2);
            com.bumptech.glide.d.y0(this.C, title);
            this.D.setBackground(colorDrawable);
            com.google.android.gms.common.wrappers.b.e(this.D, z3);
        }
        if (j7 != j3) {
            this.B.setMovementMethod(linkMovementMethod);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 2L;
        }
        C();
    }
}
