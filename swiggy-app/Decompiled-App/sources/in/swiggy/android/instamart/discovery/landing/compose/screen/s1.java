package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public final class s1 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53885a;
    public final /* synthetic */ ExecutorService b;

    public /* synthetic */ s1(ExecutorService executorService, int i2) {
        this.f53885a = i2;
        this.b = executorService;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        switch (this.f53885a) {
            case 0:
                this.b.shutdown();
                break;
            default:
                this.b.shutdown();
                break;
        }
    }
}
