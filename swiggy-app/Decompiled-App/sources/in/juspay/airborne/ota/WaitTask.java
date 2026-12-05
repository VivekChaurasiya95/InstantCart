package in.juspay.airborne.ota;

import java.util.concurrent.FutureTask;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lin/juspay/airborne/ota/WaitTask;", "Ljava/util/concurrent/FutureTask;", "", "()V", "complete", "run", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WaitTask extends FutureTask<Unit> {
    public WaitTask() {
        super(new h(0));
    }

    public final void complete() {
        set(Unit.f87273a);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
    }
}
