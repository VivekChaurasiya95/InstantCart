package in.swiggy.android.deeplinks.processor;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ICopyTextLinkResolver;
import in.swiggy.android.track.activities.TrackOrderActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/deeplinks/processor/CopyTextLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICopyTextLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "copyTextDeepLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ICopyTextLinkResolver;)V", "Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Companion", "in/swiggy/android/deeplinks/processor/h", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CopyTextLinkProcessor extends BaseLinkProcessor<ICopyTextLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final String CLIPBOARD_COPY_TAG = "Text";

    @NotNull
    public static final h Companion = new h();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopyTextLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull ICopyTextLinkResolver iCopyTextLinkResolver) {
        super(swiggyApplication, iCopyTextLinkResolver);
        swiggyApplication.getClass();
        iCopyTextLinkResolver.getClass();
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
                    in.swiggy.android.commons.utils.w.e("CopyTextLinkProcessor", "Couldn't extract this uri: ".concat(dataString));
                    return;
                }
                Object systemService = getMApp().getSystemService("clipboard");
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(CLIPBOARD_COPY_TAG, queryParameter));
                if (activity instanceof TrackOrderActivity) {
                    ((TrackOrderActivity) activity).d1();
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("CopyTextLinkProcessor", e2);
        }
    }
}
