package in.swiggy.android.swiggylynx.plugin.dinersCart;

import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DigitalMenuPinSyncPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.MenuConfigPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.RefreshMenuPayLoad;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f65277a = new e();
    public static final com.swiggy.lynx.plugin.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65282g;

    static {
        DinersCartPayLoad.Companion companion = DinersCartPayLoad.INSTANCE;
        b = new com.swiggy.lynx.plugin.d("DINEOUT_GET_LOCAL_CART", companion.serializer());
        f65278c = new com.swiggy.lynx.plugin.d("DINEOUT_CLEAR_LOCAL_CART", companion.serializer());
        f65279d = new com.swiggy.lynx.plugin.d("DINEOUT_UPDATE_LOCAL_CART", companion.serializer());
        f65280e = new com.swiggy.lynx.plugin.d("GET_DIGITAL_MENU_CONFIG", MenuConfigPayLoad.INSTANCE.serializer());
        f65281f = new com.swiggy.lynx.plugin.d("DM_REFRESH_MENU", RefreshMenuPayLoad.INSTANCE.serializer());
        f65282g = new com.swiggy.lynx.plugin.d("DIGITAL_MENU_PIN_DATA_SYNC", DigitalMenuPinSyncPayLoad.INSTANCE.serializer());
    }
}
