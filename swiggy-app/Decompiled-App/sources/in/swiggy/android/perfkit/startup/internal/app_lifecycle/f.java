package in.swiggy.android.perfkit.startup.internal.app_lifecycle;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.compose.ui.platform.m;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f62069a = new LinkedHashMap();
    public static final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f62070c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.perfkit.startup.internal.data.c f62071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Long f62072e;

    public static void a(String str) {
        Long lValueOf;
        if (f62071d == null) {
            Long l2 = f62072e;
            if (l2 != null) {
                lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - l2.longValue());
            } else {
                lValueOf = null;
            }
            f62071d = new in.swiggy.android.perfkit.startup.internal.data.c(SystemClock.uptimeMillis(), str, lValueOf);
        }
    }

    public static void b(final Activity activity, Bundle bundle) {
        activity.getClass();
        final String hexString = Integer.toHexString(System.identityHashCode(activity));
        LinkedHashMap linkedHashMap = f62069a;
        if (linkedHashMap.containsKey(hexString)) {
            return;
        }
        if (b.isEmpty()) {
            hexString.getClass();
            a(hexString);
        }
        final long jUptimeMillis = SystemClock.uptimeMillis();
        Uri referrer = activity.getReferrer();
        final String string = referrer != null ? referrer.toString() : null;
        final boolean z = bundle != null;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        linkedHashMap.put(hexString, new c(true, z, string, localClassName, activity.getIntent(), jUptimeMillis));
        Function0 function0 = new Function0() { // from class: in.swiggy.android.perfkit.startup.internal.app_lifecycle.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LinkedHashMap linkedHashMap2 = f.f62069a;
                String str = hexString;
                if (linkedHashMap2.containsKey(str)) {
                    Activity activity2 = activity;
                    String localClassName2 = activity2.getLocalClassName();
                    localClassName2.getClass();
                    linkedHashMap2.put(str, new c(false, z, string, localClassName2, activity2.getIntent(), jUptimeMillis));
                }
                return Unit.f87273a;
            }
        };
        ArrayList arrayList = a.f62057a;
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(function0);
        if (zIsEmpty) {
            a.b.post(new m(14));
        }
    }

    public static String c(Activity activity) {
        activity.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        String hexString = Integer.toHexString(System.identityHashCode(activity));
        LinkedHashMap linkedHashMap = f62070c;
        if (linkedHashMap.containsKey(hexString)) {
            hexString.getClass();
            return hexString;
        }
        linkedHashMap.put(hexString, new d(jUptimeMillis));
        hexString.getClass();
        return hexString;
    }

    public static void d(Activity activity) {
        activity.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        String hexString = Integer.toHexString(System.identityHashCode(activity));
        LinkedHashMap linkedHashMap = b;
        if (linkedHashMap.containsKey(hexString)) {
            return;
        }
        if (linkedHashMap.isEmpty()) {
            hexString.getClass();
            a(hexString);
        }
        linkedHashMap.put(hexString, new e(jUptimeMillis, true));
        androidx.compose.ui.text.platform.e eVar = new androidx.compose.ui.text.platform.e(hexString, jUptimeMillis, 2);
        ArrayList arrayList = a.f62057a;
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(eVar);
        if (zIsEmpty) {
            a.b.post(new m(14));
        }
    }
}
