package in.swiggy.android.widget.restaurant.commons.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.listing.rig.model.ContainerStyling;
import in.swiggy.android.tejas.feature.listing.rig.model.HeaderAction;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends z {
    public long A;
    public final AppCompatImageView w;
    public in.swiggy.android.widget.restaurant.commons.k x;
    public final DlsTextView y;
    public final DlsIcon z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        this.w = appCompatImageView;
        this.A = -1L;
        appCompatImageView.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.y = dlsTextView;
        dlsTextView.setTag(null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        this.z = dlsIcon;
        dlsIcon.setTag(null);
        linearLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.x = kVar;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        LabelFont labelFont;
        TextColor textColor;
        IconColor iconColor;
        String title;
        ContainerStyling containerStyling;
        TextInfoV2 titleInfo;
        synchronized (this) {
            j2 = this.A;
            j3 = 0;
            this.A = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.x;
        long j5 = 15 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z2 = false;
        String str = null;
        if (j5 != 0) {
            if ((j2 & 12) != 0) {
                if (kVar != null) {
                    HeaderAction headerAction = kVar.f77215j;
                    if (headerAction == null || (titleInfo = headerAction.getTitleInfo()) == null || (title = titleInfo.getTitle()) == null) {
                        title = "";
                    }
                    labelFont = kVar.t0;
                    Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    HeaderAction headerAction2 = kVar.f77215j;
                    if (headerAction2 == null || (containerStyling = headerAction2.getContainerStyling()) == null) {
                        j4 = 14;
                        containerStyling = new ContainerStyling(new PaddingInfo(fValueOf, fValueOf, fValueOf, fValueOf), 2);
                    } else {
                        j4 = 14;
                    }
                    textColor = kVar.r0;
                    iconColor = kVar.s0;
                } else {
                    j4 = 14;
                    labelFont = null;
                    textColor = null;
                    title = null;
                    containerStyling = null;
                    iconColor = null;
                }
                fD = z.D(containerStyling != null ? containerStyling.getItemSpacing() : null);
            } else {
                j3 = 0;
                j4 = 14;
                labelFont = null;
                textColor = null;
                title = null;
                iconColor = null;
            }
            if ((j2 & 13) == j3) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = kVar != null ? kVar.p0 : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & j4) != j3) {
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.q0 : null;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                }
            }
            str = title;
        } else {
            j3 = 0;
            j4 = 14;
            z = false;
            labelFont = null;
            textColor = null;
            iconColor = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
        }
        if ((13 & j2) != j3) {
            com.facebook.appevents.c.z0(this.y, z);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & 12) != j3) {
            com.bumptech.glide.d.y0(this.y, str);
            com.facebook.appevents.c.e0(this.y, textColor);
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.l(this.y, labelFont);
            kotlin.jvm.internal.m.i0(this.z, fD);
            com.facebook.appevents.c.d0(this.z, iconColor);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 8L;
        }
        C();
    }
}
