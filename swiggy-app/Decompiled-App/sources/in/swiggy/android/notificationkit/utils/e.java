package in.swiggy.android.notificationkit.utils;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.core.app.a1;
import in.swiggy.android.commons.utils.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f60449a = new e();
    public static final Set b = x.U(new String[]{"live_notifications", "live_updates_channel", "dm_live_notifications"});

    public static void a(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        try {
            NotificationManager notificationManager = new a1(context).b;
            SharedPreferences sharedPreferencesB = b(context);
            sharedPreferencesB.getClass();
            Set setC = c(sharedPreferencesB);
            List listA = androidx.core.app.g.a(notificationManager);
            listA.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA) {
                String group = ((StatusBarNotification) obj).getNotification().getGroup();
                if (group != null && kotlin.text.x.x(group, "live_update_", false)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((StatusBarNotification) it.next()).getId()));
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                notificationManager.cancel(null, ((Number) it2.next()).intValue());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                List listA2 = androidx.core.app.g.a(notificationManager);
                listA2.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listA2) {
                    StatusBarNotification statusBarNotification = (StatusBarNotification) obj2;
                    if (b.contains(statusBarNotification.getNotification().getChannelId()) || Intrinsics.e(statusBarNotification.getNotification().getChannelId(), "live_notifications")) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(Integer.valueOf(((StatusBarNotification) it3.next()).getId()));
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    notificationManager.cancel(null, ((Number) it4.next()).intValue());
                }
            }
            Iterator it5 = setC.iterator();
            while (it5.hasNext()) {
                notificationManager.cancel(null, ((Number) it5.next()).intValue());
            }
            b(context).edit().remove("tracked_notification_ids").apply();
        } catch (Exception e2) {
            w.l("LiveUpdateMgr", e2);
        }
    }

    public static SharedPreferences b(Context context) {
        SharedPreferences sharedPreferences;
        Context applicationContext = context.getApplicationContext();
        return (applicationContext == null || (sharedPreferences = applicationContext.getSharedPreferences("live_update_notifications", 0)) == null) ? context.getSharedPreferences("live_update_notifications", 0) : sharedPreferences;
    }

    public static Set c(SharedPreferences sharedPreferences) {
        Set<String> set = EmptySet.f87282a;
        Set<String> stringSet = sharedPreferences.getStringSet("tracked_notification_ids", set);
        if (stringSet != null) {
            set = stringSet;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        return CollectionsKt.I0(arrayList);
    }

    public final synchronized void d(Context context, int i2) {
        try {
            SharedPreferences sharedPreferencesB = b(context);
            sharedPreferencesB.getClass();
            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(c(sharedPreferencesB));
            if (linkedHashSetH0.remove(Integer.valueOf(i2))) {
                SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
                ArrayList arrayList = new ArrayList(b0.q(linkedHashSetH0, 10));
                Iterator it = linkedHashSetH0.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                }
                editorEdit.putStringSet("tracked_notification_ids", CollectionsKt.I0(arrayList)).apply();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
