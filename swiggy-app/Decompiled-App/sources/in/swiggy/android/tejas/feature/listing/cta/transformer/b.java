package in.swiggy.android.tejas.feature.listing.cta.transformer;

import android.net.Uri;
import com.swiggy.presentation.food.v2.RestaurantCtaWithParams;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.utils.e;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final String TAG = "CtaWithParamsTransform";

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String str;
        RestaurantCtaWithParams restaurantCtaWithParams = (RestaurantCtaWithParams) obj;
        restaurantCtaWithParams.getClass();
        if (Intrinsics.e(restaurantCtaWithParams, new RestaurantCtaWithParams(null, null, null, null, null, 31, null))) {
            return null;
        }
        String link = restaurantCtaWithParams.getLink();
        try {
            Uri uriA = Uri.parse(restaurantCtaWithParams.getLink());
            for (Map.Entry<String, String> entry : restaurantCtaWithParams.getParams().entrySet()) {
                uriA.getClass();
                uriA = e.a(uriA, entry.getKey(), entry.getValue());
            }
            String string = uriA.toString();
            string.getClass();
            str = string;
        } catch (Exception e2) {
            w.l(TAG, e2);
            str = link;
        }
        return new CTA(str, restaurantCtaWithParams.getText(), restaurantCtaWithParams.getType(), null, null, null, null, null, null, null, null, null, 4088, null);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
