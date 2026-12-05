package in.swiggy.android.transformersPlugin.feature.home.transformers.eatapp;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Margin;
import com.swiggy.presentation.dinersone.v1.DynamicBanner;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerLogoStyle;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.events.grid.transformers.d;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f67924a;
    public final d b;

    public a(c cVar, d dVar) {
        cVar.getClass();
        this.f67924a = cVar;
        this.b = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DynamicBanner.LogoStyle logoStyle = (DynamicBanner.LogoStyle) obj;
        logoStyle.getClass();
        if (logoStyle.equals(new DynamicBanner.LogoStyle(null, null, null, null, 15, null))) {
            return null;
        }
        Dimension height = logoStyle.getHeight();
        if (height == null) {
            height = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        c cVar = this.f67924a;
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(height);
        Dimension width = logoStyle.getWidth();
        if (width == null) {
            width = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(width);
        Margin margin = logoStyle.getMargin();
        if (margin == null) {
            margin = new Margin(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        return new DynamicBannerLogoStyle(dimension, dimension2, (WidgetMargin) this.b.transform(margin));
    }
}
