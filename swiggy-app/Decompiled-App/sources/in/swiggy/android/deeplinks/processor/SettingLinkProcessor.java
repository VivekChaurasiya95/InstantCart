package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.SettingsActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ISettingLinkResolver;
import in.swiggy.android.nux.login.LoginActivityV2;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SettingLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISettingLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "appUpdateLinkResolver", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/ISettingLinkResolver;Lin/swiggy/android/repositories/interfaces/a;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/repositories/interfaces/a;", "getUser", "()Lin/swiggy/android/repositories/interfaces/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SettingLinkProcessor extends BaseLinkProcessor<ISettingLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.a user;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull ISettingLinkResolver iSettingLinkResolver, @NotNull in.swiggy.android.repositories.interfaces.a aVar) {
        super(commonAppApplication, iSettingLinkResolver);
        commonAppApplication.getClass();
        iSettingLinkResolver.getClass();
        aVar.getClass();
        this.user = aVar;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.a getUser() {
        return this.user;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        if (((in.swiggy.android.repositories.saveablecontexts.f) this.user).T()) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) SettingsActivity.class);
            intent2.setAction(intent.getAction());
            intent2.setData(intent.getData());
            intent2.putExtra("landingActivity", "settings");
            return intent2;
        }
        Intent intent3 = new Intent(getMApp(), (Class<?>) LoginActivityV2.class);
        intent3.setAction(intent.getAction());
        intent3.setData(intent.getData());
        intent3.putExtra("landingActivity", "settings");
        return intent3;
    }
}
