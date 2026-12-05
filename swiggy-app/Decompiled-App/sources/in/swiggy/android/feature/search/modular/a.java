package in.swiggy.android.feature.search.modular;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.payu.otpparser.d;
import defpackage.w;
import in.swiggy.android.swiggylynx.lynxdata.b;
import in.swiggy.android.swiggylynx.lynxdata.c;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.LynxSource;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.swiggylynx.ui.fragment.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.searchpagecommons.modular.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LynxFragment f50452a;
    public ComponentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f50453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FragmentManager f50454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f50455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f50456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f50457g;

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final void S() {
        LynxFragment lynxFragment = this.f50452a;
        if (lynxFragment != null) {
            lynxFragment.A2 = new in.swiggy.android.feature.landing.service.a(this, 9);
        }
    }

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final boolean t0() {
        return this.f50452a != null;
    }

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final void u() {
        LynxFragment lynxFragment = this.f50452a;
        if (lynxFragment != null) {
            lynxFragment.A2 = null;
        }
    }

    @Override // in.swiggy.android.searchpagecommons.modular.a
    public final boolean z0(String str, String str2, Function1 function1) {
        SwiggyLynxWebView swiggyLynxWebViewV1;
        function1.getClass();
        c cVar = this.f50453c;
        if (cVar == null) {
            Intrinsics.l("dashLynxData");
            throw null;
        }
        b bVar = (b) cVar;
        LynxData lynxDataA = bVar.a(d.M(str2, d.K(bVar.b), d.Q(bVar.f64850c)), null, false);
        if (!this.f50457g) {
            LynxFragment lynxFragment = this.f50452a;
            String url = (lynxFragment == null || (swiggyLynxWebViewV1 = lynxFragment.v1()) == null) ? null : swiggyLynxWebViewV1.getUrl();
            if (url == null) {
                url = "";
            }
            String url2 = lynxDataA.getUrl();
            if ((url.length() == 0 || url2.length() == 0) ? false : Intrinsics.e(Uri.parse(url).getQueryParameter("query"), Uri.parse(url2).getQueryParameter("query"))) {
                function1.invoke(Boolean.FALSE);
                return false;
            }
        }
        LynxFragment lynxFragment2 = this.f50452a;
        if (lynxFragment2 == null) {
            ComponentActivity componentActivity = this.b;
            if (componentActivity == null) {
                Intrinsics.l("activity");
                throw null;
            }
            Intent intent = new Intent(componentActivity, (Class<?>) LynxActivity.class);
            intent.putExtras(new m(lynxDataA, null, LynxSource.GLOBAL_SEARCH, 14).c());
            intent.putExtra("isInstamart", true);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            LynxFragment lynxFragment3 = new LynxFragment();
            lynxFragment3.setArguments(extras);
            this.f50452a = lynxFragment3;
            lynxFragment3.A2 = new in.swiggy.android.feature.landing.service.a(this, 9);
            lynxFragment3.C2 = true;
            Integer num = this.f50455e;
            if (num != null) {
                int iIntValue = num.intValue();
                FragmentManager fragmentManager = this.f50454d;
                q1 q1VarBeginTransaction = fragmentManager != null ? fragmentManager.beginTransaction() : null;
                if (q1VarBeginTransaction != null) {
                    q1VarBeginTransaction.j(iIntValue, lynxFragment3, null);
                }
                if (q1VarBeginTransaction != null) {
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
            }
        } else {
            SwiggyLynxWebView swiggyLynxWebViewV2 = lynxFragment2 != null ? lynxFragment2.v1() : null;
            if (swiggyLynxWebViewV2 != null) {
                swiggyLynxWebViewV2.evaluateJavascript("javascript:try{" + w.D("HANDLE_IM_SEARCH_ACTIONS(\"", str, "\",\"KEYBOARD_ENTER_ACTION\")") + "}catch(error){}", null);
            }
        }
        this.f50457g = false;
        return true;
    }
}
