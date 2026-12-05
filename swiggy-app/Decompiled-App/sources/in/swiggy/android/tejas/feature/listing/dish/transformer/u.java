package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.ServeSize;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ServeSize serveSize = (ServeSize) obj;
        serveSize.getClass();
        return new in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize(serveSize.getVariant_id(), serveSize.getVariant_group_id(), serveSize.getText(), null, serveSize.getText_color(), serveSize.getBackground_color(), serveSize.getTail_image_id(), 8, null);
    }
}
