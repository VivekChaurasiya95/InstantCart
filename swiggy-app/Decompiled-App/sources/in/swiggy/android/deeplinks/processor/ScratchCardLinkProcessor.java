package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IScratchCardLinkResolver;
import in.swiggy.android.feature.scratchCards.ui.ScratchCardsActivity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/deeplinks/processor/ScratchCardLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IScratchCardLinkResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "scratchCardLinkResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IScratchCardLinkResolver;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "childIntent", "", "startActivity", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/content/Intent;)V", "", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScratchCardLinkProcessor extends BaseLinkProcessor<IScratchCardLinkResolver> implements in.swiggy.android.deeplink.interfaces.d {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScratchCardLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IScratchCardLinkResolver iScratchCardLinkResolver) {
        super(commonAppApplication, iScratchCardLinkResolver);
        commonAppApplication.getClass();
        iScratchCardLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        String queryParameter = uri.getQueryParameter("rewardId");
        String queryParameter2 = uri.getQueryParameter("source");
        String queryParameter3 = uri.getQueryParameter("ftue");
        boolean z = false;
        boolean zO = com.facebook.appevents.j.O(uri.getQueryParameter("fromAccount"), false);
        boolean zO2 = com.facebook.appevents.j.O(uri.getQueryParameter("isV2"), false);
        boolean zO3 = com.facebook.appevents.j.O(uri.getQueryParameter("isImmersiveRevamp"), false);
        boolean zO4 = com.facebook.appevents.j.O(uri.getQueryParameter("isAutoOpen"), false);
        String queryParameter4 = uri.getQueryParameter(EntityTileTextContainer.TITLE);
        String queryParameter5 = uri.getQueryParameter("logo");
        String queryParameter6 = uri.getQueryParameter("screen_name");
        if (queryParameter2 != null && StringsKt.K(queryParameter2, "immersive", true)) {
            z = true;
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) ScratchCardsActivity.class);
        intent2.putExtra("KEY_REWARD_ID", queryParameter);
        intent2.putExtra("KEY_FTUE", queryParameter3);
        intent2.putExtra("KEY_FROM_ACCOUNT", zO);
        intent2.putExtra("landingActivity", "scratchCard");
        intent2.putExtra("KEY_SOURCE", queryParameter2);
        intent2.putExtra("KEY_FROM_IMMERSIVE_ADS", z);
        intent2.putExtra("KEY_IS_V2", zO2);
        intent2.putExtra("KEY_IS_IMMERSIVE_REVAMP", zO3);
        intent2.putExtra("KEY_IS_AUTO_OPEN", zO4);
        intent2.putExtra("KEY_TITLE", queryParameter4);
        intent2.putExtra("KEY_LOGO", queryParameter5);
        intent2.putExtra("KEY_SCREEN_NAME", queryParameter6);
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.interfaces.d
    @NotNull
    public Intent processWithSource(@NotNull String source, @NotNull Intent intent) {
        source.getClass();
        intent.getClass();
        Intent intentProcess = process(intent);
        intentProcess.putExtra("source", source);
        boolean z = true;
        if (!StringsKt.K(source, "immersive", true) && !intentProcess.getBooleanExtra("KEY_FROM_IMMERSIVE_ADS", false)) {
            z = false;
        }
        intentProcess.putExtra("KEY_FROM_IMMERSIVE_ADS", z);
        intentProcess.putExtra("KEY_IS_IMMERSIVE_REVAMP", intentProcess.getBooleanExtra("KEY_IS_IMMERSIVE_REVAMP", false));
        return intentProcess;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor
    public void startActivity(@NotNull AppCompatActivity activity, @NotNull Intent childIntent) {
        activity.getClass();
        childIntent.getClass();
        activity.startActivityForResult(childIntent, 999);
    }
}
