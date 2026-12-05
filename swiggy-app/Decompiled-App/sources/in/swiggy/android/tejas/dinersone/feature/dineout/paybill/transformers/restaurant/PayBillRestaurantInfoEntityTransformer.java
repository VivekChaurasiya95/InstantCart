package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.LocationInfo;
import com.swiggy.presentation.dinersone.v1.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info.RestaurantInfoBackground;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info.RestaurantInfoData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info.RestaurantInfoEntity;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.LocationInfoTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/PayBillRestaurantInfoEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/RestaurantBackgroundTransformer;", "restaurantBackgroundTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/RestaurantDistanceTransformer;", "restaurantDistanceTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LocationInfoTransformer;", "locationInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/RestaurantBackgroundTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/RestaurantDistanceTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LocationInfoTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/RestaurantBackgroundTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/RestaurantDistanceTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LocationInfoTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillRestaurantInfoEntityTransformer implements c {

    @NotNull
    private final LocationInfoTransformer locationInfoTransformer;

    @NotNull
    private final RestaurantBackgroundTransformer restaurantBackgroundTransformer;

    @NotNull
    private final RestaurantDistanceTransformer restaurantDistanceTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public PayBillRestaurantInfoEntityTransformer(@NotNull g gVar, @NotNull RestaurantBackgroundTransformer restaurantBackgroundTransformer, @NotNull RestaurantDistanceTransformer restaurantDistanceTransformer, @NotNull LocationInfoTransformer locationInfoTransformer) {
        gVar.getClass();
        restaurantBackgroundTransformer.getClass();
        restaurantDistanceTransformer.getClass();
        locationInfoTransformer.getClass();
        this.textInfoV2Transformer = gVar;
        this.restaurantBackgroundTransformer = restaurantBackgroundTransformer;
        this.restaurantDistanceTransformer = restaurantDistanceTransformer;
        this.locationInfoTransformer = locationInfoTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public RestaurantInfoEntity transform(@NotNull RestaurantInfo t) {
        t.getClass();
        if (Intrinsics.e(t, new RestaurantInfo(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        g gVar = this.textInfoV2Transformer;
        TextInfo name = t.getName();
        if (name == null) {
            name = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(name);
        if (textInfoV2Transform == null) {
            return null;
        }
        g gVar2 = this.textInfoV2Transformer;
        TextInfo location = t.getLocation();
        if (location == null) {
            location = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(location);
        LocationInfoTransformer locationInfoTransformer = this.locationInfoTransformer;
        LocationInfo location_info = t.getLocation_info();
        if (location_info == null) {
            location_info = new LocationInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo locationInfoTransform = locationInfoTransformer.transform(location_info);
        RestaurantBackgroundTransformer restaurantBackgroundTransformer = this.restaurantBackgroundTransformer;
        RestaurantInfo.Background background = t.getBackground();
        if (background == null) {
            background = new RestaurantInfo.Background(null, null, null, null, 15, null);
        }
        RestaurantInfoBackground restaurantInfoBackgroundTransform = restaurantBackgroundTransformer.transform(background);
        RestaurantDistanceTransformer restaurantDistanceTransformer = this.restaurantDistanceTransformer;
        RestaurantInfo.Distance distance = t.getDistance();
        if (distance == null) {
            distance = new RestaurantInfo.Distance(null, null, null, 7, null);
        }
        return new RestaurantInfoEntity(new RestaurantInfoData(textInfoV2Transform, textInfoV2Transform2, locationInfoTransform, restaurantInfoBackgroundTransform, restaurantDistanceTransformer.transform(distance)));
    }
}
