package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.deeplinks.resolver.interfaces.IShoppingListLinkResolver;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ShoppingListLinkProcessor;", "Lin/swiggy/android/deeplinks/processor/HomeTabBaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IShoppingListLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "shoppingListLinkResolver", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IShoppingListLinkResolver;Ldagger/a;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/os/Bundle;", "getIntentForHomeActivity", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)Landroid/os/Bundle;", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListLinkProcessor extends HomeTabBaseLinkProcessor<IShoppingListLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a featureFlags;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IShoppingListLinkResolver iShoppingListLinkResolver, @NotNull dagger.a aVar) {
        super(swiggyApplication, iShoppingListLinkResolver);
        swiggyApplication.getClass();
        iShoppingListLinkResolver.getClass();
        aVar.getClass();
        this.featureFlags = aVar;
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        return this.featureFlags;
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
        return extras;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) ShoppingListActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        return intent2;
    }
}
