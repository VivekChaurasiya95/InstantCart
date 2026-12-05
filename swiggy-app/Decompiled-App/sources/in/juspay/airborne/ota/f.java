package in.juspay.airborne.ota;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27528a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f27528a = i2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f27528a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return UpdateTask.ResourceUpdateTask.completeResourceDownload$lambda$13((UpdateTask.ResourceUpdateTask) obj);
            default:
                return UpdateTask.run$lambda$1((UpdateTask) obj);
        }
    }
}
