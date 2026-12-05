package in.swiggy.android.tejas.utils;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    @NotNull
    public static final j INSTANCE = new j();

    private j() {
    }

    public static WidgetType a(com.swiggy.presentation.food.v2.WidgetType widgetType, WidgetType widgetType2) {
        String name;
        widgetType.getClass();
        widgetType2.getClass();
        if (!Intrinsics.e(com.facebook.appevents.ml.g.D(widgetType), com.facebook.appevents.ml.g.D(com.swiggy.presentation.food.v2.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) && !(widgetType instanceof com.swiggy.presentation.food.v2.WidgetType.Unrecognized)) {
            try {
                return WidgetType.valueOf(com.facebook.appevents.ml.g.D(widgetType));
            } catch (Throwable th) {
                if (j.class.isAnonymousClass()) {
                    name = j.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = j.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, th);
            }
        }
        return widgetType2;
    }
}
