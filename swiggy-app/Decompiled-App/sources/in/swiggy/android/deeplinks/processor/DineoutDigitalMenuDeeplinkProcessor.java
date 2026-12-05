package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.dodigitalmenu.deeplink.IDineoutDigitalMenuResolver;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/deeplinks/processor/DineoutDigitalMenuDeeplinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/dodigitalmenu/deeplink/IDineoutDigitalMenuResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "dineoutGalleryLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/dodigitalmenu/deeplink/IDineoutDigitalMenuResolver;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Companion", "in/swiggy/android/deeplinks/processor/j", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutDigitalMenuDeeplinkProcessor extends BaseLinkProcessor<IDineoutDigitalMenuResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final j Companion = new j();

    @NotNull
    public static final String EXTRA_RESTAURANT_ID = "restaurantId";

    @NotNull
    public static final String EXTRA_TABLE_ID = "tableId";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutDigitalMenuDeeplinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IDineoutDigitalMenuResolver iDineoutDigitalMenuResolver) {
        super(swiggyApplication, iDineoutDigitalMenuResolver);
        swiggyApplication.getClass();
        iDineoutDigitalMenuResolver.getClass();
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String str;
        String str2;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        Uri uri = Uri.parse(dataString);
        List<String> pathSegments = uri.getPathSegments();
        if (Intrinsics.e(uri.getAuthority(), "dm_v2")) {
            pathSegments.getClass();
            if (Intrinsics.e(CollectionsKt.firstOrNull(pathSegments), "category")) {
                Intent intent2 = new Intent(getMApp(), (Class<?>) DoDigitalMenuActivity.class);
                intent2.setAction("android.intent.action.VIEW");
                intent2.setData(uri);
                intent2.addFlags(603979776);
                intent2.putExtra("deeplink", dataString);
                return intent2;
            }
        }
        if (Intrinsics.e(uri.getScheme(), "swiggydiners")) {
            pathSegments.getClass();
            str = pathSegments.size() > 0 ? pathSegments.get(0) : "";
            str2 = 1 < pathSegments.size() ? pathSegments.get(1) : "";
        } else {
            pathSegments.getClass();
            str = 1 < pathSegments.size() ? pathSegments.get(1) : "";
            str2 = 2 < pathSegments.size() ? pathSegments.get(2) : "";
        }
        Intent intent3 = new Intent(getMApp(), (Class<?>) DoDigitalMenuActivity.class);
        intent3.putExtra(EXTRA_RESTAURANT_ID, str);
        intent3.putExtra(EXTRA_TABLE_ID, str2);
        intent3.putExtra("deeplink", dataString);
        return intent3;
    }
}
