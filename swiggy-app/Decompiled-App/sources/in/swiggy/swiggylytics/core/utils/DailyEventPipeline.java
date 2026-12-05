package in.swiggy.swiggylytics.core.utils;

import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import in.swiggy.swiggylytics.core.models.enums.EventType;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/DailyEventPipeline;", "", "<init>", "(Ljava/lang/String;I)V", "REALTIME", "BATCHED", "NON_CONFIG", "HIGH_PRIORITY", "Companion", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DailyEventPipeline {
    REALTIME,
    BATCHED,
    NON_CONFIG,
    HIGH_PRIORITY;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/DailyEventPipeline$Companion;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f85710a;

            static {
                int[] iArr = new int[EventType.values().length];
                try {
                    iArr[EventType.RealTime.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EventType.Batched.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EventType.NonConfig.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f85710a = iArr;
            }
        }

        public static DailyEventPipeline a(EventType eventType) {
            int i2 = eventType == null ? -1 : WhenMappings.f85710a[eventType.ordinal()];
            if (i2 == 1) {
                return DailyEventPipeline.REALTIME;
            }
            if (i2 == 2) {
                return DailyEventPipeline.BATCHED;
            }
            if (i2 != 3) {
                return null;
            }
            return DailyEventPipeline.NON_CONFIG;
        }
    }

    public static final DailyEventPipeline fromEvent(Event event) {
        INSTANCE.getClass();
        if (event == null) {
            return null;
        }
        return (Boolean.TRUE.equals(event.f85625k) || event.f85622h == CustomEventType.HighPriority) ? HIGH_PRIORITY : Companion.a(event.f85621g);
    }

    public static final DailyEventPipeline fromEventType(EventType eventType) {
        INSTANCE.getClass();
        return Companion.a(eventType);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
