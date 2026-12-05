package in.swiggy.android.commons.rxjava;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends io.reactivex.subscribers.b {
    @Override // org.reactivestreams.b
    public final void onComplete() {
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        w.h(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "Exception caught : " + th.getMessage());
        w.l(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
    }
}
