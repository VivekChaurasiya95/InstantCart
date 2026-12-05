package in.swiggy.android.tejas.im.product;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.im.v1.Item;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final FontTransformer fontTransformer;

    public a(FontTransformer fontTransformer, c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
        this.fontTransformer = fontTransformer;
    }

    public static String a(a aVar, FontName fontName) {
        fontName.getClass();
        LabelFont labelFontTransform = aVar.fontTransformer.transform(fontName);
        if (labelFontTransform != null) {
            return labelFontTransform.name();
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Item item = (Item) obj;
        item.getClass();
        InstamartProduct instamartProductTransform = ImItemTransformer.INSTANCE.transform(item, new in.swiggy.android.swiggylynx.webchromeclient.a(this, 7));
        c cVar = this.analyticsTransformer;
        Analytics analytics = item.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new IMProductWithAnalytics(instamartProductTransform, (AnalyticsData) cVar.transform(analytics), null, null, null, false, 60, null);
    }
}
