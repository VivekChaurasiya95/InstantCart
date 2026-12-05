package in.swiggy.android.notificationkit.pushnotification;

import android.app.NotificationChannel;
import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends c {
    public final /* synthetic */ int b;

    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final NotificationChannel a(Uri uri, String str) {
        switch (this.b) {
            case 0:
                NotificationChannel notificationChannel = new NotificationChannel(b(str), "Help & Support", 4);
                notificationChannel.setDescription("Manage your notifications here");
                notificationChannel.setSound(uri, null);
                return notificationChannel;
            case 1:
                NotificationChannel notificationChannel2 = new NotificationChannel(b(str), "Miscellaneous", 3);
                notificationChannel2.setDescription("Manage your notifications here");
                notificationChannel2.setSound(uri, null);
                return notificationChannel2;
            default:
                NotificationChannel notificationChannel3 = new NotificationChannel(b(str), "Order Tracking", 3);
                notificationChannel3.setDescription("Manage your notifications here");
                notificationChannel3.setSound(uri, null);
                return notificationChannel3;
        }
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final String b(String str) {
        switch (this.b) {
            case 0:
                if (str == null) {
                    str = "";
                }
                return "help_center_id".concat(str);
            case 1:
                if (str == null) {
                    str = "";
                }
                return "miscellaneous_id".concat(str);
            default:
                if (str == null) {
                    str = "";
                }
                return "order_updates_id".concat(str);
        }
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.c
    public final int g() {
        switch (this.b) {
            case 0:
                return 1;
            case 1:
                return 0;
            default:
                return 0;
        }
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.c
    public long h() {
        switch (this.b) {
            case 2:
                return System.currentTimeMillis();
            default:
                return super.h();
        }
    }
}
