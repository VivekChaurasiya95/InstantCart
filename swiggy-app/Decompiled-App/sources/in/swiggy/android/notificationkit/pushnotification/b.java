package in.swiggy.android.notificationkit.pushnotification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.a1;
import androidx.core.app.z;
import in.swiggy.android.notificationkit.receivers.KabootarBroadcastReceiver;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f60404a = LazyKt.lazy(new in.swiggy.android.mxn.grid.nativemxn.i(12));

    public static PendingIntent e(Context context, int i2, Intent intent) {
        context.getClass();
        intent.setFlags(603979776);
        PendingIntent activity = PendingIntent.getActivity(context, i2, intent, Build.VERSION.SDK_INT >= 31 ? 301989888 : 268435456);
        activity.getClass();
        return activity;
    }

    public abstract NotificationChannel a(Uri uri, String str);

    public abstract String b(String str);

    public int c(in.swiggy.android.notificationkit.models.d dVar) {
        return (int) (System.currentTimeMillis() % 2147483647L);
    }

    public abstract z d(Context context, in.swiggy.android.notificationkit.models.d dVar, PendingIntent pendingIntent, PendingIntent pendingIntent2);

    public void f(Context context, in.swiggy.android.notificationkit.models.d dVar) {
        context.getClass();
        Uri uri = dVar.f60396f;
        int i2 = dVar.f60392a;
        Intent intent = dVar.b;
        String str = dVar.f60398h;
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        NotificationManager notificationManager = (NotificationManager) systemService;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && notificationManager.getNotificationChannel(b(str)) == null) {
            notificationManager.createNotificationChannel(a(uri, str));
        }
        PendingIntent pendingIntentE = e(context, c(dVar), intent);
        Bundle extras = intent.getExtras();
        Intent intent2 = new Intent(context, (Class<?>) KabootarBroadcastReceiver.class);
        intent2.putExtra("metaInfo", extras != null ? extras.getString("metaInfo", "") : null);
        intent2.putExtra("landingActivity", extras != null ? extras.getString("landingActivity") : null);
        intent2.putExtra("notificationType", extras != null ? extras.getString("notificationType") : null);
        intent2.putExtra("category", extras != null ? extras.getString("category") : null);
        intent2.putExtra("type", extras != null ? extras.getString("type") : null);
        intent2.putExtra("channel_id", extras != null ? extras.getString("channel_id") : null);
        intent2.putExtra("widgetVariant", extras != null ? extras.getString("widgetVariant") : null);
        intent2.putExtra("notification_id", String.valueOf(i2));
        intent2.putExtra("rating_type", extras != null ? extras.getString("rating_type") : null);
        intent2.putExtra("pushFrom", extras != null ? extras.getString("pushFrom") : null);
        intent2.putExtra("flag_key_user_remote_worker", extras != null ? extras.getString("flag_key_user_remote_worker") : null);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent2, i3 >= 31 ? 301989888 : 268435456);
        broadcast.getClass();
        new a1(context).a(i2, d(context, dVar, pendingIntentE, broadcast).b());
    }
}
