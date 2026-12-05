package in.swiggy.android.utils;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.commons.utils.AppType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f68037a = new j();
    public static final kotlinx.coroutines.scheduling.d b;

    static {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        b = kotlinx.coroutines.scheduling.d.f88225a;
    }

    public static Unit a(ShortcutManager shortcutManager, ShortcutInfo shortcutInfo) {
        shortcutManager.addDynamicShortcuts(kotlin.collections.z.c(shortcutInfo));
        return Unit.f87273a;
    }

    public static Unit b(ShortcutManager shortcutManager, ShortcutInfo shortcutInfo) {
        shortcutManager.addDynamicShortcuts(kotlin.collections.z.c(shortcutInfo));
        return Unit.f87273a;
    }

    public static final Object c(Context context, SharedPreferences sharedPreferences, boolean z, SuspendLambda suspendLambda) throws Throwable {
        Object objD = kotlinx.coroutines.n.D(b, new AppShortcutUtils$addAllShortcuts$2(context, z, sharedPreferences, null), suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static final boolean d(Context context, SharedPreferences sharedPreferences) {
        int longVersionCode;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            longVersionCode = Build.VERSION.SDK_INT >= 28 ? (int) packageInfo.getLongVersionCode() : packageInfo.versionCode;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("j", e2);
            longVersionCode = -1;
        }
        if (sharedPreferences.getInt("app_version_for_shortcuts", -1) == longVersionCode) {
            return false;
        }
        sharedPreferences.edit().putInt("app_version_for_shortcuts", longVersionCode).putBoolean("shortcutsCreated", false).apply();
        return true;
    }

    public static final boolean e(Context context, String str) {
        ShortcutManager shortcutManagerJ = j(context);
        if (shortcutManagerJ == null) {
            return false;
        }
        List<ShortcutInfo> dynamicShortcuts = shortcutManagerJ.getDynamicShortcuts();
        dynamicShortcuts.getClass();
        List<ShortcutInfo> list = dynamicShortcuts;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.e(((ShortcutInfo) it.next()).getId(), str)) {
                return true;
            }
        }
        return false;
    }

    public static Object f(Context context, ContinuationImpl continuationImpl) {
        Object objD = kotlinx.coroutines.n.D(b, new AppShortcutUtils$addIMShortcut$2(context, null), continuationImpl);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static Object g(Context context, kotlin.coroutines.d dVar) throws Throwable {
        Object objD = kotlinx.coroutines.n.D(b, new AppShortcutUtils$addLoginShortcut$2(context, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static ShortcutInfo h(Context context, i iVar) {
        ShortcutInfo.Builder icon = new ShortcutInfo.Builder(context, iVar.f68033a).setShortLabel(iVar.b).setIcon(Icon.createWithResource(context, iVar.f68035d));
        Intent data = new Intent(context, (Class<?>) DeepLinkActivity.class).setAction("android.intent.action.VIEW").putExtra("shortcut-click", true).putExtra("shortcut-destination", iVar.f68033a).setData(Uri.parse(iVar.f68036e));
        data.getClass();
        ShortcutInfo.Builder intent = icon.setIntent(data);
        intent.getClass();
        String str = iVar.f68034c;
        if (str != null) {
            intent.setLongLabel(str);
        }
        ShortcutInfo shortcutInfoBuild = intent.build();
        shortcutInfoBuild.getClass();
        return shortcutInfoBuild;
    }

    public static Object i(SharedPreferences sharedPreferences, Context context, ContinuationImpl continuationImpl) {
        AppType appType;
        Object applicationContext = context.getApplicationContext();
        if ((applicationContext instanceof in.swiggy.android.commoninterfaces.n ? (in.swiggy.android.commoninterfaces.n) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
            appType = AppType.Swiggy;
        }
        Object objD = kotlinx.coroutines.n.D(b, new AppShortcutUtils$createShortcuts$2(appType, sharedPreferences, context, null), continuationImpl);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static ShortcutManager j(Context context) {
        if (k()) {
            return (ShortcutManager) context.getSystemService(ShortcutManager.class);
        }
        return null;
    }

    public static boolean k() {
        return Build.VERSION.SDK_INT >= 25;
    }

    public static Object l(Context context, SharedPreferences sharedPreferences, kotlin.coroutines.d dVar) throws Throwable {
        Object objD = kotlinx.coroutines.n.D(b, new AppShortcutUtils$recreateShortcutsAfterIconChange$2(context, sharedPreferences, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static Object m(Context context, SharedPreferences sharedPreferences, kotlin.coroutines.d dVar) throws Throwable {
        Object objD = kotlinx.coroutines.n.D(b, new AppShortcutUtils$removeAllDynamicShortcuts$2(context, sharedPreferences, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static void o(Context context, SharedPreferences sharedPreferences) {
        ShortcutManager shortcutManagerJ;
        sharedPreferences.getClass();
        context.getClass();
        if (k() && (shortcutManagerJ = j(context)) != null) {
            List<ShortcutInfo> dynamicShortcuts = shortcutManagerJ.getDynamicShortcuts();
            dynamicShortcuts.getClass();
            List<ShortcutInfo> list = dynamicShortcuts;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ShortcutInfo) it.next()).getId());
            }
            sharedPreferences.edit().putString("existing_shortcuts_before_icon_change", CollectionsKt.b0(CollectionsKt.I0(arrayList), ",", null, null, null, 62)).apply();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(Context context, ContinuationImpl continuationImpl) {
        AppShortcutUtils$removeIMShortcut$1 appShortcutUtils$removeIMShortcut$1;
        AppType appType;
        ShortcutManager shortcutManagerJ;
        if (continuationImpl instanceof AppShortcutUtils$removeIMShortcut$1) {
            appShortcutUtils$removeIMShortcut$1 = (AppShortcutUtils$removeIMShortcut$1) continuationImpl;
            int i2 = appShortcutUtils$removeIMShortcut$1.f67957d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appShortcutUtils$removeIMShortcut$1.f67957d = i2 - Integer.MIN_VALUE;
            } else {
                appShortcutUtils$removeIMShortcut$1 = new AppShortcutUtils$removeIMShortcut$1(this, continuationImpl);
            }
        } else {
            appShortcutUtils$removeIMShortcut$1 = new AppShortcutUtils$removeIMShortcut$1(this, continuationImpl);
        }
        Object obj = appShortcutUtils$removeIMShortcut$1.b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appShortcutUtils$removeIMShortcut$1.f67957d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            List listC = kotlin.collections.z.c("shortcut_instamart");
            appShortcutUtils$removeIMShortcut$1.f67955a = context;
            appShortcutUtils$removeIMShortcut$1.f67957d = 1;
            Object objD = kotlinx.coroutines.n.D(b, new AppShortcutUtils$removeShortcuts$2(context, listC, null), appShortcutUtils$removeIMShortcut$1);
            if (objD != obj2) {
                objD = Unit.f87273a;
            }
            if (objD == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            context = appShortcutUtils$removeIMShortcut$1.f67955a;
            kotlin.l.b(obj);
        }
        Object applicationContext = context.getApplicationContext();
        if ((applicationContext instanceof in.swiggy.android.commoninterfaces.n ? (in.swiggy.android.commoninterfaces.n) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
            appType = AppType.Swiggy;
        }
        if (k() && com.bumptech.glide.d.g0(appType) && (shortcutManagerJ = j(context)) != null) {
            try {
                shortcutManagerJ.addDynamicShortcuts(kotlin.collections.z.c(h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.FAVOURITES, context, null, 2, null))));
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("j", e2);
            }
        }
        return Unit.f87273a;
    }
}
