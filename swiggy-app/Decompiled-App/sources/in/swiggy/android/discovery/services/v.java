package in.swiggy.android.discovery.services;

import android.view.View;
import android.view.ViewStub;
import android.webkit.WebView;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commonapp.databinding.v5;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42429a;
    public final /* synthetic */ y b;

    public /* synthetic */ v(y yVar, int i2) {
        this.f42429a = i2;
        this.b = yVar;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i2 = this.f42429a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                DiscoveryWrapperFragment discoveryWrapperFragment = yVar.f42432a;
                androidx.databinding.z zVar = (androidx.databinding.z) ((s1) discoveryWrapperFragment.t1()).C.b;
                if (zVar instanceof v5) {
                    v5 v5Var = (v5) zVar;
                    v5Var.J(discoveryWrapperFragment);
                    WebView webView = v5Var.w;
                    webView.getClass();
                    webView.getSettings().setJavaScriptEnabled(true);
                }
                break;
            default:
                DiscoveryWrapperFragment discoveryWrapperFragment2 = yVar.f42432a;
                androidx.databinding.z zVar2 = (androidx.databinding.z) ((s1) discoveryWrapperFragment2.t1()).H.b;
                if (zVar2 instanceof in.swiggy.android.overlays.databinding.d) {
                    in.swiggy.android.overlays.databinding.d dVar = (in.swiggy.android.overlays.databinding.d) zVar2;
                    dVar.J(discoveryWrapperFragment2);
                    dVar.N(36, ((in.swiggy.android.discovery.pageviewmodels.m) discoveryWrapperFragment2.u1()).X3().c());
                }
                break;
        }
    }
}
