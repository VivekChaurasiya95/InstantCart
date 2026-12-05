package in.juspay.airborne.ota;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27513a = 1;
    public final /* synthetic */ ApplicationManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27514c;

    public /* synthetic */ a(ApplicationManager applicationManager, String str) {
        this.b = applicationManager;
        this.f27514c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f27513a;
        String str = this.f27514c;
        ApplicationManager applicationManager = this.b;
        switch (i2) {
            case 0:
                return ApplicationManager.readSplits$lambda$12$lambda$11(str, applicationManager);
            default:
                return ApplicationManager.readFileAsync$lambda$20(applicationManager, str);
        }
    }

    public /* synthetic */ a(String str, ApplicationManager applicationManager) {
        this.f27514c = str;
        this.b = applicationManager;
    }
}
