package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.IShoppingListSearchResolver;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.ShoppingListSearchActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0002¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ShoppingListSearchLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/IShoppingListSearchResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "shoppingListSearchResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/IShoppingListSearchResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "renderTarget", "", "childIntent", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "getBundle", "Landroid/os/Bundle;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListSearchLinkProcessor extends BaseLinkProcessor<IShoppingListSearchResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IShoppingListSearchResolver iShoppingListSearchResolver) {
        super(swiggyApplication, iShoppingListSearchResolver);
        swiggyApplication.getClass();
        iShoppingListSearchResolver.getClass();
    }

    private final Bundle getBundle(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        Uri data = intent.getData();
        if (data != null) {
            String queryParameter = data.getQueryParameter("query");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = data.getQueryParameter("metadata");
            String queryParameter3 = data.getQueryParameter("randomTrackingId");
            String queryParameter4 = data.getQueryParameter("parentData");
            extras.putString("deeplink_uri", intent.getDataString());
            if (queryParameter.length() > 0) {
                extras.putString("query", queryParameter);
            }
            if (queryParameter2 != null) {
                extras.putString("metadata", queryParameter2);
            }
            if (queryParameter3 != null) {
                extras.putString("randomTrackingId", queryParameter3);
            }
            if (!extras.containsKey("parentData") || queryParameter4 != null) {
                extras.putString("parentData", queryParameter4);
            }
        }
        return extras;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) ShoppingListSearchActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(getBundle(intent));
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        childIntent.putExtra("launchReferrer", childIntent.getStringExtra("launchReferrer"));
        super.renderTarget(childIntent, activity);
    }
}
