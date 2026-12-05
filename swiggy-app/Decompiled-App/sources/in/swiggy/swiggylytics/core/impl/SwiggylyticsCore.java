package in.swiggy.swiggylytics.core.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.compose.foundation.text.e0;
import androidx.compose.foundation.w;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.mvvm.viewmodels.y;
import in.swiggy.swiggylytics.Swiggylytics;
import in.swiggy.swiggylytics.core.eventHandler.EventHandler;
import in.swiggy.swiggylytics.core.eventHandler.EventRouterWrapper;
import in.swiggy.swiggylytics.core.interfaces.IConfigManager;
import in.swiggy.swiggylytics.core.interfaces.IDispatcher;
import in.swiggy.swiggylytics.core.interfaces.IEventManager;
import in.swiggy.swiggylytics.core.interfaces.IEventStorage;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsCore;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsInstrumentationEventSender;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsNewRelicUtil;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsInstrumentationEventProvider;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsNewRelicProvider;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataReporter;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.MetaStore;
import in.swiggy.swiggylytics.core.metadata.NoOpDbEventMetadataTracker;
import in.swiggy.swiggylytics.core.metadata.RoomDbEventMetadataTracker;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.config.Config;
import in.swiggy.swiggylytics.core.models.config.NetworkConfig;
import in.swiggy.swiggylytics.core.store.AppDatabase;
import in.swiggy.swiggylytics.core.store.EventTable;
import in.swiggy.swiggylytics.core.store.NonConfigAppDatabase;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import in.swiggy.swiggylytics.core.utils.DailyEventCountSnapshot;
import in.swiggy.swiggylytics.core.utils.DailyEventCountStore;
import in.swiggy.swiggylytics.core.utils.DailyEventPipeline;
import in.swiggy.swiggylytics.core.utils.NetworkStateUtils;
import in.swiggy.swiggylytics.core.utils.NonConfigEventTransformer;
import in.swiggy.swiggylytics.core.utils.OkHttpUtils;
import in.swiggy.swiggylytics.core.utils.PipelineCountSnapshot;
import in.swiggy.swiggylytics.core.utils.RxSwiggylytics;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
public class SwiggylyticsCore implements ISwiggylyticsCore {
    public static SwiggylyticsCore s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConfigManager f85502a;
    public final ILogger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EventManager f85503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Dispatcher f85504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EventStorage f85505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final NonConfigEventStorage f85506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConstraintManager f85507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WeakReference f85508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.disposables.a f85509i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public io.reactivex.j f85513m;
    public io.reactivex.j n;
    public final EventRouterWrapper p;
    public final SwiggylyticsConfigManagerProvider q;
    public final DbEventMetadataReporter r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.reactivex.disposables.a f85510j = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.reactivex.disposables.a f85511k = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f85512l = new AtomicBoolean(false);
    public boolean o = false;

    public static final class DbCountSnapshot {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f85523a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f85524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f85526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f85527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f85528g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f85529h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f85530i;
    }

