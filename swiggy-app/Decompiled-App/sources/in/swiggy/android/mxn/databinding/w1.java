package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.google.android.material.textview.MaterialTextView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 extends androidx.databinding.z {
    public final MaterialTextView w;
    public in.swiggy.android.mxn.grid.viewmodels.m x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        MaterialTextView materialTextView = (MaterialTextView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = materialTextView;
        this.y = -1L;
        materialTextView.setTag(null);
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
        Z((in.swiggy.android.mxn.grid.viewmodels.m) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.viewmodels.m mVar) {
        this.x = mVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        String str;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.m mVar = this.x;
        long j3 = 3 & j2;
        GradientDrawable gradientDrawable = null;
        if (j3 == 0 || mVar == null) {
            i2 = 0;
            str = null;
        } else {
            i2 = mVar.k2;
            GradientDrawable gradientDrawable2 = mVar.o2;
            if (gradientDrawable2 == null) {
                Intrinsics.l(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
                throw null;
            }
            str = mVar.n2;
            if (str == null) {
                Intrinsics.l("slaText");
                throw null;
            }
            gradientDrawable = gradientDrawable2;
        }
        long j4 = j2 & 2;
        int i3 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceTagText : 0;
        if (j3 != 0) {
            this.w.setBackground(gradientDrawable);
            com.bumptech.glide.d.y0(this.w, str);
            this.w.setTextColor(i2);
        }
        if (j4 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.w, i3);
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
