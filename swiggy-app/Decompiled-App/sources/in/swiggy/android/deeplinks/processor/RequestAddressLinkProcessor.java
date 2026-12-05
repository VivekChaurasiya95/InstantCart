package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.activities.RequestAddressActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.RequestAddressLinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.IRequestAddressLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/deeplinks/processor/RequestAddressLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IRequestAddressLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "Lin/swiggy/android/deeplinks/resolver/RequestAddressLinkResolver;", "requestAddressLinkResolver", "Lin/swiggy/android/repositories/interfaces/a;", "mUser", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/RequestAddressLinkResolver;Lin/swiggy/android/repositories/interfaces/a;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/repositories/interfaces/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RequestAddressLinkProcessor extends BaseLinkProcessor<IRequestAddressLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.a mUser;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestAddressLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull RequestAddressLinkResolver requestAddressLinkResolver, @NotNull in.swiggy.android.repositories.interfaces.a aVar) {
        super(commonAppApplication, requestAddressLinkResolver);
        commonAppApplication.getClass();
        requestAddressLinkResolver.getClass();
        aVar.getClass();
        this.mUser = aVar;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        return ((in.swiggy.android.repositories.saveablecontexts.f) this.mUser).T() ? new Intent(getMApp(), (Class<?>) RequestAddressActivity.class) : new Intent(getMApp(), (Class<?>) AccountContainerActivity.class);
    }
}
