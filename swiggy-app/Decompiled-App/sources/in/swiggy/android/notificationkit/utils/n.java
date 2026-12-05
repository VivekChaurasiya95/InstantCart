package in.swiggy.android.notificationkit.utils;

import android.content.Context;
import androidx.work.impl.model.p;
import in.swiggy.android.notificationkit.models.PushNotificationType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f60460a = new ConcurrentHashMap();

    public static final in.swiggy.android.notificationkit.pushnotification.b a(PushNotificationType pushNotificationType, Context context) {
        pushNotificationType.getClass();
        context.getClass();
        Function1 function1 = (Function1) f60460a.get(pushNotificationType);
        if (function1 != null) {
            return (in.swiggy.android.notificationkit.pushnotification.b) function1.invoke(context);
        }
        switch (m.f60459a[pushNotificationType.ordinal()]) {
            case 1:
                return new in.swiggy.android.notificationkit.pushnotification.a(context, 2);
            case 2:
                return new in.swiggy.android.notificationkit.pushnotification.a(context, 0);
            case 3:
                return new in.swiggy.android.notificationkit.pushnotification.a(context, 1);
            case 4:
                return new in.swiggy.android.notificationkit.pushnotification.d(2);
            case 5:
                return new in.swiggy.android.notificationkit.pushnotification.d(0);
            case 6:
                return new in.swiggy.android.notificationkit.pushnotification.d(1);
            case 7:
                return new in.swiggy.android.notificationkit.pushnotification.f(context);
            default:
                p.j();
                return null;
        }
    }
}
