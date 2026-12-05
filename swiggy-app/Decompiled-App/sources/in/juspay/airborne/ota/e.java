package in.juspay.airborne.ota;

import in.juspay.airborne.services.TempWriter;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27525a = 1;
    public final /* synthetic */ ReleaseConfig.Split b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UpdateTask f27526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TempWriter f27527d;

    public /* synthetic */ e(ReleaseConfig.Split split, UpdateTask updateTask, TempWriter tempWriter) {
        this.b = split;
        this.f27526c = updateTask;
        this.f27527d = tempWriter;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f27525a;
        TempWriter tempWriter = this.f27527d;
        UpdateTask updateTask = this.f27526c;
        ReleaseConfig.Split split = this.b;
        switch (i2) {
            case 0:
                return UpdateTask.ResourceUpdateTask.copyResource$lambda$19(updateTask, tempWriter, split);
            default:
                return UpdateTask.downloadPackageUpdate$lambda$14$lambda$13(split, updateTask, tempWriter);
        }
    }

    public /* synthetic */ e(UpdateTask updateTask, TempWriter tempWriter, ReleaseConfig.Split split) {
        this.f27526c = updateTask;
        this.f27527d = tempWriter;
        this.b = split;
    }
}
