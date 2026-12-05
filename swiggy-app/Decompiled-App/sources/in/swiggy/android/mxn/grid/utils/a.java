package in.swiggy.android.mxn.grid.utils;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetData;
import in.swiggy.android.tejas.commons.listing.grid.model.AssetStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CategoryItemBorderStyle;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.utils.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetData f59484a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f59485c;

    public a(AssetData assetData, c cVar, BusinessLine businessLine) {
        cVar.getClass();
        businessLine.getClass();
        this.f59484a = assetData;
        this.b = cVar;
        this.f59485c = businessLine;
    }

    public final float a() {
        AssetStyle style;
        CategoryItemBorderStyle borderStyle;
        AssetData assetData = this.f59484a;
        return (assetData == null || (style = assetData.getStyle()) == null || (borderStyle = style.getBorderStyle()) == null) ? b.DEFAULT_ASPECT_RATIO : k.d(borderStyle.getGap(), this.b);
    }

    public final float b() {
        AssetStyle style;
        CategoryItemBorderStyle borderStyle;
        AssetData assetData = this.f59484a;
        return (assetData == null || (style = assetData.getStyle()) == null || (borderStyle = style.getBorderStyle()) == null) ? b.DEFAULT_ASPECT_RATIO : k.d(borderStyle.getHeight(), this.b);
    }

    public final CTA c() {
        AssetData assetData = this.f59484a;
        if (assetData != null) {
            return assetData.getCta();
        }
        return null;
    }

    public final String d() {
        AssetData assetData = this.f59484a;
        String imageUrl = assetData != null ? assetData.getImageUrl() : null;
        if (imageUrl == null || imageUrl.length() == 0 || assetData == null) {
            return "";
        }
        return c.i(assetData.getWidth() <= 0 ? ((in.swiggy.android.commons.utils.contextservice.b) this.b).b.d() : assetData.getWidth(), assetData.getHeight() <= 0 ? -1 : assetData.getHeight(), 192, this.b, this.f59485c, assetData.getImageUrl(), false, false);
    }
}
