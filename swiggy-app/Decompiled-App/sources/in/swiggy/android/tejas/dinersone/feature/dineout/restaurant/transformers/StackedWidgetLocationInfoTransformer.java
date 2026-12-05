package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.presentation.food.v2.StackedWidgetCity;
import com.swiggy.presentation.food.v2.StackedWidgetLocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.City;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/StackedWidgetLocationInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/StackedWidgetLocationInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "Lcom/swiggy/presentation/food/v2/StackedWidgetCity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/City;", "cityTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/StackedWidgetLocationInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/LocationInfo;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetLocationInfoTransformer implements c {

    @NotNull
    private final c cityTransformer;

    public StackedWidgetLocationInfoTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.cityTransformer = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LocationInfo transform(@NotNull StackedWidgetLocationInfo t) {
        t.getClass();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (Intrinsics.e(t, new StackedWidgetLocationInfo(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        String distance_string = t.getDistance_string();
        String address = t.getAddress();
        String formatted_address = t.getFormatted_address();
        String navigation_url = t.getNavigation_url();
        String lat = t.getLat();
        String str = t.getLong();
        String landmark_name = t.getLandmark_name();
        c cVar = this.cityTransformer;
        StackedWidgetCity city = t.getCity();
        if (city == null) {
            city = new StackedWidgetCity(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        return new LocationInfo(distance_string, address, formatted_address, navigation_url, lat, str, landmark_name, (City) cVar.transform(city), null, null, null, null, null, 7936, null);
    }
}
