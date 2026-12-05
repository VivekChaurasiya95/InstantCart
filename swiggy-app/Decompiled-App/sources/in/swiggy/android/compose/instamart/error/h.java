package in.swiggy.android.compose.instamart.error;

import androidx.compose.runtime.c0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33170a;
    public final /* synthetic */ AtomicBoolean b;

    public /* synthetic */ h(AtomicBoolean atomicBoolean, int i2) {
        this.f33170a = i2;
        this.b = atomicBoolean;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        switch (this.f33170a) {
            case 0:
                this.b.set(false);
                break;
            default:
                this.b.set(false);
                break;
        }
    }
}
