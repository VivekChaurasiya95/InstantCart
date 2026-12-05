package in.swiggy.android.swiggylynx.plugin.dash;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2RequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.voicesearch.OpenVoiceSearchRequestPayload;
import in.swiggy.android.swiggylynx.plugin.dash.imageupload.ImageUploadPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartSessionInfoPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartUpdateCartItemsPayload;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartUpdateLocalCartPayload;
import in.swiggy.android.swiggylynx.plugin.dash.kyc.KycInitPayload;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d f65178a = new d();
    public static final com.swiggy.lynx.plugin.d b = new com.swiggy.lynx.plugin.d("ADD_NEW_ADDRESS", AddNewAddressRequestPayload.INSTANCE.serializer());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.swiggy.lynx.plugin.d f65189m;

    static {
        ImageUploadPayload.Companion companion = ImageUploadPayload.INSTANCE;
        f65179c = new com.swiggy.lynx.plugin.d("IMAGE_UPLOAD", companion.serializer());
        f65180d = new com.swiggy.lynx.plugin.d("GOOGLE_IMAGE_UPLOAD", companion.serializer());
        f65181e = new com.swiggy.lynx.plugin.d("KYC_INIT", KycInitPayload.INSTANCE.serializer());
        com.swiggy.lynx.model.request.e eVar = f.Companion;
        f65182f = new com.swiggy.lynx.plugin.d("GET_CURRENT_ADDRESS", eVar.serializer());
        f65183g = new com.swiggy.lynx.plugin.d("IM_GET_LOCAL_CART", eVar.serializer());
        f65184h = new com.swiggy.lynx.plugin.d("IM_UPDATE_LOCAL_CART", InstamartUpdateLocalCartPayload.INSTANCE.serializer());
        f65185i = new com.swiggy.lynx.plugin.d("IM_UPDATE_LOCAL_CART_ITEMS", InstamartUpdateCartItemsPayload.INSTANCE.serializer());
        f65186j = new com.swiggy.lynx.plugin.d("IM_CLEAR_LOCAL_CART", eVar.serializer());
        f65187k = new com.swiggy.lynx.plugin.d("UPDATE_IM_SHARED_PREFERENCE", InstamartSessionInfoPayload.INSTANCE.serializer());
        f65188l = new com.swiggy.lynx.plugin.d("OPEN_SUPER_V3", OpenSuperV2RequestPayload.INSTANCE.serializer());
        f65189m = new com.swiggy.lynx.plugin.d("OPEN_NATIVE_VOICE_SEARCH", OpenVoiceSearchRequestPayload.INSTANCE.serializer());
    }
}
