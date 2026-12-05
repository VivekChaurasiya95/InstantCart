package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.util.Streams;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IIrctcLinkResolver;
import in.swiggy.android.irctc.activity.IrctcActivity;
import in.swiggy.android.nux.login.LoginActivityV2;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/deeplinks/processor/IrctcLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IIrctcLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "irctcLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/commons/featureFlags/IFeatureFlags;Lin/swiggy/android/deeplinks/resolver/interfaces/IIrctcLinkResolver;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/repositories/interfaces/a;", "getUser", "()Lin/swiggy/android/repositories/interfaces/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "getFeatureFlags", "()Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "setFeatureFlags", "(Lin/swiggy/android/commons/featureFlags/IFeatureFlags;)V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IrctcLinkProcessor extends BaseLinkProcessor<IIrctcLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private IFeatureFlags featureFlags;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.a user;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull in.swiggy.android.repositories.interfaces.a aVar, @NotNull IFeatureFlags iFeatureFlags, @NotNull IIrctcLinkResolver iIrctcLinkResolver) {
        super(swiggyApplication, iIrctcLinkResolver);
        swiggyApplication.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        iIrctcLinkResolver.getClass();
        this.user = aVar;
        this.featureFlags = iFeatureFlags;
    }

    @NotNull
    public final IFeatureFlags getFeatureFlags() {
        return this.featureFlags;
    }

    @NotNull
    public final in.swiggy.android.repositories.interfaces.a getUser() {
        return this.user;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        String queryParameter9;
        String queryParameter10;
        String path;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        Bundle bundle = new Bundle();
        if (!((in.swiggy.android.repositories.saveablecontexts.f) this.user).T() && ((path = uri.getPath()) == null || !StringsKt.K(path, "order-food-online-in-train", false))) {
            Intent intent2 = new Intent(getMApp(), (Class<?>) LoginActivityV2.class);
            intent2.addFlags(Streams.DEFAULT_BUFFER_SIZE);
            intent2.putExtra("skip_login_visibility", false);
            intent2.putExtra("login_flow", true);
            intent2.putExtra("deferred_deeplink", String.valueOf(intent.getData()));
            return intent2;
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("pnr")) && (queryParameter10 = uri.getQueryParameter("pnr")) != null) {
            bundle.putString("pnr", queryParameter10);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("stationId")) && (queryParameter9 = uri.getQueryParameter("stationId")) != null) {
            bundle.putString("stationId", queryParameter9);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("medium")) && (queryParameter8 = uri.getQueryParameter("medium")) != null) {
            bundle.putString("medium", queryParameter8);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("refresh")) && (queryParameter7 = uri.getQueryParameter("refresh")) != null) {
            bundle.putString("refresh", queryParameter7);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("source")) && (queryParameter6 = uri.getQueryParameter("source")) != null) {
            bundle.putString("source", queryParameter6);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("widgetId")) && (queryParameter5 = uri.getQueryParameter("widgetId")) != null) {
            bundle.putString("widgetId", queryParameter5);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("trainStartDate")) && (queryParameter4 = uri.getQueryParameter("trainStartDate")) != null) {
            bundle.putString("trainStartDate", queryParameter4);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("sourceStationCode")) && (queryParameter3 = uri.getQueryParameter("sourceStationCode")) != null) {
            bundle.putString("sourceStationCode", queryParameter3);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("trainNumber")) && (queryParameter2 = uri.getQueryParameter("trainNumber")) != null) {
            bundle.putString("trainNumber", queryParameter2);
        }
        if (com.bumptech.glide.d.d0(uri.getQueryParameter("trainName")) && (queryParameter = uri.getQueryParameter("trainName")) != null) {
            bundle.putString("trainName", queryParameter);
        }
        String path2 = uri.getPath();
        if (path2 == null || !StringsKt.K(path2, "order-food-online-in-train", false)) {
            Intent intent3 = new Intent(getMApp(), (Class<?>) IrctcActivity.class);
            intent3.setAction(intent.getAction());
            intent3.setData(intent.getData());
            intent3.putExtras(bundle);
            return intent3;
        }
        String value = this.featureFlags.getValue("irctc_pnr_page_url");
        if (value == null) {
            value = "https://webviews.swiggy.com/portal-static-page/irctc_pnr_search/";
        }
        String string = uri.toString();
        string.getClass();
        String strJ0 = StringsKt.j0(string, "?", "");
        if (!StringsKt.T(strJ0)) {
            value = defpackage.w.m(value, "?", strJ0);
        }
        LynxData lynxData = new LynxData(value, false, 0, null, null, null, false, null, 254, null);
        Intent intent4 = new Intent(getMApp(), (Class<?>) LynxActivity.class);
        intent4.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        return intent4;
    }

    public final void setFeatureFlags(@NotNull IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.featureFlags = iFeatureFlags;
    }
}
