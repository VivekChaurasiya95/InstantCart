package in.swiggy.android.compose.screen.host;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public final class lb implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35211a;
    public final /* synthetic */ ExecutorService b;

    public /* synthetic */ lb(ExecutorService executorService, int i2) {
        this.f35211a = i2;
        this.b = executorService;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        switch (this.f35211a) {
            case 0:
                this.b.shutdown();
                break;
            default:
                this.b.shutdown();
                break;
        }
    }
}
