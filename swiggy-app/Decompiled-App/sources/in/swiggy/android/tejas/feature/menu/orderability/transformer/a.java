package in.swiggy.android.tejas.feature.menu.orderability.transformer;

import com.swiggy.presentation.food.v2.CustomIcon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CustomIcon customIcon = (CustomIcon) obj;
        customIcon.getClass();
        if (Intrinsics.e(customIcon, new CustomIcon(null, null, null, null, 15, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.commons.feature.menu.orderability.model.CustomIcon(customIcon.getBg_gradient_color_start(), customIcon.getBg_gradient_color_end(), customIcon.getIcon_image());
    }
}
