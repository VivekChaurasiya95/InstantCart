package in.swiggy.android.mxn.feature.reels;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile PlayTimeCalculator$State f59132a;
    public volatile long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f59133c;

    public final synchronized void a() {
        try {
            int i2 = e.f59131a[this.f59132a.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis >= this.b) {
                    this.f59133c = (jCurrentTimeMillis - this.b) + this.f59133c;
                }
                this.f59132a = PlayTimeCalculator$State.PAUSED;
                this.b = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