    public SwiggylyticsCore(Context context, OkHttpClient okHttpClient, Config config, ILogger iLogger, boolean z, NetworkConfig networkConfig, Set set) {
        Context context2;
        boolean zN;
        DbEventMetadataTracker roomDbEventMetadataTracker;
        ILogger iLogger2;
        io.reactivex.disposables.a aVar;
        Iterator it;
        final int i2;
        this.f85509i = new io.reactivex.disposables.a();
        final int i3 = 0;
        this.q = null;
        this.f85508h = new WeakReference(context.getApplicationContext());
        this.b = iLogger;
        this.f85509i = new io.reactivex.disposables.a();
        if (ConfigManager.x == null) {
            ConfigManager.x = new ConfigManager(config, iLogger, context, z);
        }
        final ConfigManager configManager = ConfigManager.x;
        this.f85502a = configManager;
        if (ConstraintManager.f85459j == null) {
            final ConstraintManager constraintManager = new ConstraintManager();
            constraintManager.f85462c = -1;
            constraintManager.f85465f = false;
            constraintManager.f85466g = false;
            constraintManager.f85467h = false;
            constraintManager.f85468i = false;
            constraintManager.f85461a = context;
            constraintManager.b = new NetworkStateUtils();
            ConstraintManager.f85460k = configManager;
            constraintManager.f85463d = new BroadcastReceiver() { // from class: in.swiggy.swiggylytics.core.impl.ConstraintManager.1
                public AnonymousClass1() {
                }

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context3, Intent intent) {
                    try {
                        context3.unregisterReceiver(this);
                        int intExtra = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
                        int intExtra2 = intent.getIntExtra("scale", -1);
                        if (intExtra < 0 || intExtra2 <= 0) {
                            return;
                        }
                        ConstraintManager.this.f85462c = (intExtra * 100) / intExtra2;
                    } catch (Exception unused) {
                    }
                }
            };
            constraintManager.i();
            ConstraintManager.f85459j = constraintManager;
        }
        ConstraintManager constraintManager2 = ConstraintManager.f85459j;
        this.f85507g = constraintManager2;
        OkHttpClient okHttpClientA = okHttpClient == null ? OkHttpUtils.a(configManager, context) : okHttpClient.newBuilder().addInterceptor(new Interceptor() { // from class: in.swiggy.swiggylytics.core.utils.b
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) throws IOException {
                Request request = chain.request();
                Response responseBuild = chain.proceed(request).newBuilder().addHeader(Constants.Network.CONTENT_TYPE_HEADER, "application/json").build();
                IConfigManager iConfigManager = configManager;
                int iK = iConfigManager != null ? iConfigManager.k() : 2;
                int i4 = 0;
                while (!responseBuild.getIsSuccessful() && i4 < iK) {
                    i4++;
                    responseBuild = chain.proceed(request);
                }
                return responseBuild;
            }
        }).build();
        EventRouterWrapper eventRouterWrapper = new EventRouterWrapper(set);
        this.p = eventRouterWrapper;
        if (EventManager.A == null) {
            EventManager.A = new EventManager(configManager, constraintManager2, iLogger, eventRouterWrapper);
        }
        this.f85503c = EventManager.A;
        this.f85505e = EventStorage.b(context);
        this.f85506f = NonConfigEventStorage.b(context);
        if (Dispatcher.q == null) {
            context2 = context;
            Dispatcher.q = new Dispatcher(okHttpClientA, iLogger, configManager, context2, networkConfig);
        } else {
            context2 = context;
        }
        this.f85504d = Dispatcher.q;
        if (context2 instanceof SwiggylyticsConfigManagerProvider) {
            this.q = (SwiggylyticsConfigManagerProvider) context2.getApplicationContext();
        }
        Context applicationContext = context2.getApplicationContext();
        l lVar = new l(this, 12);
        DailyEventCountStore.Companion companion = DailyEventCountStore.f85699j;
        applicationContext.getClass();
        DailyEventCountStore.f85701l = lVar;
        if (DailyEventCountStore.f85700k == null) {
            synchronized (companion) {
                if (DailyEventCountStore.f85700k == null) {
                    SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("Swiggylytics_Prefs", 0);
                    sharedPreferences.getClass();
                    DailyEventCountStore.f85700k = new DailyEventCountStore(sharedPreferences);
                }
            }
        }
        Context applicationContext2 = context2.getApplicationContext();
        try {
            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = this.q;
            zN = swiggylyticsConfigManagerProvider != null ? swiggylyticsConfigManagerProvider.e().n() : false;
            while (true) {
                i2 = 3;
                if (!it.hasNext()) {
                    break;
                }
                EventHandler eventHandler = (EventHandler) it.next();
                aVar.b(eventHandler.f85418a.observeOn(io.reactivex.schedulers.f.f86927c).subscribe(new y(new in.swiggy.swiggylytics.core.eventHandler.e(eventHandler, i2), 19), new y(new w(iLogger2, 29), 20)));
            }
        } catch (Exception e2) {
            this.b.e("SwiggylyticsCore", "Failed to read isDbEventMetadataEnabled, defaulting to false: " + e2.getMessage());
        }
        ILogger iLogger3 = this.b;
        DbEventMetadataTracker.f85577a.getClass();
        applicationContext2.getClass();
        iLogger3.getClass();
        if (zN) {
            Context applicationContext3 = applicationContext2.getApplicationContext();
            applicationContext3.getClass();
            roomDbEventMetadataTracker = new RoomDbEventMetadataTracker(applicationContext3, iLogger3);
        } else {
            roomDbEventMetadataTracker = NoOpDbEventMetadataTracker.b;
        }
        DbEventMetadataTracker.Companion.b = roomDbEventMetadataTracker;
        if (zN) {
            this.r = new DbEventMetadataReporter(applicationContext2, this.b, System.currentTimeMillis());
        }
        final EventManager eventManager = this.f85503c;
        io.reactivex.j jVarObserveOn = eventManager.f85483c.hide().observeOn(BoundedSchedulers.a());
        io.reactivex.functions.b bVar = new io.reactivex.functions.b(this) { // from class: in.swiggy.swiggylytics.core.impl.p
            public final /* synthetic */ SwiggylyticsCore b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i3;
                IEventManager iEventManager = eventManager;
                SwiggylyticsCore swiggylyticsCore = this.b;
                Batch batch = (Batch) obj;
                switch (i4) {
                    case 0:
                        iEventManager.d(false);
                        Dispatcher dispatcher = swiggylyticsCore.f85504d;
                        dispatcher.getClass();
                        if (batch.f85615a.size() != 0) {
                            dispatcher.f85470a.d("Dispatcher", "Dispatching batch");
                            dispatcher.n = batch;
                            dispatcher.d(batch);
                            batch.c(true);
                            int[] iArr = new int[1];
                            boolean zF = dispatcher.f(batch.a(), iArr);
                            DbEventMetadataTracker.get().e(MetaStore.ANALYTICS, batch.f85615a, zF, iArr[0]);
                            if (zF) {
                                Dispatcher.e(batch, DailyEventPipeline.BATCHED);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher.f85475g.onNext(batch);
                            }
                            dispatcher.n = null;
                            batch.c(false);
                            dispatcher.f85478j.onNext(batch);
                            break;
                        }
                        break;
                    case 1:
                        iEventManager.c(false);
                        Dispatcher dispatcher2 = swiggylyticsCore.f85504d;
                        dispatcher2.getClass();
                        if (batch.f85615a.size() != 0) {
                            dispatcher2.f85470a.d("Dispatcher", "Dispatching batch");
                            dispatcher2.f85480l = batch;
                            dispatcher2.d(batch);
                            batch.c(true);
                            int[] iArr2 = new int[1];
                            boolean zF2 = dispatcher2.f(batch.a(), iArr2);
                            DbEventMetadataTracker.get().e(MetaStore.ANALYTICS, batch.f85615a, zF2, iArr2[0]);
                            if (zF2) {
                                Dispatcher.e(batch, DailyEventPipeline.REALTIME);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher2.f85474f.onNext(batch);
                            }
                            dispatcher2.f85480l = null;
                            batch.c(false);
                            dispatcher2.f85477i.onNext(batch);
                            break;
                        }
                        break;
                    default:
                        iEventManager.a(false);
                        Dispatcher dispatcher3 = swiggylyticsCore.f85504d;
                        dispatcher3.getClass();
                        ArrayList arrayList = batch.f85615a;
                        if (arrayList.size() != 0) {
                            dispatcher3.f85470a.d("Dispatcher", "Dispatching non-config batch");
                            dispatcher3.f85481m = batch;
                            dispatcher3.d(batch);
                            batch.c(true);
                            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider2 = dispatcher3.p;
                            String strH = swiggylyticsConfigManagerProvider2 == null ? "1.0.1" : swiggylyticsConfigManagerProvider2.e().h();
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                Event event = (Event) arrayList.get(i5);
                                Map mapD = event.d();
                                Map mapG = event.g();
                                mapD.getClass();
                                mapG.getClass();
                                strH.getClass();
                                LinkedHashMap linkedHashMapB = NonConfigEventTransformer.b(mapD);
                                mapG.put("name", "SwiggylyticsEvent");
                                mapG.put("schemaVersion", strH);
                                ((Event) arrayList.get(i5)).n(linkedHashMapB);
                                ((Event) arrayList.get(i5)).o(mapG);
                            }
                            int[] iArr3 = new int[1];
                            boolean zF3 = dispatcher3.f(batch.a(), iArr3);
                            DbEventMetadataTracker.get().e(MetaStore.NON_CONFIG, arrayList, zF3, iArr3[0]);
                            if (zF3) {
                                Dispatcher.e(batch, DailyEventPipeline.NON_CONFIG);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher3.f85476h.onNext(batch);
                            }
                            dispatcher3.f85481m = null;
                            batch.c(false);
                            dispatcher3.f85479k.onNext(batch);
                            break;
                        }
                        break;
                }
            }
        };
        iLogger2 = this.b;
        Objects.requireNonNull(iLogger2);
        final int i4 = 1;
        io.reactivex.disposables.b bVarSubscribe = jVarObserveOn.subscribe(bVar, new b(iLogger2, 1));
        io.reactivex.disposables.b bVarSubscribe2 = eventManager.f85484d.hide().observeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.functions.b(this) { // from class: in.swiggy.swiggylytics.core.impl.p
            public final /* synthetic */ SwiggylyticsCore b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i5 = i4;
                IEventManager iEventManager = eventManager;
                SwiggylyticsCore swiggylyticsCore = this.b;
                Batch batch = (Batch) obj;
                switch (i5) {
                    case 0:
                        iEventManager.d(false);
                        Dispatcher dispatcher = swiggylyticsCore.f85504d;
                        dispatcher.getClass();
                        if (batch.f85615a.size() != 0) {
                            dispatcher.f85470a.d("Dispatcher", "Dispatching batch");
                            dispatcher.n = batch;
                            dispatcher.d(batch);
                            batch.c(true);
                            int[] iArr = new int[1];
                            boolean zF = dispatcher.f(batch.a(), iArr);
                            DbEventMetadataTracker.get().e(MetaStore.ANALYTICS, batch.f85615a, zF, iArr[0]);
                            if (zF) {
                                Dispatcher.e(batch, DailyEventPipeline.BATCHED);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher.f85475g.onNext(batch);
                            }
                            dispatcher.n = null;
                            batch.c(false);
                            dispatcher.f85478j.onNext(batch);
                            break;
                        }
                        break;
                    case 1:
                        iEventManager.c(false);
                        Dispatcher dispatcher2 = swiggylyticsCore.f85504d;
                        dispatcher2.getClass();
                        if (batch.f85615a.size() != 0) {
                            dispatcher2.f85470a.d("Dispatcher", "Dispatching batch");
                            dispatcher2.f85480l = batch;
                            dispatcher2.d(batch);
                            batch.c(true);
                            int[] iArr2 = new int[1];
                            boolean zF2 = dispatcher2.f(batch.a(), iArr2);
                            DbEventMetadataTracker.get().e(MetaStore.ANALYTICS, batch.f85615a, zF2, iArr2[0]);
                            if (zF2) {
                                Dispatcher.e(batch, DailyEventPipeline.REALTIME);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher2.f85474f.onNext(batch);
                            }
                            dispatcher2.f85480l = null;
                            batch.c(false);
                            dispatcher2.f85477i.onNext(batch);
                            break;
                        }
                        break;
                    default:
                        iEventManager.a(false);
                        Dispatcher dispatcher3 = swiggylyticsCore.f85504d;
                        dispatcher3.getClass();
                        ArrayList arrayList = batch.f85615a;
                        if (arrayList.size() != 0) {
                            dispatcher3.f85470a.d("Dispatcher", "Dispatching non-config batch");
                            dispatcher3.f85481m = batch;
                            dispatcher3.d(batch);
                            batch.c(true);
                            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider2 = dispatcher3.p;
                            String strH = swiggylyticsConfigManagerProvider2 == null ? "1.0.1" : swiggylyticsConfigManagerProvider2.e().h();
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                Event event = (Event) arrayList.get(i6);
                                Map mapD = event.d();
                                Map mapG = event.g();
                                mapD.getClass();
                                mapG.getClass();
                                strH.getClass();
                                LinkedHashMap linkedHashMapB = NonConfigEventTransformer.b(mapD);
                                mapG.put("name", "SwiggylyticsEvent");
                                mapG.put("schemaVersion", strH);
                                ((Event) arrayList.get(i6)).n(linkedHashMapB);
                                ((Event) arrayList.get(i6)).o(mapG);
                            }
                            int[] iArr3 = new int[1];
                            boolean zF3 = dispatcher3.f(batch.a(), iArr3);
                            DbEventMetadataTracker.get().e(MetaStore.NON_CONFIG, arrayList, zF3, iArr3[0]);
                            if (zF3) {
                                Dispatcher.e(batch, DailyEventPipeline.NON_CONFIG);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher3.f85476h.onNext(batch);
                            }
                            dispatcher3.f85481m = null;
                            batch.c(false);
                            dispatcher3.f85479k.onNext(batch);
                            break;
                        }
                        break;
                }
            }
        }, new b(iLogger2, 1));
        final int i5 = 2;
        io.reactivex.disposables.b bVarSubscribe3 = eventManager.f85485e.hide().observeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.functions.b(this) { // from class: in.swiggy.swiggylytics.core.impl.p
            public final /* synthetic */ SwiggylyticsCore b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i6 = i5;
                IEventManager iEventManager = eventManager;
                SwiggylyticsCore swiggylyticsCore = this.b;
                Batch batch = (Batch) obj;
                switch (i6) {
                    case 0:
                        iEventManager.d(false);
                        Dispatcher dispatcher = swiggylyticsCore.f85504d;
                        dispatcher.getClass();
                        if (batch.f85615a.size() != 0) {
                            dispatcher.f85470a.d("Dispatcher", "Dispatching batch");
                            dispatcher.n = batch;
                            dispatcher.d(batch);
                            batch.c(true);
                            int[] iArr = new int[1];
                            boolean zF = dispatcher.f(batch.a(), iArr);
                            DbEventMetadataTracker.get().e(MetaStore.ANALYTICS, batch.f85615a, zF, iArr[0]);
                            if (zF) {
                                Dispatcher.e(batch, DailyEventPipeline.BATCHED);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher.f85475g.onNext(batch);
                            }
                            dispatcher.n = null;
                            batch.c(false);
                            dispatcher.f85478j.onNext(batch);
                            break;
                        }
                        break;
                    case 1:
                        iEventManager.c(false);
                        Dispatcher dispatcher2 = swiggylyticsCore.f85504d;
                        dispatcher2.getClass();
                        if (batch.f85615a.size() != 0) {
                            dispatcher2.f85470a.d("Dispatcher", "Dispatching batch");
                            dispatcher2.f85480l = batch;
                            dispatcher2.d(batch);
                            batch.c(true);
                            int[] iArr2 = new int[1];
                            boolean zF2 = dispatcher2.f(batch.a(), iArr2);
                            DbEventMetadataTracker.get().e(MetaStore.ANALYTICS, batch.f85615a, zF2, iArr2[0]);
                            if (zF2) {
                                Dispatcher.e(batch, DailyEventPipeline.REALTIME);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher2.f85474f.onNext(batch);
                            }
                            dispatcher2.f85480l = null;
                            batch.c(false);
                            dispatcher2.f85477i.onNext(batch);
                            break;
                        }
                        break;
                    default:
                        iEventManager.a(false);
                        Dispatcher dispatcher3 = swiggylyticsCore.f85504d;
                        dispatcher3.getClass();
                        ArrayList arrayList = batch.f85615a;
                        if (arrayList.size() != 0) {
                            dispatcher3.f85470a.d("Dispatcher", "Dispatching non-config batch");
                            dispatcher3.f85481m = batch;
                            dispatcher3.d(batch);
                            batch.c(true);
                            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider2 = dispatcher3.p;
                            String strH = swiggylyticsConfigManagerProvider2 == null ? "1.0.1" : swiggylyticsConfigManagerProvider2.e().h();
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                Event event = (Event) arrayList.get(i7);
                                Map mapD = event.d();
                                Map mapG = event.g();
                                mapD.getClass();
                                mapG.getClass();
                                strH.getClass();
                                LinkedHashMap linkedHashMapB = NonConfigEventTransformer.b(mapD);
                                mapG.put("name", "SwiggylyticsEvent");
                                mapG.put("schemaVersion", strH);
                                ((Event) arrayList.get(i7)).n(linkedHashMapB);
                                ((Event) arrayList.get(i7)).o(mapG);
                            }
                            int[] iArr3 = new int[1];
                            boolean zF3 = dispatcher3.f(batch.a(), iArr3);
                            DbEventMetadataTracker.get().e(MetaStore.NON_CONFIG, arrayList, zF3, iArr3[0]);
                            if (zF3) {
                                Dispatcher.e(batch, DailyEventPipeline.NON_CONFIG);
                                batch.b = true;
                            } else {
                                batch.b = false;
                                dispatcher3.f85476h.onNext(batch);
                            }
                            dispatcher3.f85481m = null;
                            batch.c(false);
                            dispatcher3.f85479k.onNext(batch);
                            break;
                        }
                        break;
                }
            }
        }, new b(iLogger2, 1));
        aVar = this.f85509i;
        aVar.b(bVarSubscribe2);
        aVar.b(bVarSubscribe);
        aVar.b(bVarSubscribe3);
        EventRouterWrapper eventRouterWrapper2 = this.p;
        eventRouterWrapper2.getClass();
        it = eventRouterWrapper2.f85434a.iterator();
        Dispatcher dispatcher = this.f85504d;
        io.reactivex.j jVarObserveOn2 = dispatcher.f85475g.hide().observeOn(BoundedSchedulers.a());
        l lVar2 = new l(this, 6);
        ILogger iLogger4 = this.b;
        Objects.requireNonNull(iLogger4);
        io.reactivex.disposables.b bVarSubscribe4 = jVarObserveOn2.subscribe(lVar2, new b(iLogger4, 1));
        io.reactivex.disposables.b bVarSubscribe5 = dispatcher.f85474f.hide().observeOn(BoundedSchedulers.a()).subscribe(new l(this, 7), new b(iLogger4, 1));
        io.reactivex.disposables.b bVarSubscribe6 = dispatcher.f85476h.hide().observeOn(BoundedSchedulers.a()).subscribe(new l(this, 8), new b(iLogger4, 1));
        io.reactivex.disposables.a aVar2 = this.f85509i;
        aVar2.b(bVarSubscribe4);
        aVar2.b(bVarSubscribe5);
        aVar2.b(bVarSubscribe6);
        EventRouterWrapper eventRouterWrapper3 = this.p;
        EventManager eventManager2 = this.f85503c;
        eventRouterWrapper3.getClass();
        eventManager2.getClass();
        for (EventHandler eventHandler2 : eventRouterWrapper3.f85434a) {
            io.reactivex.j jVarHide = eventHandler2.f85420d.hide();
            jVarHide.getClass();
            aVar2.b(jVarHide.observeOn(io.reactivex.schedulers.f.f86927c).subscribe(new y(new w(eventManager2, 28), 14), new y(new in.swiggy.swiggylytics.core.eventHandler.e(eventHandler2, i4), 15)));
        }
        m(this.f85504d);
        EventManager eventManager3 = this.f85503c;
        io.reactivex.j jVarObserveOn3 = eventManager3.f85486f.hide().observeOn(BoundedSchedulers.a());
        final EventStorage eventStorage = this.f85505e;
        Objects.requireNonNull(eventStorage);
        io.reactivex.functions.b bVar2 = new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.n
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i6 = i3;
                IEventStorage iEventStorage = eventStorage;
                switch (i6) {
                    case 0:
                        iEventStorage.g((Batch) obj);
                        break;
                    case 1:
                        iEventStorage.a((Event) obj);
                        break;
                    case 2:
                        iEventStorage.a((Event) obj);
                        break;
                    default:
                        iEventStorage.g((Batch) obj);
                        break;
                }
            }
        };
        ILogger iLogger5 = this.b;
        Objects.requireNonNull(iLogger5);
        io.reactivex.disposables.b bVarSubscribe7 = jVarObserveOn3.subscribe(bVar2, new b(iLogger5, 1));
        io.reactivex.disposables.b bVarSubscribe8 = eventManager3.f85487g.hide().observeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.n
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i6 = i4;
                IEventStorage iEventStorage = eventStorage;
                switch (i6) {
                    case 0:
                        iEventStorage.g((Batch) obj);
                        break;
                    case 1:
                        iEventStorage.a((Event) obj);
                        break;
                    case 2:
                        iEventStorage.a((Event) obj);
                        break;
                    default:
                        iEventStorage.g((Batch) obj);
                        break;
                }
            }
        }, new b(iLogger5, 1));
        io.reactivex.j jVarObserveOn4 = eventManager3.f85489i.hide().observeOn(BoundedSchedulers.a());
        final NonConfigEventStorage nonConfigEventStorage = this.f85506f;
        Objects.requireNonNull(nonConfigEventStorage);
        io.reactivex.disposables.b bVarSubscribe9 = jVarObserveOn4.subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.n
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i6 = i5;
                IEventStorage iEventStorage = nonConfigEventStorage;
                switch (i6) {
                    case 0:
                        iEventStorage.g((Batch) obj);
                        break;
                    case 1:
                        iEventStorage.a((Event) obj);
                        break;
                    case 2:
                        iEventStorage.a((Event) obj);
                        break;
                    default:
                        iEventStorage.g((Batch) obj);
                        break;
                }
            }
        }, new b(iLogger5, 1));
        io.reactivex.disposables.b bVarSubscribe10 = eventManager3.f85488h.hide().observeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.functions.b() { // from class: in.swiggy.swiggylytics.core.impl.n
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i6 = i2;
                IEventStorage iEventStorage = nonConfigEventStorage;
                switch (i6) {
                    case 0:
                        iEventStorage.g((Batch) obj);
                        break;
                    case 1:
                        iEventStorage.a((Event) obj);
                        break;
                    case 2:
                        iEventStorage.a((Event) obj);
                        break;
                    default:
                        iEventStorage.g((Batch) obj);
                        break;
                }
            }
        }, new b(iLogger5, 1));
        io.reactivex.disposables.a aVar3 = this.f85509i;
        aVar3.b(bVarSubscribe7);
        aVar3.b(bVarSubscribe8);
        aVar3.b(bVarSubscribe9);
        aVar3.b(bVarSubscribe10);
        EventRouterWrapper eventRouterWrapper4 = this.p;
        eventRouterWrapper4.getClass();
        for (EventHandler eventHandler3 : eventRouterWrapper4.f85434a) {
            io.reactivex.j jVarHide2 = eventHandler3.b.hide();
            jVarHide2.getClass();
            aVar3.b(jVarHide2.observeOn(io.reactivex.schedulers.f.f86927c).subscribe(new y(new in.swiggy.swiggylytics.core.eventHandler.e(eventHandler3, i3), 16), new y(new in.swiggy.swiggylytics.core.eventHandler.e(eventHandler3, i5), 17)));
        }
        if (l()) {
            if (this.f85512l.compareAndSet(false, true)) {
                RxSwiggylytics.a(new o(this, i4), BoundedSchedulers.a()).subscribe(new com.google.gson.internal.c(18), new l(this, 5));
            }
        } else {
            if (this.r == null) {
                return;
            }
            RxSwiggylytics.a(new o(this, i3), BoundedSchedulers.a()).subscribe(new com.google.gson.internal.c(18), new l(this, i2));
        }
    }

    public static void a(SwiggylyticsCore swiggylyticsCore, IEventStorage iEventStorage, ArrayList arrayList) {
        ILogger iLogger = swiggylyticsCore.b;
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            iEventStorage.f(arrayList);
            iLogger.d("SwiggylyticsCore", "Released stranded is_in_memory claims count=" + arrayList.size());
        } catch (Exception e2) {
            iLogger.e("SwiggylyticsCore", "Failed to release stranded is_in_memory claims: " + e2.getMessage());
            iLogger.b(e2);
        }
    }

    public static void q(HashMap map, DbCountSnapshot dbCountSnapshot, DbCountSnapshot dbCountSnapshot2) {
        map.put("swiggylytics_db_event_storage_count_before", Integer.valueOf(dbCountSnapshot.f85523a));
        map.put("swiggylytics_db_non_config_event_storage_count_before", Integer.valueOf(dbCountSnapshot.b));
        map.put("swiggylytics_db_common_event_storage_count_before", Integer.valueOf(dbCountSnapshot.f85524c));
        map.put("swiggylytics_db_event_storage_in_memory_count_before", Integer.valueOf(dbCountSnapshot.f85525d));
        map.put("swiggylytics_db_non_config_event_storage_in_memory_count_before", Integer.valueOf(dbCountSnapshot.f85526e));
        map.put("swiggylytics_db_common_event_storage_in_memory_count_before", Integer.valueOf(dbCountSnapshot.f85527f));
        map.put("swiggylytics_db_event_storage_count_after", Integer.valueOf(dbCountSnapshot2.f85523a));
        map.put("swiggylytics_db_non_config_event_storage_count_after", Integer.valueOf(dbCountSnapshot2.b));
        map.put("swiggylytics_db_common_event_storage_count_after", Integer.valueOf(dbCountSnapshot2.f85524c));
        map.put("swiggylytics_db_event_storage_in_memory_count_after", Integer.valueOf(dbCountSnapshot2.f85525d));
        map.put("swiggylytics_db_non_config_event_storage_in_memory_count_after", Integer.valueOf(dbCountSnapshot2.f85526e));
        map.put("swiggylytics_db_common_event_storage_in_memory_count_after", Integer.valueOf(dbCountSnapshot2.f85527f));
    }

    public static void r(HashMap map, DbCountSnapshot dbCountSnapshot) {
        map.put("swiggylytics_db_event_storage_count", Integer.valueOf(dbCountSnapshot.f85523a));
        map.put("swiggylytics_db_non_config_event_storage_count_v2", Integer.valueOf(dbCountSnapshot.b));
        map.put("swiggylytics_db_common_event_storage_count", Integer.valueOf(dbCountSnapshot.f85524c));
        map.put("swiggylytics_db_event_storage_in_memory_count", Integer.valueOf(dbCountSnapshot.f85525d));
        map.put("swiggylytics_db_non_config_event_storage_in_memory_count", Integer.valueOf(dbCountSnapshot.f85526e));
        map.put("swiggylytics_db_common_event_storage_in_memory_count", Integer.valueOf(dbCountSnapshot.f85527f));
        map.put("swiggylytics_db_duplicate_event_storage_count", Integer.valueOf(dbCountSnapshot.f85528g));
        map.put("swiggylytics_db_duplicate_non_config_event_storage_count", Integer.valueOf(dbCountSnapshot.f85529h));
        map.put("swiggylytics_db_duplicate_common_event_storage_count", Integer.valueOf(dbCountSnapshot.f85530i));
    }

    public static void s(HashMap map, PipelineCountSnapshot pipelineCountSnapshot, PipelineCountSnapshot pipelineCountSnapshot2) {
        map.put("events_received_count", Long.valueOf(pipelineCountSnapshot.getF85720a()));
        map.put("events_received_realtime_count", Long.valueOf(pipelineCountSnapshot.getB()));
        map.put("events_received_batched_count", Long.valueOf(pipelineCountSnapshot.getF85721c()));
        map.put("events_received_non_config_count", Long.valueOf(pipelineCountSnapshot.getF85722d()));
        map.put("events_received_high_priority_count", Long.valueOf(pipelineCountSnapshot.getF85723e()));
        map.put("events_network_success_count", Long.valueOf(pipelineCountSnapshot2.getF85720a()));
        map.put("events_network_success_realtime_count", Long.valueOf(pipelineCountSnapshot2.getB()));
        map.put("events_network_success_batched_count", Long.valueOf(pipelineCountSnapshot2.getF85721c()));
        map.put("events_network_success_non_config_count", Long.valueOf(pipelineCountSnapshot2.getF85722d()));
        map.put("events_network_success_high_priority_count", Long.valueOf(pipelineCountSnapshot2.getF85723e()));
    }

    public final void b(Batch batch) {
        int maxInMemory;
        boolean zK = k();
        EventManager eventManager = this.f85503c;
        ConfigManager configManager = this.f85502a;
        WeakReference weakReference = this.f85508h;
        if (zK && Swiggylytics.e((Context) weakReference.get()) && (maxInMemory = configManager.t.getMaxInMemory() - eventManager.f85492l.size()) > 0) {
            this.f85507g.f85467h = false;
            p(maxInMemory);
        }
        if (k() && !Swiggylytics.e((Context) weakReference.get()) && eventManager.f85492l.size() == 0 && batch.b) {
            p(configManager.n());
        }
    }

    public final void c(Batch batch) {
        int iE;
        boolean zK = k();
        EventManager eventManager = this.f85503c;
        ConfigManager configManager = this.f85502a;
        WeakReference weakReference = this.f85508h;
        if (zK && Swiggylytics.e((Context) weakReference.get()) && (iE = configManager.e() - eventManager.f85490j.size()) > 0) {
            this.f85507g.f85466g = false;
            o(iE, false, true);
        }
        if (k() && !Swiggylytics.e((Context) weakReference.get()) && eventManager.f85490j.size() == 0 && batch.b) {
            o(configManager.l(), false, true);
        }
    }

    public final void d(Batch batch) {
        int iF;
        boolean zK = k();
        EventManager eventManager = this.f85503c;
        ConfigManager configManager = this.f85502a;
        WeakReference weakReference = this.f85508h;
        if (zK && Swiggylytics.e((Context) weakReference.get()) && (iF = configManager.f() - eventManager.f85491k.size()) > 0) {
            this.f85507g.f85465f = false;
            o(iF, true, false);
        }
        if (k() && !Swiggylytics.e((Context) weakReference.get()) && eventManager.f85491k.size() == 0 && batch.b) {
            o(configManager.l(), true, false);
        }
    }

    public final DbCountSnapshot e() {
        DbCountSnapshot dbCountSnapshot = new DbCountSnapshot();
        EventStorage eventStorage = this.f85505e;
        eventStorage.getClass();
        dbCountSnapshot.f85523a = EventStorage.f85499c.x().k();
        NonConfigEventStorage nonConfigEventStorage = this.f85506f;
        nonConfigEventStorage.getClass();
        dbCountSnapshot.b = NonConfigEventStorage.f85501c.x().k();
        EventRouterWrapper eventRouterWrapper = this.p;
        Set set = eventRouterWrapper.f85434a;
        Set set2 = eventRouterWrapper.f85434a;
        Iterator it = set.iterator();
        int iJ = 0;
        int iL = 0;
        while (it.hasNext()) {
            iL += ((EventHandler) it.next()).j().l();
        }
        dbCountSnapshot.f85524c = iL;
        eventStorage.getClass();
        dbCountSnapshot.f85525d = EventStorage.f85499c.x().d();
        nonConfigEventStorage.getClass();
        dbCountSnapshot.f85526e = NonConfigEventStorage.f85501c.x().d();
        Iterator it2 = set2.iterator();
        int iD = 0;
        while (it2.hasNext()) {
            iD += ((EventHandler) it2.next()).j().d();
        }
        dbCountSnapshot.f85527f = iD;
        eventStorage.getClass();
        dbCountSnapshot.f85528g = EventStorage.f85499c.x().f();
        nonConfigEventStorage.getClass();
        dbCountSnapshot.f85529h = NonConfigEventStorage.f85501c.x().f();
        Iterator it3 = set2.iterator();
        while (it3.hasNext()) {
            iJ += ((EventHandler) it3.next()).j().j();
        }
        dbCountSnapshot.f85530i = iJ;
        return dbCountSnapshot;
    }

    public final boolean f(String str, HashMap map) {
        boolean z;
        ISwiggylyticsNewRelicUtil iSwiggylyticsNewRelicUtilG;
        WeakReference weakReference = this.f85508h;
        ILogger iLogger = this.b;
        boolean z2 = true;
        ISwiggylyticsInstrumentationEventSender iSwiggylyticsInstrumentationEventSenderF = null;
        boolean zF = false;
        try {
            if (k()) {
                Object obj = (Context) weakReference.get();
                iSwiggylyticsNewRelicUtilG = !(obj instanceof SwiggylyticsNewRelicProvider) ? null : ((SwiggylyticsNewRelicProvider) obj).g();
            }
            if (iSwiggylyticsNewRelicUtilG != null) {
                iSwiggylyticsNewRelicUtilG.b(str, map);
                z = true;
            } else {
                z = false;
            }
        } catch (Exception e2) {
            StringBuilder sbV = defpackage.w.v("Failed NR instrumentation for ", str, ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV.append(e2.getMessage());
            iLogger.e("SwiggylyticsCore", sbV.toString());
        }
        try {
            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = this.q;
            if (swiggylyticsConfigManagerProvider != null) {
                zF = swiggylyticsConfigManagerProvider.e().f();
            }
        } catch (Exception e3) {
            iLogger.e("SwiggylyticsCore", "Failed to read isClickstreamInstrumentationEnabled, defaulting to false: " + e3.getMessage());
        }
        if (!zF) {
            return z;
        }
        try {
            if (k()) {
                Object obj2 = (Context) weakReference.get();
                if (obj2 instanceof SwiggylyticsInstrumentationEventProvider) {
                    iSwiggylyticsInstrumentationEventSenderF = ((SwiggylyticsInstrumentationEventProvider) obj2).f();
                }
            }
            if (iSwiggylyticsInstrumentationEventSenderF != null) {
                iSwiggylyticsInstrumentationEventSenderF.a(str, map);
            } else {
                z2 = z;
            }
            return z2;
        } catch (Exception e4) {
            StringBuilder sbV2 = defpackage.w.v("Failed Swiggylytics instrumentation for ", str, ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV2.append(e4.getMessage());
            iLogger.e("SwiggylyticsCore", sbV2.toString());
            return z;
        }
    }

    public final int g() {
        try {
            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = this.q;
            if (swiggylyticsConfigManagerProvider != null) {
                return swiggylyticsConfigManagerProvider.e().m();
            }
            return 0;
        } catch (Exception e2) {
            this.b.e("SwiggylyticsCore", "Failed to read local inMemoryClaimsUpdateValue, defaulting to 0: " + e2.getMessage());
            return 0;
        }
    }

    public final Integer h() {
        try {
            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = this.q;
            if (swiggylyticsConfigManagerProvider != null) {
                return Integer.valueOf(swiggylyticsConfigManagerProvider.e().s());
            }
        } catch (Exception e2) {
            this.b.e("SwiggylyticsCore", "Failed to read remote inMemoryClaimsUpdateValue, skipping: " + e2.getMessage());
        }
        return 1;
    }

    public final void i(DbCountSnapshot dbCountSnapshot, DbCountSnapshot dbCountSnapshot2, int i2, int i3) {
        int i4 = i2 + i3;
        HashMap map = new HashMap();
        com.airbnb.lottie.compose.a.w(i4, map, "deleted_count", i2, "event_storage_deleted_count");
        com.airbnb.lottie.compose.a.w(i3, map, "non_config_storage_deleted_count", 0, "common_storage_deleted_count");
        q(map, dbCountSnapshot, dbCountSnapshot2);
        f("swiggylytics_extra_events_deleted", map);
        if (i4 > 0) {
            this.b.d("SwiggylyticsCore", defpackage.w.l("Deleted extra events on foreground eventStorage=", " nonConfig=", i2, i3, " common=0"));
        }
    }

    public final void j(int i2, int i3, int i4, int i5, DbCountSnapshot dbCountSnapshot, DbCountSnapshot dbCountSnapshot2, int i6, int i7) {
        HashMap map = new HashMap();
        com.airbnb.lottie.compose.a.w(i2, map, "released_count", i3, "event_storage_released_count");
        com.airbnb.lottie.compose.a.w(i4, map, "non_config_storage_released_count", i5, "common_storage_released_count");
        com.airbnb.lottie.compose.a.w(i6, map, "remote_update_value", i7, "local_update_value");
        q(map, dbCountSnapshot, dbCountSnapshot2);
        f("swiggylytics_in_memory_claims_released", map);
    }

    public final boolean k() {
        return this.f85508h.get() != null;
    }

    public final boolean l() {
        try {
            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = this.q;
            if (swiggylyticsConfigManagerProvider != null) {
                return swiggylyticsConfigManagerProvider.e().r();
            }
            return false;
        } catch (Exception e2) {
            this.b.e("SwiggylyticsCore", "Failed to read isStartupDbSnapshotAndClaimReleaseEnabled, defaulting to false: " + e2.getMessage());
            return false;
        }
    }

    public final void m(IDispatcher iDispatcher) {
        this.f85510j = new io.reactivex.disposables.a();
        io.reactivex.j jVarObserveOn = iDispatcher.a().observeOn(BoundedSchedulers.a());
        l lVar = new l(this, 2);
        ILogger iLogger = this.b;
        Objects.requireNonNull(iLogger);
        io.reactivex.disposables.b bVarSubscribe = jVarObserveOn.subscribe(lVar, new b(iLogger, 1));
        io.reactivex.disposables.b bVarSubscribe2 = iDispatcher.c().observeOn(BoundedSchedulers.a()).subscribe(new l(this, 0), new b(iLogger, 1));
        io.reactivex.disposables.b bVarSubscribe3 = iDispatcher.b().observeOn(BoundedSchedulers.a()).subscribe(new l(this, 1), new b(iLogger, 1));
        this.f85510j.b(bVarSubscribe);
        this.f85510j.b(bVarSubscribe2);
        this.f85510j.b(bVarSubscribe3);
        io.reactivex.disposables.a aVar = this.f85510j;
        m mVar = new m(this);
        EventRouterWrapper eventRouterWrapper = this.p;
        eventRouterWrapper.getClass();
        for (EventHandler eventHandler : eventRouterWrapper.f85434a) {
            in.swiggy.android.swiggylytics.eventHandlers.b bVarE = eventHandler.e();
            bVarE.getClass();
            io.reactivex.subjects.c cVar = new io.reactivex.subjects.c();
            bVarE.f85432c = cVar;
            io.reactivex.j jVarHide = cVar.hide();
            jVarHide.getClass();
            aVar.d(jVarHide.observeOn(io.reactivex.schedulers.f.f86927c).subscribe(new y(new e0(7, eventHandler, eventRouterWrapper, mVar), 18)));
        }
    }

    public final void n() {
        DailyEventCountSnapshot dailyEventCountSnapshotE;
        ILogger iLogger = this.b;
        try {
            DailyEventCountStore dailyEventCountStoreA = DailyEventCountStore.Companion.a();
            if (dailyEventCountStoreA != null && (dailyEventCountSnapshotE = dailyEventCountStoreA.e()) != null) {
                PipelineCountSnapshot b = dailyEventCountSnapshotE.getB();
                PipelineCountSnapshot f85698c = dailyEventCountSnapshotE.getF85698c();
                if (b.getF85720a() == 0 && f85698c.getF85720a() == 0) {
                    dailyEventCountStoreA.b();
                } else {
                    HashMap map = new HashMap();
                    s(map, b, f85698c);
                    map.put("counted_day", dailyEventCountSnapshotE.getF85697a());
                    map.put("timestamp_ms", Long.valueOf(System.currentTimeMillis()));
                    if (f("swiggylytics_daily_event_counts", map)) {
                        dailyEventCountStoreA.b();
                        iLogger.d("SwiggylyticsCore", "Emitted daily event counts for " + dailyEventCountSnapshotE.getF85697a() + " received=" + b.getF85720a() + " networkSuccess=" + f85698c.getF85720a());
                    }
                }
            }
        } catch (Exception e2) {
            iLogger.e("SwiggylyticsCore", "Failed daily event count instrumentation: " + e2.getMessage());
            iLogger.b(e2);
        }
        if (l()) {
            final int iU = u();
            final int iV = v();
            final boolean z = this.o;
            RxSwiggylytics.a(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.u
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    SwiggylyticsCore swiggylyticsCore = this.f85567a;
                    SwiggylyticsCore.DbCountSnapshot dbCountSnapshotE = swiggylyticsCore.e();
                    swiggylyticsCore.f85505e.getClass();
                    int iIntValue = 0;
                    int iIntValue2 = ((Integer) io.reactivex.j.fromCallable(new c(iU, 0)).subscribeOn(BoundedSchedulers.a()).blockingFirst(0)).intValue();
                    if (z) {
                        swiggylyticsCore.f85506f.getClass();
                        iIntValue = ((Integer) io.reactivex.j.fromCallable(new c(iV, 1)).subscribeOn(BoundedSchedulers.a()).blockingFirst(0)).intValue();
                    }
                    swiggylyticsCore.i(dbCountSnapshotE, swiggylyticsCore.e(), iIntValue2, iIntValue);
                    return new Object();
                }
            }, BoundedSchedulers.a()).subscribe(new l(this, 10), new l(this, 11));
        } else {
            int iU2 = u();
            this.f85505e.getClass();
            io.reactivex.j.fromCallable(new c(iU2, 0)).subscribeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.SwiggylyticsCore.4
                @Override // io.reactivex.n
                public final void onComplete() {
                }

                @Override // io.reactivex.n
                public final void onError(Throwable th) {
                }

                @Override // io.reactivex.n
                public final void onNext(Object obj) {
                    SwiggylyticsCore.this.w();
                }

                @Override // io.reactivex.n
                public final void onSubscribe(io.reactivex.disposables.b bVar) {
                }
            });
            y();
        }
        ConstraintManager constraintManager = this.f85507g;
        if (constraintManager.f85463d != null) {
            constraintManager.i();
        }
    }

    public final void o(final int i2, final boolean z, final boolean z2) {
        if (i2 == 0) {
            return;
        }
        final int i3 = 0;
        final EventStorage eventStorage = this.f85505e;
        if (z && z2) {
            if (i2 < 0) {
                ConfigManager configManager = this.f85502a;
                final int iF = configManager.f();
                final int iE = configManager.e();
                eventStorage.getClass();
                this.f85513m = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.j
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        AppDatabase appDatabase = EventStorage.f85499c;
                        Callable callable = new Callable(eventStorage, iF, iE) { // from class: in.swiggy.swiggylytics.core.impl.d

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final /* synthetic */ int f85535a;
                            public final /* synthetic */ int b;

                            {
                                this.f85535a = i;
                                this.b = i;
                            }

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                MetaStore metaStore = EventStorage.f85498a;
                                ArrayList arrayList = new ArrayList();
                                arrayList.addAll(EventStorage.f85499c.x().o(this.f85535a));
                                arrayList.addAll(EventStorage.f85499c.x().m(this.b));
                                EventStorage.d(arrayList, true);
                                return arrayList;
                            }
                        };
                        appDatabase.getClass();
                        return (List) appDatabase.u(new androidx.compose.foundation.relocation.b(callable, 17));
                    }
                }).subscribeOn(BoundedSchedulers.a());
            } else {
                eventStorage.getClass();
                this.f85513m = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.i
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i4 = i3;
                        int i5 = 17;
                        int i6 = i2;
                        EventStorage eventStorage2 = eventStorage;
                        switch (i4) {
                            case 0:
                                AppDatabase appDatabase = EventStorage.f85499c;
                                Callable callable = new Callable(eventStorage2, i6, 1) { // from class: in.swiggy.swiggylytics.core.impl.e

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85536a;
                                    public final /* synthetic */ int b;

                                    {
                                        this.f85536a = i;
                                        this.b = i6;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i7 = this.f85536a;
                                        int i8 = this.b;
                                        switch (i7) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.addAll(EventStorage.f85499c.x().m(i8));
                                                EventStorage.d(arrayList, true);
                                                return arrayList;
                                            case 1:
                                                MetaStore metaStore2 = EventStorage.f85498a;
                                                ArrayList arrayList2 = new ArrayList();
                                                arrayList2.addAll(EventStorage.f85499c.x().e(i8));
                                                EventStorage.d(arrayList2, true);
                                                return arrayList2;
                                            default:
                                                MetaStore metaStore3 = EventStorage.f85498a;
                                                ArrayList arrayList3 = new ArrayList();
                                                arrayList3.addAll(EventStorage.f85499c.x().o(i8));
                                                EventStorage.d(arrayList3, true);
                                                return arrayList3;
                                        }
                                    }
                                };
                                appDatabase.getClass();
                                return (List) appDatabase.u(new androidx.compose.foundation.relocation.b(callable, i5));
                            case 1:
                                AppDatabase appDatabase2 = EventStorage.f85499c;
                                Callable callable2 = new Callable(eventStorage2, i6, 2) { // from class: in.swiggy.swiggylytics.core.impl.e

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85536a;
                                    public final /* synthetic */ int b;

                                    {
                                        this.f85536a = i;
                                        this.b = i6;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i7 = this.f85536a;
                                        int i8 = this.b;
                                        switch (i7) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.addAll(EventStorage.f85499c.x().m(i8));
                                                EventStorage.d(arrayList, true);
                                                return arrayList;
                                            case 1:
                                                MetaStore metaStore2 = EventStorage.f85498a;
                                                ArrayList arrayList2 = new ArrayList();
                                                arrayList2.addAll(EventStorage.f85499c.x().e(i8));
                                                EventStorage.d(arrayList2, true);
                                                return arrayList2;
                                            default:
                                                MetaStore metaStore3 = EventStorage.f85498a;
                                                ArrayList arrayList3 = new ArrayList();
                                                arrayList3.addAll(EventStorage.f85499c.x().o(i8));
                                                EventStorage.d(arrayList3, true);
                                                return arrayList3;
                                        }
                                    }
                                };
                                appDatabase2.getClass();
                                return (List) appDatabase2.u(new androidx.compose.foundation.relocation.b(callable2, i5));
                            default:
                                AppDatabase appDatabase3 = EventStorage.f85499c;
                                Callable callable3 = new Callable(eventStorage2, i6, 0) { // from class: in.swiggy.swiggylytics.core.impl.e

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85536a;
                                    public final /* synthetic */ int b;

                                    {
                                        this.f85536a = i;
                                        this.b = i6;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i7 = this.f85536a;
                                        int i8 = this.b;
                                        switch (i7) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.addAll(EventStorage.f85499c.x().m(i8));
                                                EventStorage.d(arrayList, true);
                                                return arrayList;
                                            case 1:
                                                MetaStore metaStore2 = EventStorage.f85498a;
                                                ArrayList arrayList2 = new ArrayList();
                                                arrayList2.addAll(EventStorage.f85499c.x().e(i8));
                                                EventStorage.d(arrayList2, true);
                                                return arrayList2;
                                            default:
                                                MetaStore metaStore3 = EventStorage.f85498a;
                                                ArrayList arrayList3 = new ArrayList();
                                                arrayList3.addAll(EventStorage.f85499c.x().o(i8));
                                                EventStorage.d(arrayList3, true);
                                                return arrayList3;
                                        }
                                    }
                                };
                                appDatabase3.getClass();
                                return (List) appDatabase3.u(new androidx.compose.foundation.relocation.b(callable3, i5));
                        }
                    }
                }).subscribeOn(BoundedSchedulers.a());
            }
        } else if (z) {
            final int i4 = 1;
            if (i2 < 0) {
                eventStorage.getClass();
                this.f85513m = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.h
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i5 = i4;
                        int i6 = 17;
                        EventStorage eventStorage2 = eventStorage;
                        switch (i5) {
                            case 0:
                                AppDatabase appDatabase = EventStorage.f85499c;
                                in.juspay.airborne.ota.h hVar = new in.juspay.airborne.ota.h(eventStorage2, 2);
                                appDatabase.getClass();
                                return (List) appDatabase.u(new androidx.compose.foundation.relocation.b(hVar, i6));
                            default:
                                AppDatabase appDatabase2 = EventStorage.f85499c;
                                in.juspay.airborne.ota.h hVar2 = new in.juspay.airborne.ota.h(eventStorage2, 3);
                                appDatabase2.getClass();
                                return (List) appDatabase2.u(new androidx.compose.foundation.relocation.b(hVar2, i6));
                        }
                    }
                }).subscribeOn(BoundedSchedulers.a());
            } else {
                eventStorage.getClass();
                this.f85513m = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.i
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i5 = i4;
                        int i6 = 17;
                        int i7 = i2;
                        EventStorage eventStorage2 = eventStorage;
                        switch (i5) {
                            case 0:
                                AppDatabase appDatabase = EventStorage.f85499c;
                                Callable callable = new Callable(eventStorage2, i7, 1) { // from class: in.swiggy.swiggylytics.core.impl.e

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85536a;
                                    public final /* synthetic */ int b;

                                    {
                                        this.f85536a = i;
                                        this.b = i7;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i8 = this.f85536a;
                                        int i9 = this.b;
                                        switch (i8) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.addAll(EventStorage.f85499c.x().m(i9));
                                                EventStorage.d(arrayList, true);
                                                return arrayList;
                                            case 1:
                                                MetaStore metaStore2 = EventStorage.f85498a;
                                                ArrayList arrayList2 = new ArrayList();
                                                arrayList2.addAll(EventStorage.f85499c.x().e(i9));
                                                EventStorage.d(arrayList2, true);
                                                return arrayList2;
                                            default:
                                                MetaStore metaStore3 = EventStorage.f85498a;
                                                ArrayList arrayList3 = new ArrayList();
                                                arrayList3.addAll(EventStorage.f85499c.x().o(i9));
                                                EventStorage.d(arrayList3, true);
                                                return arrayList3;
                                        }
                                    }
                                };
                                appDatabase.getClass();
                                return (List) appDatabase.u(new androidx.compose.foundation.relocation.b(callable, i6));
                            case 1:
                                AppDatabase appDatabase2 = EventStorage.f85499c;
                                Callable callable2 = new Callable(eventStorage2, i7, 2) { // from class: in.swiggy.swiggylytics.core.impl.e

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85536a;
                                    public final /* synthetic */ int b;

                                    {
                                        this.f85536a = i;
                                        this.b = i7;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i8 = this.f85536a;
                                        int i9 = this.b;
                                        switch (i8) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.addAll(EventStorage.f85499c.x().m(i9));
                                                EventStorage.d(arrayList, true);
                                                return arrayList;
                                            case 1:
                                                MetaStore metaStore2 = EventStorage.f85498a;
                                                ArrayList arrayList2 = new ArrayList();
                                                arrayList2.addAll(EventStorage.f85499c.x().e(i9));
                                                EventStorage.d(arrayList2, true);
                                                return arrayList2;
                                            default:
                                                MetaStore metaStore3 = EventStorage.f85498a;
                                                ArrayList arrayList3 = new ArrayList();
                                                arrayList3.addAll(EventStorage.f85499c.x().o(i9));
                                                EventStorage.d(arrayList3, true);
                                                return arrayList3;
                                        }
                                    }
                                };
                                appDatabase2.getClass();
                                return (List) appDatabase2.u(new androidx.compose.foundation.relocation.b(callable2, i6));
                            default:
                                AppDatabase appDatabase3 = EventStorage.f85499c;
                                Callable callable3 = new Callable(eventStorage2, i7, 0) { // from class: in.swiggy.swiggylytics.core.impl.e

                                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                                    public final /* synthetic */ int f85536a;
                                    public final /* synthetic */ int b;

                                    {
                                        this.f85536a = i;
                                        this.b = i7;
                                    }

                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        int i8 = this.f85536a;
                                        int i9 = this.b;
                                        switch (i8) {
                                            case 0:
                                                MetaStore metaStore = EventStorage.f85498a;
                                                ArrayList arrayList = new ArrayList();
                                                arrayList.addAll(EventStorage.f85499c.x().m(i9));
                                                EventStorage.d(arrayList, true);
                                                return arrayList;
                                            case 1:
                                                MetaStore metaStore2 = EventStorage.f85498a;
                                                ArrayList arrayList2 = new ArrayList();
                                                arrayList2.addAll(EventStorage.f85499c.x().e(i9));
                                                EventStorage.d(arrayList2, true);
                                                return arrayList2;
                                            default:
                                                MetaStore metaStore3 = EventStorage.f85498a;
                                                ArrayList arrayList3 = new ArrayList();
                                                arrayList3.addAll(EventStorage.f85499c.x().o(i9));
                                                EventStorage.d(arrayList3, true);
                                                return arrayList3;
                                        }
                                    }
                                };
                                appDatabase3.getClass();
                                return (List) appDatabase3.u(new androidx.compose.foundation.relocation.b(callable3, i6));
                        }
                    }
                }).subscribeOn(BoundedSchedulers.a());
            }
        } else if (i2 < 0) {
            eventStorage.getClass();
            this.f85513m = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i5 = i3;
                    int i6 = 17;
                    EventStorage eventStorage2 = eventStorage;
                    switch (i5) {
                        case 0:
                            AppDatabase appDatabase = EventStorage.f85499c;
                            in.juspay.airborne.ota.h hVar = new in.juspay.airborne.ota.h(eventStorage2, 2);
                            appDatabase.getClass();
                            return (List) appDatabase.u(new androidx.compose.foundation.relocation.b(hVar, i6));
                        default:
                            AppDatabase appDatabase2 = EventStorage.f85499c;
                            in.juspay.airborne.ota.h hVar2 = new in.juspay.airborne.ota.h(eventStorage2, 3);
                            appDatabase2.getClass();
                            return (List) appDatabase2.u(new androidx.compose.foundation.relocation.b(hVar2, i6));
                    }
                }
            }).subscribeOn(BoundedSchedulers.a());
        } else {
            eventStorage.getClass();
            final int i5 = 2;
            this.f85513m = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.i
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i6 = i5;
                    int i7 = 17;
                    int i8 = i2;
                    EventStorage eventStorage2 = eventStorage;
                    switch (i6) {
                        case 0:
                            AppDatabase appDatabase = EventStorage.f85499c;
                            Callable callable = new Callable(eventStorage2, i8, 1) { // from class: in.swiggy.swiggylytics.core.impl.e

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f85536a;
                                public final /* synthetic */ int b;

                                {
                                    this.f85536a = i;
                                    this.b = i8;
                                }

                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    int i9 = this.f85536a;
                                    int i10 = this.b;
                                    switch (i9) {
                                        case 0:
                                            MetaStore metaStore = EventStorage.f85498a;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.addAll(EventStorage.f85499c.x().m(i10));
                                            EventStorage.d(arrayList, true);
                                            return arrayList;
                                        case 1:
                                            MetaStore metaStore2 = EventStorage.f85498a;
                                            ArrayList arrayList2 = new ArrayList();
                                            arrayList2.addAll(EventStorage.f85499c.x().e(i10));
                                            EventStorage.d(arrayList2, true);
                                            return arrayList2;
                                        default:
                                            MetaStore metaStore3 = EventStorage.f85498a;
                                            ArrayList arrayList3 = new ArrayList();
                                            arrayList3.addAll(EventStorage.f85499c.x().o(i10));
                                            EventStorage.d(arrayList3, true);
                                            return arrayList3;
                                    }
                                }
                            };
                            appDatabase.getClass();
                            return (List) appDatabase.u(new androidx.compose.foundation.relocation.b(callable, i7));
                        case 1:
                            AppDatabase appDatabase2 = EventStorage.f85499c;
                            Callable callable2 = new Callable(eventStorage2, i8, 2) { // from class: in.swiggy.swiggylytics.core.impl.e

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f85536a;
                                public final /* synthetic */ int b;

                                {
                                    this.f85536a = i;
                                    this.b = i8;
                                }

                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    int i9 = this.f85536a;
                                    int i10 = this.b;
                                    switch (i9) {
                                        case 0:
                                            MetaStore metaStore = EventStorage.f85498a;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.addAll(EventStorage.f85499c.x().m(i10));
                                            EventStorage.d(arrayList, true);
                                            return arrayList;
                                        case 1:
                                            MetaStore metaStore2 = EventStorage.f85498a;
                                            ArrayList arrayList2 = new ArrayList();
                                            arrayList2.addAll(EventStorage.f85499c.x().e(i10));
                                            EventStorage.d(arrayList2, true);
                                            return arrayList2;
                                        default:
                                            MetaStore metaStore3 = EventStorage.f85498a;
                                            ArrayList arrayList3 = new ArrayList();
                                            arrayList3.addAll(EventStorage.f85499c.x().o(i10));
                                            EventStorage.d(arrayList3, true);
                                            return arrayList3;
                                    }
                                }
                            };
                            appDatabase2.getClass();
                            return (List) appDatabase2.u(new androidx.compose.foundation.relocation.b(callable2, i7));
                        default:
                            AppDatabase appDatabase3 = EventStorage.f85499c;
                            Callable callable3 = new Callable(eventStorage2, i8, 0) { // from class: in.swiggy.swiggylytics.core.impl.e

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f85536a;
                                public final /* synthetic */ int b;

                                {
                                    this.f85536a = i;
                                    this.b = i8;
                                }

                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    int i9 = this.f85536a;
                                    int i10 = this.b;
                                    switch (i9) {
                                        case 0:
                                            MetaStore metaStore = EventStorage.f85498a;
                                            ArrayList arrayList = new ArrayList();
                                            arrayList.addAll(EventStorage.f85499c.x().m(i10));
                                            EventStorage.d(arrayList, true);
                                            return arrayList;
                                        case 1:
                                            MetaStore metaStore2 = EventStorage.f85498a;
                                            ArrayList arrayList2 = new ArrayList();
                                            arrayList2.addAll(EventStorage.f85499c.x().e(i10));
                                            EventStorage.d(arrayList2, true);
                                            return arrayList2;
                                        default:
                                            MetaStore metaStore3 = EventStorage.f85498a;
                                            ArrayList arrayList3 = new ArrayList();
                                            arrayList3.addAll(EventStorage.f85499c.x().o(i10));
                                            EventStorage.d(arrayList3, true);
                                            return arrayList3;
                                    }
                                }
                            };
                            appDatabase3.getClass();
                            return (List) appDatabase3.u(new androidx.compose.foundation.relocation.b(callable3, i7));
                    }
                }
            }).subscribeOn(BoundedSchedulers.a());
        }
        this.f85513m.subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.SwiggylyticsCore.7
            @Override // io.reactivex.n
            public final void onComplete() {
            }

            @Override // io.reactivex.n
            public final void onError(Throwable th) {
                ILogger iLogger = SwiggylyticsCore.this.b;
                iLogger.e("SwiggylyticsCore", "processEventsFromDB error: " + th.getMessage());
                iLogger.b(th);
            }

            @Override // io.reactivex.n
            public final void onNext(Object obj) {
                List<EventTable> list = (List) obj;
                SwiggylyticsCore swiggylyticsCore = SwiggylyticsCore.this;
                ILogger iLogger = swiggylyticsCore.b;
                if (list != null && !list.isEmpty()) {
                    iLogger.d("SwiggylyticsCore", "processEventsFromDB fromDB " + list.size());
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (EventTable eventTable : list) {
                        try {
                            arrayList.add(Event.b(eventTable, false));
                        } catch (Exception e2) {
                            iLogger.e("SwiggylyticsCore", "Failed to deserialize event uid=" + eventTable.f85661a + ", releasing claim: " + e2.getMessage());
                            arrayList2.add(eventTable);
                        }
                    }
                    try {
                        if (!arrayList.isEmpty()) {
                            swiggylyticsCore.f85503c.g(arrayList);
                        }
                    } catch (Exception e3) {
                        iLogger.e("SwiggylyticsCore", "Failed to queue events from DB, releasing claims: " + e3.getMessage());
                        for (EventTable eventTable2 : list) {
                            if (!arrayList2.contains(eventTable2)) {
                                arrayList2.add(eventTable2);
                            }
                        }
                    }
                    SwiggylyticsCore.a(swiggylyticsCore, swiggylyticsCore.f85505e, arrayList2);
                } else if (z && !z2 && swiggylyticsCore.k() && !Swiggylytics.e((Context) swiggylyticsCore.f85508h.get())) {
                    swiggylyticsCore.o(i2, false, true);
                }
                iLogger.d("SwiggylyticsCore", "processEventsFromDB Restored ---");
            }

            @Override // io.reactivex.n
            public final void onSubscribe(io.reactivex.disposables.b bVar) {
            }
        });
    }

    public final void p(final int i2) {
        if (i2 == 0) {
            return;
        }
        final NonConfigEventStorage nonConfigEventStorage = this.f85506f;
        if (i2 < 0) {
            ConfigManager configManager = this.f85502a;
            final int maxInMemory = configManager.t.getMaxInMemory();
            configManager.e();
            nonConfigEventStorage.getClass();
            final int i3 = 1;
            this.n = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.k
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i4 = i3;
                    int i5 = 17;
                    int i6 = maxInMemory;
                    NonConfigEventStorage nonConfigEventStorage2 = nonConfigEventStorage;
                    switch (i4) {
                        case 0:
                            NonConfigAppDatabase nonConfigAppDatabase = NonConfigEventStorage.f85501c;
                            c cVar = new c(nonConfigEventStorage2, i6, 3);
                            nonConfigAppDatabase.getClass();
                            return (List) nonConfigAppDatabase.u(new androidx.compose.foundation.relocation.b(cVar, i5));
                        default:
                            NonConfigAppDatabase nonConfigAppDatabase2 = NonConfigEventStorage.f85501c;
                            c cVar2 = new c(nonConfigEventStorage2, i6, 2);
                            nonConfigAppDatabase2.getClass();
                            return (List) nonConfigAppDatabase2.u(new androidx.compose.foundation.relocation.b(cVar2, i5));
                    }
                }
            }).subscribeOn(BoundedSchedulers.a());
        } else {
            nonConfigEventStorage.getClass();
            final int i4 = 0;
            this.n = io.reactivex.j.fromCallable(new Callable() { // from class: in.swiggy.swiggylytics.core.impl.k
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i5 = i4;
                    int i6 = 17;
                    int i7 = i2;
                    NonConfigEventStorage nonConfigEventStorage2 = nonConfigEventStorage;
                    switch (i5) {
                        case 0:
                            NonConfigAppDatabase nonConfigAppDatabase = NonConfigEventStorage.f85501c;
                            c cVar = new c(nonConfigEventStorage2, i7, 3);
                            nonConfigAppDatabase.getClass();
                            return (List) nonConfigAppDatabase.u(new androidx.compose.foundation.relocation.b(cVar, i6));
                        default:
                            NonConfigAppDatabase nonConfigAppDatabase2 = NonConfigEventStorage.f85501c;
                            c cVar2 = new c(nonConfigEventStorage2, i7, 2);
                            nonConfigAppDatabase2.getClass();
                            return (List) nonConfigAppDatabase2.u(new androidx.compose.foundation.relocation.b(cVar2, i6));
                    }
                }
            }).subscribeOn(BoundedSchedulers.a());
        }
        this.n.subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.SwiggylyticsCore.6
            @Override // io.reactivex.n
            public final void onComplete() {
            }

            @Override // io.reactivex.n
            public final void onError(Throwable th) {
                ILogger iLogger = SwiggylyticsCore.this.b;
                iLogger.e("SwiggylyticsCore", "processNonConfigEventsFromDB error: " + th.getMessage());
                iLogger.b(th);
            }

            @Override // io.reactivex.n
            public final void onNext(Object obj) {
                List<EventTable> list = (List) obj;
                if (list == null || list.isEmpty()) {
                    return;
                }
                SwiggylyticsCore swiggylyticsCore = SwiggylyticsCore.this;
                ILogger iLogger = swiggylyticsCore.b;
                iLogger.d("SwiggylyticsCore", "processEventsFromNonConfigDB fromDB " + list.size());
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (EventTable eventTable : list) {
                    try {
                        arrayList.add(Event.b(eventTable, true));
                    } catch (Exception e2) {
                        iLogger.e("SwiggylyticsCore", "Failed to deserialize non-config event uid=" + eventTable.f85661a + ", releasing claim: " + e2.getMessage());
                        arrayList2.add(eventTable);
                    }
                }
                try {
                    if (!arrayList.isEmpty()) {
                        swiggylyticsCore.f85503c.h(arrayList);
                    }
                } catch (Exception e3) {
                    iLogger.e("SwiggylyticsCore", "Failed to queue non-config events from DB, releasing claims: " + e3.getMessage());
                    for (EventTable eventTable2 : list) {
                        if (!arrayList2.contains(eventTable2)) {
                            arrayList2.add(eventTable2);
                        }
                    }
                }
                SwiggylyticsCore.a(swiggylyticsCore, swiggylyticsCore.f85506f, arrayList2);
            }

            @Override // io.reactivex.n
            public final void onSubscribe(io.reactivex.disposables.b bVar) {
            }
        });
    }

    public final void t() {
        DbEventMetadataReporter dbEventMetadataReporter = this.r;
        if (dbEventMetadataReporter == null) {
            return;
        }
        try {
            LinkedHashMap linkedHashMapA = dbEventMetadataReporter.a(System.currentTimeMillis(), k() && Swiggylytics.e((Context) this.f85508h.get()));
            if (linkedHashMapA != null) {
                f("swiggylytics_db_event_metadata_snapshot", linkedHashMapA);
            }
        } catch (Exception e2) {
            this.b.e("SwiggylyticsCore", "Failed DB event metadata snapshot: " + e2.getMessage());
        }
    }

    public final int u() {
        ConfigManager configManager = this.f85502a;
        int i2 = configManager.c() ? configManager.q : 2000;
        try {
            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = this.q;
            return swiggylyticsConfigManagerProvider != null ? swiggylyticsConfigManagerProvider.e().q() : i2;
        } catch (Exception e2) {
            this.b.e("SwiggylyticsCore", "Failed to read realTimeMaxPersistEventsLimit: " + e2.getMessage());
            return i2;
        }
    }

    public final int v() {
        ConfigManager configManager = this.f85502a;
        int i2 = configManager.c() ? configManager.q : 2000;
        try {
            SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = this.q;
            return swiggylyticsConfigManagerProvider != null ? swiggylyticsConfigManagerProvider.e().j() : i2;
        } catch (Exception e2) {
            this.b.e("SwiggylyticsCore", "Failed to read nonRealTimeMaxPersistEventsLimit: " + e2.getMessage());
            return i2;
        }
    }

    public final void w() {
        int i2 = this.o ? -1 : 0;
        Set<EventHandler> set = this.p.f85434a;
        ArrayList arrayList = new ArrayList(b0.q(set, 10));
        for (EventHandler eventHandler : set) {
            arrayList.add(-1);
        }
        x(-1, i2, arrayList, true);
    }

    public final void x(final int i2, final int i3, final ArrayList arrayList, final boolean z) {
        Callable callable = new Callable() { // from class: in.swiggy.swiggylytics.core.impl.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                SwiggylyticsCore swiggylyticsCore = this.f85563a;
                int i4 = i2;
                boolean z2 = z;
                int i5 = i3;
                ArrayList arrayList2 = arrayList;
                swiggylyticsCore.f85505e.getClass();
                RxSwiggylytics.a(new com.facebook.j(2), BoundedSchedulers.a()).subscribe();
                swiggylyticsCore.f85506f.getClass();
                RxSwiggylytics.a(new com.facebook.j(3), BoundedSchedulers.a()).subscribe();
                Iterator it = swiggylyticsCore.p.f85434a.iterator();
                while (it.hasNext()) {
                    ((EventHandler) it.next()).j().b();
                }
                Iterator it2 = swiggylyticsCore.p.f85434a.iterator();
                while (it2.hasNext()) {
                    ((EventHandler) it2.next()).l(true);
                }
                EventManager eventManager = swiggylyticsCore.f85503c;
                eventManager.n.d("EventManager", "reset dispatch flags");
                eventManager.s = true;
                eventManager.t = true;
                eventManager.u = true;
                Iterator it3 = eventManager.z.f85434a.iterator();
                while (it3.hasNext()) {
                    ((EventHandler) it3.next()).l(true);
                }
                swiggylyticsCore.b.d("SwiggylyticsCore", "restoreEvents Restoring ---");
                if (swiggylyticsCore.k() && Swiggylytics.e((Context) swiggylyticsCore.f85508h.get())) {
                    swiggylyticsCore.f85503c.l();
                }
                if (swiggylyticsCore.f85510j.b) {
                    swiggylyticsCore.m(swiggylyticsCore.f85504d);
                }
                swiggylyticsCore.o(i4, true, z2);
                swiggylyticsCore.p(i5);
                EventRouterWrapper eventRouterWrapper = swiggylyticsCore.p;
                eventRouterWrapper.getClass();
                int i6 = 0;
                for (Object obj : eventRouterWrapper.f85434a) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        a0.p();
                        throw null;
                    }
                    EventHandler eventHandler = (EventHandler) obj;
                    Integer num = (Integer) CollectionsKt.W(i6, arrayList2);
                    EventRouterWrapper.b(eventHandler, num != null ? num.intValue() : 0);
                    i6 = i7;
                }
                return new Object();
            }
        };
        io.reactivex.j.fromCallable(callable).delaySubscription(4L, TimeUnit.MILLISECONDS, BoundedSchedulers.a()).subscribe();
    }

    public final void y() {
        if (this.o) {
            if (l()) {
                RxSwiggylytics.a(new androidx.work.impl.utils.h(this, v(), 1), BoundedSchedulers.a()).subscribe(new l(this, 4), new l(this, 9));
                return;
            }
            int iV = v();
            this.f85506f.getClass();
            io.reactivex.j.fromCallable(new c(iV, 1)).subscribeOn(BoundedSchedulers.a()).subscribe(new io.reactivex.n() { // from class: in.swiggy.swiggylytics.core.impl.SwiggylyticsCore.5
                @Override // io.reactivex.n
                public final void onComplete() {
                }

                @Override // io.reactivex.n
                public final void onError(Throwable th) {
                }

                @Override // io.reactivex.n
                public final void onNext(Object obj) {
                    SwiggylyticsCore.this.w();
                }

                @Override // io.reactivex.n
                public final void onSubscribe(io.reactivex.disposables.b bVar) {
                }
            });
        }
    }

    public final void z(Event event) {
        DailyEventCountStore dailyEventCountStoreA = DailyEventCountStore.Companion.a();
        if (dailyEventCountStoreA != null) {
            DailyEventPipeline dailyEventPipelineFromEvent = DailyEventPipeline.fromEvent(event);
            if (dailyEventPipelineFromEvent == null && event != null && !Boolean.TRUE.equals(event.f85625k)) {
                dailyEventPipelineFromEvent = DailyEventPipeline.fromEventType(this.f85502a.a(event));
            }
            dailyEventCountStoreA.c(dailyEventPipelineFromEvent);
        }
        this.f85503c.e(event);
    }
}
