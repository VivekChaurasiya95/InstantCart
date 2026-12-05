package com.newrelic.agent.android.instrumentation.androidx.navigation;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.navigation.a0;
import androidx.navigation.c0;
import androidx.navigation.e0;
import androidx.navigation.h0;
import androidx.navigation.internal.h;
import androidx.navigation.l;
import androidx.navigation.q;
import androidx.navigation.q0;
import androidx.navigation.z;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.instrumentation.InstrumentationDelegate;
import com.newrelic.agent.android.instrumentation.ReplaceCallSite;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.p0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationController extends InstrumentationDelegate {
    private static Set<FeatureFlag> requiredFeatures = new HashSet<FeatureFlag>() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.1
        {
            add(FeatureFlag.Jetpack);
        }
    };

    @ReplaceCallSite(isStatic = true)
    public static void invoke(e0 e0Var, l lVar, m mVar, int i2) {
        e0Var.b(lVar.b.b.f11041e, lVar.f11055h.a(), null);
        InstrumentationDelegate.executor.submit(new com.moengage.campaigns.core.internal.ulink.d(4, lVar, mVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$invoke$1(l lVar, m mVar) {
        InstrumentationDelegate.log.debug("invoke(NavController, NavBackStackEntry, Composer, int)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(mVar) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.3
            final /* synthetic */ m val$composer;

            {
                this.val$composer = mVar;
                put("span", "invoke");
                put("navBackStackEntry.id", Integer.valueOf(this.val$navBackStackEntry.b.b.f11041e));
                if (this.val$navBackStackEntry.f11055h.a() != null) {
                    put("navBackStackEntry.arguments", this.val$navBackStackEntry.f11055h.a().toString());
                }
                put("composer.rememberedValue", ((i0) mVar).U());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$navigate$2(int i2, h0 h0Var, q0 q0Var) {
        InstrumentationDelegate.log.debug("navigate(NavController, int, Bundle, NavOptions, Navigator.Extras)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(i2, h0Var, q0Var) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.4
            final /* synthetic */ q0 val$extras;
            final /* synthetic */ h0 val$options;
            final /* synthetic */ int val$resId;

            {
                this.val$resId = i2;
                this.val$options = h0Var;
                put("span", "navigate");
                put("resId", Integer.valueOf(i2));
                h0Var.getClass();
                int i3 = h0Var.f10988f;
                if (-1 != i3) {
                    put("options.enterAnim", Integer.valueOf(i3));
                }
                int i4 = h0Var.f10989g;
                if (-1 != i4) {
                    put("options.exitAnim", Integer.valueOf(i4));
                }
                int i5 = h0Var.f10990h;
                if (-1 != i5) {
                    put("options.popEnterAnim", Integer.valueOf(i5));
                }
                int i6 = h0Var.f10991i;
                if (-1 != i6) {
                    put("options.popExitAnim", Integer.valueOf(i6));
                }
                put("extras", "null");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$navigate$default$0(String str, h0 h0Var, q0 q0Var) {
        InstrumentationDelegate.log.debug("navigate$default(NavController, String, NavOptions, Navigator.Extras, int, Object)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(str, h0Var, q0Var) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.2
            final /* synthetic */ q0 val$extras;
            final /* synthetic */ h0 val$options;
            final /* synthetic */ String val$route;

            {
                this.val$route = str;
                this.val$options = h0Var;
                put("span", "navigate");
                put("route", str);
                if (h0Var != null) {
                    put("restoreState", Boolean.valueOf(h0Var.b));
                    put("popUpToInclusive", Boolean.valueOf(h0Var.f10986d));
                    put("popUpToSaveState", Boolean.valueOf(h0Var.f10987e));
                    int i2 = h0Var.f10988f;
                    if (-1 != i2) {
                        put("options.enterAnim", Integer.valueOf(i2));
                    }
                    int i3 = h0Var.f10989g;
                    if (-1 != i3) {
                        put("options.exitAnim", Integer.valueOf(i3));
                    }
                    int i4 = h0Var.f10990h;
                    if (-1 != i4) {
                        put("options.popEnterAnim", Integer.valueOf(i4));
                    }
                    int i5 = h0Var.f10991i;
                    if (-1 != i5) {
                        put("options.popExitAnim", Integer.valueOf(i5));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$navigateUp$3(boolean z) {
        InstrumentationDelegate.log.debug("navigateUp(NavController)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(z) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.5
            final /* synthetic */ boolean val$rc;

            {
                this.val$rc = z;
                put("span", "navigateUp");
                put(APIConstants.PAYMENT_API_RESULT, Boolean.valueOf(z));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$5(int i2, boolean z, boolean z2, boolean z3) {
        InstrumentationDelegate.log.debug("popBackStack(NavController, int, boolean, boolean)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(i2, z, z2, z3) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.7
            final /* synthetic */ int val$destinationId;
            final /* synthetic */ boolean val$inclusive;
            final /* synthetic */ boolean val$rc;
            final /* synthetic */ boolean val$saveState;

            {
                this.val$destinationId = i2;
                this.val$inclusive = z;
                this.val$saveState = z2;
                this.val$rc = z3;
                put("span", "popBackStack");
                put("destinationId", Integer.valueOf(i2));
                put("inclusive", Boolean.valueOf(z));
                put("saveState", Boolean.valueOf(z2));
                put(APIConstants.PAYMENT_API_RESULT, Boolean.valueOf(z3));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$6(String str, boolean z, boolean z2, boolean z3) {
        InstrumentationDelegate.log.debug("popBackStack(NavController, String, boolean, boolean) ");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(str, z, z2, z3) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.8
            final /* synthetic */ boolean val$inclusive;
            final /* synthetic */ boolean val$rc;
            final /* synthetic */ String val$route;
            final /* synthetic */ boolean val$saveState;

            {
                this.val$route = str;
                this.val$inclusive = z;
                this.val$saveState = z2;
                this.val$rc = z3;
                put("span", "popBackStack");
                put("route", str);
                put("inclusive", Boolean.valueOf(z));
                put("saveState", Boolean.valueOf(z2));
                put(APIConstants.PAYMENT_API_RESULT, Boolean.valueOf(z3));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$7(boolean z) {
        InstrumentationDelegate.log.debug("boolean popBackStack(NavHostController)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(z) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.9
            final /* synthetic */ boolean val$rc;

            {
                this.val$rc = z;
                put("span", "popBackStack");
                put(APIConstants.PAYMENT_API_RESULT, Boolean.valueOf(z));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$popBackStack$default$4(String str, boolean z, boolean z2) {
        InstrumentationDelegate.log.debug("popBackStack$default(NavController, String, boolean, boolean, int, Object)");
        InstrumentationDelegate.analyticsController.recordBreadcrumb("Compose", new HashMap<String, Object>(str, z, z2) { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController.6
            final /* synthetic */ boolean val$inclusive;
            final /* synthetic */ String val$route;
            final /* synthetic */ boolean val$saveState;

            {
                this.val$route = str;
                this.val$inclusive = z;
                this.val$saveState = z2;
                put("span", "popBackStack");
                put("route", str);
                put("inclusive", Boolean.valueOf(z));
                put("saveState", Boolean.valueOf(z2));
            }
        });
    }

    @ReplaceCallSite
    public static void navigate(q qVar, int i2, Bundle bundle, h0 h0Var, q0 q0Var) {
        qVar.b(i2, bundle, h0Var);
        InstrumentationDelegate.submit(requiredFeatures, new androidx.camera.camera2.internal.m(i2, h0Var, 4));
    }

    @ReplaceCallSite(isStatic = true)
    public static void navigate$default(q qVar, String str, h0 h0Var, q0 q0Var, int i2, Object obj) {
        qVar.getClass();
        str.getClass();
        h hVar = qVar.b;
        hVar.getClass();
        if (hVar.f11026c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + str + ". Navigation graph has not been set for NavController " + hVar + FilenameUtils.EXTENSION_SEPARATOR).toString());
        }
        c0 c0VarJ = hVar.j();
        z zVarL = c0VarJ.l(str, true, c0VarJ);
        if (zVarL == null) {
            com.google.gson.internal.c.o(w.v("Navigation destination that matches route ", str, " cannot be found in the navigation graph "), hVar.f11026c);
            return;
        }
        a0 a0Var = zVarL.f11109a;
        Bundle bundleA = a0Var.a(zVarL.b);
        if (bundleA == null) {
            p0.c();
            bundleA = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        }
        int i3 = a0.f10942f;
        String str2 = a0Var.b.f11042f;
        Uri uri = Uri.parse(str2 != null ? "android-app://androidx.navigation/".concat(str2) : "");
        uri.getClass();
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        hVar.l(a0Var, bundleA, h0Var);
        InstrumentationDelegate.submit(requiredFeatures, new com.moengage.campaigns.core.internal.ulink.d(5, str, h0Var));
    }

    @ReplaceCallSite
    public static boolean navigateUp(q qVar) {
        boolean zD = qVar.d();
        InstrumentationDelegate.submit(requiredFeatures, new b(zD, 0));
        return zD;
    }

    @ReplaceCallSite
    public static boolean popBackStack(q qVar, final int i2, final boolean z, final boolean z2) {
        final boolean zM = qVar.b.m(i2, z, z2);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.d
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$popBackStack$5(i2, z, z2, zM);
            }
        });
        return zM;
    }

    @ReplaceCallSite(isStatic = true)
    public static void popBackStack$default(q qVar, final String str, final boolean z, final boolean z2, int i2, Object obj) {
        qVar.f(str, z, z2);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.c
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$popBackStack$default$4(str, z, z2);
            }
        });
    }

    @ReplaceCallSite
    public static boolean popBackStack(e0 e0Var) {
        boolean zE = e0Var.e();
        InstrumentationDelegate.submit(requiredFeatures, new b(zE, 1));
        return zE;
    }

    @ReplaceCallSite
    public static boolean popBackStack(q qVar, final String str, final boolean z, final boolean z2) {
        final boolean zF = qVar.f(str, z, z2);
        InstrumentationDelegate.submit(requiredFeatures, new Runnable() { // from class: com.newrelic.agent.android.instrumentation.androidx.navigation.a
            @Override // java.lang.Runnable
            public final void run() {
                NavigationController.lambda$popBackStack$6(str, z, z2, zF);
            }
        });
        return zF;
    }
}
