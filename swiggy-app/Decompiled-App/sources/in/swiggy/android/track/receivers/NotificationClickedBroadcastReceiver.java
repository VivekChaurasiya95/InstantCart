package in.swiggy.android.track.receivers;

import android.content.Context;
import android.content.Intent;
import in.swiggy.android.analytics.gtm.b;
import in.swiggy.android.commons.rxjava.d;
import in.swiggy.android.mvvm.base.SwiggyBaseBroadcastReceiver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/track/receivers/NotificationClickedBroadcastReceiver;", "Lin/swiggy/android/mvvm/base/SwiggyBaseBroadcastReceiver;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class NotificationClickedBroadcastReceiver extends SwiggyBaseBroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        d.f31917a.onNext(new b(13));
    }
}
