package com.amazon.identity.auth.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.browser.customtabs.e;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.workflow.RequestContext;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BrowsingExperienceManager {
    public static BrowsingExperienceManager b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f14828a;

    public static class b implements a {
        public static boolean b(Context context) {
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
            intent.setPackage("com.android.chrome");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            return (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) ? false : true;
        }

        @Override // com.amazon.identity.auth.internal.a
        public final void a(RequestContext requestContext, String str) throws AuthError {
            InstrumentUtil.addMetricEvent("CustomTabInvoked", "LWA_LITE_SDK.BROWSING_MANAGER_OPERATION", requestContext.getContext(), (String) null, (String) null);
            try {
                Context context = requestContext.getContext();
                e customTabsIntent = requestContext.getCustomTabsIntent();
                customTabsIntent.f900a.setPackage("com.android.chrome");
                Uri uri = Uri.parse(str);
                Intent intent = customTabsIntent.f900a;
                intent.setData(uri);
                context.startActivity(intent, customTabsIntent.b);
            } catch (Exception e2) {
                throw new AuthError("Unable to Launch custom tab.", e2, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
            } catch (NoSuchMethodError e3) {
                throw new AuthError("The current version of chrome custom tabs being used by your application is not compatible with the sdk. Please use version 25+.", e3, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
            }
        }
    }

    public static class c implements a {
        public static Intent b(Context context, String str) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            intent.addFlags(1073741824);
            intent.putExtra("com.android.browser.application_id", context.getPackageName() + ".amazon.auth");
            return intent;
        }

        @Override // com.amazon.identity.auth.internal.a
        public final void a(RequestContext requestContext, String str) throws AuthError {
            InstrumentUtil.addMetricEvent("ExternalBrowserInvoked", "LWA_LITE_SDK.BROWSING_MANAGER_OPERATION", requestContext.getContext(), (String) null, (String) null);
            try {
                Context context = requestContext.getContext();
                context.startActivity(b(context, str));
            } catch (Exception e2) {
                e2.getMessage();
                Context context2 = requestContext.getContext();
                StringWriter stringWriter = new StringWriter();
                e2.printStackTrace(new PrintWriter(stringWriter));
                InstrumentUtil.addMetricEvent("ExternalBrowserLaunchFailed", "LWA_LITE_SDK.BROWSING_MANAGER_OPERATION", context2, "LaunchBrowserException", stringWriter.toString());
                throw new AuthError("Unable to launch browser. Make sure a browser installed/enabled in your device", e2, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
            }
        }
    }

    public BrowsingExperienceManager(a aVar) {
        this.f14828a = aVar;
    }

    public static synchronized BrowsingExperienceManager getInstance(Context context) {
        try {
            if (b == null) {
                if (b.b(context)) {
                    b = new BrowsingExperienceManager(new b());
                    InstrumentUtil.addMetricEvent("SSOCustomTabsSupported", "LWA_LITE_SDK.BROWSING_MANAGER_OPERATION", context, (String) null, (String) null);
                } else {
                    b = new BrowsingExperienceManager(new c());
                    InstrumentUtil.addMetricEvent("SSOCustomTabsUnSupported", "LWA_LITE_SDK.BROWSING_MANAGER_OPERATION", context, (String) null, (String) null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public void openUrl(RequestContext requestContext, String str) throws AuthError {
        if (requestContext.getCustomTabsIntent() == null || requestContext.getInvokingIntent() == null || !b.b(requestContext.getContext())) {
            this.f14828a = new c();
        } else if (!(this.f14828a instanceof b)) {
            this.f14828a = new b();
        }
        try {
            this.f14828a.a(requestContext, str);
            InstrumentUtil.addMetricEvent("OpenUrlSuccess", "LWA_LITE_SDK.BROWSING_MANAGER_OPERATION", requestContext.getContext(), (String) null, (String) null);
        } catch (AuthError e2) {
            if (!(this.f14828a instanceof b)) {
                throw e2;
            }
            this.f14828a = new c();
            InstrumentUtil.addMetricEvent("ExternalBrowserFallback", "LWA_LITE_SDK.BROWSING_MANAGER_OPERATION", requestContext.getContext(), "", e2.toString());
            this.f14828a.a(requestContext, str);
        }
    }
}
