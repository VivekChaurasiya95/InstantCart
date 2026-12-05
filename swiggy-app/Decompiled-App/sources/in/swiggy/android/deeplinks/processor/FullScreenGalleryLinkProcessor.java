package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IFullScreenGalleryLinkResolver;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/deeplinks/processor/FullScreenGalleryLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IFullScreenGalleryLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "fullScreenGalleryLinkResolver", "Lin/swiggy/android/deeplinks/services/c;", "dineoutMenuDeeplinkService", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IFullScreenGalleryLinkResolver;Lin/swiggy/android/deeplinks/services/c;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/deeplinks/services/c;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FullScreenGalleryLinkProcessor extends BaseLinkProcessor<IFullScreenGalleryLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final in.swiggy.android.deeplinks.services.c dineoutMenuDeeplinkService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenGalleryLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IFullScreenGalleryLinkResolver iFullScreenGalleryLinkResolver, @NotNull in.swiggy.android.deeplinks.services.c cVar) {
        super(swiggyApplication, iFullScreenGalleryLinkResolver);
        swiggyApplication.getClass();
        iFullScreenGalleryLinkResolver.getClass();
        cVar.getClass();
        this.dineoutMenuDeeplinkService = cVar;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        ArrayList arrayList;
        ArrayList<? extends Parcelable> arrayList2;
        String queryParameter;
        String queryParameter2;
        List listSplit$default;
        String queryParameter3;
        Integer intOrNull;
        intent.getClass();
        in.swiggy.android.deeplinks.services.c cVar = this.dineoutMenuDeeplinkService;
        Application mApp = getMApp();
        mApp.getClass();
        CommonAppApplication commonAppApplication = (CommonAppApplication) mApp;
        ((in.swiggy.android.analytics.gtm.b) cVar).getClass();
        Uri data = intent.getData();
        int iIntValue = (data == null || (queryParameter3 = data.getQueryParameter("startIndex")) == null || (intOrNull = StringsKt.toIntOrNull(queryParameter3)) == null) ? 0 : intOrNull.intValue();
        if (data == null || (queryParameter2 = data.getQueryParameter("imageIds")) == null || (listSplit$default = StringsKt__StringsKt.split$default(StringsKt.a0(queryParameter2, "[", "]"), new String[]{","}, false, 0, 6, null)) == null) {
            arrayList = null;
        } else {
            List list = listSplit$default;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String string = StringsKt.u0((String) it.next()).toString();
                string.getClass();
                arrayList.add(StringsKt.a0(string, "\"", "\""));
            }
        }
        boolean z = (data == null || (queryParameter = data.getQueryParameter("skip_preview_page")) == null) ? false : Boolean.parseBoolean(queryParameter);
        boolean booleanQueryParameter = data != null ? data.getBooleanQueryParameter("focusSearch", false) : false;
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new Media("IMAGE", null, null, null, null, null, (String) it2.next(), null, null, null, null, null, null, 8126, null));
            }
            arrayList2 = new ArrayList<>();
            CollectionsKt.A0(arrayList3, arrayList2);
        } else {
            arrayList2 = new ArrayList<>();
        }
        Intent intent2 = new Intent(commonAppApplication, (Class<?>) DineoutMenuActivity.class);
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        intent2.putExtra("deeplink", dataString);
        intent2.putParcelableArrayListExtra("menu_images", arrayList2);
        intent2.putExtra("start_index", iIntValue);
        intent2.putExtra("skip_preview_page", z);
        intent2.putExtra("focusSearch", booleanQueryParameter);
        intent2.putExtra("enableMenuSearch", false);
        intent2.putExtra("landingActivity", "fullScreenGallery");
        return intent2;
    }
}
