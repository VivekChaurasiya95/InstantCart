package in.swiggy.android.instamartcommons.blockingloader;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplink.interfaces.d;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/instamartcommons/blockingloader/ImBlockingLoaderLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/instamartcommons/blockingloader/IImBlockingLoaderLinkResolver;", "Lin/swiggy/android/deeplink/interfaces/d;", "Landroid/app/Application;", "application", "resolver", "<init>", "(Landroid/app/Application;Lin/swiggy/android/instamartcommons/blockingloader/IImBlockingLoaderLinkResolver;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "", "source", "processWithSource", "(Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "instamart-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImBlockingLoaderLinkProcessor extends BaseLinkProcessor<IImBlockingLoaderLinkResolver> implements d {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImBlockingLoaderLinkProcessor(@NotNull Application application, @NotNull IImBlockingLoaderLinkResolver iImBlockingLoaderLinkResolver) {
        super(application, iImBlockingLoaderLinkResolver);
        application.getClass();
        iImBlockingLoaderLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Set<String> queryParameterNames;
        intent.getClass();
        Uri data = intent.getData();
        Intent intent2 = new Intent(getMApp(), (Class<?>) ImBlockingLoaderActivity.class);
        intent2.putExtra("redirect_url", data != null ? data.getQueryParameter("redirect_url") : null);
        if (data != null && (queryParameterNames = data.getQueryParameterNames()) != null) {
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                if (!Intrinsics.e((String) obj, "redirect_url")) {
                    arrayList.add(obj);
                }
            }
            for (String str : arrayList) {
                intent2.putExtra(str, data.getQueryParameter(str));
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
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
