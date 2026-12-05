package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes6.dex */
public final class q2 extends androidx.databinding.z {
    public final DlsTextView w;
    public in.swiggy.android.mxn.feature.stackedwidget.cta.a x;
    public final LinearLayout y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.z = -1L;
        dlsTextView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.y = linearLayout;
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
        if (225 == i2) {
            Z((in.swiggy.android.mxn.feature.stackedwidget.cta.a) obj);
            return true;
        }
        if (3 != i2) {
            return false;
        }
        return true;
    }

    public final void Z(in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar) {
        this.x = aVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.mxn.bindingadapters.x xVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.cta.a aVar = this.x;
        long j3 = j2 & 5;
        String text = null;
        if (j3 == 0 || aVar == null) {
            xVar = null;
        } else {
            xVar = aVar.J;
            in.swiggy.android.tejas.feature.home.model.stackedwidget.a aVar2 = aVar.f59139d;
            if (aVar2.a() instanceof CTA) {
                Object objA = aVar2.a();
                objA.getClass();
                text = ((CTA) objA).getText();
            }
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.w, text);
            com.facebook.appevents.c.o0(this.y, xVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
