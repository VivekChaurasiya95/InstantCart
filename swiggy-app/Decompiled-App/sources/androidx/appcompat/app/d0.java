package androidx.appcompat.app;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.hardware.camera2.CameraCaptureSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import coil.size.Scale;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.moengage.pushbase.activities.PushTracker;
import com.moengage.pushbase.internal.MoEPushReceiver;
import com.moengage.pushbase.model.PushService;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d0 {
    public static final boolean A(com.moengage.pushbase.model.d dVar, com.moengage.core.internal.model.t tVar) {
        dVar.getClass();
        tVar.getClass();
        if (!tVar.b().f24504l.f24338a || Build.VERSION.SDK_INT > 30) {
            return dVar.f24762j.f24726e;
        }
        return false;
    }

    public static boolean B(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return androidx.compose.runtime.f.b(context.getSystemService(androidx.compose.runtime.f.n())).isRequestPinShortcutSupported();
        }
        if (androidx.compose.ui.graphics.b.a(context, "com.android.launcher.permission.INSTALL_SHORTCUT") != 0) {
            return false;
        }
        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"), 0).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.permission;
            if (TextUtils.isEmpty(str) || "com.android.launcher.permission.INSTALL_SHORTCUT".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static final void C(String str, PushService pushService, LinkedHashSet linkedHashSet) {
        str.getClass();
        pushService.getClass();
        linkedHashSet.getClass();
        ((Handler) com.moengage.core.internal.global.b.b.getF87262a()).post(new com.moengage.pushbase.activities.d(5, linkedHashSet, str, pushService));
    }

    public static void D(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession) {
        stateCallback.onCaptureQueueEmpty(cameraCaptureSession);
    }

    public static final void E(Context context, Notification notification, String str) {
        context.getClass();
        notification.getClass();
        str.getClass();
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 22), 7);
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        ((NotificationManager) systemService).notify(str, 17987, notification);
    }

    public static Intent F(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i2) {
        return ((i2 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, 0) : context.registerReceiver(broadcastReceiver, intentFilter, androidx.compose.ui.graphics.b.e(context), handler);
    }

    public static Intent G(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i2) {
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i2);
    }

    public static final void H(Context context, String str) {
        context.getClass();
        str.getClass();
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        ((NotificationManager) systemService).cancel(str, 17987);
    }

    public static void I(Context context, androidx.core.content.pm.a aVar) {
        Bitmap bitmapC;
        Object obj;
        Resources resourcesForApplication = null;
        if (Build.VERSION.SDK_INT >= 26) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(aVar.a(), null);
            return;
        }
        if (B(context)) {
            Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
            Intent[] intentArr = aVar.f9706c;
            intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", aVar.f9707d.toString());
            IconCompat iconCompat = aVar.f9709f;
            if (iconCompat != null) {
                Context context2 = aVar.f9705a;
                if (iconCompat.f9756a == 2 && (obj = iconCompat.b) != null) {
                    String str = (String) obj;
                    if (str.contains(":")) {
                        String str2 = str.split(":", -1)[1];
                        String str3 = str2.split(RemoteSettings.FORWARD_SLASH_STRING, -1)[0];
                        String str4 = str2.split(RemoteSettings.FORWARD_SLASH_STRING, -1)[1];
                        String str5 = str.split(":", -1)[0];
                        if ("0_resource_name_obfuscated".equals(str4)) {
                            Log.i("IconCompat", "Found obfuscated resource, not trying to update resource id for it");
                        } else {
                            String strG = iconCompat.g();
                            if ("android".equals(strG)) {
                                resourcesForApplication = Resources.getSystem();
                            } else {
                                PackageManager packageManager = context2.getPackageManager();
                                try {
                                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(strG, 8192);
                                    if (applicationInfo != null) {
                                        resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                                    }
                                } catch (PackageManager.NameNotFoundException e2) {
                                    Log.e("IconCompat", "Unable to find pkg=" + strG + " for icon", e2);
                                    resourcesForApplication = null;
                                }
                            }
                            int identifier = resourcesForApplication.getIdentifier(str4, str3, str5);
                            if (iconCompat.f9759e != identifier) {
                                Log.i("IconCompat", "Id has changed for " + strG + " " + str);
                                iconCompat.f9759e = identifier;
                            }
                        }
                    }
                }
                int i2 = iconCompat.f9756a;
                if (i2 == 1) {
                    bitmapC = (Bitmap) iconCompat.b;
                } else if (i2 == 2) {
                    try {
                        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(context2.createPackageContext(iconCompat.g(), 0), iconCompat.f9759e));
                    } catch (PackageManager.NameNotFoundException e3) {
                        throw new IllegalArgumentException("Can't find package " + iconCompat.b, e3);
                    }
                } else {
                    if (i2 != 5) {
                        com.google.gson.internal.c.t("Icon type not supported for intent shortcuts");
                        return;
                    }
                    bitmapC = IconCompat.c((Bitmap) iconCompat.b, true);
                }
                intent.putExtra("android.intent.extra.shortcut.ICON", bitmapC);
            }
            context.sendBroadcast(intent);
        }
    }

    public static void J(RemoteInput.Builder builder, String str) {
        builder.setAllowDataType(str, true);
    }

    public static void K(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    public static void L(Notification.Builder builder, int i2) {
        builder.setGroupAlertBehavior(i2);
    }

    public static void M(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    public static void N(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    public static void O(Notification.Builder builder, long j2) {
        builder.setTimeoutAfter(j2);
    }

    public static void P(Context context, Intent intent) {
        context.startForegroundService(intent);
    }

    public static final float Q(in.swiggy.android.discovery.viewmodels.l lVar, Scale scale) {
        if (lVar instanceof coil.size.a) {
            return ((coil.size.a) lVar).f13397c;
        }
        int i2 = coil.util.f.f13420a[scale.ordinal()];
        if (i2 == 1) {
            return Float.MIN_VALUE;
        }
        if (i2 == 2) {
            return Float.MAX_VALUE;
        }
        androidx.work.impl.model.p.j();
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static final Bitmap.Config R(Bitmap.Config config) {
        return (config == null || (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE)) ? Bitmap.Config.ARGB_8888 : config;
    }

    public static final int S(Context context, int i2) {
        context.getClass();
        return (int) TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static final void a(Context context, com.moengage.pushbase.model.d dVar, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        try {
            if (dVar.f24762j.b) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.n(26), 7);
            } else {
                com.moengage.pushbase.internal.l.c(context, tVar).f24719a.i0(dVar);
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.n(27), 4);
        }
    }

    public static final void b(Uri.Builder builder, Bundle bundle) {
        bundle.getClass();
        try {
            if (bundle.isEmpty()) {
                return;
            }
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj != null) {
                    builder.appendQueryParameter(str, obj.toString());
                }
            }
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.pushbase.internal.n(28), 4);
        }
    }

    public static final void c(Context context, com.moengage.core.internal.model.t tVar, Bundle bundle, int i2) {
        context.getClass();
        bundle.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.p(0), 7);
        Intent intent = new Intent(context, (Class<?>) MoEPushReceiver.class);
        intent.putExtras(bundle);
        intent.setAction("MOE_ACTION_SHOW_NOTIFICATION");
        Object systemService = context.getSystemService("alarm");
        systemService.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.q(intent, 0), 7);
        ((AlarmManager) systemService).cancel(com.moengage.core.internal.utils.d.h(context, i2, intent));
    }

    public static final void d(Context context, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        tVar.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.n(23), 7);
            RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
            if (richNotificationHandlerImpl != null) {
                richNotificationHandlerImpl.clearNotificationsAndCancelAlarms(context, tVar);
            }
            com.moengage.pushbase.internal.l.c(context, tVar).a();
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.n(23), 4);
        }
    }

    public static boolean e(Canvas canvas, Path path) {
        return canvas.clipOutPath(path);
    }

    public static boolean f(Canvas canvas, float f2, float f3, float f4, float f5) {
        return canvas.clipOutRect(f2, f3, f4, f5);
    }

    public static boolean g(Canvas canvas, int i2, int i3, int i4, int i5) {
        return canvas.clipOutRect(i2, i3, i4, i5);
    }

    public static boolean h(Canvas canvas, Rect rect) {
        return canvas.clipOutRect(rect);
    }

    public static boolean i(Canvas canvas, RectF rectF) {
        return canvas.clipOutRect(rectF);
    }

    public static final String j(Bundle bundle) {
        bundle.getClass();
        Set<String> setKeySet = bundle.keySet();
        JSONObject jSONObject = new JSONObject();
        for (String str : setKeySet) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.pushbase.internal.p(9), 4);
            }
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public static Notification.Builder k(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static Icon l(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static final void m(Context context, com.moengage.core.internal.model.t tVar, Bundle bundle, boolean z) {
        com.moengage.core.internal.model.t tVar2;
        context.getClass();
        bundle.getClass();
        try {
            tVar2 = tVar;
            try {
                tVar.c().d(new androidx.fragment.app.e(context, tVar2, bundle, z, 1));
            } catch (Throwable th) {
                th = th;
                com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th, null, new com.moengage.pushbase.internal.p(5), 4);
            }
        } catch (Throwable th2) {
            th = th2;
            tVar2 = tVar;
        }
    }

    public static void n(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i2 = configuration.colorMode & 3;
        int i3 = configuration2.colorMode & 3;
        if (i2 != i3) {
            configuration3.colorMode |= i3;
        }
        int i4 = configuration.colorMode & 12;
        int i5 = configuration2.colorMode & 12;
        if (i4 != i5) {
            configuration3.colorMode |= i5;
        }
    }

    public static final JSONArray o(Bundle bundle) {
        bundle.getClass();
        try {
            String string = bundle.getString("moe_action", null);
            if (string == null) {
                return new JSONArray();
            }
            JSONArray jSONArray = new JSONObject(string).getJSONArray("actions");
            jSONArray.getClass();
            return jSONArray;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.pushbase.internal.p(1), 4);
            return new JSONArray();
        }
    }

    public static final int p(Bitmap bitmap) {
        int i2;
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config == Bitmap.Config.ALPHA_8) {
                    i2 = 1;
                } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                    i2 = 2;
                } else {
                    i2 = (Build.VERSION.SDK_INT < 26 || config != Bitmap.Config.RGBA_F16) ? 4 : 8;
                }
                return height * i2;
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        Bitmap.Config config2 = bitmap.getConfig();
        sb.append(" [");
        sb.append(width);
        sb.append(" x ");
        sb.append(height2);
        sb.append("] + ");
        sb.append(config2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final int q(Bitmap bitmap) {
        int i2;
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config == Bitmap.Config.ALPHA_8) {
                    i2 = 1;
                } else if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
                    i2 = 2;
                } else {
                    i2 = (Build.VERSION.SDK_INT < 26 || config != Bitmap.Config.RGBA_F16) ? 4 : 8;
                }
                return height * i2;
            }
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
    }

    public static float[] r(ColorMatrixColorFilter colorMatrixColorFilter) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrixColorFilter.getColorMatrix(colorMatrix);
        return colorMatrix.getArray();
    }

    public static final com.moengage.pushbase.model.b s(Bundle bundle, com.moengage.core.internal.model.t tVar) {
        bundle.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.n(24), 7);
        com.moengage.pushbase.internal.o oVar = com.moengage.pushbase.internal.o.f24705a;
        if (oVar == null) {
            synchronized (com.moengage.pushbase.internal.o.class) {
                try {
                    oVar = com.moengage.pushbase.internal.o.f24705a;
                    if (oVar == null) {
                        oVar = new com.moengage.pushbase.internal.o();
                    }
                    com.moengage.pushbase.internal.o.f24705a = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.moengage.pushbase.internal.o oVar2 = oVar;
        String string = bundle.getString("moeFeatures");
        boolean zE = false;
        if (string != null) {
            try {
                if (string.length() != 0) {
                    zE = Intrinsics.e(new JSONObject(string).optString("nt"), "sh");
                }
            } catch (Throwable th2) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th2, null, new com.moengage.pushbase.internal.n(oVar2, 0), 4);
            }
        }
        if (!zE) {
            return new com.moengage.pushbase.internal.d(tVar, 1).i(bundle);
        }
        String string2 = bundle.getString("gcm_campaign_id");
        if (string2 != null) {
            return new com.moengage.pushbase.model.f(string2, com.moengage.pushbase.internal.d.b(bundle), bundle);
        }
        defpackage.e.f("Missing mandatory key gcm_campaign_id");
        return null;
    }

    public static final String t(Bundle bundle) {
        bundle.getClass();
        JSONObject jSONObject = new JSONObject(bundle.getString("moeFeatures", ""));
        String string = jSONObject.has("nId") ? jSONObject.getString("nId") : bundle.getString("gcm_campaign_id", "");
        string.getClass();
        return u(string);
    }

    public static final String u(String str) {
        str.getClass();
        String strReplace = new Regex("[^A-Za-z0-9]").replace(str, "");
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.i(str, strReplace, 2), 7);
        return strReplace;
    }

    public static final Intent v(Context context, Bundle bundle) {
        context.getClass();
        bundle.getClass();
        Intent intent = new Intent(context, (Class<?>) PushTracker.class);
        intent.setAction("" + System.currentTimeMillis());
        intent.setFlags(268435456);
        intent.putExtras(bundle);
        return intent;
    }

    public static final long w(Map map) {
        map.getClass();
        long jMax = 0;
        for (com.moengage.core.internal.model.t tVar : map.values()) {
            jMax = Math.max(jMax, tVar.b.f().f23965c.f23958a ? tVar.b.f().f23964a : 20L);
        }
        return jMax;
    }

    public static final boolean x(Bitmap.Config config) {
        return Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
    }

    public static final boolean y(Bitmap.Config config) {
        return Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
    }

    public static final boolean z(Context context, String str) {
        context.getClass();
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        return ((NotificationManager) systemService).getNotificationChannel(str) != null;
    }
}
