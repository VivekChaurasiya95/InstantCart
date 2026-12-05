package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.PrintActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.DocPreviewRouteItem;
import in.swiggy.android.compose.screen.host.InstamartPrintComposeHostActivity;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.kc;
import in.swiggy.android.deeplinks.resolver.interfaces.IPrintPageResolver;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import in.swiggy.android.tejas.print.data.ValidateDocumentResponse;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001f¨\u0006#"}, d2 = {"Lin/swiggy/android/deeplinks/processor/PrintPageProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IPrintPageResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "printPageResolver", "Ldagger/a;", "Lin/swiggy/android/imCart/y;", "imCart", "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IPrintPageResolver;Ldagger/a;Lin/swiggy/android/commoninterfaces/a;Ldagger/a;)V", "", "isInstamartPrintComposeMigrationEnabled", "()Z", "", "screenName", "", "logPageLoadStart", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;", "Lin/swiggy/android/compose/screen/host/DocPreviewRouteItem;", "toDocPreviewRouteItem", "(Lin/swiggy/android/tejas/print/data/DocumentMetaInfo;)Lin/swiggy/android/compose/screen/host/DocPreviewRouteItem;", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Ldagger/a;", "getImCart", "()Ldagger/a;", "Lin/swiggy/android/commoninterfaces/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrintPageProcessor extends BaseLinkProcessor<IPrintPageResolver> {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final dagger.a imCart;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintPageProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IPrintPageResolver iPrintPageResolver, @NotNull dagger.a aVar, @NotNull in.swiggy.android.commoninterfaces.a aVar2, @NotNull dagger.a aVar3) {
        super(commonAppApplication, iPrintPageResolver);
        commonAppApplication.getClass();
        iPrintPageResolver.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.imCart = aVar;
        this.kClassProvider = aVar2;
        this.featureFlags = aVar3;
    }

    private final boolean isInstamartPrintComposeMigrationEnabled() {
        return in.swiggy.android.orderdetails.utils.b.G((IFeatureFlags) this.featureFlags.get());
    }

    private final void logPageLoadStart(String screenName) {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("", screenName);
    }

    private final DocPreviewRouteItem toDocPreviewRouteItem(DocumentMetaInfo documentMetaInfo) {
        String docId = documentMetaInfo.getDocId();
        if (docId == null) {
            return null;
        }
        String name = documentMetaInfo.getName();
        return new DocPreviewRouteItem(documentMetaInfo.getPageCount(), documentMetaInfo.getCopies(), documentMetaInfo.getSize(), docId, name, documentMetaInfo.getType(), documentMetaInfo.getThumbnailPath(), documentMetaInfo.getOrientation(), documentMetaInfo.getPrintColor(), documentMetaInfo.getPrintBothSides());
    }

    @NotNull
    public final dagger.a getImCart() {
        return this.imCart;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Iterable iterable;
        Uri uri;
        String queryParameter;
        in.swiggy.android.imCart.data.l lVar;
        intent.getClass();
        in.swiggy.android.imCart.e0 cart = ((in.swiggy.android.imCart.y) this.imCart.get()).getCart();
        in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
        if (c0Var == null || (iterable = c0Var.a().b) == null) {
            iterable = EmptyList.f87280a;
        }
        Object obj = this.imCart.get();
        obj.getClass();
        ArrayList arrayListC = in.swiggy.android.print.q.c((in.swiggy.android.imCart.y) obj);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (((in.swiggy.android.imCart.data.l) obj2).i().isPrintItem()) {
                arrayList.add(obj2);
            }
        }
        String storeId = (arrayList.isEmpty() || (lVar = (in.swiggy.android.imCart.data.l) CollectionsKt.firstOrNull(arrayList)) == null) ? "" : lVar.i().getStoreId();
        String dataString = intent.getDataString();
        String str = (dataString == null || (uri = Uri.parse(dataString)) == null || (queryParameter = uri.getQueryParameter("docId")) == null) ? "" : queryParameter;
        this.kClassProvider.getClass();
        if (!isInstamartPrintComposeMigrationEnabled()) {
            logPageLoadStart("print");
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("extra_validated_document", new ArrayList<>(arrayListC));
            Intent intent2 = new Intent(getMApp(), (Class<?>) PrintActivity.class);
            intent2.putExtras(bundle);
            intent2.setFlags(67108864);
            intent2.putExtra("landingActivity", "print-config");
            intent2.putExtra("storeId", storeId);
            intent2.putExtra("docId", str);
            return intent2;
        }
        logPageLoadStart("compose-print");
        Intent intent3 = new Intent(getMApp(), (Class<?>) InstamartPrintComposeHostActivity.class);
        intent3.setFlags(67108864);
        intent3.putExtra("landingActivity", "print-config");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayListC.iterator();
        while (it.hasNext()) {
            DocumentMetaInfo documentMetaInfo = ((ValidateDocumentResponse) it.next()).getDocumentMetaInfo();
            DocPreviewRouteItem docPreviewRouteItem = documentMetaInfo != null ? toDocPreviewRouteItem(documentMetaInfo) : null;
            if (docPreviewRouteItem != null) {
                arrayList2.add(docPreviewRouteItem);
            }
        }
        kc.r(intent3, new InstamartPrintPreviewRoute(storeId, str, arrayList2, null, 56));
        return intent3;
    }
}
