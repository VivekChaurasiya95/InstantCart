package in.swiggy.android.dash.databinding;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 extends androidx.databinding.z {
    public final DlsTextView w;
    public in.swiggy.android.dash.orderdetails.refund.d x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = dlsTextView;
        this.y = -1L;
        dlsTextView.setTag(null);
        frameLayout.setTag(null);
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
        Z((in.swiggy.android.dash.orderdetails.refund.d) obj);
        return true;
    }

    public final void Z(in.swiggy.android.dash.orderdetails.refund.d dVar) {
        this.x = dVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        SpannableStringBuilder spannableStringBuilderAppend;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.orderdetails.refund.d dVar = this.x;
        long j3 = 3 & j2;
        if (j3 == 0 || dVar == null) {
            spannableStringBuilderAppend = null;
        } else {
            in.swiggy.android.mvvm.services.k kVar = dVar.f40847c;
            SpannableString spannableString = new SpannableString(kVar.getString(in.swiggy.android.dash.l.refund_not_received_clickable_text));
            spannableString.setSpan(new ForegroundColorSpan(kVar.a(in.swiggy.android.commonsui.ui.f.dark_peach)), 0, spannableString.length(), 33);
            spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.f40848d.a(Font.SemiBold)), 0, spannableString.length(), 33);
            spannableString.setSpan(new in.swiggy.android.dash.orderdetails.refund.c(dVar), 0, spannableString.length(), 33);
            spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) spannableString).append((CharSequence) new SpannableString(kVar.getString(in.swiggy.android.dash.l.refund_not_received_text)));
            spannableStringBuilderAppend.getClass();
        }
        long j4 = j2 & 2;
        MovementMethod linkMovementMethod = j4 != 0 ? LinkMovementMethod.getInstance() : null;
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, spannableStringBuilderAppend);
        }
        if (j4 != 0) {
            this.w.setMovementMethod(linkMovementMethod);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
