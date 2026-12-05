package in.juspay.hyperqr;

import android.content.Intent;
import in.juspay.hyper.core.ResultAwaitingDuiHook;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements ResultAwaitingDuiHook {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27531a = 0;
    public final /* synthetic */ QrBridge b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27532c;

    public /* synthetic */ a(QrBridge qrBridge, String str) {
        this.b = qrBridge;
        this.f27532c = str;
    }

    @Override // in.juspay.hyper.core.ResultAwaitingDuiHook
    public final boolean onActivityResult(int i2, int i3, Intent intent) {
        int i4 = this.f27531a;
        QrBridge qrBridge = this.b;
        Object obj = this.f27532c;
        switch (i4) {
            case 0:
                return QrBridge.scanQRFromGallery$lambda$1(qrBridge, (String) obj, i2, i3, intent);
            default:
                return QrBridge.shareImage$lambda$4((File) obj, qrBridge, i2, i3, intent);
        }
    }

    public /* synthetic */ a(File file, QrBridge qrBridge) {
        this.f27532c = file;
        this.b = qrBridge;
    }
}
