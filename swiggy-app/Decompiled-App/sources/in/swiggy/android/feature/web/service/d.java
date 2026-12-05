package in.swiggy.android.feature.web.service;

import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.work.impl.utils.g;
import com.facebook.internal.x;
import in.swiggy.android.apputils.web.CallerContext;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.web.WebviewActivity;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.web.n;
import in.swiggy.android.web.utility.f;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ e f50676k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, f fVar, in.swiggy.android.web.b bVar) {
        super(fVar, (d0) eVar.f50682j.F.u.getF87262a(), bVar, eVar.o, null, true, "web_activity", null);
        this.f50676k = eVar;
    }

    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        e eVar = this.f50676k;
        eVar.f50682j.F.U.f(false);
        WebviewActivity webviewActivity = eVar.f50682j;
        CallerContext callerContext = webviewActivity.J;
        CallerContext callerContext2 = CallerContext.DELIVERY_INSTRUCTIONS;
        if (!callerContext.equals(callerContext2)) {
            webviewActivity.F.Z.h(webView.getTitle());
        }
        if (in.swiggy.android.tejas.commons.oldapi.utils.a.SUPER_TAG.equals(webviewActivity.B)) {
            webviewActivity.O0().setBackgroundColor(eVar.f50681i.getColor(in.swiggy.android.commonsui.ui.f.white));
        }
        if (webviewActivity.J.equals(callerContext2)) {
            webviewActivity.F.V.f(false);
            webviewActivity.F.W.f(true);
            webviewActivity.F.X.f(true);
            webviewActivity.F.c0 = false;
        } else if (webviewActivity.J.equals(CallerContext.OTHER)) {
            webviewActivity.F.V.f(false);
            webviewActivity.F.W.f(true);
            webviewActivity.F.X.f(true);
        } else if (webviewActivity.J.equals(CallerContext.RESTAURANT_INFO)) {
            webviewActivity.F.V.f(false);
            webviewActivity.F.W.f(true);
            webviewActivity.F.X.f(true);
            webviewActivity.F.Z.h("");
        } else if (str.startsWith(((in.swiggy.android.feature.web.a) eVar.q).f50658e) || str.contains("hygiene-rating")) {
            webviewActivity.F.V.f(false);
            webviewActivity.F.W.f(false);
        } else if (CallerContext.SWIGGY_PAY.equals(webviewActivity.J)) {
            webviewActivity.F.Z.h(webView.getTitle());
            webviewActivity.F.X.f(false);
            webviewActivity.F.V.f(false);
            webviewActivity.F.W.f(false);
        } else {
            webviewActivity.F.V.f(true);
            webviewActivity.F.W.f(true);
        }
        in.swiggy.android.feature.web.viewmodel.c cVar = webviewActivity.F;
        if (cVar.c0) {
            cVar.V.f(false);
            webviewActivity.F.W.f(false);
            webviewActivity.F.X.f(false);
        }
        if (str.startsWith(((in.swiggy.android.feature.web.a) eVar.q).f50663j)) {
            x.E(new g(eVar, 8), io.reactivex.android.schedulers.b.a());
        }
        webviewActivity.F.Y = str;
        if (!webviewActivity.J.equals(CallerContext.NPS) || eVar.u) {
            return;
        }
        eVar.p.a(eVar.p.q("nps", "impression-nps-webview-success", eVar.f50683k, eVar.f50684l, "-"));
        eVar.u = true;
    }

    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (webResourceRequest.isForMainFrame()) {
            e eVar = this.f50676k;
            eVar.f50682j.F.s4();
            if (!eVar.f50682j.J.equals(CallerContext.NPS) || eVar.v) {
                return;
            }
            eVar.p.a(eVar.p.q("nps", "impression-nps-webview-error", eVar.f50683k, eVar.f50684l, "-"));
            eVar.v = true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            this.f50676k.f50682j.F.s4();
        }
    }

    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        e eVar = this.f50676k;
        WebviewActivity webviewActivity = eVar.f50682j;
        WebviewActivity webviewActivity2 = eVar.f50682j;
        in.swiggy.android.base.services.uicomponent.a aVar = eVar.f50677e;
        String str2 = webviewActivity.F.G;
        if (com.bumptech.glide.d.e0(str2) && CallerContext.SWIGGY_PAY.equals(webviewActivity2.J)) {
            String str3 = str.split("\\?")[0];
            String queryParameter = Uri.parse(str).getQueryParameter("status");
            if (str3.equalsIgnoreCase(str2) || str3.equalsIgnoreCase(((in.swiggy.android.feature.web.a) eVar.q).f50657d)) {
                if ("SUCCESS".equalsIgnoreCase(queryParameter)) {
                    eVar.r.f61799a.onNext(Boolean.TRUE);
                    w.e("web_swiggy_pay", "refresh called");
                }
                aVar.getActivity().finish();
                return true;
            }
        } else if (com.bumptech.glide.d.e0(str2) && str.contains(str2)) {
            if (webviewActivity2.J == CallerContext.NPS) {
                aVar.getActivity().finish();
                in.swiggy.android.repositories.nps.repository.a aVar2 = webviewActivity2.A;
                if (aVar2 == null) {
                    Intrinsics.l("npsDataRepository");
                    throw null;
                }
                aVar2.f62813a.edit().putBoolean("nps_took_survey", true).apply();
            }
        } else {
            if (str.equals(((in.swiggy.android.feature.web.a) eVar.q).f50661h)) {
                m mVar = (m) eVar.f12629a;
                int i2 = LoginActivity.I;
                mVar.getClass();
                Intent intent = new Intent(mVar.getActivity(), (Class<?>) LoginActivity.class);
                intent.putExtra("LoginControllerViewModellaunchScenario", "LoginControllerViewModelAlmost there");
                intent.putExtra("comingFrom", "nps");
                mVar.q0(intent);
                return true;
            }
            if (str.equals(((in.swiggy.android.feature.web.a) eVar.q).f50658e)) {
                aVar.getActivity().finish();
                return true;
            }
            if (str.equals("swiggy://super-confirm")) {
                ((in.swiggy.android.repositories.saveablecontexts.f) eVar.f50685m).r0();
                aVar.getActivity().finish();
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // in.swiggy.android.web.n, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        this.f50676k.f50682j.F.s4();
    }
}
