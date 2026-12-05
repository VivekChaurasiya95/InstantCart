package in.swiggy.android.tejas.feature.menu.restlicense.transformer;

import com.swiggy.presentation.food.v2.RestaurantLicenseInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.g1;
import in.swiggy.android.tejas.feature.menu.restlicense.model.b;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c stringArrayTransformer;

    public a(g1 g1Var) {
        this.stringArrayTransformer = g1Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestaurantLicenseInfo restaurantLicenseInfo = (RestaurantLicenseInfo) obj;
        restaurantLicenseInfo.getClass();
        List listAsList = null;
        if (restaurantLicenseInfo.equals(new RestaurantLicenseInfo(null, null, null, null, null, 31, null))) {
            return null;
        }
        String type = restaurantLicenseInfo.getType();
        String image_id = restaurantLicenseInfo.getImage_id();
        String disclaimer = restaurantLicenseInfo.getDisclaimer();
        String[] strArr = (String[]) this.stringArrayTransformer.transform(restaurantLicenseInfo.getText());
        if (strArr != null) {
            listAsList = Arrays.asList(strArr);
            listAsList.getClass();
        }
        return new b(new in.swiggy.android.tejas.feature.menu.restlicense.model.a(type, image_id, disclaimer, listAsList));
    }
}
