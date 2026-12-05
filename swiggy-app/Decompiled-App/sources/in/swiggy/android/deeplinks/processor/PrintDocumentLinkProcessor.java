package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinks.resolver.interfaces.IPrintDocumentLinkResolver;
import in.swiggy.android.print.PrintDocumentActivity;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/deeplinks/processor/PrintDocumentLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IPrintDocumentLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "printDocumentLinkResolver", "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IPrintDocumentLinkResolver;Lin/swiggy/android/commoninterfaces/a;Ldagger/a;)V", "", "isInstamartPrintComposeMigrationEnabled", "()Z", "Landroid/os/Bundle;", "extras", "", "getSourceScreenName", "(Landroid/os/Bundle;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/commoninterfaces/a;", "Ldagger/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrintDocumentLinkProcessor extends BaseLinkProcessor<IPrintDocumentLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintDocumentLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IPrintDocumentLinkResolver iPrintDocumentLinkResolver, @NotNull in.swiggy.android.commoninterfaces.a aVar, @NotNull dagger.a aVar2) {
        super(commonAppApplication, iPrintDocumentLinkResolver);
        commonAppApplication.getClass();
        iPrintDocumentLinkResolver.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.kClassProvider = aVar;
        this.featureFlags = aVar2;
    }

    private final String getSourceScreenName(Bundle extras) {
        HashMap map;
        String str = null;
        if (extras != null) {
            Object obj = extras.get("parentData");
            ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
            if (arrayList != null && (map = (HashMap) CollectionsKt.d0(arrayList)) != null) {
                str = (String) map.get("screenName");
            }
        }
        return (str == null || str.length() == 0) ? "Instamart" : str;
    }

    private final boolean isInstamartPrintComposeMigrationEnabled() {
        return in.swiggy.android.orderdetails.utils.b.G((IFeatureFlags) this.featureFlags.get());
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String queryParameter;
        Uri uri;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null || (uri = Uri.parse(dataString)) == null || (queryParameter = uri.getQueryParameter("storeId")) == null) {
            queryParameter = "";
        }
        String str = queryParameter;
        String sourceScreenName = getSourceScreenName(intent.getExtras());
        this.kClassProvider.getClass();
        if (isInstamartPrintComposeMigrationEnabled()) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) InstamartPrintComposeHostActivity.class);
            intent2.putExtra("landingActivity", "print-document");
            kc.r(intent2, new InstamartPrintUploadRoute(124, sourceScreenName, str, null, false));
            return intent2;
        }
        Intent intent3 = new Intent(getMApp(), (Class<?>) PrintDocumentActivity.class);
        intent3.putExtra("landingActivity", "print-document");
        intent3.putExtra("storeId", str);
        intent3.putExtra("screenName", sourceScreenName);
        return intent3;
    }
}
