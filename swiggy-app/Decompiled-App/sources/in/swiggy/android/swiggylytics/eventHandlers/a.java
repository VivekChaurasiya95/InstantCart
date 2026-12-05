package in.swiggy.android.swiggylytics.eventHandlers;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.collection.d1;
import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.grouporder.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.dns.m;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.vegmode.VegModeView;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventStorage;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventsDatabase;
import in.swiggy.swiggylytics.core.interceptors.GzipInterceptor;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.l;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.g;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.json.r;
import okhttp3.Handshake;
import okhttp3.internal.connection.ConnectPlan;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66123a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f66123a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f66123a;
        boolean zEquals = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new CommonEventStorage(CommonEventsDatabase.Companion.a(((c) obj).n), CustomEventType.HighPriority);
            case 1:
                return Long.valueOf(m.a((m) obj));
            case 2:
                BaseAddressSelectorItem baseAddressSelectorItem = (BaseAddressSelectorItem) obj;
                int i3 = BaseAddressSelectorItem.p;
                return Double.valueOf(Math.ceil(((double) baseAddressSelectorItem.getResources().getDimension(e.dls_ck_swiggy_one_width)) / ((double) baseAddressSelectorItem.getSwiggyOneWidthInDp())));
            case 3:
                int i4 = VegModeView.f82245i;
                return Integer.valueOf(((VegModeView) obj).getResources().getDimensionPixelSize(e.dls_ck_dimen_1dp));
            case 4:
                in.swiggy.grouporder.m mVar = (in.swiggy.grouporder.m) obj;
                SharedPreferences sharedPreferences = mVar.f84530f;
                k kVar = mVar.f84529e;
                String string = sharedPreferences.getString("group_order_config_v2", "{\"config\":{\"poll_interval\":10000,\"success_auto_dismiss\":2000,\"debounce_interval\":1500,\"toast_duration\":5000,\"intermediate_cart_home_deeplink\":\"swiggy://webviewV2?isFromBottomBar=true&webview_url=https://payments.swiggy.com/?state=SHARED_CART&group_cart_id=<group_cart_id>\",\"intermediate_cart_menu_deeplink\":\"swiggy://webviewV2?isFromBottomBar=false&webview_url=https://payments.swiggy.com/?state=SHARED_CART&group_cart_id=<group_cart_id>\",\"sharable_link_pretext\":\"Hello,\\nPlease join me in placing this group order together!\"},\"home_crouton\":{\"crouton_title\":\"Group Order:\",\"checkout_title\":\"Review Order\",\"view_full_menu\":\"View Full Menu\",\"order_placed_title_prefix\":\"Group Order\",\"order_placed_title\":\"placed\",\"order_placed_subtitle\":\"Sit back and relax. The party is on the way!\"},\"menu_header\":{\"ftue_capping\":0,\"ftue_banner\":\"group_order/group_order_pmm_menu.png\"},\"menu_crouton\":{\"subtitle\":\"Added by me\",\"cta_title\":\"View group cart\",\"item_count\":\"<item_count> Items\",\"item_count_default\":\"0 Items\"},\"create_group_half_card\":{\"ftue_capping\":3,\"loading_title\":\"Loading QR code for guests to join\",\"ftue_screen\":{\"title\":\"Team up and order\",\"image\":\"https://media-assets.swiggy.com/swiggy/image/upload/test/group_order/onboarding_illustration.png\",\"video_id\":\"group_order/group_order_pmm.mp4\",\"asset_type\":\"video\",\"subtitle\":\"Invite Everyone.\\nBuild cart together.\\nReview & place single order\",\"primary_cta\":\"Show QR Code\",\"secondary_cta\":\"Share a Link\"},\"qr_screen\":{\"title\":\"Let’s get your party started!\",\"subtitle\":\"Share this QR with others to start group order\",\"primary_cta\":\"Start ordering!\",\"secondary_cta\":\"Share a link instead\"}},\"join_group_half_card\":{\"success_title\":\"You've successfully joined <first_name>'s group order\",\"loading_title\":\"Joining group order\",\"title\":\"<first_name> is inviting you to join the party!\",\"subtitle\":\"Join the group order and add your favourites.\",\"image\":\"https://media-assets.swiggy.com/swiggy/image/upload/test/group_order/onboarding_illustration.png\",\"video_id\":\"group_order/group_order_pmm.mp4\",\"asset_type\":\"video\",\"primary_cta\":\"Proceed To Join Group\",\"secondary_cta\":\"Not now\"},\"leave_group_half_card\":{\"success_title\":\"You've successfully left <first_name>'s group order\",\"loading_title\":\"Exiting group cart\",\"title\":\"Sad to see you go!\",\"subtitle\":\"Are you sure you want to leave <first_name>’s group?\",\"primary_cta\":\"Leave Group\",\"secondary_cta\":\"Go Back\"},\"delete_group_half_card\":{\"success_title\":\"You've successfully deleted your group order\",\"loading_title\":\"Deleting group cart\",\"title\":\"Change of plans?\",\"subtitle\":\"Are you sure you want to end the group?\",\"primary_cta\":\"End Group order\",\"secondary_cta\":\"Continue Group Order\"},\"toast\":{\"generic_error\":\"Something went wrong, please retry\",\"cart_lock\":\"Cart locked! Host is placing the order :)\",\"items_reverted_error\":\"Restaurant may have removed a few items you added recently\"},\"loaders\":{\"generic_title\":\"<first_name>’s Group Order\"},\"errors\":{\"generic_title\":\"<first_name>’s Group Order\",\"generic_error\":\"Something went wrong, please try again later\",\"login_error\":\"Please login to interact with group cart\",\"retry\":\"Try again\",\"dismiss\":\"Got it\"},\"cart_nudge\":{\"title\":\"Create your group order\",\"image\":\"https://media-assets.swiggy.com/swiggy/image/upload/test/group_order/onboarding_illustration.png\",\"video_id\":\"group_order/group_order_pmm.mp4\",\"asset_type\":\"video\",\"subtitle\":\"Ordering with friends? Let them add their choices!\",\"primary_cta\":\"Invite Friends to Order\",\"nudge_frequency\":5}}");
                if (string == null || StringsKt.T(string)) {
                    String strC = kVar.c(d.group_order_config);
                    if (strC == null) {
                        return null;
                    }
                    r rVar = t.f32023a;
                    rVar.getClass();
                    return (u) rVar.b(strC, j.x(u.Companion.serializer()));
                }
                try {
                    r rVar2 = t.f32023a;
                    rVar2.getClass();
                    return (u) rVar2.b(string, j.x(u.Companion.serializer()));
                } catch (Exception e2) {
                    w.l("m", e2);
                    String strC2 = kVar.c(d.group_order_config);
                    if (strC2 == null) {
                        return null;
                    }
                    r rVar3 = t.f32023a;
                    rVar3.getClass();
                    return (u) rVar3.b(strC2, j.x(u.Companion.serializer()));
                }
            case 5:
                Context context = ((GzipInterceptor) obj).f85570a;
                context.getClass();
                try {
                    String strA = IOUtils.a(context, "enable_gzip_analytics", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    if (strA != null) {
                        zEquals = strA.equals("true");
                        break;
                    }
                } catch (Exception unused) {
                }
                return Boolean.valueOf(zEquals);
            case 6:
                return new d1((Object[]) obj);
            case 7:
                return obj;
            case 8:
                return ((l) ((ArrayList) obj).get(0)).c();
            case 9:
                g gVar = (g) obj;
                return Integer.valueOf(j1.d(gVar, gVar.f88491k));
            default:
                return ConnectPlan.connectTls$lambda$1((Handshake) obj);
        }
    }
}
