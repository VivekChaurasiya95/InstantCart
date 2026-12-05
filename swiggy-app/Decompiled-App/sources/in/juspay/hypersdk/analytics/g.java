package in.juspay.hypersdk.analytics;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27554a;
    public final /* synthetic */ TimerTask b;

    public /* synthetic */ g(TimerTask timerTask, int i2) {
        this.f27554a = i2;
        this.b = timerTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27554a;
        TimerTask timerTask = this.b;
        switch (i2) {
            case 0:
                ((LogSessioniser.LogSessioniserTimerTask) timerTask).lambda$run$0();
                break;
            default:
                ((LogPusherExp.LogPushTimerTask) timerTask).lambda$run$0();
                break;
        }
    }
}
