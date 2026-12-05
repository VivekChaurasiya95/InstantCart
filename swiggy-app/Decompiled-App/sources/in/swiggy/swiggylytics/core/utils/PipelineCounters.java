package in.swiggy.swiggylytics.core.utils;

import android.content.SharedPreferences;
import androidx.work.impl.model.p;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/PipelineCounters;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PipelineCounters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f85724a = new AtomicLong(0);
    public final AtomicLong b = new AtomicLong(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f85725c = new AtomicLong(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicLong f85726d = new AtomicLong(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicLong f85727e = new AtomicLong(0);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85728a;

        static {
            int[] iArr = new int[DailyEventPipeline.values().length];
            try {
                iArr[DailyEventPipeline.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DailyEventPipeline.BATCHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DailyEventPipeline.NON_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DailyEventPipeline.HIGH_PRIORITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f85728a = iArr;
        }
    }

    public final void a(long j2, DailyEventPipeline dailyEventPipeline) {
        this.f85724a.addAndGet(j2);
        int i2 = dailyEventPipeline == null ? -1 : WhenMappings.f85728a[dailyEventPipeline.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                this.b.addAndGet(j2);
                return;
            }
            if (i2 == 2) {
                this.f85725c.addAndGet(j2);
                return;
            }
            if (i2 == 3) {
                this.f85726d.addAndGet(j2);
            } else if (i2 == 4) {
                this.f85727e.addAndGet(j2);
            } else {
                p.j();
            }
        }
    }

    public final void b(PipelineCounters pipelineCounters) {
        pipelineCounters.getClass();
        this.f85724a.set(pipelineCounters.f85724a.get());
        this.b.set(pipelineCounters.b.get());
        this.f85725c.set(pipelineCounters.f85725c.get());
        this.f85726d.set(pipelineCounters.f85726d.get());
        this.f85727e.set(pipelineCounters.f85727e.get());
    }

    public final void c(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        this.f85724a.set(sharedPreferences.getLong(str.concat("_count"), 0L));
        this.b.set(sharedPreferences.getLong(str.concat("_realtime_count"), 0L));
        this.f85725c.set(sharedPreferences.getLong(str.concat("_batched_count"), 0L));
        this.f85726d.set(sharedPreferences.getLong(str.concat("_non_config_count"), 0L));
        this.f85727e.set(sharedPreferences.getLong(str.concat("_high_priority_count"), 0L));
    }

    public final void d() {
        this.f85724a.set(0L);
        this.b.set(0L);
        this.f85725c.set(0L);
        this.f85726d.set(0L);
        this.f85727e.set(0L);
    }

    public final void e(SharedPreferences.Editor editor, String str) {
        editor.putLong(str.concat("_count"), this.f85724a.get()).putLong(str.concat("_realtime_count"), this.b.get()).putLong(str.concat("_batched_count"), this.f85725c.get()).putLong(str.concat("_non_config_count"), this.f85726d.get()).putLong(str.concat("_high_priority_count"), this.f85727e.get());
    }

    public final PipelineCountSnapshot f() {
        return new PipelineCountSnapshot(this.f85724a.get(), this.b.get(), this.f85725c.get(), this.f85726d.get(), this.f85727e.get());
    }
}
