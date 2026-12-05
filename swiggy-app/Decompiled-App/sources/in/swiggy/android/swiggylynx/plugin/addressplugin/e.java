package in.swiggy.android.swiggylynx.plugin.addressplugin;

import in.swiggy.android.swiggylynx.model.address.edit.EditAddressDirectionsRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditAddressRequestPayload;
import in.swiggy.android.swiggylynx.model.address.edit.EditReceiverDetailsRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.decx_chat.UpdateAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.location.getLocation.GPSLocationV2RequestPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f64984a = new e();
    public static final com.swiggy.lynx.plugin.d b = new com.swiggy.lynx.plugin.d("EDIT_ADDRESS", EditAddressRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f64985c = new com.swiggy.lynx.plugin.d("EDIT_DIRECTIONS_TO_REACH", EditAddressDirectionsRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f64986d = new com.swiggy.lynx.plugin.d("EDIT_RECEIVER_DETAILS", EditReceiverDetailsRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f64987e = new com.swiggy.lynx.plugin.d("GENERIC_ADD_NEW_ADDRESS", AddNewAddressRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f64988f = new com.swiggy.lynx.plugin.d("GET_GPS_LOCATION", com.swiggy.lynx.model.request.f.Companion.serializer());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f64989g = new com.swiggy.lynx.plugin.d("GET_GPS_LOCATION_V2", GPSLocationV2RequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f64990h = new com.swiggy.lynx.plugin.d("CHANGE_ORDER_DELIVERY_ADDRESS", UpdateAddressRequestPayload.INSTANCE.serializer());
}
