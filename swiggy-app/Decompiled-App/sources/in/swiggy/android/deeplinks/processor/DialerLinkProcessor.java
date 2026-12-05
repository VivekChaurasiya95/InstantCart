package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IDialerLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DialerLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IDialerLinkResolver;", "dialerLinkResolver", "mApp", "Lin/swiggy/android/CommonAppApplication;", "<init>", "(Lin/swiggy/android/deeplinks/resolver/interfaces/IDialerLinkResolver;Lin/swiggy/android/CommonAppApplication;)V", "renderTarget", "", "childIntent", "Landroid/content/Intent;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", Labels.HyperSdk.PROCESS, "intent", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DialerLinkProcessor extends BaseLinkProcessor<IDialerLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialerLinkProcessor(@NotNull IDialerLinkResolver iDialerLinkResolver, @NotNull CommonAppApplication commonAppApplication) {
        super(commonAppApplication, iDialerLinkResolver);
        iDialerLinkResolver.getClass();
        commonAppApplication.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent("android.intent.action.DIAL");
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        String queryParameter = Uri.parse(dataString).getQueryParameter(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
        intent2.setData(Uri.parse("tel:".concat(queryParameter != null ? queryParameter : "")));
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        String name;
        childIntent.getClass();
        activity.getClass();
        try {
            activity.startActivity(childIntent);
        } catch (Exception e2) {
            if (DialerLinkProcessor.class.isAnonymousClass()) {
                name = DialerLinkProcessor.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "DialerLinkProcessor";
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
        }
    }
}
