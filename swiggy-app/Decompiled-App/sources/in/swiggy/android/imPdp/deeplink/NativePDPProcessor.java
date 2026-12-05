package in.swiggy.android.imPdp.deeplink;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.imOverlay.ui.MiniOverlayWrapperActivity;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.perfmetrics.b;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B?\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e¨\u0006\""}, d2 = {"Lin/swiggy/android/imPdp/deeplink/NativePDPProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/imPdp/deeplink/INativePDPResolver;", "Landroid/app/Application;", "mApp", "nativePDPResolver", "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/imOverlay/dagger/screenNavigation/a;", "instamartOverlayScreenNav", "<init>", "(Landroid/app/Application;Lin/swiggy/android/imPdp/deeplink/INativePDPResolver;Lin/swiggy/android/commoninterfaces/a;Ldagger/a;Ldagger/a;)V", "Landroid/content/Intent;", "intent", "", "isMiniPdp", "(Landroid/content/Intent;)Z", "Landroid/os/Bundle;", "getBundle", "(Landroid/content/Intent;)Landroid/os/Bundle;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Lin/swiggy/android/commoninterfaces/a;", "getKClassProvider", "()Lin/swiggy/android/commoninterfaces/a;", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "getInstamartOverlayScreenNav", "Companion", "in/swiggy/android/imPdp/deeplink/a", "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NativePDPProcessor extends BaseLinkProcessor<INativePDPResolver> {
    public static final int $stable = 8;

    @NotNull
    private static final a Companion = new a();

    @Deprecated
    @NotNull
    public static final String PERF_SCREEN_NAME_PDP = "pdp";

    @NotNull
    private final dagger.a featureFlags;

    @NotNull
    private final dagger.a instamartOverlayScreenNav;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativePDPProcessor(@NotNull Application application, @NotNull INativePDPResolver iNativePDPResolver, @NotNull in.swiggy.android.commoninterfaces.a aVar, @NotNull dagger.a aVar2, @NotNull dagger.a aVar3) {
        super(application, iNativePDPResolver);
        application.getClass();
        iNativePDPResolver.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.kClassProvider = aVar;
        this.featureFlags = aVar2;
        this.instamartOverlayScreenNav = aVar3;
    }

    private final Bundle getBundle(Intent intent) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String dataString = intent.getDataString();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("landingActivity", "imNativePDP");
        extras.putString("deeplink_uri", dataString);
        extras.putString("launchReferrer", dataString);
        Uri data = intent.getData();
        if (data != null && (queryParameter5 = data.getQueryParameter("product_id")) != null) {
            extras.putString("product_id", queryParameter5);
        }
        Uri data2 = intent.getData();
        if (data2 != null && (queryParameter4 = data2.getQueryParameter("parentProductId")) != null && queryParameter4.length() > 0) {
            extras.putString("parentProductId", queryParameter4);
        }
        Uri data3 = intent.getData();
        if (data3 != null && (queryParameter3 = data3.getQueryParameter("spinId")) != null && queryParameter3.length() > 0) {
            extras.putString("spinId", queryParameter3);
        }
        Uri data4 = intent.getData();
        if (data4 != null && (queryParameter2 = data4.getQueryParameter("inStock")) != null && queryParameter2.length() > 0) {
            extras.putString("inStock", queryParameter2);
        }
        Uri data5 = intent.getData();
        if (data5 != null && (queryParameter = data5.getQueryParameter("refresh_cart_after_mini_pdp")) != null) {
            extras.putBoolean("refresh_cart_after_mini_pdp", Boolean.parseBoolean(queryParameter));
        }
        Bundle extras2 = intent.getExtras();
        Serializable serializable = extras2 != null ? extras2.getSerializable("parentData") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        if (arrayList != null) {
            extras.putSerializable("parentData", arrayList);
        }
        extras.putString("KEY_LAUNCH_TYPE", "FULL_SCREEN");
        Uri data6 = intent.getData();
        extras.putString("KEY_PDP_TYPE", Intrinsics.e(data6 != null ? data6.getQueryParameter("flow") : null, "Gifting") ? "GIFTING" : OrderInfo.JOB_TYPE_INSTAMART);
        return extras;
    }

    private final boolean isMiniPdp(Intent intent) {
        Uri data = intent.getData();
        if (data == null) {
            return false;
        }
        return data.getBooleanQueryParameter("slashDeal", false);
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        return this.featureFlags;
    }

    @NotNull
    public final dagger.a getInstamartOverlayScreenNav() {
        return this.instamartOverlayScreenNav;
    }

    @NotNull
    public final in.swiggy.android.commoninterfaces.a getKClassProvider() {
        return this.kClassProvider;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Class cls;
        intent.getClass();
        Uri data = intent.getData();
        boolean zE = Intrinsics.e(data != null ? data.getQueryParameter("flow") : null, "Gifting");
        if (isMiniPdp(intent)) {
            ((in.swiggy.android.imOverlay.dagger.screenNavigation.a) this.instamartOverlayScreenNav.get()).getClass();
            b bVar = h.f62120a;
            com.swiggy.gandalf.widgets.v2.h.A("-", "mini_pdp");
            ((in.swiggy.android.imOverlay.dagger.screenNavigation.a) this.instamartOverlayScreenNav.get()).getClass();
            cls = MiniOverlayWrapperActivity.class;
        } else if (zE) {
            this.kClassProvider.getClass();
            b bVar2 = h.f62120a;
            com.swiggy.gandalf.widgets.v2.h.A("-", PERF_SCREEN_NAME_PDP);
            this.kClassProvider.getClass();
            cls = QuickOverlayActivity.class;
        } else {
            b bVar3 = h.f62120a;
            com.swiggy.gandalf.widgets.v2.h.A("-", "browse_pdp");
            cls = IMPdpActivity.class;
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) cls);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtras(getBundle(intent));
        if (intent.getData() != null) {
            intent2.putExtra("orignal_deeplink", String.valueOf(intent.getData()));
        }
        return intent2;
    }
}
