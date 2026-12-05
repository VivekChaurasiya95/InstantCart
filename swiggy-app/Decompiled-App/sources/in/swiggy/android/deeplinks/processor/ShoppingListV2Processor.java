package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.IShoppingListV2Resolver;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.ShoppingListV2Activity;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.ShoppingListMenuAction;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.PageType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ShoppingListV2Processor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/IShoppingListV2Resolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "shoppingListV2Resolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/IShoppingListV2Resolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "getBundle", "Landroid/os/Bundle;", "getListTypeQueryParam", "", "listType", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListV2Processor extends BaseLinkProcessor<IShoppingListV2Resolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListV2Processor(@NotNull SwiggyApplication swiggyApplication, @NotNull IShoppingListV2Resolver iShoppingListV2Resolver) {
        super(swiggyApplication, iShoppingListV2Resolver);
        swiggyApplication.getClass();
        iShoppingListV2Resolver.getClass();
    }

    private final Bundle getBundle(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        Uri data = intent.getData();
        extras.putString("landingActivity", "shopping-list");
        extras.putString("deeplink_uri", intent.getDataString());
        extras.putString("launchReferrer", intent.getDataString());
        if (data != null) {
            String queryParameter = data.getQueryParameter("listId");
            String queryParameter2 = data.getQueryParameter("listType");
            String queryParameter3 = data.getQueryParameter("shoppingListMenuAction");
            String queryParameter4 = data.getQueryParameter("isFullScreen");
            boolean z = queryParameter4 != null ? Boolean.parseBoolean(queryParameter4) : false;
            if (queryParameter != null) {
                extras.putString("key_listId", queryParameter);
            }
            String listTypeQueryParam = getListTypeQueryParam(queryParameter2);
            if (listTypeQueryParam != null) {
                extras.putString("listType", listTypeQueryParam);
            }
            in.swiggy.android.instamart_widgets.di.a.F(extras, "key_page_type", z ? PageType.FULL_SCREEN : PageType.HALF_CARD);
            in.swiggy.android.instamart_widgets.di.a.F(extras, "shoppingListMenuAction", Intrinsics.e(queryParameter3, "saveList") ? ShoppingListMenuAction.ACTION_SAVE_CONTEXTUAL_LIST : ShoppingListMenuAction.ACTION_INVALID);
        }
        return extras;
    }

    private final String getListTypeQueryParam(String listType) {
        if (Intrinsics.e(listType, "USER_LIST_TYPE_DS_POWERED")) {
            return "ENTITY_LIST_TYPE_DS_POWERED";
        }
        if (Intrinsics.e(listType, "USER_LIST_TYPE_PAST_ORDER")) {
            return "ENTITY_LIST_TYPE_PAST_ORDER";
        }
        return null;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) ShoppingListV2Activity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(getBundle(intent));
        return intent2;
    }
}
