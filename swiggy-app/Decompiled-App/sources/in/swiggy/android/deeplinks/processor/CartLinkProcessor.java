package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.a1;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.deeplinks.resolver.ICartLinkResolver;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/deeplinks/processor/CartLinkProcessor;", "Lin/swiggy/android/deeplinks/processor/HomeTabBaseLinkProcessor;", "Lin/swiggy/android/foodcart/deeplinks/resolver/ICartLinkResolver;", "mApp", "Landroid/app/Application;", "iCartLinkResolver", "<init>", "(Landroid/app/Application;Lin/swiggy/android/foodcart/deeplinks/resolver/ICartLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "getIntentForHomeActivity", "Landroid/os/Bundle;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "getBundle", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartLinkProcessor extends HomeTabBaseLinkProcessor<ICartLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartLinkProcessor(@NotNull Application application, @NotNull ICartLinkResolver iCartLinkResolver) {
        super(application, iCartLinkResolver);
        application.getClass();
        iCartLinkResolver.getClass();
    }

    private final Bundle getBundle(Intent intent) {
        Uri uri;
        String name;
        String dataString = intent.getDataString();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("landingActivity", "cart");
        extras.putString("deeplink_uri", dataString);
        extras.putString("launchReferrer", dataString);
        extras.putString("cartSource", "Cart_Deeplink");
        extras.putString("cartEntry", "Cart_Deeplink");
        if (dataString != null) {
            try {
                uri = Uri.parse(dataString);
            } catch (Exception e2) {
                if (CartLinkProcessor.class.isAnonymousClass()) {
                    name = CartLinkProcessor.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = "CartLinkProcessor";
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
                return extras;
            }
        } else {
            uri = null;
        }
        if (com.google.android.play.core.appupdate.b.v0(uri != null ? uri.getQueryParameter("cartSource") : null)) {
            extras.putString("cartSource", uri != null ? uri.getQueryParameter("cartSource") : null);
        }
        if (com.google.android.play.core.appupdate.b.v0(uri != null ? uri.getQueryParameter("cartEntry") : null)) {
            extras.putString("cartEntry", uri != null ? uri.getQueryParameter("cartEntry") : null);
        }
        return extras;
    }

    @Override // in.swiggy.android.deeplinks.processor.HomeTabBaseLinkProcessor
    @NotNull
    public Bundle getIntentForHomeActivity(@NotNull Intent intent, @NotNull AppCompatActivity activity) {
        intent.getClass();
        activity.getClass();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("launchActivity", activity.getClass().getSimpleName());
        extras.putString("launchReferrer", intent.getStringExtra("launchReferrer"));
        extras.putString("cartSource", "Cart_Deeplink");
        extras.putString("cartEntry", "Cart_Deeplink");
        return extras;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String queryParameter = Uri.parse(intent.getDataString()).getQueryParameter("retainedCartOrderId");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (StringsKt.T(queryParameter)) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) ViewCartLynxActivity.class);
            intent2.setAction(intent.getAction());
            intent2.setData(intent.getData());
            intent2.putExtras(getBundle(intent));
            return intent2;
        }
        Bundle bundleG = a1.g("landingActivity", "cart", "retainedCartOrderId", queryParameter);
        Intent intent3 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent3.setAction(intent.getAction());
        intent3.setData(intent.getData());
        intent3.putExtras(bundleG);
        return intent3;
    }
}
