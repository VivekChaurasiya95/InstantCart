package in.juspay.hyperupi;

import com.google.android.gms.tasks.e;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27734a;
    public final /* synthetic */ UPIBridge b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27735c;

    public /* synthetic */ a(UPIBridge uPIBridge, String str, int i2) {
        this.f27734a = i2;
        this.b = uPIBridge;
        this.f27735c = str;
    }

    @Override // com.google.android.gms.tasks.e
    public final void onFailure(Exception exc) {
        int i2 = this.f27734a;
        String str = this.f27735c;
        UPIBridge uPIBridge = this.b;
        switch (i2) {
            case 0:
                UPIBridge.prepareIntegrityTokenProvider$lambda$3(uPIBridge, str, exc);
                break;
            default:
                UPIBridge.requestIntegrityToken$lambda$1(uPIBridge, str, exc);
                break;
        }
    }
}
