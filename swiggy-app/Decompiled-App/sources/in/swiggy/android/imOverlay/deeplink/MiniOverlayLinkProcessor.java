package in.swiggy.android.imOverlay.deeplink;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002J.\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/imOverlay/deeplink/MiniOverlayLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/imOverlay/deeplink/IMiniOverlayResolver;", "mApp", "Landroid/app/Application;", "bottomSheetResolver", "<init>", "(Landroid/app/Application;Lin/swiggy/android/imOverlay/deeplink/IMiniOverlayResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "getBundle", "Landroid/os/Bundle;", "safelyAddStringQueryParamInArgs", "", "uri", "Landroid/net/Uri;", "args", PayU3DS2Constants.KEY, "", "default", "instamart-overlay"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MiniOverlayLinkProcessor extends BaseLinkProcessor<IMiniOverlayResolver> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniOverlayLinkProcessor(@NotNull Application application, @NotNull IMiniOverlayResolver iMiniOverlayResolver) {
        super(application, iMiniOverlayResolver);
        application.getClass();
        iMiniOverlayResolver.getClass();
    }

    private final Bundle getBundle(Intent intent) {
        String dataString = intent.getDataString();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        Bundle bundle = extras;
        bundle.putString("landingActivity", "imNativePDP");
        bundle.putString("deeplink_uri", dataString);
        bundle.putString("launchReferrer", dataString);
        bundle.putBoolean("refresh_cart_after_mini_pdp", true);
        Bundle extras2 = intent.getExtras();
        Uri uri = null;
        Serializable serializable = extras2 != null ? extras2.getSerializable("parentData") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        if (arrayList != null) {
            bundle.putSerializable("parentData", arrayList);
        }
        if (dataString != null) {
            try {
                uri = Uri.parse(dataString);
            } catch (Exception unused) {
            }
        }
        Uri uri2 = uri;
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "searchString", null, 8, null);
        safelyAddStringQueryParamInArgs(uri2, bundle, "screen_name", "store-menu-instamart");
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "pageId", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "product_id", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "parentProductId", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "spinId", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "screen_type", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "imageId", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, EntityTileTextContainer.TITLE, null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "page_type", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "enrichedUrl", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "oos_similar_items", null, 8, null);
        safelyAddStringQueryParamInArgs$default(this, uri2, bundle, "parent_item_id", null, 8, null);
        return bundle;
    }

    private final void safelyAddStringQueryParamInArgs(Uri uri, Bundle args, String key, String str) {
        String queryParameter;
        if (uri != null && (queryParameter = uri.getQueryParameter(key)) != null) {
            args.putString(key, queryParameter);
        } else if (str != null) {
            args.putString(key, str);
        }
    }

    public static /* synthetic */ void safelyAddStringQueryParamInArgs$default(MiniOverlayLinkProcessor miniOverlayLinkProcessor, Uri uri, Bundle bundle, String str, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        miniOverlayLinkProcessor.safelyAddStringQueryParamInArgs(uri, bundle, str, str2);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) MiniOverlayWrapperActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(getBundle(intent));
        return intent2;
    }
}
