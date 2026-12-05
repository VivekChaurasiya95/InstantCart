package in.juspay.hypersdk.core;

import in.juspay.airborne.services.RemoteAssetService;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t implements CustomLinkMovementMethod.OnLinkClickListener, androidx.swiperefreshlayout.widget.l, RemoteAssetService.DownloadCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f27673a;
    public final /* synthetic */ String b;

    public /* synthetic */ t(Object obj, String str) {
        this.f27673a = obj;
        this.b = str;
    }

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        ((InflateView) this.f27673a).lambda$parseKeys$7(this.b);
    }

    @Override // in.juspay.airborne.services.RemoteAssetService.DownloadCallback
    public void onDownload(boolean z, String str, String str2) {
        ((DuiInterface) this.f27673a).lambda$fileDownloadCallback$10(this.b, z, str, str2);
    }

    @Override // in.juspay.hypersdk.core.CustomLinkMovementMethod.OnLinkClickListener
    public void onLinkClick(String str) {
        ((InflateView) this.f27673a).lambda$parseKeys$6(this.b, str);
    }
}
