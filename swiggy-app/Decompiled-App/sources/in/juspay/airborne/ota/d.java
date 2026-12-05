package in.juspay.airborne.ota;

import in.juspay.airborne.LazyDownloadCallback;
import in.juspay.airborne.services.TempWriter;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27522a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27524d;

    public /* synthetic */ d(int i2, Object obj, Object obj2, Object obj3) {
        this.f27522a = i2;
        this.b = obj;
        this.f27523c = obj2;
        this.f27524d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f27522a;
        Object obj = this.f27524d;
        Object obj2 = this.f27523c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                return UpdateTask.ResourceUpdateTask.start$lambda$2$lambda$1((UpdateTask.ResourceUpdateTask) obj3, (ReleaseConfig.Split) obj2, (UpdateTask) obj);
            case 1:
                return ApplicationManager.loadApplication$lambda$1((ApplicationManager) obj3, (String) obj2, (LazyDownloadCallback) obj);
            default:
                return UpdateTask.copyFilesAsync$lambda$28$lambda$25$lambda$24((TempWriter) obj3, (String) obj2, (String) obj);
        }
    }
}
