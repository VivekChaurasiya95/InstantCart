package in.swiggy.android.feature.dynamicAppIcon;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.work.impl.q;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyperutil.constants.LogLevel;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.commons.utils.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f48626a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f48627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f48628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f48629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f48630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f48631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile a f48632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f48633i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f48634j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f48635k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f48636l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f48637m;

    public d(Application application, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, in.swiggy.android.commoninterfaces.a aVar5) {
        application.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        d0 d0VarA = in.swiggy.android.commons.utils.f.a();
        s sVarB = in.swiggy.android.commons.utils.f.b();
        d0VarA.getClass();
        sVarB.getClass();
        this.f48626a = application;
        this.b = aVar;
        this.f48627c = aVar2;
        this.f48628d = aVar3;
        this.f48629e = aVar4;
        this.f48630f = d0VarA;
        this.f48631g = sVarB;
        this.f48633i = kotlinx.coroutines.sync.d.a();
        final int i2 = 0;
        this.f48635k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.dynamicAppIcon.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        return dVar.f48626a.getApplicationContext();
                    default:
                        return dVar.f48626a.getApplicationContext().getPackageManager();
                }
            }
        });
        final int i3 = 1;
        this.f48637m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.dynamicAppIcon.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        return dVar.f48626a.getApplicationContext();
                    default:
                        return dVar.f48626a.getApplicationContext().getPackageManager();
                }
            }
        });
    }

    public static /* synthetic */ void n(d dVar, String str, String str2, int i2) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        dVar.m(null, str, "work_manager", str2);
    }

    public static void o(d dVar, String str, Long l2, int i2) {
        String str2 = (i2 & 2) != 0 ? null : LogLevel.EXCEPTION;
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        dVar.m(l2, str, "schedule", str2);
    }

    public final String a(a aVar) {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (aVar.getBlackListedOEMs().contains(lowerCase)) {
            return "oem_blacklisted";
        }
        if (Build.VERSION.SDK_INT < aVar.getOsMinVersion()) {
            return "os_below_min_version";
        }
        if (this.f48636l) {
            return "nux_visited";
        }
        return null;
    }

    public final void b(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        q qVarE = q.e(applicationContext);
        qVarE.getClass();
        androidx.work.impl.utils.d.e(qVarE, "AppIconSchedulerWorker");
        o(this, "cancelled", null, 6);
    }

    public final void c() {
        ((SharedPreferences) this.f48629e.get()).edit().remove("app_icon_intended_target").remove("app_icon_toggle_timestamp").apply();
    }

    public final void d(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LauncherIcon launcherIcon = (LauncherIcon) it.next();
            try {
                Context contextH = h();
                contextH.getClass();
                ComponentName componentName = launcherIcon.getComponentName(contextH);
                if (componentName != null) {
                    ((PackageManager) this.f48637m.getF87262a()).setComponentEnabledSetting(componentName, launcherIcon == LauncherIcon.HomeIcon ? 2 : 0, 1);
                }
            } catch (Exception e2) {
                w.l("AppIconController", e2);
            }
        }
    }

    public final boolean e(ComponentName componentName) {
        try {
            ((PackageManager) this.f48637m.getF87262a()).setComponentEnabledSetting(componentName, 1, 1);
            return true;
        } catch (Exception e2) {
            w.l("AppIconController", e2);
            return false;
        }
    }

    public final a f() {
        try {
            String value = ((IFeatureFlags) this.b.get()).getValue("xp_im_app_icon_config");
            if (value == null) {
                value = "{\"enabled\":false,\"os_min_version\":31,\"blacklisted_oems\":[],\"whitelisted_screens\":[\"HomeActivity\",\"MenuV2Activity\",\"CollectionActivity\"],\"current_icon\":\"HomeIconClone\",\"allow_change_in_foreground\":true,\"scheduled_time_hhmm\":\"00:00\",\"immediate_change\":false}";
            }
            return (a) in.swiggy.android.tejas.commons.utils.a.a().a(value, a.class);
        } catch (Exception e2) {
            w.l("AppIconController", e2);
            return null;
        }
    }

    public final String g(String str) {
        a aVar = this.f48632h;
        if (aVar == null) {
            return "config_unavailable";
        }
        if (!aVar.getAllowChangeInForeground()) {
            return "fg_not_allowed";
        }
        if (str == null) {
            return "activity_null";
        }
        return !aVar.getWhiteListedScreens().contains(str) ? "screen_not_whitelisted" : a(aVar);
    }

    public final Context h() {
        return (Context) this.f48635k.getF87262a();
    }

    public final LauncherIcon i() {
        Object next;
        Iterator<E> it = LauncherIcon.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (l((LauncherIcon) next)) {
                return (LauncherIcon) next;
            }
        }
        next = null;
        return (LauncherIcon) next;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Activity activity, boolean z, ContinuationImpl continuationImpl) {
        AppIconController$handleIcon$1 appIconController$handleIcon$1;
        Activity activity2;
        kotlinx.coroutines.sync.c cVar;
        if (continuationImpl instanceof AppIconController$handleIcon$1) {
            appIconController$handleIcon$1 = (AppIconController$handleIcon$1) continuationImpl;
            int i2 = appIconController$handleIcon$1.f48586f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appIconController$handleIcon$1.f48586f = i2 - Integer.MIN_VALUE;
            } else {
                appIconController$handleIcon$1 = new AppIconController$handleIcon$1(this, continuationImpl);
            }
        } else {
            appIconController$handleIcon$1 = new AppIconController$handleIcon$1(this, continuationImpl);
        }
        Object obj = appIconController$handleIcon$1.f48584d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appIconController$handleIcon$1.f48586f;
        boolean z2 = true;
        if (i3 == 0) {
            l.b(obj);
            if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f48628d.get())).a())) {
                return Unit.f87273a;
            }
            kotlinx.coroutines.sync.c cVar2 = this.f48633i;
            appIconController$handleIcon$1.f48582a = activity;
            appIconController$handleIcon$1.b = cVar2;
            appIconController$handleIcon$1.f48583c = z;
            appIconController$handleIcon$1.f48586f = 1;
            if (cVar2.a(appIconController$handleIcon$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            activity2 = activity;
            cVar = cVar2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = appIconController$handleIcon$1.f48583c;
            cVar = appIconController$handleIcon$1.b;
            activity2 = appIconController$handleIcon$1.f48582a;
            l.b(obj);
        }
        try {
            try {
                a aVarF = f();
                if (aVarF != null) {
                    if (!aVarF.getEnabled()) {
                        r();
                    } else if (aVarF.getImmediateChange()) {
                        this.f48632h = aVarF;
                        if (z) {
                            String simpleName = activity2 != null ? activity2.getClass().getSimpleName() : null;
                            if (a(aVarF) != null) {
                                z2 = false;
                            }
                            if (z2 && CollectionsKt.N(aVarF.getWhiteListedScreens(), simpleName)) {
                                p("app_launch");
                            }
                        } else {
                            if (g(activity2 != null ? activity2.getClass().getSimpleName() : null) == null) {
                                p("app_launch");
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                w.l("AppIconController", e2);
            }
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, boolean z, ContinuationImpl continuationImpl) {
        AppIconController$handleWorkerTriggeredIconChange$1 appIconController$handleWorkerTriggeredIconChange$1;
        kotlinx.coroutines.sync.c cVar;
        Object gVar;
        Object iVar;
        if (continuationImpl instanceof AppIconController$handleWorkerTriggeredIconChange$1) {
            appIconController$handleWorkerTriggeredIconChange$1 = (AppIconController$handleWorkerTriggeredIconChange$1) continuationImpl;
            int i2 = appIconController$handleWorkerTriggeredIconChange$1.f48598f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appIconController$handleWorkerTriggeredIconChange$1.f48598f = i2 - Integer.MIN_VALUE;
            } else {
                appIconController$handleWorkerTriggeredIconChange$1 = new AppIconController$handleWorkerTriggeredIconChange$1(this, continuationImpl);
            }
        } else {
            appIconController$handleWorkerTriggeredIconChange$1 = new AppIconController$handleWorkerTriggeredIconChange$1(this, continuationImpl);
        }
        Object obj = appIconController$handleWorkerTriggeredIconChange$1.f48596d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appIconController$handleWorkerTriggeredIconChange$1.f48598f;
        if (i3 == 0) {
            l.b(obj);
            if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f48628d.get())).a())) {
                return new i("not_instamart");
            }
            cVar = this.f48633i;
            appIconController$handleWorkerTriggeredIconChange$1.f48594a = str;
            appIconController$handleWorkerTriggeredIconChange$1.b = cVar;
            appIconController$handleWorkerTriggeredIconChange$1.f48595c = z;
            appIconController$handleWorkerTriggeredIconChange$1.f48598f = 1;
            if (cVar.a(appIconController$handleWorkerTriggeredIconChange$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = appIconController$handleWorkerTriggeredIconChange$1.f48595c;
            kotlinx.coroutines.sync.c cVar2 = appIconController$handleWorkerTriggeredIconChange$1.b;
            String str2 = appIconController$handleWorkerTriggeredIconChange$1.f48594a;
            l.b(obj);
            cVar = cVar2;
            str = str2;
        }
        try {
            a aVarF = f();
            if (aVarF == null) {
                iVar = new i("config_unavailable");
            } else if (aVarF.getEnabled()) {
                this.f48632h = aVarF;
                try {
                    String strG = z ? g(str) : a(aVarF);
                    if (strG != null) {
                        LauncherIcon launcherIconI = i();
                        a aVar = this.f48632h;
                        String strC = aVar != null ? aVar.getCurrentIcon() : null;
                        LauncherIcon launcherIcon = LauncherIcon.FestiveIcon;
                        if (!Intrinsics.e(strC, launcherIcon.getKey())) {
                            launcherIcon = LauncherIcon.HomeIconClone;
                        }
                        if (launcherIconI == launcherIcon) {
                            iVar = new i("already_on_target_icon");
                        } else {
                            gVar = (strG.equals("fg_not_allowed") || strG.equals("activity_null") || strG.equals("screen_not_whitelisted")) ? new h(strG) : new i(strG);
                        }
                    } else {
                        int i4 = c.f48625a[p("work_manager").ordinal()];
                        if (i4 == 1) {
                            gVar = j.f48643a;
                        } else if (i4 == 2) {
                            gVar = new i("already_on_target_icon");
                        } else {
                            if (i4 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            gVar = new g("component_toggle_failed");
                        }
                    }
                } catch (Exception e2) {
                    w.l("AppIconController", e2);
                    gVar = new g(LogLevel.EXCEPTION);
                }
                iVar = gVar;
            } else {
                r();
                iVar = new i("config_disabled");
            }
            cVar.e(null);
            return iVar;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
    }

    public final boolean l(LauncherIcon launcherIcon) {
        int componentEnabledSetting;
        try {
            Context contextH = h();
            contextH.getClass();
            ComponentName componentName = launcherIcon.getComponentName(contextH);
            return componentName != null && ((componentEnabledSetting = ((PackageManager) this.f48637m.getF87262a()).getComponentEnabledSetting(componentName)) == 1 || (componentEnabledSetting == 0 && launcherIcon == LauncherIcon.HomeIcon));
        } catch (Exception e2) {
            w.l("AppIconController", e2);
            return false;
        }
    }

    public final void m(Long l2, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapI = p0.i(new Pair("outcome", str), new Pair("trigger_source", str2));
        if (str3 != null) {
            linkedHashMapI.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str3);
        }
        if (l2 != null) {
            linkedHashMapI.put("tsInMillis", String.valueOf(l2.longValue()));
        }
        u("app-icon-worker", linkedHashMapI);
    }

    public final AppIconController$IconChangeOutcome p(String str) {
        a aVar = this.f48632h;
        String strC = aVar != null ? aVar.getCurrentIcon() : null;
        LauncherIcon launcherIcon = LauncherIcon.FestiveIcon;
        if (!Intrinsics.e(strC, launcherIcon.getKey())) {
            launcherIcon = LauncherIcon.HomeIconClone;
        }
        LauncherIcon launcherIconI = i();
        if (launcherIconI == launcherIcon) {
            return AppIconController$IconChangeOutcome.ALREADY_ACTIVE;
        }
        return t(launcherIcon, str, launcherIconI) ? AppIconController$IconChangeOutcome.CHANGED : AppIconController$IconChangeOutcome.TOGGLE_FAILED;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(ContinuationImpl continuationImpl) {
        AppIconController$recoverIfToggleInterrupted$1 appIconController$recoverIfToggleInterrupted$1;
        kotlinx.coroutines.sync.c cVar;
        Object next;
        if (continuationImpl instanceof AppIconController$recoverIfToggleInterrupted$1) {
            appIconController$recoverIfToggleInterrupted$1 = (AppIconController$recoverIfToggleInterrupted$1) continuationImpl;
            int i2 = appIconController$recoverIfToggleInterrupted$1.f48601d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appIconController$recoverIfToggleInterrupted$1.f48601d = i2 - Integer.MIN_VALUE;
            } else {
                appIconController$recoverIfToggleInterrupted$1 = new AppIconController$recoverIfToggleInterrupted$1(this, continuationImpl);
            }
        } else {
            appIconController$recoverIfToggleInterrupted$1 = new AppIconController$recoverIfToggleInterrupted$1(this, continuationImpl);
        }
        Object obj = appIconController$recoverIfToggleInterrupted$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appIconController$recoverIfToggleInterrupted$1.f48601d;
        if (i3 == 0) {
            l.b(obj);
            kotlinx.coroutines.sync.c cVar2 = this.f48633i;
            appIconController$recoverIfToggleInterrupted$1.f48599a = cVar2;
            appIconController$recoverIfToggleInterrupted$1.f48601d = 1;
            if (cVar2.a(appIconController$recoverIfToggleInterrupted$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar = cVar2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar = appIconController$recoverIfToggleInterrupted$1.f48599a;
            l.b(obj);
        }
        try {
            try {
                Object obj2 = this.f48629e.get();
                obj2.getClass();
                SharedPreferences sharedPreferences = (SharedPreferences) obj2;
                String string = sharedPreferences.getString("app_icon_intended_target", null);
                if (string != null) {
                    if (System.currentTimeMillis() - sharedPreferences.getLong("app_icon_toggle_timestamp", 0L) > 300000) {
                        c();
                    } else {
                        Iterator<E> it = LauncherIcon.getEntries().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.e(((LauncherIcon) next).getKey(), string));
                        LauncherIcon launcherIcon = (LauncherIcon) next;
                        if (launcherIcon == null || i() == launcherIcon) {
                            c();
                        } else {
                            Context contextH = h();
                            contextH.getClass();
                            ComponentName componentName = launcherIcon.getComponentName(contextH);
                            if (componentName == null) {
                                c();
                            } else {
                                e(componentName);
                                if (l(launcherIcon)) {
                                    kotlin.enums.a entries = LauncherIcon.getEntries();
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj3 : entries) {
                                        if (((LauncherIcon) obj3) != launcherIcon) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    d(arrayList);
                                } else {
                                    LauncherIcon launcherIcon2 = LauncherIcon.HomeIconClone;
                                    Context contextH2 = h();
                                    contextH2.getClass();
                                    ComponentName componentName2 = launcherIcon2.getComponentName(contextH2);
                                    if (componentName2 != null) {
                                        e(componentName2);
                                    }
                                    kotlin.enums.a entries2 = LauncherIcon.getEntries();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj4 : entries2) {
                                        if (((LauncherIcon) obj4) != LauncherIcon.HomeIconClone) {
                                            arrayList2.add(obj4);
                                        }
                                    }
                                    d(arrayList2);
                                }
                                c();
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                w.l("AppIconController", e2);
                c();
            }
            cVar.e(null);
            return Unit.f87273a;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
    }

    public final void r() {
        try {
            LauncherIcon launcherIconI = i();
            int i2 = launcherIconI == null ? -1 : c.b[launcherIconI.ordinal()];
            if (i2 == -1 || i2 == 1 || i2 == 2) {
                return;
            }
            t(LauncherIcon.HomeIconClone, "revert", launcherIconI);
        } catch (Exception e2) {
            w.l("AppIconController", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(Context context, ContinuationImpl continuationImpl) {
        AppIconController$scheduleOrCancelWorker$1 appIconController$scheduleOrCancelWorker$1;
        kotlinx.coroutines.sync.c cVar;
        if (continuationImpl instanceof AppIconController$scheduleOrCancelWorker$1) {
            appIconController$scheduleOrCancelWorker$1 = (AppIconController$scheduleOrCancelWorker$1) continuationImpl;
            int i2 = appIconController$scheduleOrCancelWorker$1.f48605e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appIconController$scheduleOrCancelWorker$1.f48605e = i2 - Integer.MIN_VALUE;
            } else {
                appIconController$scheduleOrCancelWorker$1 = new AppIconController$scheduleOrCancelWorker$1(this, continuationImpl);
            }
        } else {
            appIconController$scheduleOrCancelWorker$1 = new AppIconController$scheduleOrCancelWorker$1(this, continuationImpl);
        }
        Object obj = appIconController$scheduleOrCancelWorker$1.f48603c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = appIconController$scheduleOrCancelWorker$1.f48605e;
        if (i3 == 0) {
            l.b(obj);
            if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f48628d.get())).a())) {
                b(context);
                return Unit.f87273a;
            }
            cVar = this.f48633i;
            appIconController$scheduleOrCancelWorker$1.f48602a = context;
            appIconController$scheduleOrCancelWorker$1.b = cVar;
            appIconController$scheduleOrCancelWorker$1.f48605e = 1;
            if (cVar.a(appIconController$scheduleOrCancelWorker$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.coroutines.sync.c cVar2 = appIconController$scheduleOrCancelWorker$1.b;
            Context context2 = appIconController$scheduleOrCancelWorker$1.f48602a;
            l.b(obj);
            cVar = cVar2;
            context = context2;
        }
        try {
            try {
                a aVarF = f();
                if (aVarF != null) {
                    if (aVarF.getEnabled()) {
                        this.f48632h = aVarF;
                        Object obj2 = this.f48629e.get();
                        obj2.getClass();
                        o(this, "scheduled", new Long(com.facebook.appevents.f.O(context, aVarF, (SharedPreferences) obj2)), 2);
                    } else {
                        b(context);
                        r();
                    }
                }
            } catch (Exception e2) {
                w.l("AppIconController", e2);
                o(this, "cancelled", null, 4);
            }
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }

    public final boolean t(LauncherIcon launcherIcon, String str, LauncherIcon launcherIcon2) {
        String key;
        if (launcherIcon2 == null || (key = launcherIcon2.getKey()) == null) {
            key = "";
        }
        String key2 = launcherIcon.getKey();
        boolean zE = Intrinsics.e(LauncherIcon.HomeIcon.getKey(), key);
        dagger.a aVar = this.f48629e;
        ((SharedPreferences) aVar.get()).edit().putString("app_icon_intended_target", launcherIcon.getKey()).putLong("app_icon_toggle_timestamp", System.currentTimeMillis()).apply();
        try {
            in.swiggy.android.utils.j jVar = in.swiggy.android.utils.j.f68037a;
            Object obj = aVar.get();
            obj.getClass();
            Context contextH = h();
            contextH.getClass();
            in.swiggy.android.utils.j.o(contextH, (SharedPreferences) obj);
        } catch (Exception e2) {
            w.l("AppIconController", e2);
        }
        Context contextH2 = h();
        contextH2.getClass();
        ComponentName componentName = launcherIcon.getComponentName(contextH2);
        if (componentName == null || !e(componentName)) {
            c();
            return false;
        }
        if (!l(launcherIcon)) {
            c();
            return false;
        }
        kotlin.enums.a entries = LauncherIcon.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : entries) {
            if (((LauncherIcon) obj2) != launcherIcon) {
                arrayList.add(obj2);
            }
        }
        d(arrayList);
        c();
        n.w(this.f48630f, null, null, new AppIconController$toggleIcons$1(this, null), 3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("app_kill_expected", String.valueOf(zE));
        linkedHashMap.put("current_icon", key);
        linkedHashMap.put("new_icon", key2);
        linkedHashMap.put("trigger_source", str);
        u("app-icon-changed", linkedHashMap);
        return true;
    }

    public final void u(String str, LinkedHashMap linkedHashMap) {
        String str2 = in.swiggy.android.analytics.gtm.b.b;
        dagger.a aVar = this.f48627c;
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
        if (!com.bumptech.glide.d.e0(str2) || str2.equals("-")) {
            str2 = "ux4-home-page";
        }
        ((in.swiggy.android.analytics.interfaces.a) aVar.get()).a(aVar2.v(9999, str2, str, "-", linkedHashMap));
    }

    public final void v() {
        n.w(this.f48630f, null, null, new AppIconController$triggerCurrentAppIconEvent$1(this, null), 3);
    }
}
