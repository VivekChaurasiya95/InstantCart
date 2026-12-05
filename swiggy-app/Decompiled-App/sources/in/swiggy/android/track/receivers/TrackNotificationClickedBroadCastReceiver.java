package in.swiggy.android.track.receivers;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import in.swiggy.android.perfmetrics.b;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.tejas.commons.oldapi.models.listing.LongDistanceData;
import in.swiggy.android.track.activities.TrackOrderActivity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/track/receivers/TrackNotificationClickedBroadCastReceiver;", "Lin/swiggy/android/track/receivers/NotificationClickedBroadcastReceiver;", "<init>", "()V", "track"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackNotificationClickedBroadCastReceiver extends NotificationClickedBroadcastReceiver {
    @Override // in.swiggy.android.track.receivers.NotificationClickedBroadcastReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        super.onReceive(context, intent);
        String stringExtra = intent.getStringExtra("TrackOrderActivityorderId");
        String stringExtra2 = intent.getStringExtra("notification-title");
        int i2 = TrackOrderActivity.N;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Application application = (Application) applicationContext;
        b bVar = h.f62120a;
        h.b(new g(LongDistanceData.ITEM_LINK_NOTIFICATION, "track"));
        Intent intent2 = new Intent(application, (Class<?>) TrackOrderActivity.class);
        intent2.addFlags(872415232);
        if (stringExtra != null) {
            intent2.putExtra("TrackOrderActivityorderId", stringExtra);
        }
        intent2.putExtra("trackLaunchedFromNotification", true);
        intent2.putExtra("notification-title", stringExtra2);
        intent2.putExtra("showAskRating", true);
        application.startActivity(intent2);
    }
}
