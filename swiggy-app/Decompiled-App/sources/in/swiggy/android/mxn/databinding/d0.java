package in.swiggy.android.mxn.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends androidx.databinding.z {
    public in.swiggy.android.mxn.grid.viewmodels.footer.a A;
    public final ImageView B;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g C;
    public long D;
    public final LinearLayout w;
    public final DlsTextView x;
    public final LinearLayout y;
    public final SwiggyTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[1];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        this.w = linearLayout;
        this.x = dlsTextView;
        this.y = linearLayout2;
        this.z = swiggyTextView;
        this.D = -1L;
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        linearLayout2.setTag(null);
        swiggyTextView.setTag(null);
        ImageView imageView = (ImageView) objArrX[4];
        this.B = imageView;
        imageView.setTag(null);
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
        Z((in.swiggy.android.mxn.grid.viewmodels.footer.a) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mxn.grid.viewmodels.footer.a aVar) {
        this.A = aVar;
        synchronized (this) {
            this.D |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        in.swiggy.android.listingkit.model.a aVar;
        float f2;
        float f3;
        int i2;
        LabelFont labelFont;
        String str;
        float right;
        float f4;
        TextColor textColor;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        LabelFont labelFont2;
        float f10;
        int i3;
        boolean z;
        boolean z2;
        float f11;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2;
        LabelSpacing labelSpacing;
        int i4;
        LabelFont labelFont3;
        float f12;
        in.swiggy.android.listingkit.model.a aVar2;
        LabelSpacing labelSpacing2;
        LabelFont labelFont4;
        boolean z3;
        boolean z4;
        float top;
        float left;
        float right2;
        float bottom;
        synchronized (this) {
            j2 = this.D;
            j3 = 0;
            this.D = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.footer.a aVar3 = this.A;
        long j4 = 3;
        long j5 = j2 & 3;
        if (j5 != 0) {
            if (aVar3 != null) {
                labelSpacing2 = aVar3.A;
                labelFont4 = aVar3.v;
                z3 = aVar3.r;
                z4 = aVar3.D;
                labelSpacing = aVar3.B;
                i4 = aVar3.y;
                labelFont3 = aVar3.z;
                str = aVar3.x;
                aVar2 = aVar3.E;
                f12 = aVar3.u;
                textColor = aVar3.w;
                gVar2 = this.C;
                if (gVar2 == null) {
                    gVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(21);
                    this.C = gVar2;
                }
                gVar2.b = aVar3;
                f11 = aVar3.t;
            } else {
                f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                gVar2 = null;
                labelSpacing = null;
                i4 = 0;
                labelFont3 = null;
                str = null;
                f12 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                textColor = null;
                aVar2 = null;
                labelSpacing2 = null;
                labelFont4 = null;
                z3 = false;
                z4 = false;
            }
            if (j5 != 0) {
                j2 |= z4 ? 8L : 4L;
            }
            if (labelSpacing2 != null) {
                top = labelSpacing2.getTop();
                left = labelSpacing2.getLeft();
                bottom = labelSpacing2.getBottom();
                right2 = labelSpacing2.getRight();
            } else {
                top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                right2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            int i5 = z4 ? 1 : 8388611;
            if (labelSpacing != null) {
                float bottom2 = labelSpacing.getBottom();
                float left2 = labelSpacing.getLeft();
                float top2 = labelSpacing.getTop();
                LabelFont labelFont5 = labelFont4;
                f7 = top;
                f2 = f12;
                f4 = bottom2;
                labelFont2 = labelFont3;
                labelFont = labelFont5;
                z = z3;
                z2 = true;
                i3 = i4;
                f8 = right2;
                i2 = i5;
                f9 = bottom;
                f10 = f11;
                gVar = gVar2;
                f6 = left;
                aVar = aVar2;
                f5 = left2;
                right = labelSpacing.getRight();
                f3 = top2;
            } else {
                labelFont2 = labelFont3;
                labelFont = labelFont4;
                z = z3;
                z2 = true;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f7 = top;
                i3 = i4;
                f2 = f12;
                f8 = right2;
                i2 = i5;
                f9 = bottom;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f10 = f11;
                gVar = gVar2;
                f6 = left;
                aVar = aVar2;
                right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } else {
            j2 = j2;
            j3 = 0;
            j4 = 3;
            gVar = null;
            aVar = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            labelFont = null;
            str = null;
            right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            textColor = null;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            labelFont2 = null;
            f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i3 = 0;
            z = false;
            z2 = false;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.o0(this.w, gVar);
            in.swiggy.android.network.interceptors.v.C(this.x, f5);
            in.swiggy.android.network.interceptors.v.F(this.x, f3);
            this.x.setTextColor(textColor);
            in.swiggy.android.mvvm.bindingadapters.b.l0(this.x, labelFont);
            com.bumptech.glide.d.y0(this.x, str);
            com.facebook.appevents.c.z0(this.x, false);
            com.facebook.appevents.c.j0(this.x, i2);
            in.swiggy.android.network.interceptors.v.D(this.x, right);
            in.swiggy.android.network.interceptors.v.A(this.x, f4);
            kotlin.jvm.internal.m.g0(this.y, f6);
            kotlin.jvm.internal.m.j0(this.y, f7);
            kotlin.jvm.internal.m.h0(this.y, f8);
            kotlin.jvm.internal.m.e0(this.y, f9);
            in.swiggy.android.mxn.bindingadapters.w.s(this.y, aVar);
            SwiggyTextView swiggyTextView = this.z;
            swiggyTextView.setLineSpacing(f2, swiggyTextView.getLineSpacingMultiplier());
            in.swiggy.android.network.interceptors.v.C(this.z, f5);
            in.swiggy.android.network.interceptors.v.F(this.z, f3);
            in.swiggy.android.network.interceptors.v.D(this.z, right);
            in.swiggy.android.network.interceptors.v.A(this.z, f4);
            com.bumptech.glide.d.y0(this.z, str);
            this.z.setTextColor(i3);
            this.z.setTextSize(0, f10);
            in.swiggy.android.mxn.bindingadapters.w.r(this.z, labelFont2);
            com.facebook.appevents.c.z0(this.z, z2);
            com.facebook.appevents.c.j0(this.z, i2);
            com.facebook.appevents.c.z0(this.B, z);
            this.B.setImageDrawable(null);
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
            this.D = 2L;
        }
        C();
    }
}
