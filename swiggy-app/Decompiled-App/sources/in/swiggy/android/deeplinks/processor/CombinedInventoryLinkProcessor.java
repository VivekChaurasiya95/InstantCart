package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ICombinedInventoryLinkResolver;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0014J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/deeplinks/processor/CombinedInventoryLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICombinedInventoryLinkResolver;", "mApp", "Lin/swiggy/android/SwiggyApplication;", "combinedInventoryLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ICombinedInventoryLinkResolver;)V", "getAdditionalBackStackIntent", "Landroid/content/Intent;", "childIntent", "renderTarget", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", Labels.HyperSdk.PROCESS, "intent", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CombinedInventoryLinkProcessor extends BaseLinkProcessor<ICombinedInventoryLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedInventoryLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ICombinedInventoryLinkResolver iCombinedInventoryLinkResolver) {
        super(swiggyApplication, iCombinedInventoryLinkResolver);
        swiggyApplication.getClass();
        iCombinedInventoryLinkResolver.getClass();
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor
    public Intent getAdditionalBackStackIntent(@NotNull Intent childIntent) {
        childIntent.getClass();
        return in.swiggy.android.discovery.b.t(getMApp(), childIntent);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) CombinedInventoryActivity.class);
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        intent2.putExtra("deeplink", dataString);
        intent2.putExtra("landingActivity", "buydeal");
        intent2.addFlags(603979776);
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        childIntent.putExtra("launched_from_deeplink_activity", (activity instanceof DeepLinkActivity) || (activity instanceof IMLauncherActivity));
        super.renderTarget(childIntent, activity);
    }
}
