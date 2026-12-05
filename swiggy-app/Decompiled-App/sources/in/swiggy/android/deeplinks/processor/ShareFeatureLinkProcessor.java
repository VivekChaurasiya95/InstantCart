package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IShareFeatureDeepLinkResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ShareFeatureLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IShareFeatureDeepLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "shareFeatureDeeplinkResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IShareFeatureDeepLinkResolver;)V", "", "objectValue", "", "logClickShareEvent", "(Ljava/lang/String;)V", "Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/analytics/interfaces/a;", "mSwiggyEventHandler", "Lin/swiggy/android/analytics/interfaces/a;", "getMSwiggyEventHandler", "()Lin/swiggy/android/analytics/interfaces/a;", "setMSwiggyEventHandler", "(Lin/swiggy/android/analytics/interfaces/a;)V", "Companion", "in/swiggy/android/deeplinks/processor/h0", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShareFeatureLinkProcessor extends BaseLinkProcessor<IShareFeatureDeepLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final h0 Companion = new h0();
    public static final long DELAYED_TIME = 100;
    public in.swiggy.android.analytics.interfaces.a mSwiggyEventHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFeatureLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IShareFeatureDeepLinkResolver iShareFeatureDeepLinkResolver) {
        super(commonAppApplication, iShareFeatureDeepLinkResolver);
        commonAppApplication.getClass();
        iShareFeatureDeepLinkResolver.getClass();
    }

    private final void logClickShareEvent(String objectValue) {
        in.swiggy.android.analytics.interfaces.a mSwiggyEventHandler = getMSwiggyEventHandler();
        mSwiggyEventHandler.d(mSwiggyEventHandler.t("ux4-home-page", "click-share-one-link", objectValue, 9999));
    }

    @NotNull
    public final in.swiggy.android.analytics.interfaces.a getMSwiggyEventHandler() {
        in.swiggy.android.analytics.interfaces.a aVar = this.mSwiggyEventHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        return intent;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        try {
            String dataString = childIntent.getDataString();
            if (dataString != null) {
                Uri uri = Uri.parse(dataString);
                uri.getClass();
                String queryParameter = uri.getQueryParameter(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                if (queryParameter == null) {
                    in.swiggy.android.commons.utils.w.e("ShareFeatureLinkProcessor", "Couldn't extract this uri:  ".concat(dataString));
                    return;
                }
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", queryParameter);
                intent.setType("text/plain");
                new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.commonsui.bindingadapters.b(7, activity, Intent.createChooser(intent, "Activity")), 100L);
                logClickShareEvent(queryParameter);
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("AddressFragmentService", e2);
        }
    }

    public final void setMSwiggyEventHandler(@NotNull in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.mSwiggyEventHandler = aVar;
    }
}
