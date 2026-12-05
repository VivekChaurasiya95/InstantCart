package in.swiggy.android.compose.instamart.giftcard.customization.data;

import in.swiggy.android.compose.screen.host.GiftDimension;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r {
    public static float a(GiftDimension giftDimension, float f2, float f3, float f4, float f5) {
        if (giftDimension instanceof GiftDimension.Absolute) {
            return ((GiftDimension.Absolute) giftDimension).f33934a;
        }
        if (giftDimension instanceof GiftDimension.RelativeToScreenWidth) {
            return f2 * ((GiftDimension.RelativeToScreenWidth) giftDimension).f33937a;
        }
        if (giftDimension instanceof GiftDimension.RelativeToContainerWidth) {
            return f3 * ((GiftDimension.RelativeToContainerWidth) giftDimension).f33935a;
        }
        if (giftDimension instanceof GiftDimension.RelativeToItemWidth) {
            return f4 * ((GiftDimension.RelativeToItemWidth) giftDimension).f33936a;
        }
        if (giftDimension == null) {
            return f5;
        }
        androidx.work.impl.model.p.j();
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }
}
