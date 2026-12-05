package in.swiggy.android.deeplink;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.appevents.j;
import com.google.common.collect.ImmutableSet;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.ComposeHostActivity;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f41410a;
    public final in.swiggy.android.deeplink.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f41411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f41413e;

    public a(ImmutableSet immutableSet, in.swiggy.android.deeplink.interfaces.a aVar, in.swiggy.android.deeplink.interfaces.b bVar, in.swiggy.android.analytics.interfaces.a aVar2, IFeatureFlags iFeatureFlags) {
        immutableSet.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f41410a = immutableSet;
        this.b = aVar;
        this.f41411c = bVar;
        this.f41412d = aVar2;
        this.f41413e = iFeatureFlags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.deeplink.c
    public final Bundle a(Intent intent, AppCompatActivity appCompatActivity, boolean z) {
        IDeepLinkProcessor iDeepLinkProcessor;
        e inPlaceDeepLinkRoute;
        in.swiggy.android.analytics.interfaces.a aVar = this.f41412d;
        intent.getClass();
        boolean z2 = true;
        try {
            aVar.a(this.f41412d.f(9999, "deeplink_handler", "external_deeplink_instrumentation", "-", intent.getDataString()));
            String dataString = intent.getDataString();
            if (dataString != null && StringsKt.K(dataString, "meta-brandverse", false)) {
                aVar.a(this.f41412d.f(9999, "deeplink_handler", "realtime_deeplink_instrumentation", "-", intent.getDataString()));
            }
        } catch (Exception e2) {
            LogInstrumentation.e("DeepLinkHandler", e2.toString());
        }
        String dataString2 = intent.getDataString();
        if (dataString2 == null) {
            dataString2 = "";
        }
        String strE = ((in.swiggy.android.deeplinks.a) this.f41411c).e(dataString2);
        String value = this.f41413e.getValue("android_webview_deeplink_url_fix_enabled");
        if (value == null) {
            value = "true";
        }
        if (j.O(value, true)) {
            strE = in.swiggy.kmm.asseturlbuilder.b.c(strE);
        }
        if (!Intrinsics.e(intent.getDataString(), strE)) {
            intent.setData(Uri.parse(strE));
        }
        Iterator it = this.f41410a.iterator();
        do {
            if (!it.hasNext()) {
                aVar.a(this.f41412d.f(9999, "DeepLinkHandler", "error_deeplink", String.valueOf(intent.getData()), "-"));
                String strValueOf = String.valueOf(intent.getData());
                ComponentName component = intent.getComponent();
                in.swiggy.android.commons.utils.c.L(strValueOf, component != null ? component.getClassName() : null, intent.getStringExtra("screen_name"));
                return null;
            }
            iDeepLinkProcessor = (IDeepLinkProcessor) it.next();
        } while (!iDeepLinkProcessor.matches(intent));
        String queryParameter = Uri.parse(strE).getQueryParameter("addToBackStack");
        if (queryParameter != null && !queryParameter.equals("true")) {
            z2 = false;
        }
        if (z && z2 && appCompatActivity != 0 && (appCompatActivity instanceof d)) {
            f fVar = iDeepLinkProcessor instanceof f ? (f) iDeepLinkProcessor : null;
            if (fVar != null) {
                in.swiggy.android.deeplink.interfaces.f fVar2 = appCompatActivity instanceof in.swiggy.android.deeplink.interfaces.f ? (in.swiggy.android.deeplink.interfaces.f) appCompatActivity : null;
                inPlaceDeepLinkRoute = fVar.getInPlaceDeepLinkRoute(new g(strE, fVar2 != null ? fVar2.h0() : null));
            } else {
                inPlaceDeepLinkRoute = null;
            }
            if (inPlaceDeepLinkRoute != null && ((ComposeHostActivity) ((d) appCompatActivity)).K0(inPlaceDeepLinkRoute)) {
                return Bundle.EMPTY;
            }
        }
        Intent intentProcessWithSource = ((appCompatActivity instanceof in.swiggy.android.deeplink.interfaces.f) && (iDeepLinkProcessor instanceof in.swiggy.android.deeplink.interfaces.d)) ? ((in.swiggy.android.deeplink.interfaces.d) iDeepLinkProcessor).processWithSource(((in.swiggy.android.deeplink.interfaces.f) appCompatActivity).h0(), intent) : iDeepLinkProcessor.process(intent);
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intentProcessWithSource, appCompatActivity);
        intentProcessWithSource.putExtra("addToBackStack", z2);
        if (z && appCompatActivity != 0) {
            in.swiggy.android.deeplink.interfaces.c cVar = appCompatActivity instanceof in.swiggy.android.deeplink.interfaces.c ? (in.swiggy.android.deeplink.interfaces.c) appCompatActivity : null;
            if ((cVar != null ? cVar.K(strE) : false) || ((in.swiggy.android.discovery.dynamicbottombar.b) this.b).a(appCompatActivity, strE)) {
                iDeepLinkProcessor.renderWithBottomBar(intentProcessWithSource, appCompatActivity, strE);
            } else {
                iDeepLinkProcessor.renderTarget(intentProcessWithSource, appCompatActivity);
            }
        }
        return intentProcessWithSource.getExtras();
    }

    @Override // in.swiggy.android.deeplink.c
    public final Intent b(Intent intent) {
        Object next;
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        String strE = ((in.swiggy.android.deeplinks.a) this.f41411c).e(dataString);
        String value = this.f41413e.getValue("android_webview_deeplink_url_fix_enabled");
        if (value == null) {
            value = "true";
        }
        if (j.O(value, true)) {
            strE = in.swiggy.kmm.asseturlbuilder.b.c(strE);
        }
        if (!Intrinsics.e(intent.getDataString(), strE)) {
            intent.setData(Uri.parse(strE));
        }
        Iterator it = this.f41410a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((IDeepLinkProcessor) next).matches(intent));
        IDeepLinkProcessor iDeepLinkProcessor = (IDeepLinkProcessor) next;
        if (iDeepLinkProcessor != null) {
            return iDeepLinkProcessor.process(intent);
        }
        return null;
    }
}
