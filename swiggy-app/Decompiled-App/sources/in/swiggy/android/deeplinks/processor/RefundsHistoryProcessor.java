package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IRefundsHistoryLinkResolver;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/deeplinks/processor/RefundsHistoryProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IRefundsHistoryLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "refundHistoryLinkResolver", "Lin/swiggy/android/commoninterfaces/l;", "constants", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IRefundsHistoryLinkResolver;Lin/swiggy/android/commoninterfaces/l;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/commoninterfaces/l;", "getConstants", "()Lin/swiggy/android/commoninterfaces/l;", "setConstants", "(Lin/swiggy/android/commoninterfaces/l;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RefundsHistoryProcessor extends BaseLinkProcessor<IRefundsHistoryLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private in.swiggy.android.commoninterfaces.l constants;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefundsHistoryProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IRefundsHistoryLinkResolver iRefundsHistoryLinkResolver, @NotNull in.swiggy.android.commoninterfaces.l lVar) {
        super(commonAppApplication, iRefundsHistoryLinkResolver);
        commonAppApplication.getClass();
        iRefundsHistoryLinkResolver.getClass();
        lVar.getClass();
        this.constants = lVar;
    }

    @NotNull
    public final in.swiggy.android.commoninterfaces.l getConstants() {
        return this.constants;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        LynxData lynxData = new LynxData(((in.swiggy.android.feature.web.a) this.constants).N, false, 0, null, null, null, false, null, 254, null);
        Intent intent2 = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        return intent2;
    }

    public final void setConstants(@NotNull in.swiggy.android.commoninterfaces.l lVar) {
        lVar.getClass();
        this.constants = lVar;
    }
}
