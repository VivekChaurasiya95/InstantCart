package in.swiggy.swiggylytics;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.appcompat.widget.a1;
import androidx.work.impl.b0;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.swiggy.android.mvvm.viewmodels.y;
import in.swiggy.android.widget.dish.compose.factory.d;
import in.swiggy.android.widget.multisizemxn.item.e;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.eventHandler.EventRouterWrapper;
import in.swiggy.swiggylytics.core.impl.ConfigManager;
import in.swiggy.swiggylytics.core.impl.ConstraintManager;
import in.swiggy.swiggylytics.core.impl.Dispatcher;
import in.swiggy.swiggylytics.core.impl.EventManager;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.interfaces.IConfigManager;
import in.swiggy.swiggylytics.core.interfaces.IEventStorage;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider;
import in.swiggy.swiggylytics.core.jobs.RxWorkManagerUtil;
import in.swiggy.swiggylytics.core.jobs.WorkManagerUtil;
import in.swiggy.swiggylytics.core.metadata.DbEntryReason;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.config.BasicEvent;
import in.swiggy.swiggylytics.core.models.config.Config;
import in.swiggy.swiggylytics.core.models.config.NetworkConfig;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import in.swiggy.swiggylytics.core.models.enums.NetworkType;
import in.swiggy.swiggylytics.core.store.EventTable;
import in.swiggy.swiggylytics.core.threading.SwiggyLyticsEventHandler;
import in.swiggy.swiggylytics.core.usecase.AdsEventMissingFromDefaultConfigUseCase;
import in.swiggy.swiggylytics.core.utils.AppResume;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import in.swiggy.swiggylytics.core.utils.DailyEventCountStore;
import in.swiggy.swiggylytics.core.utils.EventTimestampUtils;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import in.swiggy.swiggylytics.core.utils.NetworkStateUtils;
import in.swiggy.swiggylytics.core.utils.NetworkUtils;
import in.swiggy.swiggylytics.core.utils.RxSwiggylytics;
import in.swiggy.swiggylytics.core.utils.StringUtils;
import io.reactivex.disposables.b;
import io.reactivex.j;
import io.reactivex.s;
import io.reactivex.schedulers.f;
import io.reactivex.subjects.c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.text.x;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class Swiggylytics implements ISwiggylytics, AppResume.ForegroundListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Swiggylytics f85391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f85392h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f85393i = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ILogger f85394a;
    public final SwiggylyticsCore b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Config f85395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SwiggyLyticsEventHandler f85396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f85397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Handler f85398f;

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.Swiggylytics$2, reason: invalid class name */
    class AnonymousClass2 extends TypeToken<ArrayList<BasicEvent>> {
    }

    public Swiggylytics(Context context, ILogger iLogger, OkHttpClient okHttpClient, boolean z, NetworkConfig networkConfig, Set set, final List list) {
        final Context context2;
        ILogger iLogger2;
        this.f85394a = iLogger;
        Config config = new Config();
        this.f85395c = config;
        if (SwiggylyticsCore.s == null) {
            context2 = context;
            iLogger2 = iLogger;
            SwiggylyticsCore.s = new SwiggylyticsCore(context2, okHttpClient, config, iLogger2, z, networkConfig, set);
        } else {
            context2 = context;
            iLogger2 = iLogger;
        }
        SwiggylyticsCore swiggylyticsCore = SwiggylyticsCore.s;
        this.b = swiggylyticsCore;
        this.f85397e = list;
        Callable callable = new Callable() { // from class: in.swiggy.swiggylytics.a
            /* JADX WARN: Code duplicated, block: B:18:0x0042  */
            /* JADX WARN: Code duplicated, block: B:21:0x0049 A[Catch: IOException -> 0x008e, TryCatch #4 {IOException -> 0x008e, blocks: (B:3:0x0009, B:11:0x0026, B:19:0x0043, B:21:0x0049, B:23:0x0051, B:25:0x005a, B:24:0x0056, B:27:0x005f, B:29:0x0065, B:31:0x0074, B:33:0x007d, B:35:0x0081, B:37:0x0087, B:32:0x0079, B:17:0x0039, B:9:0x001c, B:14:0x0033, B:6:0x0016), top: B:86:0x0009, inners: #6, #5 }] */
            /* JADX WARN: Code duplicated, block: B:23:0x0051 A[Catch: IOException -> 0x008e, TryCatch #4 {IOException -> 0x008e, blocks: (B:3:0x0009, B:11:0x0026, B:19:0x0043, B:21:0x0049, B:23:0x0051, B:25:0x005a, B:24:0x0056, B:27:0x005f, B:29:0x0065, B:31:0x0074, B:33:0x007d, B:35:0x0081, B:37:0x0087, B:32:0x0079, B:17:0x0039, B:9:0x001c, B:14:0x0033, B:6:0x0016), top: B:86:0x0009, inners: #6, #5 }] */
            /* JADX WARN: Code duplicated, block: B:24:0x0056 A[Catch: IOException -> 0x008e, TryCatch #4 {IOException -> 0x008e, blocks: (B:3:0x0009, B:11:0x0026, B:19:0x0043, B:21:0x0049, B:23:0x0051, B:25:0x005a, B:24:0x0056, B:27:0x005f, B:29:0x0065, B:31:0x0074, B:33:0x007d, B:35:0x0081, B:37:0x0087, B:32:0x0079, B:17:0x0039, B:9:0x001c, B:14:0x0033, B:6:0x0016), top: B:86:0x0009, inners: #6, #5 }] */
            /* JADX WARN: Code duplicated, block: B:27:0x005f A[Catch: IOException -> 0x008e, TryCatch #4 {IOException -> 0x008e, blocks: (B:3:0x0009, B:11:0x0026, B:19:0x0043, B:21:0x0049, B:23:0x0051, B:25:0x005a, B:24:0x0056, B:27:0x005f, B:29:0x0065, B:31:0x0074, B:33:0x007d, B:35:0x0081, B:37:0x0087, B:32:0x0079, B:17:0x0039, B:9:0x001c, B:14:0x0033, B:6:0x0016), top: B:86:0x0009, inners: #6, #5 }] */
            /* JADX WARN: Code duplicated, block: B:31:0x0074 A[Catch: IOException -> 0x008e, TryCatch #4 {IOException -> 0x008e, blocks: (B:3:0x0009, B:11:0x0026, B:19:0x0043, B:21:0x0049, B:23:0x0051, B:25:0x005a, B:24:0x0056, B:27:0x005f, B:29:0x0065, B:31:0x0074, B:33:0x007d, B:35:0x0081, B:37:0x0087, B:32:0x0079, B:17:0x0039, B:9:0x001c, B:14:0x0033, B:6:0x0016), top: B:86:0x0009, inners: #6, #5 }] */
            /* JADX WARN: Code duplicated, block: B:32:0x0079 A[Catch: IOException -> 0x008e, TryCatch #4 {IOException -> 0x008e, blocks: (B:3:0x0009, B:11:0x0026, B:19:0x0043, B:21:0x0049, B:23:0x0051, B:25:0x005a, B:24:0x0056, B:27:0x005f, B:29:0x0065, B:31:0x0074, B:33:0x007d, B:35:0x0081, B:37:0x0087, B:32:0x0079, B:17:0x0039, B:9:0x001c, B:14:0x0033, B:6:0x0016), top: B:86:0x0009, inners: #6, #5 }] */
            /* JADX WARN: Code duplicated, block: B:35:0x0081 A[Catch: IOException -> 0x008e, TryCatch #4 {IOException -> 0x008e, blocks: (B:3:0x0009, B:11:0x0026, B:19:0x0043, B:21:0x0049, B:23:0x0051, B:25:0x005a, B:24:0x0056, B:27:0x005f, B:29:0x0065, B:31:0x0074, B:33:0x007d, B:35:0x0081, B:37:0x0087, B:32:0x0079, B:17:0x0039, B:9:0x001c, B:14:0x0033, B:6:0x0016), top: B:86:0x0009, inners: #6, #5 }] */
            /* JADX WARN: Code duplicated, block: B:88:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v6, types: [java.util.Collection, java.util.List] */
            /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Config.ConfigData configData;
                List arrayList;
                List<BasicEvent> list2;
                String strB;
                InputStream inputStreamOpen;
                String strB2;
                Type type;
                Gson gsonA;
                Object objFromJson;
                ArrayList arrayList2;
                Gson gsonA2;
                Object objFromJson2;
                Swiggylytics swiggylytics = this.f85400a;
                Context context3 = context2;
                List<BasicEvent> list3 = list;
                Swiggylytics swiggylytics2 = Swiggylytics.f85391g;
                Config config2 = null;
                try {
                    InputStream inputStreamOpen2 = context3.getAssets().open("default_config.json");
                    if (inputStreamOpen2 == null) {
                        strB = null;
                        inputStreamOpen = context3.getAssets().open("im_default_config.json");
                        if (inputStreamOpen == null) {
                            strB2 = null;
                            if (!StringUtils.a(strB)) {
                                gsonA2 = NetworkUtils.a();
                                if (gsonA2 == null) {
                                    objFromJson2 = gsonA2.fromJson(strB, (Class<Object>) Config.class);
                                } else {
                                    objFromJson2 = GsonInstrumentation.fromJson(gsonA2, strB, (Class<Object>) Config.class);
                                }
                                config2 = (Config) objFromJson2;
                            }
                            if (config2 != null && !StringUtils.a(strB2)) {
                                type = new Swiggylytics.AnonymousClass2().getType();
                                gsonA = NetworkUtils.a();
                                if (gsonA == null) {
                                    objFromJson = gsonA.fromJson(strB2, type);
                                } else {
                                    objFromJson = GsonInstrumentation.fromJson(gsonA, strB2, type);
                                }
                                arrayList2 = (ArrayList) objFromJson;
                                if (arrayList2 != null && !arrayList2.isEmpty()) {
                                    config2.b.b.addAll(arrayList2);
                                }
                            }
                        } else {
                            try {
                                strB2 = IOUtils.b(inputStreamOpen);
                            } catch (FileNotFoundException unused) {
                                strB2 = null;
                            } catch (IOException e2) {
                                LogInstrumentation.e("IOUtils", e2.getMessage(), e2);
                                strB2 = null;
                            }
                            if (!StringUtils.a(strB)) {
                                gsonA2 = NetworkUtils.a();
                                if (gsonA2 == null) {
                                    objFromJson2 = gsonA2.fromJson(strB, (Class<Object>) Config.class);
                                } else {
                                    objFromJson2 = GsonInstrumentation.fromJson(gsonA2, strB, (Class<Object>) Config.class);
                                }
                                config2 = (Config) objFromJson2;
                            }
                            if (config2 != null) {
                                type = new Swiggylytics.AnonymousClass2().getType();
                                gsonA = NetworkUtils.a();
                                if (gsonA == null) {
                                    objFromJson = gsonA.fromJson(strB2, type);
                                } else {
                                    objFromJson = GsonInstrumentation.fromJson(gsonA, strB2, type);
                                }
                                arrayList2 = (ArrayList) objFromJson;
                                if (arrayList2 != null) {
                                    config2.b.b.addAll(arrayList2);
                                }
                            }
                        }
                    } else {
                        try {
                            strB = IOUtils.b(inputStreamOpen2);
                        } catch (FileNotFoundException unused2) {
                            strB = null;
                        } catch (IOException e3) {
                            LogInstrumentation.e("IOUtils", e3.getMessage(), e3);
                            strB = null;
                        }
                        inputStreamOpen = context3.getAssets().open("im_default_config.json");
                        if (inputStreamOpen == null) {
                            strB2 = null;
                            if (!StringUtils.a(strB)) {
                                gsonA2 = NetworkUtils.a();
                                if (gsonA2 == null) {
                                    objFromJson2 = gsonA2.fromJson(strB, (Class<Object>) Config.class);
                                } else {
                                    objFromJson2 = GsonInstrumentation.fromJson(gsonA2, strB, (Class<Object>) Config.class);
                                }
                                config2 = (Config) objFromJson2;
                            }
                            if (config2 != null) {
                                type = new Swiggylytics.AnonymousClass2().getType();
                                gsonA = NetworkUtils.a();
                                if (gsonA == null) {
                                    objFromJson = gsonA.fromJson(strB2, type);
                                } else {
                                    objFromJson = GsonInstrumentation.fromJson(gsonA, strB2, type);
                                }
                                arrayList2 = (ArrayList) objFromJson;
                                if (arrayList2 != null) {
                                    config2.b.b.addAll(arrayList2);
                                }
                            }
                        } else {
                            strB2 = IOUtils.b(inputStreamOpen);
                            if (!StringUtils.a(strB)) {
                                gsonA2 = NetworkUtils.a();
                                if (gsonA2 == null) {
                                    objFromJson2 = gsonA2.fromJson(strB, (Class<Object>) Config.class);
                                } else {
                                    objFromJson2 = GsonInstrumentation.fromJson(gsonA2, strB, (Class<Object>) Config.class);
                                }
                                config2 = (Config) objFromJson2;
                            }
                            if (config2 != null) {
                                type = new Swiggylytics.AnonymousClass2().getType();
                                gsonA = NetworkUtils.a();
                                if (gsonA == null) {
                                    objFromJson = gsonA.fromJson(strB2, type);
                                } else {
                                    objFromJson = GsonInstrumentation.fromJson(gsonA, strB2, type);
                                }
                                arrayList2 = (ArrayList) objFromJson;
                                if (arrayList2 != null) {
                                    config2.b.b.addAll(arrayList2);
                                }
                            }
                        }
                    }
                } catch (IOException unused3) {
                }
                if (config2 != null && (configData = config2.b) != null && configData.b != null) {
                    if (list3 == null || list3.isEmpty()) {
                        arrayList = Collections.EMPTY_LIST;
                    } else {
                        arrayList = new ArrayList();
                        for (BasicEvent basicEvent : list3) {
                            if (basicEvent != null && basicEvent.b().length() > 1) {
                                arrayList.add(basicEvent);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        config2.b.b.addAll((Collection<? extends BasicEvent>) arrayList);
                        int size = arrayList.size();
                        ILogger iLogger3 = swiggylytics.f85394a;
                        Config.ConfigData configData2 = config2.b;
                        iLogger3.d("Swiggylytics", w.g((configData2 == null || (list2 = configData2.b) == null) ? 0 : list2.size(), size, "Appended remote allowlist events - total now: ", ", added: "));
                    }
                }
                if (config2 != null) {
                    Config config3 = swiggylytics.f85395c;
                    synchronized (config3) {
                        config3.b = config2.b;
                    }
                    c cVar = Swiggylytics.f85392h;
                    if (cVar != null) {
                        cVar.onNext(swiggylytics.f85395c);
                    }
                }
                SwiggylyticsCore swiggylyticsCore2 = swiggylytics.b;
                if (swiggylyticsCore2 != null) {
                    swiggylyticsCore2.f85503c.l();
                }
                return new Object();
            }
        };
        s sVar = f.f86927c;
        RxSwiggylytics.a(callable, sVar).subscribe(new com.google.gson.internal.c(17), new y(iLogger2, 13));
        RxSwiggylytics.a(new b0(5, this, context2), sVar).subscribe(new com.google.gson.internal.c(17), new y(iLogger2, 13));
        AppResume.a((Application) context2.getApplicationContext()).f85690d.add(this);
        io.reactivex.functions.a aVar = new io.reactivex.functions.a() { // from class: in.swiggy.swiggylytics.Swiggylytics.1
            @Override // io.reactivex.functions.a
            public final void run() {
                Swiggylytics swiggylytics = Swiggylytics.this;
                swiggylytics.f85398f = swiggylytics.f85396d.f85681a;
            }
        };
        SwiggyLyticsEventHandler swiggyLyticsEventHandler = new SwiggyLyticsEventHandler("swiggyLyticsEventHandler");
        swiggyLyticsEventHandler.setPriority(10);
        swiggyLyticsEventHandler.b = swiggylyticsCore;
        swiggyLyticsEventHandler.f85682c = aVar;
        this.f85396d = swiggyLyticsEventHandler;
        swiggyLyticsEventHandler.start();
    }

    public static boolean e(Context context) {
        return AppResume.a((Application) context.getApplicationContext()).f85688a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0256  */
    /* JADX WARN: Code duplicated, block: B:102:0x0264  */
    /* JADX WARN: Code duplicated, block: B:104:0x0272  */
    /* JADX WARN: Code duplicated, block: B:108:0x0299  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:126:0x031c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0321  */
    /* JADX WARN: Code duplicated, block: B:130:0x0323  */
    /* JADX WARN: Code duplicated, block: B:133:0x0332  */
    /* JADX WARN: Code duplicated, block: B:134:0x0334  */
    /* JADX WARN: Code duplicated, block: B:138:0x033d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x035f  */
    /* JADX WARN: Code duplicated, block: B:151:0x033f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x02fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x02d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x02c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x0209  */
    /* JADX WARN: Code duplicated, block: B:87:0x020c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0214  */
    @Override // in.swiggy.swiggylytics.core.utils.AppResume.ForegroundListener
    public final void a() {
        Object next;
        DbEventMetadataTracker dbEventMetadataTracker;
        DbEntryReason dbEntryReason;
        DbEventMetadataTracker dbEventMetadataTracker2;
        SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider;
        final int iO;
        final int iL;
        final boolean z;
        final int iIntValue;
        final int iG;
        final boolean z2;
        int iD;
        LinkedBlockingDeque linkedBlockingDeque;
        Batch batch;
        ConstraintManager constraintManager;
        Context context;
        ILogger iLogger;
        boolean zC;
        final SwiggylyticsCore swiggylyticsCore = this.b;
        swiggylyticsCore.getClass();
        DailyEventCountStore dailyEventCountStoreA = DailyEventCountStore.Companion.a();
        if (dailyEventCountStoreA != null) {
            synchronized (dailyEventCountStoreA.f85703c) {
                dailyEventCountStoreA.d();
            }
        }
        swiggylyticsCore.f85507g.getClass();
        final e eVar = new e(swiggylyticsCore, 25);
        swiggylyticsCore.b.d("SwiggylyticsCore", "backUpEventsAndScheduleJob Backingup events --- ");
        EventManager eventManager = swiggylyticsCore.f85503c;
        Timer timer = eventManager.q;
        Object obj = null;
        if (timer != null) {
            timer.cancel();
            eventManager.q.purge();
            eventManager.q = null;
        }
        Timer timer2 = eventManager.o;
        if (timer2 != null) {
            timer2.cancel();
            eventManager.o.purge();
            eventManager.o = null;
        }
        for (EventHandler eventHandler : eventManager.z.f85434a) {
            Timer timer3 = eventHandler.f85423g;
            if (timer3 != null) {
                timer3.cancel();
                timer3.purge();
                eventHandler.f85423g = null;
            }
        }
        swiggylyticsCore.f85510j.dispose();
        j jVar = swiggylyticsCore.f85513m;
        if (jVar != null) {
            jVar.unsubscribeOn(BoundedSchedulers.a());
        }
        j jVar2 = swiggylyticsCore.n;
        if (jVar2 != null) {
            jVar2.unsubscribeOn(BoundedSchedulers.a());
        }
        for (EventHandler eventHandler2 : swiggylyticsCore.p.f85434a) {
            j jVar3 = eventHandler2.f85428l;
            if (jVar3 != null) {
                jVar3.unsubscribeOn(f.f86927c);
            }
            eventHandler2.f85428l = null;
        }
        Dispatcher dispatcher = swiggylyticsCore.f85504d;
        swiggylyticsCore.f85511k = new io.reactivex.disposables.a();
        j jVarObserveOn = dispatcher.a().observeOn(BoundedSchedulers.a());
        final int i2 = 0;
        in.swiggy.swiggylytics.core.impl.s sVar = new in.swiggy.swiggylytics.core.impl.s(swiggylyticsCore, i2);
        ILogger iLogger2 = swiggylyticsCore.b;
        Objects.requireNonNull(iLogger2);
        final int i3 = 1;
        b bVarSubscribe = jVarObserveOn.subscribe(sVar, new in.swiggy.swiggylytics.core.impl.b(iLogger2, 1));
        b bVarSubscribe2 = dispatcher.c().observeOn(BoundedSchedulers.a()).subscribe(new in.swiggy.swiggylytics.core.impl.s(swiggylyticsCore, i3), new in.swiggy.swiggylytics.core.impl.b(iLogger2, 1));
        b bVarSubscribe3 = dispatcher.b().observeOn(BoundedSchedulers.a()).subscribe(new in.swiggy.swiggylytics.core.impl.s(swiggylyticsCore, 2), new in.swiggy.swiggylytics.core.impl.b(iLogger2, 1));
        swiggylyticsCore.f85511k.b(bVarSubscribe);
        swiggylyticsCore.f85511k.b(bVarSubscribe2);
        swiggylyticsCore.f85511k.b(bVarSubscribe3);
        EventManager eventManager2 = swiggylyticsCore.f85503c;
        LinkedBlockingDeque linkedBlockingDeque2 = eventManager2.f85491k;
        LinkedBlockingDeque linkedBlockingDeque3 = eventManager2.f85490j;
        LinkedBlockingDeque linkedBlockingDeque4 = eventManager2.f85492l;
        swiggylyticsCore.f85504d.getClass();
        Dispatcher dispatcher2 = swiggylyticsCore.f85504d;
        Batch batch2 = dispatcher2.f85480l;
        Batch batch3 = dispatcher2.n;
        Batch batch4 = dispatcher2.f85481m;
        Collection[] collectionArr = {linkedBlockingDeque2, linkedBlockingDeque3, linkedBlockingDeque4};
        int i4 = 0;
        while (true) {
            try {
                if (i4 >= 3) {
                    Iterator it = swiggylyticsCore.p.f85434a.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((EventHandler) next).f85421e.size() <= 0);
                    if (next == null) {
                        for (Object obj2 : swiggylyticsCore.p.f85434a) {
                            if (((EventHandler) obj2).e().f85433d != null) {
                                obj = obj2;
                                break;
                            }
                        }
                        if (obj != null || batch2 != null || batch3 != null || batch4 != null) {
                        }
                    }
                    dbEventMetadataTracker = DbEventMetadataTracker.get();
                    if (dbEventMetadataTracker.isEnabled()) {
                        constraintManager = swiggylyticsCore.f85507g;
                        if (constraintManager.b != null || NetworkStateUtils.a(constraintManager.f85461a) == NetworkType.NOT_CONNECTED) {
                            dbEntryReason = DbEntryReason.BACKUP_OFFLINE;
                        } else {
                            dbEntryReason = DbEntryReason.BACKUP_QUEUE;
                        }
                    } else {
                        dbEntryReason = DbEntryReason.BACKUP_QUEUE;
                    }
                    if (!linkedBlockingDeque2.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        linkedBlockingDeque2.drainTo(arrayList);
                        dbEventMetadataTracker.f(arrayList, dbEntryReason);
                        swiggylyticsCore.f85505e.c(arrayList);
                    }
                    if (linkedBlockingDeque3 != null && linkedBlockingDeque3.size() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        linkedBlockingDeque3.drainTo(arrayList2);
                        dbEventMetadataTracker.f(arrayList2, dbEntryReason);
                        swiggylyticsCore.f85505e.c(arrayList2);
                    }
                    if (linkedBlockingDeque4 != null && linkedBlockingDeque4.size() > 0) {
                        ArrayList arrayList3 = new ArrayList();
                        linkedBlockingDeque4.drainTo(arrayList3);
                        dbEventMetadataTracker.f(arrayList3, dbEntryReason);
                        swiggylyticsCore.f85506f.c(arrayList3);
                    }
                    if (batch2 != null) {
                        dbEventMetadataTracker.f(batch2.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                        swiggylyticsCore.f85505e.g(batch2);
                    }
                    if (batch3 != null) {
                        dbEventMetadataTracker.f(batch3.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                        swiggylyticsCore.f85505e.g(batch3);
                    }
                    if (batch4 != null) {
                        dbEventMetadataTracker.f(batch4.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                        swiggylyticsCore.f85506f.g(batch4);
                    }
                    EventRouterWrapper eventRouterWrapper = swiggylyticsCore.p;
                    eventRouterWrapper.getClass();
                    dbEntryReason.getClass();
                    DbEventMetadataTracker.f85577a.getClass();
                    dbEventMetadataTracker2 = DbEventMetadataTracker.Companion.b;
                    for (EventHandler eventHandler3 : eventRouterWrapper.f85434a) {
                        linkedBlockingDeque = eventHandler3.f85421e;
                        if (!linkedBlockingDeque.isEmpty()) {
                            ArrayList arrayList4 = new ArrayList();
                            linkedBlockingDeque.drainTo(arrayList4);
                            dbEventMetadataTracker2.f(arrayList4, dbEntryReason);
                            eventHandler3.j().m(arrayList4);
                        }
                        batch = eventHandler3.e().f85433d;
                        if (batch != null) {
                            dbEventMetadataTracker2.f(batch.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                            eventHandler3.j().g(batch);
                        }
                    }
                    ILogger iLogger3 = swiggylyticsCore.b;
                    swiggylyticsConfigManagerProvider = swiggylyticsCore.q;
                    if (swiggylyticsConfigManagerProvider != null) {
                        try {
                            iO = swiggylyticsConfigManagerProvider.e().o();
                        } catch (Exception e2) {
                            iLogger3.e("SwiggylyticsCore", "Failed to read remote oldEventsDeleteUpdateValue, skipping: " + e2.getMessage());
                            iO = 0;
                        }
                    } else {
                        iO = 0;
                    }
                    if (swiggylyticsConfigManagerProvider != 0) {
                        try {
                            iL = swiggylyticsConfigManagerProvider.e().l();
                        } catch (Exception e3) {
                            iLogger3.e("SwiggylyticsCore", "Failed to read local oldEventsDeleteUpdateValue, defaulting to 0: " + e3.getMessage());
                            iL = 0;
                        }
                    } else {
                        iL = 0;
                    }
                    if (iO != iL) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iIntValue = swiggylyticsCore.h().intValue();
                    iG = swiggylyticsCore.g();
                    if (iIntValue != iG) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z || z2) {
                        if (swiggylyticsConfigManagerProvider != 0) {
                            try {
                                iD = swiggylyticsConfigManagerProvider.e().d();
                            } catch (Exception e4) {
                                iLogger3.e("SwiggylyticsCore", "Failed to read maxPersistEventAgeDays, defaulting to 15: " + e4.getMessage());
                                iD = 15;
                            }
                        } else {
                            iD = 15;
                        }
                        final int i5 = iD;
                        final long jA = EventTimestampUtils.a(i5);
                        RxSwiggylytics.a(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.q
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                NonConfigEventStorage nonConfigEventStorage;
                                EventStorage eventStorage;
                                SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider2;
                                String str;
                                Object obj3;
                                boolean zI;
                                String str2;
                                boolean zK;
                                io.reactivex.j jVarZip;
                                q qVar = this;
                                SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                                SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider3 = swiggylyticsCore2.q;
                                EventRouterWrapper eventRouterWrapper2 = swiggylyticsCore2.p;
                                NonConfigEventStorage nonConfigEventStorage2 = swiggylyticsCore2.f85506f;
                                EventStorage eventStorage2 = swiggylyticsCore2.f85505e;
                                ILogger iLogger4 = swiggylyticsCore2.b;
                                int i6 = 0;
                                if (z) {
                                    long j2 = jA;
                                    obj3 = null;
                                    int i7 = i5;
                                    if (j2 > 0) {
                                        eventStorage2.getClass();
                                        swiggylyticsConfigManagerProvider2 = swiggylyticsConfigManagerProvider3;
                                        Integer num = (Integer) io.reactivex.j.fromCallable(new Callable(eventStorage2, j2, i6) { // from class: in.swiggy.swiggylytics.core.impl.g

                                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                                            public final /* synthetic */ int f85538a;
                                            public final /* synthetic */ long b;

                                            {
                                                this.f85538a = i6;
                                                this.b = j2;
                                            }

                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                List<EventTable> listL;
                                                List<EventTable> listL2;
                                                int i8 = this.f85538a;
                                                int i9 = 0;
                                                long j3 = this.b;
                                                switch (i8) {
                                                    case 0:
                                                        MetaStore metaStore = EventStorage.f85498a;
                                                        if (j3 <= 0 || (listL = EventStorage.f85499c.x().l()) == null || listL.isEmpty()) {
                                                            return 0;
                                                        }
                                                        ArrayList arrayList5 = new ArrayList();
                                                        for (EventTable eventTable : listL) {
                                                            long jB = EventTimestampUtils.b(eventTable.f85663d);
                                                            if (jB > 0 && jB < j3) {
                                                                arrayList5.add(Integer.valueOf(eventTable.f85661a));
                                                            }
                                                        }
                                                        if (!arrayList5.isEmpty()) {
                                                            int iG2 = 0;
                                                            while (i9 < arrayList5.size()) {
                                                                int i10 = i9 + 500;
                                                                iG2 += EventStorage.f85499c.x().g(arrayList5.subList(i9, Math.min(i10, arrayList5.size())));
                                                                i9 = i10;
                                                            }
                                                            i9 = iG2;
                                                        }
                                                        return Integer.valueOf(i9);
                                                    default:
                                                        MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                                                        if (j3 <= 0 || (listL2 = NonConfigEventStorage.f85501c.x().l()) == null || listL2.isEmpty()) {
                                                            return 0;
                                                        }
                                                        ArrayList arrayList6 = new ArrayList();
                                                        for (EventTable eventTable2 : listL2) {
                                                            long jB2 = EventTimestampUtils.b(eventTable2.f85663d);
                                                            if (jB2 > 0 && jB2 < j3) {
                                                                arrayList6.add(Integer.valueOf(eventTable2.f85661a));
                                                            }
                                                        }
                                                        if (!arrayList6.isEmpty()) {
                                                            int iG3 = 0;
                                                            while (i9 < arrayList6.size()) {
                                                                int i11 = i9 + 500;
                                                                iG3 += NonConfigEventStorage.f85501c.x().g(arrayList6.subList(i9, Math.min(i11, arrayList6.size())));
                                                                i9 = i11;
                                                            }
                                                            i9 = iG3;
                                                        }
                                                        return Integer.valueOf(i9);
                                                }
                                            }
                                        }).subscribeOn(BoundedSchedulers.a()).blockingFirst(0);
                                        int iIntValue2 = num.intValue();
                                        nonConfigEventStorage2.getClass();
                                        eventStorage = eventStorage2;
                                        str2 = " previousLocal=";
                                        Integer num2 = (Integer) io.reactivex.j.fromCallable(new Callable(nonConfigEventStorage2, j2, 1) { // from class: in.swiggy.swiggylytics.core.impl.g

                                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                                            public final /* synthetic */ int f85538a;
                                            public final /* synthetic */ long b;

                                            {
                                                this.f85538a = i6;
                                                this.b = j2;
                                            }

                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                List<EventTable> listL;
                                                List<EventTable> listL2;
                                                int i8 = this.f85538a;
                                                int i9 = 0;
                                                long j3 = this.b;
                                                switch (i8) {
                                                    case 0:
                                                        MetaStore metaStore = EventStorage.f85498a;
                                                        if (j3 <= 0 || (listL = EventStorage.f85499c.x().l()) == null || listL.isEmpty()) {
                                                            return 0;
                                                        }
                                                        ArrayList arrayList5 = new ArrayList();
                                                        for (EventTable eventTable : listL) {
                                                            long jB = EventTimestampUtils.b(eventTable.f85663d);
                                                            if (jB > 0 && jB < j3) {
                                                                arrayList5.add(Integer.valueOf(eventTable.f85661a));
                                                            }
                                                        }
                                                        if (!arrayList5.isEmpty()) {
                                                            int iG2 = 0;
                                                            while (i9 < arrayList5.size()) {
                                                                int i10 = i9 + 500;
                                                                iG2 += EventStorage.f85499c.x().g(arrayList5.subList(i9, Math.min(i10, arrayList5.size())));
                                                                i9 = i10;
                                                            }
                                                            i9 = iG2;
                                                        }
                                                        return Integer.valueOf(i9);
                                                    default:
                                                        MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                                                        if (j3 <= 0 || (listL2 = NonConfigEventStorage.f85501c.x().l()) == null || listL2.isEmpty()) {
                                                            return 0;
                                                        }
                                                        ArrayList arrayList6 = new ArrayList();
                                                        for (EventTable eventTable2 : listL2) {
                                                            long jB2 = EventTimestampUtils.b(eventTable2.f85663d);
                                                            if (jB2 > 0 && jB2 < j3) {
                                                                arrayList6.add(Integer.valueOf(eventTable2.f85661a));
                                                            }
                                                        }
                                                        if (!arrayList6.isEmpty()) {
                                                            int iG3 = 0;
                                                            while (i9 < arrayList6.size()) {
                                                                int i11 = i9 + 500;
                                                                iG3 += NonConfigEventStorage.f85501c.x().g(arrayList6.subList(i9, Math.min(i11, arrayList6.size())));
                                                                i9 = i11;
                                                            }
                                                            i9 = iG3;
                                                        }
                                                        return Integer.valueOf(i9);
                                                }
                                            }
                                        }).subscribeOn(BoundedSchedulers.a()).blockingFirst(0);
                                        int iIntValue3 = num2.intValue();
                                        nonConfigEventStorage = nonConfigEventStorage2;
                                        Set set = eventRouterWrapper2.f85434a;
                                        if (set.isEmpty()) {
                                            jVarZip = io.reactivex.j.just(0);
                                            jVarZip.getClass();
                                        } else {
                                            Set set2 = set;
                                            ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(set2, 10));
                                            Iterator it2 = set2.iterator();
                                            while (it2.hasNext()) {
                                                arrayList5.add(((EventHandler) it2.next()).j().h(j2));
                                            }
                                            jVarZip = io.reactivex.j.zip(arrayList5, new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.dls.do_component_kit.offerwidget.v1.b(13), 18));
                                            jVarZip.getClass();
                                        }
                                        Integer num3 = (Integer) jVarZip.blockingFirst(0);
                                        int iIntValue4 = num3.intValue();
                                        int i8 = iIntValue2 + iIntValue3 + iIntValue4;
                                        if (i8 > 0) {
                                            StringBuilder sb = new StringBuilder("Deleted old-timestamp events after backup ageDays=");
                                            sb.append(i7);
                                            sb.append(" cutoff=");
                                            sb.append(j2);
                                            androidx.compose.ui.unit.a.r(iIntValue2, iIntValue3, " eventStorage=", " nonConfig=", sb);
                                            sb.append(" common=");
                                            sb.append(iIntValue4);
                                            iLogger4.d("SwiggylyticsCore", sb.toString());
                                            HashMap map = new HashMap();
                                            map.put("deleted_count", Integer.valueOf(i8));
                                            map.put("event_storage_deleted_count", num);
                                            map.put("non_config_storage_deleted_count", num2);
                                            a1.t(i7, num3, "common_storage_deleted_count", "max_persist_event_age_days", map);
                                            map.put("cutoff_timestamp_ms", Long.valueOf(j2));
                                            swiggylyticsCore2 = swiggylyticsCore2;
                                            swiggylyticsCore2.f("swiggylytics_old_timestamp_events_deleted", map);
                                        } else {
                                            swiggylyticsCore2 = swiggylyticsCore2;
                                        }
                                    } else {
                                        eventRouterWrapper2 = eventRouterWrapper2;
                                        nonConfigEventStorage = nonConfigEventStorage2;
                                        eventStorage = eventStorage2;
                                        swiggylyticsConfigManagerProvider2 = swiggylyticsConfigManagerProvider3;
                                        str2 = " previousLocal=";
                                    }
                                    qVar = this;
                                    int i9 = iO;
                                    if (swiggylyticsConfigManagerProvider2 != null) {
                                        try {
                                            zK = swiggylyticsConfigManagerProvider2.e().k(i9);
                                        } catch (Exception e5) {
                                            iLogger4.e("SwiggylyticsCore", "Failed to persist local oldEventsDeleteUpdateValue: " + e5.getMessage());
                                            zK = false;
                                        }
                                    } else {
                                        zK = false;
                                    }
                                    if (!zK) {
                                        defpackage.e.f(androidx.camera.camera2.internal.l.i(i9, "Deleted old-timestamp events but failed to persist local updateValue="));
                                        return null;
                                    }
                                    str = str2;
                                    StringBuilder sbU = w.u("Old-timestamp event delete pass completed remote=", str, i9, iL, " ageDays=");
                                    sbU.append(i7);
                                    sbU.append(" cutoffTimestampMs=");
                                    sbU.append(j2);
                                    iLogger4.d("SwiggylyticsCore", sbU.toString());
                                } else {
                                    eventRouterWrapper2 = eventRouterWrapper2;
                                    nonConfigEventStorage = nonConfigEventStorage2;
                                    eventStorage = eventStorage2;
                                    swiggylyticsConfigManagerProvider2 = swiggylyticsConfigManagerProvider3;
                                    str = " previousLocal=";
                                    obj3 = null;
                                }
                                if (z2) {
                                    SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE = swiggylyticsCore2.e();
                                    eventStorage.getClass();
                                    int iA = EventStorage.f85499c.x().a();
                                    nonConfigEventStorage.getClass();
                                    int iA2 = NonConfigEventStorage.f85501c.x().a();
                                    int iC = eventRouterWrapper2.c();
                                    int i10 = iA + iA2 + iC;
                                    SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE2 = swiggylyticsCore2.e();
                                    if (i10 > 0) {
                                        StringBuilder sbU2 = w.u("Flipped is_in_memory claims to re-sync after backup eventStorage=", " nonConfig=", iA, iA2, " common=");
                                        sbU2.append(iC);
                                        iLogger4.d("SwiggylyticsCore", sbU2.toString());
                                    }
                                    int i11 = iIntValue;
                                    int i12 = iG;
                                    swiggylyticsCore2.j(i10, iA, iA2, iC, dbCountSnapshotE, dbCountSnapshotE2, i11, i12);
                                    if (swiggylyticsConfigManagerProvider2 != null) {
                                        try {
                                            zI = swiggylyticsConfigManagerProvider2.e().i(i11);
                                        } catch (Exception e6) {
                                            iLogger4.e("SwiggylyticsCore", "Failed to persist local inMemoryClaimsUpdateValue: " + e6.getMessage());
                                            zI = false;
                                        }
                                    } else {
                                        zI = false;
                                    }
                                    if (!zI) {
                                        defpackage.e.f(androidx.camera.camera2.internal.l.i(i11, "Released is_in_memory claims but failed to persist local updateValue="));
                                        return obj3;
                                    }
                                    StringBuilder sbU3 = w.u("Released is_in_memory claims after backup remote=", str, i11, i12, " releasedCount=");
                                    sbU3.append(i10);
                                    iLogger4.d("SwiggylyticsCore", sbU3.toString());
                                }
                                return new Object();
                            }
                        }, BoundedSchedulers.a()).subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.r
                            @Override // io.reactivex.functions.b
                            public final void accept(Object obj3) {
                                int i6 = i2;
                                in.swiggy.android.widget.multisizemxn.item.e eVar2 = eVar;
                                SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                                switch (i6) {
                                    case 0:
                                        swiggylyticsCore2.getClass();
                                        eVar2.run();
                                        break;
                                    default:
                                        Throwable th = (Throwable) obj3;
                                        ILogger iLogger4 = swiggylyticsCore2.b;
                                        iLogger4.e("SwiggylyticsCore", "Failed post-backup cleanup (old-events delete / is_in_memory release): " + th.getMessage());
                                        iLogger4.b(th);
                                        eVar2.run();
                                        break;
                                }
                            }
                        }, new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.r
                            @Override // io.reactivex.functions.b
                            public final void accept(Object obj3) {
                                int i6 = i3;
                                in.swiggy.android.widget.multisizemxn.item.e eVar2 = eVar;
                                SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                                switch (i6) {
                                    case 0:
                                        swiggylyticsCore2.getClass();
                                        eVar2.run();
                                        break;
                                    default:
                                        Throwable th = (Throwable) obj3;
                                        ILogger iLogger4 = swiggylyticsCore2.b;
                                        iLogger4.e("SwiggylyticsCore", "Failed post-backup cleanup (old-events delete / is_in_memory release): " + th.getMessage());
                                        iLogger4.b(th);
                                        eVar2.run();
                                        break;
                                }
                            }
                        });
                    } else {
                        eVar.run();
                    }
                    swiggylyticsCore.b.d("SwiggylyticsCore", "Backedup events --- ");
                    return;
                }
                Collection collection = collectionArr[i4];
                if (collection == null || collection.size() <= 0) {
                    i4++;
                }
                if (context == null) {
                    iLogger.e("SwiggylyticsCore", "Null context in scheduleEarly()");
                } else {
                    try {
                        SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider2 = swiggylyticsCore.q;
                        zC = swiggylyticsConfigManagerProvider2 != null ? swiggylyticsConfigManagerProvider2.e().c() : false;
                    } catch (Exception e5) {
                        iLogger.e("SwiggylyticsCore", "Failed to read isUniqueWorkEnqueueEnabled, defaulting to true: " + e5.getMessage());
                    }
                    swiggylyticsCore.f85509i.b(RxWorkManagerUtil.a(context, WorkManagerUtil.Companion.a(swiggylyticsCore.f85502a, context, zC)).subscribe(new com.airbnb.lottie.c(context), new d(23)));
                }
            } catch (Exception unused) {
            }
            context = (Context) swiggylyticsCore.f85508h.get();
            iLogger = swiggylyticsCore.b;
            dbEventMetadataTracker = DbEventMetadataTracker.get();
            if (dbEventMetadataTracker.isEnabled()) {
                constraintManager = swiggylyticsCore.f85507g;
                if (constraintManager.b != null) {
                    dbEntryReason = DbEntryReason.BACKUP_OFFLINE;
                } else {
                    dbEntryReason = DbEntryReason.BACKUP_OFFLINE;
                }
            } else {
                dbEntryReason = DbEntryReason.BACKUP_QUEUE;
            }
            if (!linkedBlockingDeque2.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                linkedBlockingDeque2.drainTo(arrayList5);
                dbEventMetadataTracker.f(arrayList5, dbEntryReason);
                swiggylyticsCore.f85505e.c(arrayList5);
            }
            if (linkedBlockingDeque3 != null) {
                ArrayList arrayList6 = new ArrayList();
                linkedBlockingDeque3.drainTo(arrayList6);
                dbEventMetadataTracker.f(arrayList6, dbEntryReason);
                swiggylyticsCore.f85505e.c(arrayList6);
            }
            if (linkedBlockingDeque4 != null) {
                ArrayList arrayList7 = new ArrayList();
                linkedBlockingDeque4.drainTo(arrayList7);
                dbEventMetadataTracker.f(arrayList7, dbEntryReason);
                swiggylyticsCore.f85506f.c(arrayList7);
            }
            if (batch2 != null) {
                dbEventMetadataTracker.f(batch2.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                swiggylyticsCore.f85505e.g(batch2);
            }
            if (batch3 != null) {
                dbEventMetadataTracker.f(batch3.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                swiggylyticsCore.f85505e.g(batch3);
            }
            if (batch4 != null) {
                dbEventMetadataTracker.f(batch4.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                swiggylyticsCore.f85506f.g(batch4);
            }
            EventRouterWrapper eventRouterWrapper2 = swiggylyticsCore.p;
            eventRouterWrapper2.getClass();
            dbEntryReason.getClass();
            DbEventMetadataTracker.f85577a.getClass();
            dbEventMetadataTracker2 = DbEventMetadataTracker.Companion.b;
            while (r0.hasNext()) {
                linkedBlockingDeque = eventHandler3.f85421e;
                if (!linkedBlockingDeque.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList();
                    linkedBlockingDeque.drainTo(arrayList8);
                    dbEventMetadataTracker2.f(arrayList8, dbEntryReason);
                    eventHandler3.j().m(arrayList8);
                }
                batch = eventHandler3.e().f85433d;
                if (batch != null) {
                    dbEventMetadataTracker2.f(batch.f85615a, DbEntryReason.BACKUP_IN_FLIGHT);
                    eventHandler3.j().g(batch);
                }
            }
            ILogger iLogger4 = swiggylyticsCore.b;
            swiggylyticsConfigManagerProvider = swiggylyticsCore.q;
            if (swiggylyticsConfigManagerProvider != null) {
                iO = swiggylyticsConfigManagerProvider.e().o();
            } else {
                iO = 0;
            }
            if (swiggylyticsConfigManagerProvider != 0) {
                iL = swiggylyticsConfigManagerProvider.e().l();
            } else {
                iL = 0;
            }
            if (iO != iL) {
                z = true;
            } else {
                z = false;
            }
            iIntValue = swiggylyticsCore.h().intValue();
            iG = swiggylyticsCore.g();
            if (iIntValue != iG) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (swiggylyticsConfigManagerProvider != 0) {
                    iD = swiggylyticsConfigManagerProvider.e().d();
                } else {
                    iD = 15;
                }
                final int i6 = iD;
                final long jA2 = EventTimestampUtils.a(i6);
                RxSwiggylytics.a(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.q
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        NonConfigEventStorage nonConfigEventStorage;
                        EventStorage eventStorage;
                        SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider3;
                        String str;
                        Object obj3;
                        boolean zI;
                        String str2;
                        boolean zK;
                        io.reactivex.j jVarZip;
                        q qVar = this;
                        SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                        SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider4 = swiggylyticsCore2.q;
                        EventRouterWrapper eventRouterWrapper3 = swiggylyticsCore2.p;
                        IEventStorage nonConfigEventStorage2 = swiggylyticsCore2.f85506f;
                        IEventStorage eventStorage2 = swiggylyticsCore2.f85505e;
                        ILogger iLogger5 = swiggylyticsCore2.b;
                        int i7 = 0;
                        if (z) {
                            long j2 = jA2;
                            obj3 = null;
                            int i8 = i6;
                            if (j2 > 0) {
                                eventStorage2.getClass();
                                swiggylyticsConfigManagerProvider3 = swiggylyticsConfigManagerProvider4;
                                Integer num = (Integer) io.reactivex.j.fromCallable(new Callable(eventStorage2, j2, i7) { // from class: in.swiggy.swiggylytics.core.impl.g

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85538a;
                                    public final /* synthetic */ long b;

                                    {
                                        this.f85538a = i7;
                                        this.b = j2;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        List<EventTable> listL;
                                        List<EventTable> listL2;
                                        int i9 = this.f85538a;
                                        int i10 = 0;
                                        long j3 = this.b;
                                        switch (i9) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                if (j3 <= 0 || (listL = EventStorage.f85499c.x().l()) == null || listL.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList9 = new ArrayList();
                                                for (EventTable eventTable : listL) {
                                                    long jB = EventTimestampUtils.b(eventTable.f85663d);
                                                    if (jB > 0 && jB < j3) {
                                                        arrayList9.add(Integer.valueOf(eventTable.f85661a));
                                                    }
                                                }
                                                if (!arrayList9.isEmpty()) {
                                                    int iG2 = 0;
                                                    while (i10 < arrayList9.size()) {
                                                        int i11 = i10 + 500;
                                                        iG2 += EventStorage.f85499c.x().g(arrayList9.subList(i10, Math.min(i11, arrayList9.size())));
                                                        i10 = i11;
                                                    }
                                                    i10 = iG2;
                                                }
                                                return Integer.valueOf(i10);
                                            default:
                                                MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                                                if (j3 <= 0 || (listL2 = NonConfigEventStorage.f85501c.x().l()) == null || listL2.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList10 = new ArrayList();
                                                for (EventTable eventTable2 : listL2) {
                                                    long jB2 = EventTimestampUtils.b(eventTable2.f85663d);
                                                    if (jB2 > 0 && jB2 < j3) {
                                                        arrayList10.add(Integer.valueOf(eventTable2.f85661a));
                                                    }
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    int iG3 = 0;
                                                    while (i10 < arrayList10.size()) {
                                                        int i12 = i10 + 500;
                                                        iG3 += NonConfigEventStorage.f85501c.x().g(arrayList10.subList(i10, Math.min(i12, arrayList10.size())));
                                                        i10 = i12;
                                                    }
                                                    i10 = iG3;
                                                }
                                                return Integer.valueOf(i10);
                                        }
                                    }
                                }).subscribeOn(BoundedSchedulers.a()).blockingFirst(0);
                                int iIntValue2 = num.intValue();
                                nonConfigEventStorage2.getClass();
                                eventStorage = eventStorage2;
                                str2 = " previousLocal=";
                                Integer num2 = (Integer) io.reactivex.j.fromCallable(new Callable(nonConfigEventStorage2, j2, 1) { // from class: in.swiggy.swiggylytics.core.impl.g

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85538a;
                                    public final /* synthetic */ long b;

                                    {
                                        this.f85538a = i7;
                                        this.b = j2;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        List<EventTable> listL;
                                        List<EventTable> listL2;
                                        int i9 = this.f85538a;
                                        int i10 = 0;
                                        long j3 = this.b;
                                        switch (i9) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                if (j3 <= 0 || (listL = EventStorage.f85499c.x().l()) == null || listL.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList9 = new ArrayList();
                                                for (EventTable eventTable : listL) {
                                                    long jB = EventTimestampUtils.b(eventTable.f85663d);
                                                    if (jB > 0 && jB < j3) {
                                                        arrayList9.add(Integer.valueOf(eventTable.f85661a));
                                                    }
                                                }
                                                if (!arrayList9.isEmpty()) {
                                                    int iG2 = 0;
                                                    while (i10 < arrayList9.size()) {
                                                        int i11 = i10 + 500;
                                                        iG2 += EventStorage.f85499c.x().g(arrayList9.subList(i10, Math.min(i11, arrayList9.size())));
                                                        i10 = i11;
                                                    }
                                                    i10 = iG2;
                                                }
                                                return Integer.valueOf(i10);
                                            default:
                                                MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                                                if (j3 <= 0 || (listL2 = NonConfigEventStorage.f85501c.x().l()) == null || listL2.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList10 = new ArrayList();
                                                for (EventTable eventTable2 : listL2) {
                                                    long jB2 = EventTimestampUtils.b(eventTable2.f85663d);
                                                    if (jB2 > 0 && jB2 < j3) {
                                                        arrayList10.add(Integer.valueOf(eventTable2.f85661a));
                                                    }
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    int iG3 = 0;
                                                    while (i10 < arrayList10.size()) {
                                                        int i12 = i10 + 500;
                                                        iG3 += NonConfigEventStorage.f85501c.x().g(arrayList10.subList(i10, Math.min(i12, arrayList10.size())));
                                                        i10 = i12;
                                                    }
                                                    i10 = iG3;
                                                }
                                                return Integer.valueOf(i10);
                                        }
                                    }
                                }).subscribeOn(BoundedSchedulers.a()).blockingFirst(0);
                                int iIntValue3 = num2.intValue();
                                nonConfigEventStorage = nonConfigEventStorage2;
                                Set set = eventRouterWrapper3.f85434a;
                                if (set.isEmpty()) {
                                    jVarZip = io.reactivex.j.just(0);
                                    jVarZip.getClass();
                                } else {
                                    Set set2 = set;
                                    ArrayList arrayList9 = new ArrayList(kotlin.collections.b0.q(set2, 10));
                                    Iterator it2 = set2.iterator();
                                    while (it2.hasNext()) {
                                        arrayList9.add(((EventHandler) it2.next()).j().h(j2));
                                    }
                                    jVarZip = io.reactivex.j.zip(arrayList9, new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.dls.do_component_kit.offerwidget.v1.b(13), 18));
                                    jVarZip.getClass();
                                }
                                Integer num3 = (Integer) jVarZip.blockingFirst(0);
                                int iIntValue4 = num3.intValue();
                                int i9 = iIntValue2 + iIntValue3 + iIntValue4;
                                if (i9 > 0) {
                                    StringBuilder sb = new StringBuilder("Deleted old-timestamp events after backup ageDays=");
                                    sb.append(i8);
                                    sb.append(" cutoff=");
                                    sb.append(j2);
                                    androidx.compose.ui.unit.a.r(iIntValue2, iIntValue3, " eventStorage=", " nonConfig=", sb);
                                    sb.append(" common=");
                                    sb.append(iIntValue4);
                                    iLogger5.d("SwiggylyticsCore", sb.toString());
                                    HashMap map = new HashMap();
                                    map.put("deleted_count", Integer.valueOf(i9));
                                    map.put("event_storage_deleted_count", num);
                                    map.put("non_config_storage_deleted_count", num2);
                                    a1.t(i8, num3, "common_storage_deleted_count", "max_persist_event_age_days", map);
                                    map.put("cutoff_timestamp_ms", Long.valueOf(j2));
                                    swiggylyticsCore2 = swiggylyticsCore2;
                                    swiggylyticsCore2.f("swiggylytics_old_timestamp_events_deleted", map);
                                } else {
                                    swiggylyticsCore2 = swiggylyticsCore2;
                                }
                            } else {
                                eventRouterWrapper3 = eventRouterWrapper3;
                                nonConfigEventStorage = nonConfigEventStorage2;
                                eventStorage = eventStorage2;
                                swiggylyticsConfigManagerProvider3 = swiggylyticsConfigManagerProvider4;
                                str2 = " previousLocal=";
                            }
                            qVar = this;
                            int i10 = iO;
                            if (swiggylyticsConfigManagerProvider3 != null) {
                                try {
                                    zK = swiggylyticsConfigManagerProvider3.e().k(i10);
                                } catch (Exception e6) {
                                    iLogger5.e("SwiggylyticsCore", "Failed to persist local oldEventsDeleteUpdateValue: " + e6.getMessage());
                                    zK = false;
                                }
                            } else {
                                zK = false;
                            }
                            if (!zK) {
                                defpackage.e.f(androidx.camera.camera2.internal.l.i(i10, "Deleted old-timestamp events but failed to persist local updateValue="));
                                return null;
                            }
                            str = str2;
                            StringBuilder sbU = w.u("Old-timestamp event delete pass completed remote=", str, i10, iL, " ageDays=");
                            sbU.append(i8);
                            sbU.append(" cutoffTimestampMs=");
                            sbU.append(j2);
                            iLogger5.d("SwiggylyticsCore", sbU.toString());
                        } else {
                            eventRouterWrapper3 = eventRouterWrapper3;
                            nonConfigEventStorage = nonConfigEventStorage2;
                            eventStorage = eventStorage2;
                            swiggylyticsConfigManagerProvider3 = swiggylyticsConfigManagerProvider4;
                            str = " previousLocal=";
                            obj3 = null;
                        }
                        if (z2) {
                            SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE = swiggylyticsCore2.e();
                            eventStorage.getClass();
                            int iA = EventStorage.f85499c.x().a();
                            nonConfigEventStorage.getClass();
                            int iA2 = NonConfigEventStorage.f85501c.x().a();
                            int iC = eventRouterWrapper3.c();
                            int i11 = iA + iA2 + iC;
                            SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE2 = swiggylyticsCore2.e();
                            if (i11 > 0) {
                                StringBuilder sbU2 = w.u("Flipped is_in_memory claims to re-sync after backup eventStorage=", " nonConfig=", iA, iA2, " common=");
                                sbU2.append(iC);
                                iLogger5.d("SwiggylyticsCore", sbU2.toString());
                            }
                            int i12 = iIntValue;
                            int i13 = iG;
                            swiggylyticsCore2.j(i11, iA, iA2, iC, dbCountSnapshotE, dbCountSnapshotE2, i12, i13);
                            if (swiggylyticsConfigManagerProvider3 != null) {
                                try {
                                    zI = swiggylyticsConfigManagerProvider3.e().i(i12);
                                } catch (Exception e7) {
                                    iLogger5.e("SwiggylyticsCore", "Failed to persist local inMemoryClaimsUpdateValue: " + e7.getMessage());
                                    zI = false;
                                }
                            } else {
                                zI = false;
                            }
                            if (!zI) {
                                defpackage.e.f(androidx.camera.camera2.internal.l.i(i12, "Released is_in_memory claims but failed to persist local updateValue="));
                                return obj3;
                            }
                            StringBuilder sbU3 = w.u("Released is_in_memory claims after backup remote=", str, i12, i13, " releasedCount=");
                            sbU3.append(i11);
                            iLogger5.d("SwiggylyticsCore", sbU3.toString());
                        }
                        return new Object();
                    }
                }, BoundedSchedulers.a()).subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.r
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj3) {
                        int i7 = i2;
                        in.swiggy.android.widget.multisizemxn.item.e eVar2 = eVar;
                        SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                        switch (i7) {
                            case 0:
                                swiggylyticsCore2.getClass();
                                eVar2.run();
                                break;
                            default:
                                Throwable th = (Throwable) obj3;
                                ILogger iLogger5 = swiggylyticsCore2.b;
                                iLogger5.e("SwiggylyticsCore", "Failed post-backup cleanup (old-events delete / is_in_memory release): " + th.getMessage());
                                iLogger5.b(th);
                                eVar2.run();
                                break;
                        }
                    }
                }, new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.r
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj3) {
                        int i7 = i3;
                        in.swiggy.android.widget.multisizemxn.item.e eVar2 = eVar;
                        SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                        switch (i7) {
                            case 0:
                                swiggylyticsCore2.getClass();
                                eVar2.run();
                                break;
                            default:
                                Throwable th = (Throwable) obj3;
                                ILogger iLogger5 = swiggylyticsCore2.b;
                                iLogger5.e("SwiggylyticsCore", "Failed post-backup cleanup (old-events delete / is_in_memory release): " + th.getMessage());
                                iLogger5.b(th);
                                eVar2.run();
                                break;
                        }
                    }
                });
            } else {
                if (swiggylyticsConfigManagerProvider != 0) {
                    iD = swiggylyticsConfigManagerProvider.e().d();
                } else {
                    iD = 15;
                }
                final int i7 = iD;
                final long jA3 = EventTimestampUtils.a(i7);
                RxSwiggylytics.a(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.q
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        NonConfigEventStorage nonConfigEventStorage;
                        EventStorage eventStorage;
                        SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider3;
                        String str;
                        Object obj3;
                        boolean zI;
                        String str2;
                        boolean zK;
                        io.reactivex.j jVarZip;
                        q qVar = this;
                        SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                        SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider4 = swiggylyticsCore2.q;
                        EventRouterWrapper eventRouterWrapper3 = swiggylyticsCore2.p;
                        IEventStorage nonConfigEventStorage2 = swiggylyticsCore2.f85506f;
                        IEventStorage eventStorage2 = swiggylyticsCore2.f85505e;
                        ILogger iLogger5 = swiggylyticsCore2.b;
                        int i8 = 0;
                        if (z) {
                            long j2 = jA3;
                            obj3 = null;
                            int i9 = i7;
                            if (j2 > 0) {
                                eventStorage2.getClass();
                                swiggylyticsConfigManagerProvider3 = swiggylyticsConfigManagerProvider4;
                                Integer num = (Integer) io.reactivex.j.fromCallable(new Callable(eventStorage2, j2, i8) { // from class: in.swiggy.swiggylytics.core.impl.g

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85538a;
                                    public final /* synthetic */ long b;

                                    {
                                        this.f85538a = i8;
                                        this.b = j2;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        List<EventTable> listL;
                                        List<EventTable> listL2;
                                        int i10 = this.f85538a;
                                        int i11 = 0;
                                        long j3 = this.b;
                                        switch (i10) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                if (j3 <= 0 || (listL = EventStorage.f85499c.x().l()) == null || listL.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList9 = new ArrayList();
                                                for (EventTable eventTable : listL) {
                                                    long jB = EventTimestampUtils.b(eventTable.f85663d);
                                                    if (jB > 0 && jB < j3) {
                                                        arrayList9.add(Integer.valueOf(eventTable.f85661a));
                                                    }
                                                }
                                                if (!arrayList9.isEmpty()) {
                                                    int iG2 = 0;
                                                    while (i11 < arrayList9.size()) {
                                                        int i12 = i11 + 500;
                                                        iG2 += EventStorage.f85499c.x().g(arrayList9.subList(i11, Math.min(i12, arrayList9.size())));
                                                        i11 = i12;
                                                    }
                                                    i11 = iG2;
                                                }
                                                return Integer.valueOf(i11);
                                            default:
                                                MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                                                if (j3 <= 0 || (listL2 = NonConfigEventStorage.f85501c.x().l()) == null || listL2.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList10 = new ArrayList();
                                                for (EventTable eventTable2 : listL2) {
                                                    long jB2 = EventTimestampUtils.b(eventTable2.f85663d);
                                                    if (jB2 > 0 && jB2 < j3) {
                                                        arrayList10.add(Integer.valueOf(eventTable2.f85661a));
                                                    }
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    int iG3 = 0;
                                                    while (i11 < arrayList10.size()) {
                                                        int i13 = i11 + 500;
                                                        iG3 += NonConfigEventStorage.f85501c.x().g(arrayList10.subList(i11, Math.min(i13, arrayList10.size())));
                                                        i11 = i13;
                                                    }
                                                    i11 = iG3;
                                                }
                                                return Integer.valueOf(i11);
                                        }
                                    }
                                }).subscribeOn(BoundedSchedulers.a()).blockingFirst(0);
                                int iIntValue2 = num.intValue();
                                nonConfigEventStorage2.getClass();
                                eventStorage = eventStorage2;
                                str2 = " previousLocal=";
                                Integer num2 = (Integer) io.reactivex.j.fromCallable(new Callable(nonConfigEventStorage2, j2, 1) { // from class: in.swiggy.swiggylytics.core.impl.g

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85538a;
                                    public final /* synthetic */ long b;

                                    {
                                        this.f85538a = i8;
                                        this.b = j2;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        List<EventTable> listL;
                                        List<EventTable> listL2;
                                        int i10 = this.f85538a;
                                        int i11 = 0;
                                        long j3 = this.b;
                                        switch (i10) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                if (j3 <= 0 || (listL = EventStorage.f85499c.x().l()) == null || listL.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList9 = new ArrayList();
                                                for (EventTable eventTable : listL) {
                                                    long jB = EventTimestampUtils.b(eventTable.f85663d);
                                                    if (jB > 0 && jB < j3) {
                                                        arrayList9.add(Integer.valueOf(eventTable.f85661a));
                                                    }
                                                }
                                                if (!arrayList9.isEmpty()) {
                                                    int iG2 = 0;
                                                    while (i11 < arrayList9.size()) {
                                                        int i12 = i11 + 500;
                                                        iG2 += EventStorage.f85499c.x().g(arrayList9.subList(i11, Math.min(i12, arrayList9.size())));
                                                        i11 = i12;
                                                    }
                                                    i11 = iG2;
                                                }
                                                return Integer.valueOf(i11);
                                            default:
                                                MetaStore metaStore2 = NonConfigEventStorage.f85500a;
                                                if (j3 <= 0 || (listL2 = NonConfigEventStorage.f85501c.x().l()) == null || listL2.isEmpty()) {
                                                    return 0;
                                                }
                                                ArrayList arrayList10 = new ArrayList();
                                                for (EventTable eventTable2 : listL2) {
                                                    long jB2 = EventTimestampUtils.b(eventTable2.f85663d);
                                                    if (jB2 > 0 && jB2 < j3) {
                                                        arrayList10.add(Integer.valueOf(eventTable2.f85661a));
                                                    }
                                                }
                                                if (!arrayList10.isEmpty()) {
                                                    int iG3 = 0;
                                                    while (i11 < arrayList10.size()) {
                                                        int i13 = i11 + 500;
                                                        iG3 += NonConfigEventStorage.f85501c.x().g(arrayList10.subList(i11, Math.min(i13, arrayList10.size())));
                                                        i11 = i13;
                                                    }
                                                    i11 = iG3;
                                                }
                                                return Integer.valueOf(i11);
                                        }
                                    }
                                }).subscribeOn(BoundedSchedulers.a()).blockingFirst(0);
                                int iIntValue3 = num2.intValue();
                                nonConfigEventStorage = nonConfigEventStorage2;
                                Set set = eventRouterWrapper3.f85434a;
                                if (set.isEmpty()) {
                                    jVarZip = io.reactivex.j.just(0);
                                    jVarZip.getClass();
                                } else {
                                    Set set2 = set;
                                    ArrayList arrayList9 = new ArrayList(kotlin.collections.b0.q(set2, 10));
                                    Iterator it2 = set2.iterator();
                                    while (it2.hasNext()) {
                                        arrayList9.add(((EventHandler) it2.next()).j().h(j2));
                                    }
                                    jVarZip = io.reactivex.j.zip(arrayList9, new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.dls.do_component_kit.offerwidget.v1.b(13), 18));
                                    jVarZip.getClass();
                                }
                                Integer num3 = (Integer) jVarZip.blockingFirst(0);
                                int iIntValue4 = num3.intValue();
                                int i10 = iIntValue2 + iIntValue3 + iIntValue4;
                                if (i10 > 0) {
                                    StringBuilder sb = new StringBuilder("Deleted old-timestamp events after backup ageDays=");
                                    sb.append(i9);
                                    sb.append(" cutoff=");
                                    sb.append(j2);
                                    androidx.compose.ui.unit.a.r(iIntValue2, iIntValue3, " eventStorage=", " nonConfig=", sb);
                                    sb.append(" common=");
                                    sb.append(iIntValue4);
                                    iLogger5.d("SwiggylyticsCore", sb.toString());
                                    HashMap map = new HashMap();
                                    map.put("deleted_count", Integer.valueOf(i10));
                                    map.put("event_storage_deleted_count", num);
                                    map.put("non_config_storage_deleted_count", num2);
                                    a1.t(i9, num3, "common_storage_deleted_count", "max_persist_event_age_days", map);
                                    map.put("cutoff_timestamp_ms", Long.valueOf(j2));
                                    swiggylyticsCore2 = swiggylyticsCore2;
                                    swiggylyticsCore2.f("swiggylytics_old_timestamp_events_deleted", map);
                                } else {
                                    swiggylyticsCore2 = swiggylyticsCore2;
                                }
                            } else {
                                eventRouterWrapper3 = eventRouterWrapper3;
                                nonConfigEventStorage = nonConfigEventStorage2;
                                eventStorage = eventStorage2;
                                swiggylyticsConfigManagerProvider3 = swiggylyticsConfigManagerProvider4;
                                str2 = " previousLocal=";
                            }
                            qVar = this;
                            int i11 = iO;
                            if (swiggylyticsConfigManagerProvider3 != null) {
                                try {
                                    zK = swiggylyticsConfigManagerProvider3.e().k(i11);
                                } catch (Exception e6) {
                                    iLogger5.e("SwiggylyticsCore", "Failed to persist local oldEventsDeleteUpdateValue: " + e6.getMessage());
                                    zK = false;
                                }
                            } else {
                                zK = false;
                            }
                            if (!zK) {
                                defpackage.e.f(androidx.camera.camera2.internal.l.i(i11, "Deleted old-timestamp events but failed to persist local updateValue="));
                                return null;
                            }
                            str = str2;
                            StringBuilder sbU = w.u("Old-timestamp event delete pass completed remote=", str, i11, iL, " ageDays=");
                            sbU.append(i9);
                            sbU.append(" cutoffTimestampMs=");
                            sbU.append(j2);
                            iLogger5.d("SwiggylyticsCore", sbU.toString());
                        } else {
                            eventRouterWrapper3 = eventRouterWrapper3;
                            nonConfigEventStorage = nonConfigEventStorage2;
                            eventStorage = eventStorage2;
                            swiggylyticsConfigManagerProvider3 = swiggylyticsConfigManagerProvider4;
                            str = " previousLocal=";
                            obj3 = null;
                        }
                        if (z2) {
                            SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE = swiggylyticsCore2.e();
                            eventStorage.getClass();
                            int iA = EventStorage.f85499c.x().a();
                            nonConfigEventStorage.getClass();
                            int iA2 = NonConfigEventStorage.f85501c.x().a();
                            int iC = eventRouterWrapper3.c();
                            int i12 = iA + iA2 + iC;
                            SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE2 = swiggylyticsCore2.e();
                            if (i12 > 0) {
                                StringBuilder sbU2 = w.u("Flipped is_in_memory claims to re-sync after backup eventStorage=", " nonConfig=", iA, iA2, " common=");
                                sbU2.append(iC);
                                iLogger5.d("SwiggylyticsCore", sbU2.toString());
                            }
                            int i13 = iIntValue;
                            int i14 = iG;
                            swiggylyticsCore2.j(i12, iA, iA2, iC, dbCountSnapshotE, dbCountSnapshotE2, i13, i14);
                            if (swiggylyticsConfigManagerProvider3 != null) {
                                try {
                                    zI = swiggylyticsConfigManagerProvider3.e().i(i13);
                                } catch (Exception e7) {
                                    iLogger5.e("SwiggylyticsCore", "Failed to persist local inMemoryClaimsUpdateValue: " + e7.getMessage());
                                    zI = false;
                                }
                            } else {
                                zI = false;
                            }
                            if (!zI) {
                                defpackage.e.f(androidx.camera.camera2.internal.l.i(i13, "Released is_in_memory claims but failed to persist local updateValue="));
                                return obj3;
                            }
                            StringBuilder sbU3 = w.u("Released is_in_memory claims after backup remote=", str, i13, i14, " releasedCount=");
                            sbU3.append(i12);
                            iLogger5.d("SwiggylyticsCore", sbU3.toString());
                        }
                        return new Object();
                    }
                }, BoundedSchedulers.a()).subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.r
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj3) {
                        int i8 = i2;
                        in.swiggy.android.widget.multisizemxn.item.e eVar2 = eVar;
                        SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                        switch (i8) {
                            case 0:
                                swiggylyticsCore2.getClass();
                                eVar2.run();
                                break;
                            default:
                                Throwable th = (Throwable) obj3;
                                ILogger iLogger5 = swiggylyticsCore2.b;
                                iLogger5.e("SwiggylyticsCore", "Failed post-backup cleanup (old-events delete / is_in_memory release): " + th.getMessage());
                                iLogger5.b(th);
                                eVar2.run();
                                break;
                        }
                    }
                }, new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.r
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj3) {
                        int i8 = i3;
                        in.swiggy.android.widget.multisizemxn.item.e eVar2 = eVar;
                        SwiggylyticsCore swiggylyticsCore2 = swiggylyticsCore;
                        switch (i8) {
                            case 0:
                                swiggylyticsCore2.getClass();
                                eVar2.run();
                                break;
                            default:
                                Throwable th = (Throwable) obj3;
                                ILogger iLogger5 = swiggylyticsCore2.b;
                                iLogger5.e("SwiggylyticsCore", "Failed post-backup cleanup (old-events delete / is_in_memory release): " + th.getMessage());
                                iLogger5.b(th);
                                eVar2.run();
                                break;
                        }
                    }
                });
            }
            swiggylyticsCore.b.d("SwiggylyticsCore", "Backedup events --- ");
            return;
        }
    }

    @Override // in.swiggy.swiggylytics.core.utils.AppResume.ForegroundListener
    public final void b() {
        this.b.n();
    }

    public final EventType c(Event event) {
        return this.b.f85502a.a(event);
    }

    public final boolean d(Event event) {
        List<BasicEvent> list;
        ConfigManager configManager = this.b.f85502a;
        if (configManager.f85446a) {
            if (configManager.c()) {
                if (event.f85621g != null) {
                    event.f85620f = Boolean.TRUE;
                    event.c();
                    return true;
                }
                Config config = configManager.b;
                if (config.b.b != null) {
                    AdsEventMissingFromDefaultConfigUseCase adsEventMissingFromDefaultConfigUseCase = configManager.w;
                    adsEventMissingFromDefaultConfigUseCase.getClass();
                    Object obj = event.d().get("on");
                    String str = obj instanceof String ? (String) obj : null;
                    if (str != null && x.p(str, "-ad", false)) {
                        Config.ConfigData configData = config.b;
                        if (configData != null && (list = configData.b) != null && list.size() != adsEventMissingFromDefaultConfigUseCase.b) {
                            adsEventMissingFromDefaultConfigUseCase.a(config);
                        }
                        if (!adsEventMissingFromDefaultConfigUseCase.f85685a.contains(event.f()) && !AdsEventMissingFromDefaultConfigUseCase.f85684d.contains(str)) {
                            HashMap map = new HashMap();
                            map.put("event_identifier", event.f());
                            map.put("on", str);
                            map.put("e", event.toString());
                            ISwiggylyticsNewRelicUtil iSwiggylyticsNewRelicUtil = adsEventMissingFromDefaultConfigUseCase.f85686c;
                            if (iSwiggylyticsNewRelicUtil != null) {
                                iSwiggylyticsNewRelicUtil.b("ads_event_missing_default_config", map);
                            }
                        }
                    }
                    for (BasicEvent basicEvent : configManager.b.b.b) {
                        HashMap map2 = configManager.f85447c;
                        String strB = basicEvent.b();
                        EventType eventType = EventType.RealTime;
                        map2.put(strB, eventType);
                        if (basicEvent.a(event)) {
                            event.f85621g = eventType;
                            event.f85620f = Boolean.TRUE;
                            event.c();
                            return true;
                        }
                    }
                }
                EventType eventType2 = event.f85621g;
                if (eventType2 != EventType.Batched && eventType2 != EventType.RealTime) {
                    event.f85621g = EventType.NonConfig;
                }
                event.f85620f = Boolean.TRUE;
                event.c();
                return true;
            }
        } else if (configManager.c()) {
            Boolean bool = event.f85620f;
            if (bool != null) {
                return bool.booleanValue();
            }
            if (configManager.f85447c.containsKey(event.f())) {
                EventType eventType3 = (EventType) configManager.f85447c.get(event.f());
                event.f85621g = eventType3;
                if (eventType3 == EventType.Dropped) {
                    event.f85620f = Boolean.FALSE;
                    return false;
                }
                if (eventType3 == EventType.Batched && configManager.c() && configManager.s == 1) {
                    event.f85620f = Boolean.FALSE;
                    return false;
                }
                event.f85620f = Boolean.TRUE;
                event.c();
                return true;
            }
            List<BasicEvent> list2 = configManager.b.b.b;
            if (list2 != null) {
                for (BasicEvent basicEvent2 : list2) {
                    HashMap map3 = configManager.f85447c;
                    String strB2 = basicEvent2.b();
                    EventType eventType4 = EventType.RealTime;
                    map3.put(strB2, eventType4);
                    if (basicEvent2.a(event)) {
                        event.f85621g = eventType4;
                        event.f85620f = Boolean.TRUE;
                        event.c();
                        return true;
                    }
                }
            }
            List<BasicEvent> list3 = configManager.b.b.f85632c;
            if (list3 != null) {
                for (BasicEvent basicEvent3 : list3) {
                    HashMap map4 = configManager.f85447c;
                    String strB3 = basicEvent3.b();
                    EventType eventType5 = EventType.Dropped;
                    map4.put(strB3, eventType5);
                    if (basicEvent3.a(event)) {
                        event.f85621g = eventType5;
                        event.f85620f = Boolean.FALSE;
                        return false;
                    }
                }
            }
            HashMap map5 = configManager.f85447c;
            String strF = event.f();
            EventType eventType6 = EventType.Batched;
            map5.put(strF, eventType6);
            if (configManager.c() && configManager.s == 1) {
                event.f85620f = Boolean.FALSE;
                return false;
            }
            event.f85621g = eventType6;
            event.f85620f = Boolean.TRUE;
            event.c();
            return true;
        }
        return false;
    }

    public final void f() {
        SwiggylyticsCore swiggylyticsCore = this.b;
        ConfigManager configManager = swiggylyticsCore.f85502a;
        int iL = configManager.l();
        int iN = swiggylyticsCore.o ? configManager.n() : 0;
        Set set = swiggylyticsCore.p.f85434a;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((EventHandler) it.next()).c()));
        }
        swiggylyticsCore.x(iL, iN, arrayList, false);
    }

    public final void g() {
        SwiggylyticsCore swiggylyticsCore = this.b;
        swiggylyticsCore.f85507g.getClass();
        EventManager eventManager = swiggylyticsCore.f85503c;
        LinkedBlockingDeque linkedBlockingDeque = eventManager.f85491k;
        IConfigManager iConfigManager = eventManager.f85482a;
        eventManager.n(linkedBlockingDeque, iConfigManager);
        eventManager.m(eventManager.f85490j, iConfigManager.g());
        eventManager.m(eventManager.f85492l, iConfigManager.h());
        for (EventHandler eventHandler : eventManager.z.f85434a) {
            eventHandler.m(eventHandler.f85421e, eventHandler.d());
        }
    }

    public final void h(Event event) {
        Message message = new Message();
        message.obj = event;
        Handler handler = this.f85398f;
        if (handler != null) {
            handler.sendMessage(message);
        } else {
            this.b.z(event);
        }
    }
}
