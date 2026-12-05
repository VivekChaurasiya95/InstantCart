package in.swiggy.android.ratingpage.deeplink.processors;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.airbnb.lottie.compose.a;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.ratingpage.deeplink.resolvers.IRatingLinkResolver;
import in.swiggy.android.ratingpage.deeplink.resolvers.RatingLinkResolver;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lin/swiggy/android/ratingpage/deeplink/processors/RatingDeeplinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/ratingpage/deeplink/resolvers/IRatingLinkResolver;", "mApp", "Landroid/app/Application;", "ratingLinkResolver", "Lin/swiggy/android/ratingpage/deeplink/resolvers/RatingLinkResolver;", "<init>", "(Landroid/app/Application;Lin/swiggy/android/ratingpage/deeplink/resolvers/RatingLinkResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "ratingpage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingDeeplinkProcessor extends BaseLinkProcessor<IRatingLinkResolver> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingDeeplinkProcessor(@NotNull Application application, @NotNull RatingLinkResolver ratingLinkResolver) {
        super(application, ratingLinkResolver);
        application.getClass();
        ratingLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        Bundle bundleB = a.b("landingActivity", "rateApp");
        String queryParameter = uri.getQueryParameter("rate_title");
        bundleB.putString("rate_title", queryParameter != null ? StringsKt.u0(queryParameter).toString() : null);
        String queryParameter2 = uri.getQueryParameter("rate_subtitle");
        bundleB.putString("rate_subtitle", queryParameter2 != null ? StringsKt.u0(queryParameter2).toString() : null);
        String queryParameter3 = uri.getQueryParameter("rate_button_title");
        bundleB.putString("rate_button_title", queryParameter3 != null ? StringsKt.u0(queryParameter3).toString() : null);
        String queryParameter4 = uri.getQueryParameter("rate_skip_title");
        bundleB.putString("rate_skip_title", queryParameter4 != null ? StringsKt.u0(queryParameter4).toString() : null);
        Intent intent2 = new Intent(getMApp(), (Class<?>) RatingActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(bundleB);
        return intent2;
    }
}
