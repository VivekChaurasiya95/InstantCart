package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.type.LatLng;
import com.swiggy.presentation.food.v2.GroupCartInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GroupUserType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GroupUserType groupUserType;
        GroupCartInfo groupCartInfo = (GroupCartInfo) obj;
        groupCartInfo.getClass();
        String title = groupCartInfo.getTitle();
        int status_code = groupCartInfo.getStatus_code();
        String status_message = groupCartInfo.getStatus_message();
        LatLng host_location = groupCartInfo.getHost_location();
        double longitude = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        Double dValueOf = Double.valueOf(host_location != null ? host_location.getLatitude() : 0.0d);
        LatLng host_location2 = groupCartInfo.getHost_location();
        if (host_location2 != null) {
            longitude = host_location2.getLongitude();
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.e(dValueOf, Double.valueOf(longitude));
        com.swiggy.presentation.food.v2.GroupUserType group_user_type = groupCartInfo.getGroup_user_type();
        if (Intrinsics.e(group_user_type, com.swiggy.presentation.food.v2.GroupUserType.GROUP_USER_TYPE_GUEST.INSTANCE)) {
            groupUserType = GroupUserType.GUEST;
        } else {
            groupUserType = Intrinsics.e(group_user_type, com.swiggy.presentation.food.v2.GroupUserType.GROUP_USER_TYPE_HOST.INSTANCE) ? GroupUserType.HOST : GroupUserType.INVALID;
        }
        return new in.swiggy.android.tejas.commons.oldapi.models.restaurant.c(title, Integer.valueOf(status_code), status_message, groupUserType, eVar);
    }
}
