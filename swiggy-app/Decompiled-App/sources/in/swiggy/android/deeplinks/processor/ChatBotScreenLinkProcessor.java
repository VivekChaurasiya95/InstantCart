package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IChatBotScreenResolver;
import in.swiggy.android.dochatbot.model.AIBotParams;
import in.swiggy.android.dochatbot.ui.ChatBotScreenActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ChatBotScreenLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IChatBotScreenResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "supportLinkResolver", "Lin/swiggy/android/deeplinks/services/a;", "chatBotDeepLinkService", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IChatBotScreenResolver;Lin/swiggy/android/deeplinks/services/a;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplinks/services/a;", "Companion", "in/swiggy/android/deeplinks/processor/a", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChatBotScreenLinkProcessor extends BaseLinkProcessor<IChatBotScreenResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final String AI_BOT_PARAMS = "ai_bot_params";

    @NotNull
    public static final a Companion = new a();

    @NotNull
    private final in.swiggy.android.deeplinks.services.a chatBotDeepLinkService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBotScreenLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IChatBotScreenResolver iChatBotScreenResolver, @NotNull in.swiggy.android.deeplinks.services.a aVar) {
        super(swiggyApplication, iChatBotScreenResolver);
        swiggyApplication.getClass();
        iChatBotScreenResolver.getClass();
        aVar.getClass();
        this.chatBotDeepLinkService = aVar;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        in.swiggy.android.deeplinks.services.a aVar = this.chatBotDeepLinkService;
        Application mApp = getMApp();
        mApp.getClass();
        CommonAppApplication commonAppApplication = (CommonAppApplication) mApp;
        ((in.swiggy.android.apps.swiggy.a) aVar).getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        AIBotParams aIBotParamsA = in.swiggy.android.nux.loginlimit.h.A(new in.swiggy.android.commons.utils.g0(dataString));
        Intent intent2 = new Intent(commonAppApplication, (Class<?>) ChatBotScreenActivity.class);
        intent2.putExtra(AI_BOT_PARAMS, aIBotParamsA);
        return intent2;
    }
}
