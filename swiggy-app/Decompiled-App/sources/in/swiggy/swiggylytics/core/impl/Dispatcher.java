package in.swiggy.swiggylytics.core.impl;

import android.content.Context;
import in.swiggy.swiggylytics.core.interfaces.IConfigManager;
import in.swiggy.swiggylytics.core.interfaces.IDispatcher;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider;
import in.swiggy.swiggylytics.core.models.Batch;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.NetworkResponse;
import in.swiggy.swiggylytics.core.models.config.NetworkConfig;
import in.swiggy.swiggylytics.core.utils.DailyEventCountStore;
import in.swiggy.swiggylytics.core.utils.DailyEventPipeline;
import in.swiggy.swiggylytics.core.utils.OkHttpUtils;
import java.util.HashMap;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public class Dispatcher implements IDispatcher {
    public static Dispatcher q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ILogger f85470a;
    public final IConfigManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OkHttpClient f85471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f85472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final NetworkConfig f85473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.subjects.c f85474f = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.subjects.c f85475g = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.subjects.c f85476h = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.reactivex.subjects.c f85477i = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.reactivex.subjects.c f85478j = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.reactivex.subjects.c f85479k = new io.reactivex.subjects.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Batch f85480l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Batch f85481m = null;
    public Batch n = null;
    public final HashMap o = new HashMap();
    public final SwiggylyticsConfigManagerProvider p;

    public Dispatcher(OkHttpClient okHttpClient, ILogger iLogger, ConfigManager configManager, Context context, NetworkConfig networkConfig) {
        this.p = null;
        this.f85471c = okHttpClient;
        this.f85470a = iLogger;
        this.b = configManager;
        this.f85472d = context;
        this.f85473e = networkConfig;
        if (context instanceof SwiggylyticsConfigManagerProvider) {
            this.p = (SwiggylyticsConfigManagerProvider) context.getApplicationContext();
        }
    }

    public static void e(Batch batch, DailyEventPipeline dailyEventPipeline) {
        DailyEventCountStore dailyEventCountStoreA = DailyEventCountStore.Companion.a();
        if (dailyEventCountStoreA == null || batch == null) {
            return;
        }
        dailyEventCountStoreA.a(batch.f85615a.size(), dailyEventPipeline);
    }

    public static boolean g(int i2) {
        if (i2 >= 2) {
            return false;
        }
        try {
            Thread.sleep(((long) Math.pow(2.0d, i2)) * 1000);
            return true;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IDispatcher
    public final io.reactivex.j a() {
        io.reactivex.subjects.c cVar = new io.reactivex.subjects.c();
        this.f85477i = cVar;
        return cVar.hide();
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IDispatcher
    public final io.reactivex.j b() {
        io.reactivex.subjects.c cVar = new io.reactivex.subjects.c();
        this.f85479k = cVar;
        return cVar.hide();
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.IDispatcher
    public final io.reactivex.j c() {
        io.reactivex.subjects.c cVar = new io.reactivex.subjects.c();
        this.f85478j = cVar;
        return cVar.hide();
    }

    public final void d(Batch batch) {
        for (Event event : batch.f85615a) {
            String strK = event.k();
            HashMap map = this.o;
            if (!map.containsKey(strK)) {
                map.put(event.k(), event);
            }
        }
    }

    public final boolean f(String str, int[] iArr) {
        NetworkResponse networkResponseB;
        ILogger iLogger = this.f85470a;
        for (int i2 = 0; i2 < 3; i2++) {
            iArr[0] = i2 + 1;
            try {
                NetworkConfig networkConfig = this.f85473e;
                String str2 = (networkConfig == null ? "https://analytics.swiggy.com" : networkConfig.f85647a) + "/message-set";
                OkHttpClient okHttpClient = this.f85471c;
                IConfigManager iConfigManager = this.b;
                Context context = this.f85472d;
                if (OkHttpUtils.f85717e == null) {
                    OkHttpUtils.f85717e = new OkHttpUtils(okHttpClient, iConfigManager, iLogger, context);
                }
                OkHttpUtils okHttpUtils = OkHttpUtils.f85717e;
                okHttpUtils.getClass();
                try {
                    networkResponseB = okHttpUtils.b(str2, str);
                } catch (Exception e2) {
                    okHttpUtils.f85719c.b(e2);
                    networkResponseB = null;
                }
                if (networkResponseB != null) {
                    int i3 = networkResponseB.f85628a;
                    if (i3 >= 200 && i3 < 300) {
                        return true;
                    }
                }
                if (!g(i2)) {
                    break;
                }
            } catch (Exception e3) {
                iLogger.a("Sending failed on attempt " + (i2 + 1), e3);
                if (!g(i2)) {
                    break;
                }
            }
        }
        return false;
    }
}
