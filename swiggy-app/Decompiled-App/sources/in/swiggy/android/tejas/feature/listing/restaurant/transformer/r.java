package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.ExpectationNotifierIcon;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconData;

/* JADX INFO: loaded from: classes7.dex */
public final class r implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ExpectationNotifierIcon expectationNotifierIcon = (ExpectationNotifierIcon) obj;
        expectationNotifierIcon.getClass();
        IconData iconData = new IconData(0);
        iconData.c(expectationNotifierIcon.getAnimation());
        iconData.f(expectationNotifierIcon.getImage_id());
        iconData.d(expectationNotifierIcon.getAnimation_count());
        iconData.e(expectationNotifierIcon.getClickable());
        return iconData;
    }
}
