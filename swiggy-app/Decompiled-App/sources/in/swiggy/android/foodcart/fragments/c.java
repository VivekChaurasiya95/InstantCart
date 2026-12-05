package in.swiggy.android.foodcart.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.x;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.h;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51149a = 1;
    public final /* synthetic */ SwiggyLynxWebView b;

    public /* synthetic */ c(SwiggyLynxWebView swiggyLynxWebView) {
        this.b = swiggyLynxWebView;
    }

    @Override // androidx.core.view.x
    public final k2 h(View view, k2 k2Var) {
        int iA;
        Resources resources;
        DisplayMetrics displayMetrics;
        int iA2;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        int i2 = this.f51149a;
        float f2 = 1.0f;
        SwiggyLynxWebView swiggyLynxWebView = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.commonapp.navigator.a aVar = CartLynxFragment.j3;
                view.getClass();
                h2 h2Var = k2Var.f9964a;
                Context context = swiggyLynxWebView.getContext();
                if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    f2 = displayMetrics.density;
                }
                androidx.core.graphics.c cVarG = h2Var.g(8);
                androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var, 519);
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context2 = view.getContext();
                    context2.getClass();
                    iA = u.A(context2);
                } else {
                    iA = cVarD.f9753d;
                }
                float f3 = (cVarG.f9753d / f2) - ((int) (iA / f2));
                String name = "CartLynxFragment";
                if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    try {
                        swiggyLynxWebView.evaluateJavascript("javascript:try{keyboardStateChanged(false, 0)}catch(error){}", null);
                    } catch (Exception e2) {
                        if (CartLynxFragment.class.isAnonymousClass()) {
                            name = CartLynxFragment.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        }
                        w.l(name, e2);
                    }
                } else {
                    try {
                        swiggyLynxWebView.evaluateJavascript("javascript:try{" + ("keyboardStateChanged(true, " + f3 + ")") + "}catch(error){}", null);
                    } catch (Exception e3) {
                        if (CartLynxFragment.class.isAnonymousClass()) {
                            name = CartLynxFragment.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        }
                        w.l(name, e3);
                    }
                }
                break;
            default:
                h hVar = LynxActivity.Companion;
                view.getClass();
                h2 h2Var2 = k2Var.f9964a;
                Context context3 = swiggyLynxWebView.getContext();
                if (context3 != null && (resources2 = context3.getResources()) != null && (displayMetrics2 = resources2.getDisplayMetrics()) != null) {
                    f2 = displayMetrics2.density;
                }
                androidx.core.graphics.c cVarG2 = h2Var2.g(8);
                androidx.core.graphics.c cVarD2 = com.airbnb.lottie.compose.a.d(cVarG2, h2Var2, 519);
                if (Build.VERSION.SDK_INT <= 29) {
                    Context context4 = view.getContext();
                    context4.getClass();
                    iA2 = u.A(context4);
                } else {
                    iA2 = cVarD2.f9753d;
                }
                float f4 = (cVarG2.f9753d / f2) - ((int) (iA2 / f2));
                if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    try {
                        swiggyLynxWebView.evaluateJavascript("javascript: keyboardStateChanged(false, 0)", null);
                    } catch (Exception e4) {
                        w.l("LynxActivity", e4);
                    }
                } else {
                    try {
                        swiggyLynxWebView.evaluateJavascript("javascript: keyboardStateChanged(true, " + f4 + ")", null);
                    } catch (Exception e5) {
                        w.l("LynxActivity", e5);
                    }
                }
                break;
        }
        return k2Var;
        return k2Var;
    }

    public /* synthetic */ c(SwiggyLynxWebView swiggyLynxWebView, CartLynxFragment cartLynxFragment) {
        this.b = swiggyLynxWebView;
    }
}
