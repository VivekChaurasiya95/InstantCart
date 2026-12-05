package in.juspay.hyperupi.commonLibrary.v21;

import in.juspay.hyperupi.commonLibraryUtils.CLInterface;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27748a;
    public final /* synthetic */ CL21 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CLInterface.CLTask f27749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27750d;

    public /* synthetic */ a(CL21 cl21, CLInterface.CLTask cLTask, boolean z, int i2) {
        this.f27748a = i2;
        this.b = cl21;
        this.f27749c = cLTask;
        this.f27750d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27748a;
        boolean z = this.f27750d;
        CLInterface.CLTask cLTask = this.f27749c;
        CL21 cl21 = this.b;
        switch (i2) {
            case 0:
                CL21.handleInit$lambda$2(cl21, cLTask, z);
                break;
            default:
                CL21.handleInit$lambda$2$lambda$1(cl21, cLTask, z);
                break;
        }
    }
}
