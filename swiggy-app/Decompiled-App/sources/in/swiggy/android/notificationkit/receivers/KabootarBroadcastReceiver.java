package in.swiggy.android.notificationkit.receivers;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.impl.q;
import androidx.work.multiprocess.p;
import androidx.work.t;
import androidx.work.u;
import com.airbnb.lottie.compose.a;
import com.bumptech.glide.d;
import in.swiggy.android.mvvm.base.SwiggyBaseBroadcastReceiver;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$DismissSource;
import in.swiggy.android.notificationkit.pushnotification.g;
import in.swiggy.android.notificationkit.services.KabootarDismissNotification;
import in.swiggy.android.notificationkit.utils.e;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class KabootarBroadcastReceiver extends SwiggyBaseBroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String string;
        Bundle extras;
        Integer intOrNull;
        e eVar = e.f60449a;
        context.getClass();
        if (intent != null && (extras = intent.getExtras()) != null && "live-notification".equalsIgnoreCase(extras.getString("type"))) {
            String string2 = extras.getString("category");
            String str = string2 == null ? "live-notification" : string2;
            String string3 = extras.getString("channel_id");
            if (string3 == null) {
                string3 = "";
            }
            String str2 = string3;
            String string4 = extras.getString("notification_id");
            if (string4 != null && (intOrNull = StringsKt.toIntOrNull(string4)) != null) {
                int iIntValue = intOrNull.intValue();
                e.f60449a.d(context, iIntValue);
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                d.H(applicationContext, new g(str, str2, iIntValue, LiveUpdateTracker$DismissSource.USER, extras.getString("widgetVariant")));
            }
        }
        Bundle extras2 = intent.getExtras();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (extras2 != null) {
            linkedHashMap.put("metaInfo", extras2.getString("metaInfo"));
            linkedHashMap.put("landingActivity", extras2.getString("landingActivity"));
            linkedHashMap.put("notificationType", extras2.getString("notificationType"));
            linkedHashMap.put("category", extras2.getString("category"));
            linkedHashMap.put("rating_type", extras2.getString("rating_type"));
            linkedHashMap.put("pushFrom", extras2.getString("pushFrom"));
        }
        boolean z = (extras2 == null || (string = extras2.getString("flag_key_user_remote_worker")) == null) ? false : Boolean.parseBoolean(string);
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar2 = new androidx.work.e(a.e(networkType2, null), networkType2, false, false, false, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        t tVar = new t(KabootarDismissNotification.class);
        tVar.f12388c.f12662j = eVar2;
        androidx.work.g gVar = new androidx.work.g(linkedHashMap);
        com.bumptech.glide.e.V(gVar);
        tVar.f12388c.f12657e = gVar;
        u uVar = (u) tVar.b();
        if (z) {
            p.c(context).b("KabootarDismissNotification", ExistingWorkPolicy.REPLACE, uVar);
            return;
        }
        q qVarE = q.e(context);
        qVarE.getClass();
        qVarE.c("KabootarDismissNotification", ExistingWorkPolicy.REPLACE, uVar);
    }
}
