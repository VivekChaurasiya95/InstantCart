package in.swiggy.android.widget.primaryfilters.internal;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends c {
    public final boolean a2;
    public final ObservableField b2;
    public final ObservableInt c2;
    public ValueAnimator d2;
    public final Drawable e2;
    public final ObservableInt f2;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, int i2, int i3, in.swiggy.android.listingkit.handlers.c cVar2, AnalyticsData analyticsData, boolean z, boolean z2, boolean z3, int i4, String str, String str2, in.swiggy.android.commons.utils.a aVar2, int i5, WidgetTheme widgetTheme, boolean z4, int i6) {
        boolean z5 = (i6 & 1024) != 0 ? false : z3;
        boolean z6 = (i6 & Barcode.FORMAT_PDF417) == 0;
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        aVar2.getClass();
        super(eVar, cVar, kVar, aVar, i2, i3, cVar2, analyticsData, z, z2, z5, z6, i4, str, str2, aVar2, i5, widgetTheme, z4);
        this.a2 = z4;
        if (z4) {
            this.P.f(Integer.valueOf((int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_0dp)));
        }
        this.b2 = z4 ? new ObservableField(Float.valueOf(1.0f)) : this.s;
        this.c2 = z4 ? new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp)) : new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        this.e2 = kVar.f(z4 ? in.swiggy.android.widgets.primaryfilters.c.ic_white_tick_bold : in.swiggy.android.widgets.primaryfilters.c.ic_white_cross_bold);
        this.f2 = new ObservableInt(o(eVar.p()));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    @Override // in.swiggy.android.widget.primaryfilters.internal.e, in.swiggy.android.widget.primaryfilters.internal.a
    public final void J0(float f2) {
        float fFloatValue;
        if (!this.a2) {
            super.J0(f2);
            return;
        }
        ValueAnimator valueAnimator = this.d2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Float f3 = (Float) this.s.b;
        if (f3 == null) {
            fFloatValue = 1.0f;
        } else {
            if (f3.floatValue() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f3 = null;
            }
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
        }
        if (fFloatValue == f2) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, f2);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 4));
        valueAnimatorOfFloat.start();
        this.d2 = valueAnimatorOfFloat;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.c, in.swiggy.android.widget.primaryfilters.internal.e
    public final ObservableInt m() {
        return this.f2;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.c, in.swiggy.android.widget.primaryfilters.internal.e
    public final int o(boolean z) {
        if (z) {
            return in.swiggy.android.widgets.primaryfilters.c.rect_view_type_bg;
        }
        return 0;
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.e, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        if (this.g1.b) {
            x();
            return;
        }
        in.swiggy.android.listingkit.handlers.c cVar = this.f76431f;
        if (cVar != null) {
            cVar.I2(new g(this.f76427a), this);
        }
        in.swiggy.android.listingkit.analytics.c cVarC = c();
        AnalyticsData analyticsData = this.f76432g;
        cVarC.Z0(b(analyticsData.getExtraData()));
        in.swiggy.android.listingkit.interfaces.c.d0(c(), this.f76438m, null, analyticsData.getExtraData(), 6);
    }

    public final void x() {
        this.f2.f(0);
        in.swiggy.android.listingkit.handlers.c cVar = this.f76431f;
        if (cVar != null) {
            cVar.I2(new g(this.f76427a), this);
        }
        in.swiggy.android.listingkit.analytics.c cVarC = c();
        AnalyticsData analyticsData = this.f76432g;
        cVarC.Z0(b(analyticsData.getExtraData()));
        in.swiggy.android.listingkit.interfaces.c.d0(c(), this.f76438m, null, analyticsData.getExtraData(), 6);
    }
}
