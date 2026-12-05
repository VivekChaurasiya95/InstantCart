package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Padding f46934a = new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    public static final int a(float f2, in.swiggy.android.commons.utils.contextservice.c cVar) {
        Integer numValueOf = Integer.valueOf(com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : kotlin.math.c.b(f2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    public static final h b(DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, in.swiggy.android.commons.utils.contextservice.c cVar, Float f2, String str, CornerRadius cornerRadius, Padding padding) {
        in.swiggy.android.commons.utils.contextservice.c cVar2;
        in.swiggy.android.listingkit.utils.c cVar3;
        int iIntValue;
        String backgroundColor;
        CornerRadius cornerRadius2;
        Padding padding2;
        if (dineoutRestaurantCollectionStyle != null) {
            Dimension width = dineoutRestaurantCollectionStyle.getWidth();
            Dimension height = dineoutRestaurantCollectionStyle.getHeight();
            Padding padding3 = dineoutRestaurantCollectionStyle.getPadding();
            Padding padding4 = padding3 == null ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null) : padding3;
            cVar2 = cVar;
            cVar3 = new in.swiggy.android.listingkit.utils.c(cVar2, width, height, padding4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112);
        } else {
            cVar2 = cVar;
            cVar3 = null;
        }
        int iA = -1;
        if (cVar3 != null) {
            int iD = cVar3.d();
            Integer numValueOf = Integer.valueOf(iD);
            if (iD <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
        } else {
            iIntValue = -1;
        }
        if (cVar3 != null) {
            int iC = cVar3.c();
            Integer numValueOf2 = Integer.valueOf(iC);
            if (iC <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                iA = numValueOf2.intValue();
            } else if (f2 != null) {
                iA = a(f2.floatValue(), cVar2);
            }
        } else if (f2 != null) {
            iA = a(f2.floatValue(), cVar2);
        }
        if (dineoutRestaurantCollectionStyle == null || (backgroundColor = dineoutRestaurantCollectionStyle.getBackgroundColor()) == null) {
            backgroundColor = str;
        } else {
            if (StringsKt.T(backgroundColor)) {
                backgroundColor = null;
            }
            if (backgroundColor == null) {
                backgroundColor = str;
            }
        }
        if (dineoutRestaurantCollectionStyle == null || (cornerRadius2 = dineoutRestaurantCollectionStyle.getCornerRadius()) == null) {
            cornerRadius2 = cornerRadius;
        }
        if (dineoutRestaurantCollectionStyle == null || (padding2 = dineoutRestaurantCollectionStyle.getPadding()) == null) {
            padding2 = padding;
        }
        return new h(iIntValue, iA, backgroundColor, cornerRadius2, padding2 != null ? new g(a(padding2.getLeft(), cVar2), a(padding2.getTop(), cVar2), a(padding2.getRight(), cVar2), a(padding2.getBottom(), cVar2)) : null);
    }

    public static /* synthetic */ h c(DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle, in.swiggy.android.commons.utils.contextservice.c cVar, Float f2, CornerRadius cornerRadius, Padding padding, int i2) {
        if ((i2 & 4) != 0) {
            f2 = null;
        }
        String str = (i2 & 8) != 0 ? "" : "color_background_secondary";
        if ((i2 & 16) != 0) {
            cornerRadius = null;
        }
        return b(dineoutRestaurantCollectionStyle, cVar, f2, str, cornerRadius, (i2 & 32) != 0 ? null : padding);
    }
}
