package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IChatLinkResolver;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ChatLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IChatLinkResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "chatLinkResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IChatLinkResolver;)V", "Landroid/net/Uri;", "data", "getLinkUri", "(Landroid/net/Uri;)Landroid/net/Uri;", "", "isFullScreen", "(Landroid/net/Uri;)Z", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "Companion", "in/swiggy/android/deeplinks/processor/b", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChatLinkProcessor extends BaseLinkProcessor<IChatLinkResolver> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    @NotNull
    public static final String CHAT_LINK_SCHEMA = "swiggy://chat?url=";

    @NotNull
    public static final b Companion = new b();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IChatLinkResolver iChatLinkResolver) {
        super(commonAppApplication, iChatLinkResolver);
        commonAppApplication.getClass();
        iChatLinkResolver.getClass();
    }

    private final Uri getLinkUri(Uri data) {
        String string = data.toString();
        string.getClass();
        return Uri.parse(kotlin.text.x.t(string, CHAT_LINK_SCHEMA, "", false));
    }

    private final boolean isFullScreen(Uri data) {
        return data.getBooleanQueryParameter("is_fullscreen", false);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri data = intent.getData();
        String strValueOf = data != null ? String.valueOf(getLinkUri(data)) : LynxData.DEFAULT_URL;
        Uri data2 = intent.getData();
        boolean zIsFullScreen = data2 != null ? isFullScreen(data2) : false;
        LynxData lynxData = new LynxData(strValueOf, false, 0, null, null, null, false, null, 254, null);
        Intent intent2 = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        intent2.putExtra("landingActivity", "webviewV2");
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, zIsFullScreen, null, null, null, null, null, 124).b());
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        Intent intentProcess = process(intent);
        intentProcess.putExtra("source_screen", source);
        return intentProcess;
    }
}
