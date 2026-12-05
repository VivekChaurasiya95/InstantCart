package in.swiggy.android.swiggylynx.plugin.cart;

import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightPayload;
import in.swiggy.android.swiggylynx.plugin.cart.exitflow.ExitFlowPayload;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.GetLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.manageSwipeGesture.ManageSwipeGestureRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2RequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CustomizeLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.webviewloaded.WebViewLoadedPayload;
import in.swiggy.android.swiggylynx.plugin.gifting.GetGiftingLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.gifting.UpdateGiftingCartRequestPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ f f65029a = new f();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65040m;
    public static final com.swiggy.lynx.plugin.d n;
    public static final com.swiggy.lynx.plugin.d o;

    static {
        GetLocalCartRequestPayload.Companion companion = GetLocalCartRequestPayload.INSTANCE;
        b = new com.swiggy.lynx.plugin.d("GET_LOCAL_CART", companion.serializer());
        f65030c = new com.swiggy.lynx.plugin.d("ADD_NEW_ADDRESS", AddNewAddressRequestPayload.INSTANCE.serializer());
        f65031d = new com.swiggy.lynx.plugin.d("UPDATE_LOCAL_CART", UpdateLocalCartRequestPayload.INSTANCE.serializer());
        f65032e = new com.swiggy.lynx.plugin.d("CLEAR_LOCAL_CART", companion.serializer());
        f65033f = new com.swiggy.lynx.plugin.d("CUSTOMISE_CART_ITEM", CustomizeLocalCartRequestPayload.INSTANCE.serializer());
        OpenSuperV2RequestPayload.Companion companion2 = OpenSuperV2RequestPayload.INSTANCE;
        f65034g = new com.swiggy.lynx.plugin.d("OPEN_SUPER_V2", companion2.serializer());
        f65035h = new com.swiggy.lynx.plugin.d("OPEN_SUPER_V3", companion2.serializer());
        f65036i = new com.swiggy.lynx.plugin.d("MANAGE_SWIPE_GESTURE", ManageSwipeGestureRequestPayload.INSTANCE.serializer());
        GetGiftingLocalCartRequestPayload.Companion companion3 = GetGiftingLocalCartRequestPayload.INSTANCE;
        f65037j = new com.swiggy.lynx.plugin.d("GET_GIFTING_LOCAL_CART", companion3.serializer());
        f65038k = new com.swiggy.lynx.plugin.d("UPDATE_GIFTING_LOCAL_CART", UpdateGiftingCartRequestPayload.INSTANCE.serializer());
        f65039l = new com.swiggy.lynx.plugin.d("CLEAR_GIFTING_LOCAL_CART", companion3.serializer());
        f65040m = new com.swiggy.lynx.plugin.d("CHANGE_WEBVIEW_HEIGHT", ChangeWebViewHeightPayload.INSTANCE.serializer());
        n = new com.swiggy.lynx.plugin.d("WEBVIEW_LOADED", WebViewLoadedPayload.INSTANCE.serializer());
        o = new com.swiggy.lynx.plugin.d("EXIT_FLOW", ExitFlowPayload.INSTANCE.serializer());
    }
}
