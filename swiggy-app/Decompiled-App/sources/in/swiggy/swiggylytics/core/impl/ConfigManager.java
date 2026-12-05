package in.swiggy.swiggylytics.core.impl;

import android.content.Context;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.mvvm.viewmodels.y;
import in.swiggy.swiggylytics.Swiggylytics;
import in.swiggy.swiggylytics.core.interfaces.IConfigManager;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.config.BasicEvent;
import in.swiggy.swiggylytics.core.models.config.Config;
import in.swiggy.swiggylytics.core.models.config.GlobalConfig;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import in.swiggy.swiggylytics.core.models.enums.NetworkType;
import in.swiggy.swiggylytics.core.models.nonConfig.NonConfigProperties;
import in.swiggy.swiggylytics.core.usecase.AdsEventMissingFromDefaultConfigUseCase;
import in.swiggy.swiggylytics.core.utils.NetworkStateUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ConfigManager implements IConfigManager {
    public static ConfigManager x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f85446a;
    public Config b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f85449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f85450f;
    public final Context u;
    public final NetworkStateUtils v;
    public final AdsEventMissingFromDefaultConfigUseCase w;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f85447c = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f85451g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f85452h = 15000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f85453i = 60000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f85454j = 30000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f85455k = 28800000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f85456l = 1800000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f85457m = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
    public long n = 10000;
    public int o = 100;
    public int p = 200;
    public int q = 2000;
    public int r = 5;
    public int s = 0;
    public NonConfigProperties t = new NonConfigProperties();

    /* JADX INFO: renamed from: in.swiggy.swiggylytics.core.impl.ConfigManager$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85458a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f85458a = iArr;
            try {
                iArr[NetworkType.EDGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85458a[NetworkType.THIRDGENERATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85458a[NetworkType.LTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85458a[NetworkType.WIFI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ConfigManager(Config config, final ILogger iLogger, Context context, boolean z) {
        final int i2 = 0;
        new HashMap();
        this.w = new AdsEventMissingFromDefaultConfigUseCase(context);
        p(config);
        this.b = config;
        this.u = context;
        this.f85446a = z;
        this.v = new NetworkStateUtils();
        io.reactivex.j jVarHide = Swiggylytics.f85392h.hide();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        final int i3 = 1;
        jVarHide.observeOn(sVar).subscribe(new io.reactivex.functions.b(this) { // from class: in.swiggy.swiggylytics.core.impl.a
            public final /* synthetic */ ConfigManager b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i3;
                ILogger iLogger2 = iLogger;
                ConfigManager configManager = this.b;
                switch (i4) {
                    case 0:
                        NonConfigProperties nonConfigProperties = (NonConfigProperties) obj;
                        iLogger2.d("ConfigManager", "received non-config change");
                        if (nonConfigProperties != null) {
                            configManager.t = nonConfigProperties;
                        }
                        break;
                    default:
                        Config config2 = (Config) obj;
                        iLogger2.d("ggggConfigManager", "received config change");
                        configManager.b = config2;
                        configManager.p(config2);
                        break;
                }
            }
        }, new y(iLogger, 13));
        Swiggylytics.f85393i.hide().observeOn(sVar).subscribe(new io.reactivex.functions.b(this) { // from class: in.swiggy.swiggylytics.core.impl.a
            public final /* synthetic */ ConfigManager b;

            {
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i2;
                ILogger iLogger2 = iLogger;
                ConfigManager configManager = this.b;
                switch (i4) {
                    case 0:
                        NonConfigProperties nonConfigProperties = (NonConfigProperties) obj;
                        iLogger2.d("ConfigManager", "received non-config change");
                        if (nonConfigProperties != null) {
                            configManager.t = nonConfigProperties;
                        }
                        break;
                    default:
                        Config config2 = (Config) obj;
                        iLogger2.d("ggggConfigManager", "received config change");
                        configManager.b = config2;
                        configManager.p(config2);
                        break;
                }
            }
        }, new y(iLogger, 13));
    }

    public static int q(int i2, int i3, int i4) {
        return (i2 < i3 || i2 > i4) ? i3 : i2;
    }

    public static long r(long j2, long j3, long j4) {
        return (j2 < j3 || j2 > j4) ? j3 : j2;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final EventType a(Event event) {
        if (!c()) {
            return null;
        }
        if (event.f85621g != null) {
            event.c();
            return event.f85621g;
        }
        String strF = event.f();
        HashMap map = this.f85447c;
        if (map.containsKey(strF)) {
            EventType eventType = (EventType) map.get(event.f());
            event.f85621g = eventType;
            event.c();
            return eventType;
        }
        List<BasicEvent> list = this.b.b.b;
        if (list != null) {
            Iterator<BasicEvent> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().a(event)) {
                    EventType eventType2 = EventType.RealTime;
                    event.f85621g = eventType2;
                    event.c();
                    return eventType2;
                }
            }
        }
        EventType eventType3 = EventType.NonConfig;
        event.f85621g = eventType3;
        event.c();
        return eventType3;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final long b() {
        if (c()) {
            return this.n;
        }
        return 10000L;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final boolean c() {
        Config config = this.b;
        return (config == null || config.b.f85631a == null) ? false : true;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final int d() {
        if (c()) {
            return this.f85452h;
        }
        return 15000;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final int e() {
        if (c()) {
            return this.p;
        }
        return 200;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final int f() {
        if (c()) {
            return this.o;
        }
        return 100;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final int g() {
        int iO = o(this.f85448d);
        if (c()) {
            return iO;
        }
        return 50;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final int h() {
        return o(this.t.getBatchSize());
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final long i() {
        return c() ? this.f85457m : UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final int j() {
        return this.t.getMaxInMemory();
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IConfigManager
    public final int k() {
        if (c()) {
            return this.f85451g;
        }
        return 0;
    }

    public final int l() {
        int iO = o(this.f85450f);
        if (c()) {
            return iO;
        }
        return 50;
    }

    public final int m() {
        if (c()) {
            return this.r;
        }
        return 5;
    }

    public final int n() {
        return o(this.t.getBackgroundBatchSize());
    }

    public final int o(int i2) {
        double d2;
        double d3;
        int[] iArr = AnonymousClass1.f85458a;
        this.v.getClass();
        int i3 = iArr[NetworkStateUtils.a(this.u).ordinal()];
        if (i3 == 1) {
            d2 = i2;
            d3 = 0.5d;
        } else {
            if (i3 != 2) {
                return i2;
            }
            d2 = i2;
            d3 = 0.75d;
        }
        return (int) (d2 * d3);
    }

    public final void p(Config config) {
        if (c()) {
            GlobalConfig globalConfig = config.b.f85631a;
            this.f85448d = globalConfig.f85634a;
            this.f85449e = globalConfig.b;
            this.f85450f = globalConfig.f85635c;
            this.f85451g = globalConfig.f85636d;
            this.f85452h = globalConfig.f85637e;
            this.f85454j = globalConfig.f85643k;
            this.f85455k = globalConfig.f85644l;
            this.f85456l = globalConfig.f85645m;
            this.f85457m = globalConfig.n;
            this.n = globalConfig.o;
            this.o = globalConfig.p;
            this.p = globalConfig.q;
            this.q = globalConfig.f85639g;
            this.r = globalConfig.r;
            this.s = globalConfig.s;
            this.w.a(config);
            this.f85453i = r(this.f85453i, 5000L, 60000L);
            this.f85454j = r(this.f85454j, 1000L, 30000L);
            this.f85455k = r(this.f85455k, 1800000L, 43200000L);
            this.f85456l = r(this.f85456l, 1800000L, 14400000L);
            this.f85449e = q(this.f85449e, 10, 100);
            this.f85448d = q(this.f85448d, 10, 100);
            this.f85450f = q(this.f85450f, 50, 150);
            this.f85451g = q(this.f85451g, 1, 3);
            this.f85452h = q(this.f85452h, 10000, 40000);
            this.f85457m = r(this.f85457m, 5000L, 20000L);
            this.n = r(this.n, 10000L, 40000L);
            this.o = q(this.o, 100, 500);
            this.p = q(this.p, 100, 500);
            this.q = q(this.q, 1000, 10000);
            this.r = q(this.r, 5, 10);
        }
    }
}
