package in.swiggy.android.menucommons.utils;

import com.bumptech.glide.d;
import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static AppTypeRatingConfig a(AppType appType) {
        appType.getClass();
        if (d.g0(appType)) {
            return AppTypeRatingConfig.Swiggy;
        }
        return d.h0(appType) ? AppTypeRatingConfig.Toing : AppTypeRatingConfig.Swiggy;
    }
}
