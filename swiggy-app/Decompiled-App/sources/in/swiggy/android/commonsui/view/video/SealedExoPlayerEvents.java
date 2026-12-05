package in.swiggy.android.commonsui.view.video;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "", "<init>", "()V", "FullScreenEvent", "PlayEvent", "PauseEvent", "MuteEvent", "CompletedEvent", "DismissEvent", "TimePlayedEvent", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$CompletedEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$DismissEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$FullScreenEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$MuteEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$PauseEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$PlayEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$TimePlayedEvent;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SealedExoPlayerEvents {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$CompletedEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CompletedEvent extends SealedExoPlayerEvents {

        @NotNull
        public static final CompletedEvent INSTANCE = new CompletedEvent();

        private CompletedEvent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$DismissEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DismissEvent extends SealedExoPlayerEvents {

        @NotNull
        public static final DismissEvent INSTANCE = new DismissEvent();

        private DismissEvent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$FullScreenEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FullScreenEvent extends SealedExoPlayerEvents {

        @NotNull
        public static final FullScreenEvent INSTANCE = new FullScreenEvent();

        private FullScreenEvent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$PauseEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PauseEvent extends SealedExoPlayerEvents {

        @NotNull
        public static final PauseEvent INSTANCE = new PauseEvent();

        private PauseEvent() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$PlayEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PlayEvent extends SealedExoPlayerEvents {

        @NotNull
        public static final PlayEvent INSTANCE = new PlayEvent();

        private PlayEvent() {
            super(null);
        }
    }

    public /* synthetic */ SealedExoPlayerEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SealedExoPlayerEvents() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$MuteEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "isMuted", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MuteEvent extends SealedExoPlayerEvents {
        private final boolean isMuted;

        public /* synthetic */ MuteEvent(boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z);
        }

        public static /* synthetic */ MuteEvent copy$default(MuteEvent muteEvent, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = muteEvent.isMuted;
            }
            return muteEvent.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsMuted() {
            return this.isMuted;
        }

        @NotNull
        public final MuteEvent copy(boolean isMuted) {
            return new MuteEvent(isMuted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MuteEvent) && this.isMuted == ((MuteEvent) other).isMuted;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isMuted);
        }

        public final boolean isMuted() {
            return this.isMuted;
        }

        @NotNull
        public String toString() {
            return com.airbnb.lottie.compose.a.o("MuteEvent(isMuted=", ")", this.isMuted);
        }

        public MuteEvent(boolean z) {
            super(null);
            this.isMuted = z;
        }

        public MuteEvent() {
            this(false, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$TimePlayedEvent;", "Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents;", "duration", "", "<init>", "(Ljava/lang/Long;)V", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lin/swiggy/android/commonsui/view/video/SealedExoPlayerEvents$TimePlayedEvent;", "equals", "", "other", "", "hashCode", "", "toString", "", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TimePlayedEvent extends SealedExoPlayerEvents {
        private final Long duration;

        public /* synthetic */ TimePlayedEvent(Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : l2);
        }

        public static /* synthetic */ TimePlayedEvent copy$default(TimePlayedEvent timePlayedEvent, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                l2 = timePlayedEvent.duration;
            }
            return timePlayedEvent.copy(l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getDuration() {
            return this.duration;
        }

        @NotNull
        public final TimePlayedEvent copy(Long duration) {
            return new TimePlayedEvent(duration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimePlayedEvent) && Intrinsics.e(this.duration, ((TimePlayedEvent) other).duration);
        }

        public final Long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            Long l2 = this.duration;
            if (l2 == null) {
                return 0;
            }
            return l2.hashCode();
        }

        @NotNull
        public String toString() {
            return "TimePlayedEvent(duration=" + this.duration + ")";
        }

        public TimePlayedEvent(Long l2) {
            super(null);
            this.duration = l2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TimePlayedEvent() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }
}
