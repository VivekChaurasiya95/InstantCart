package in.swiggy.swiggylytics.core.utils;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.network.utils.g;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.impl.l;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManagerProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/DailyEventCountStore;", "", "EnabledProvider", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DailyEventCountStore {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Companion f85699j = new Companion();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile DailyEventCountStore f85700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile l f85701l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f85702a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f85703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PipelineCounters f85704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PipelineCounters f85705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PipelineCounters f85706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PipelineCounters f85707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f85708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f85709i;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/DailyEventCountStore$Companion;", "", "", "PREFS_NAME", "Ljava/lang/String;", "KEY_COUNTED_DAY", "KEY_PENDING_DAY", "PREFIX_RECEIVED", "PREFIX_NETWORK_SUCCESS", "PREFIX_PENDING_RECEIVED", "PREFIX_PENDING_NETWORK_SUCCESS", "", "PERSIST_EVERY", "J", "Lin/swiggy/swiggylytics/core/utils/DailyEventCountStore;", "instance", "Lin/swiggy/swiggylytics/core/utils/DailyEventCountStore;", "Lin/swiggy/swiggylytics/core/utils/DailyEventCountStore$EnabledProvider;", "enabledProvider", "Lin/swiggy/swiggylytics/core/utils/DailyEventCountStore$EnabledProvider;", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:13:0x0030  */
        public static DailyEventCountStore a() {
            boolean zA = false;
            try {
                l lVar = DailyEventCountStore.f85701l;
                if (lVar != null) {
                    SwiggylyticsCore swiggylyticsCore = lVar.b;
                    try {
                        SwiggylyticsConfigManagerProvider swiggylyticsConfigManagerProvider = swiggylyticsCore.q;
                        if (swiggylyticsConfigManagerProvider != null) {
                            zA = swiggylyticsConfigManagerProvider.e().a();
                        } else {
                            zA = true;
                        }
                    } catch (Exception e2) {
                        swiggylyticsCore.b.e("SwiggylyticsCore", "Failed to read isDailyEventCountsEnabled, defaulting to false: " + e2.getMessage());
                    }
                } else {
                    zA = true;
                }
            } catch (Exception unused) {
            }
            if (zA) {
                return DailyEventCountStore.f85700k;
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/DailyEventCountStore$EnabledProvider;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface EnabledProvider {
    }

    public DailyEventCountStore(SharedPreferences sharedPreferences) {
        g gVar = new g(17);
        sharedPreferences.getClass();
        this.f85702a = sharedPreferences;
        this.b = gVar;
        Object obj = new Object();
        this.f85703c = obj;
        PipelineCounters pipelineCounters = new PipelineCounters();
        this.f85704d = pipelineCounters;
        PipelineCounters pipelineCounters2 = new PipelineCounters();
        this.f85705e = pipelineCounters2;
        PipelineCounters pipelineCounters3 = new PipelineCounters();
        this.f85706f = pipelineCounters3;
        PipelineCounters pipelineCounters4 = new PipelineCounters();
        this.f85707g = pipelineCounters4;
        this.f85708h = "";
        this.f85709i = "";
        synchronized (obj) {
            try {
                String string = sharedPreferences.getString("daily_event_count_day", "");
                this.f85708h = string == null ? "" : string;
                pipelineCounters.c(sharedPreferences, "daily_events_received");
                pipelineCounters2.c(sharedPreferences, "daily_events_network_success");
                String string2 = sharedPreferences.getString("daily_event_count_pending_day", "");
                this.f85709i = string2 == null ? "" : string2;
                if (this.f85709i.length() > 0) {
                    pipelineCounters3.c(sharedPreferences, "daily_events_pending_received");
                    pipelineCounters4.c(sharedPreferences, "daily_events_pending_network_success");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(int i2, DailyEventPipeline dailyEventPipeline) {
        if (i2 <= 0) {
            return;
        }
        synchronized (this.f85703c) {
            f();
            this.f85705e.a(i2, dailyEventPipeline);
            d();
        }
    }

    public final void b() {
        synchronized (this.f85703c) {
            if (this.f85709i.length() == 0) {
                return;
            }
            this.f85709i = "";
            this.f85706f.d();
            this.f85707g.d();
            d();
        }
    }

    public final void c(DailyEventPipeline dailyEventPipeline) {
        synchronized (this.f85703c) {
            f();
            this.f85704d.a(1L, dailyEventPipeline);
            if (this.f85704d.f85724a.get() % 10 == 0) {
                d();
            }
        }
    }

    public final void d() {
        SharedPreferences.Editor editorPutString = this.f85702a.edit().putString("daily_event_count_day", this.f85708h).putString("daily_event_count_pending_day", this.f85709i);
        PipelineCounters pipelineCounters = this.f85704d;
        editorPutString.getClass();
        pipelineCounters.e(editorPutString, "daily_events_received");
        this.f85705e.e(editorPutString, "daily_events_network_success");
        this.f85706f.e(editorPutString, "daily_events_pending_received");
        this.f85707g.e(editorPutString, "daily_events_pending_network_success");
        editorPutString.apply();
    }

    public final DailyEventCountSnapshot e() {
        synchronized (this.f85703c) {
            f();
            if (this.f85709i.length() == 0) {
                return null;
            }
            return new DailyEventCountSnapshot(this.f85709i, this.f85706f.f(), this.f85707g.f());
        }
    }

    public final void f() {
        String str = (String) this.b.invoke();
        if (this.f85708h.length() == 0) {
            this.f85708h = str;
            d();
            return;
        }
        if (Intrinsics.e(this.f85708h, str)) {
            return;
        }
        if (this.f85709i.length() == 0) {
            this.f85709i = this.f85708h;
            this.f85706f.b(this.f85704d);
            this.f85707g.b(this.f85705e);
            d();
        }
        this.f85708h = str;
        this.f85704d.d();
        this.f85705e.d();
        d();
    }
}
