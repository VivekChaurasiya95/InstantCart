package in.swiggy.android.notificationkit.pushnotification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.g0;
import androidx.core.app.t;
import androidx.core.app.x;
import androidx.core.app.z;
import in.swiggy.android.tejas.oldapi.models.autopay.AutoPayCTA;
import in.swiggy.android.tejas.oldapi.models.autopay.AutoPayCTADetails;
import in.swiggy.android.tejas.oldapi.models.cashback.CashbackCTA;
import in.swiggy.android.tejas.oldapi.models.cashback.CashbackCTADetails;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f60403c;

    public a(Context context, int i2) {
        this.b = i2;
        switch (i2) {
            case 1:
                context.getClass();
                this.f60403c = context;
                break;
            case 2:
                context.getClass();
                this.f60403c = context;
                break;
            default:
                context.getClass();
                this.f60403c = context;
                break;
        }
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final NotificationChannel a(Uri uri, String str) {
        switch (this.b) {
            case 0:
                NotificationChannel notificationChannel = new NotificationChannel(b(str), "Auto pay", 3);
                notificationChannel.setDescription("Manage your notifications here");
                notificationChannel.setSound(uri, null);
                return notificationChannel;
            case 1:
                NotificationChannel notificationChannel2 = new NotificationChannel(b(str), "Cashback", 3);
                notificationChannel2.setDescription("Cashback on orders");
                notificationChannel2.setSound(uri, null);
                return notificationChannel2;
            default:
                NotificationChannel notificationChannel3 = new NotificationChannel(b(str), "Order rating", 3);
                notificationChannel3.setDescription("Orders & Delivery ratings");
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
                return "channel_id_autopay".concat(str);
            case 1:
                if (str == null) {
                    str = "";
                }
                return "channel_id_cashback".concat(str);
            default:
                if (str == null) {
                    str = "";
                }
                return "channel_id_ratings".concat(str);
        }
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final z d(Context context, in.swiggy.android.notificationkit.models.d dVar, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        List<AutoPayCTA> ctaList;
        List<CashbackCTA> ctaList2;
        int i2 = this.b;
        Context context2 = this.f60403c;
        Lazy lazy = this.f60404a;
        context.getClass();
        pendingIntent.getClass();
        switch (i2) {
            case 0:
                x xVar = new x(false);
                String str = dVar.f60393c;
                xVar.b = z.d(str);
                String str2 = dVar.f60394d;
                xVar.f9683f = z.d(str2);
                z zVar = new z(context, b(dVar.f60398h));
                zVar.f9697j = 0;
                zVar.p(xVar);
                Notification notification = zVar.C;
                notification.when = 0L;
                zVar.f9692e = z.d(str);
                zVar.f9693f = z.d(str2);
                zVar.q(str);
                zVar.f9694g = pendingIntent;
                notification.deleteIntent = pendingIntent2;
                notification.icon = ((Number) lazy.getF87262a()).intValue();
                zVar.v = dVar.f60397g;
                zVar.k(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.o(context));
                zVar.j(16, true);
                zVar.o(dVar.f60396f);
                Intent intent = dVar.b;
                ArrayList<t> arrayList = new ArrayList();
                Bundle extras = intent.getExtras();
                if (extras != null && extras.containsKey("autopayData")) {
                    intent.putExtra("fromAutoPay", true);
                    Bundle extras2 = intent.getExtras();
                    AutoPayCTADetails autoPayCTADetails = extras2 != null ? (AutoPayCTADetails) extras2.getParcelable("autopayData") : null;
                    if (autoPayCTADetails != null && (ctaList = autoPayCTADetails.getCtaList()) != null) {
                        int i3 = 1;
                        for (AutoPayCTA autoPayCTA : ctaList) {
                            intent.putExtra("landingActivity", autoPayCTA.getLandingActivity());
                            intent.putExtra("landing_activity", autoPayCTA.getLandingActivity());
                            arrayList.add(new t(0, autoPayCTA.getText(), b.e(context2, i3, intent)));
                            i3++;
                        }
                    }
                }
                for (t tVar : arrayList) {
                    if (tVar != null) {
                        zVar.b.add(tVar);
                    }
                }
                return zVar;
            case 1:
                x xVar2 = new x(false);
                String str3 = dVar.f60393c;
                xVar2.b = z.d(str3);
                String str4 = dVar.f60394d;
                xVar2.f9683f = z.d(str4);
                z zVar2 = new z(context, b(dVar.f60398h));
                zVar2.f9697j = 0;
                zVar2.p(xVar2);
                Notification notification2 = zVar2.C;
                notification2.when = 0L;
                zVar2.f9692e = z.d(str3);
                zVar2.f9693f = z.d(str4);
                zVar2.q(str3);
                zVar2.f9694g = pendingIntent;
                notification2.deleteIntent = pendingIntent2;
                notification2.icon = ((Number) lazy.getF87262a()).intValue();
                zVar2.v = dVar.f60397g;
                zVar2.k(in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.o(context));
                zVar2.j(16, true);
                zVar2.o(dVar.f60396f);
                Intent intent2 = dVar.b;
                ArrayList<t> arrayList2 = new ArrayList();
                Bundle extras3 = intent2.getExtras();
                if (extras3 != null && extras3.containsKey("cashbackData")) {
                    intent2.putExtra("fromCashback", true);
                    Bundle extras4 = intent2.getExtras();
                    CashbackCTADetails cashbackCTADetails = extras4 != null ? (CashbackCTADetails) extras4.getParcelable("cashbackData") : null;
                    if (cashbackCTADetails != null && (ctaList2 = cashbackCTADetails.getCtaList()) != null) {
                        int i4 = 1;
                        for (CashbackCTA cashbackCTA : ctaList2) {
                            intent2.putExtra("landingActivity", cashbackCTA.getLandingActivity());
                            intent2.putExtra("landing_activity", cashbackCTA.getLandingActivity());
                            arrayList2.add(new t(0, cashbackCTA.getText(), b.e(context2, i4, intent2)));
                            i4++;
                        }
                    }
                }
                for (t tVar2 : arrayList2) {
                    if (tVar2 != null) {
                        zVar2.b.add(tVar2);
                    }
                }
                return zVar2;
            default:
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), in.swiggy.android.notificationkit.e.edm_notification_layout);
                int i5 = in.swiggy.android.notificationkit.d.title;
                String str5 = dVar.f60393c;
                remoteViews.setTextViewText(i5, str5);
                int i6 = in.swiggy.android.notificationkit.d.body;
                String str6 = dVar.f60394d;
                remoteViews.setTextViewText(i6, str6);
                int i7 = in.swiggy.android.notificationkit.d.star_1;
                Intent intent3 = dVar.b;
                remoteViews.setOnClickPendingIntent(i7, g(intent3, 1));
                remoteViews.setOnClickPendingIntent(in.swiggy.android.notificationkit.d.star_2, g(intent3, 2));
                remoteViews.setOnClickPendingIntent(in.swiggy.android.notificationkit.d.star_3, g(intent3, 3));
                remoteViews.setOnClickPendingIntent(in.swiggy.android.notificationkit.d.star_4, g(intent3, 4));
                remoteViews.setOnClickPendingIntent(in.swiggy.android.notificationkit.d.star_5, g(intent3, 5));
                z zVar3 = new z(context, b(dVar.f60398h));
                zVar3.f9697j = 0;
                Notification notification3 = zVar3.C;
                notification3.when = 0L;
                zVar3.y = remoteViews;
                zVar3.f9692e = z.d(str5);
                zVar3.f9693f = z.d(str6);
                zVar3.p(new g0());
                zVar3.q(str5);
                zVar3.f9694g = pendingIntent;
                notification3.deleteIntent = pendingIntent2;
                notification3.icon = ((Number) lazy.getF87262a()).intValue();
                zVar3.v = dVar.f60397g;
                zVar3.j(16, true);
                zVar3.o(dVar.f60396f);
                return zVar3;
        }
    }

    public PendingIntent g(Intent intent, int i2) {
        intent.putExtra("ratingValue", i2);
        PendingIntent activity = PendingIntent.getActivity(this.f60403c, i2, intent, Build.VERSION.SDK_INT >= 31 ? 301989888 : 268435456);
        activity.getClass();
        return activity;
    }
}
