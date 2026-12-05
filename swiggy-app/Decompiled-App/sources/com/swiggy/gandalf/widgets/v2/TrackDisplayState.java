package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TRACK_DISPLAY_STATE_INVALID", "TRACK_DISPLAY_STATE_MAPS", "TRACK_DISPLAY_STATE_IMMERSIVE_ADS", "TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_IMMERSIVE_ADS;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_MAPS;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class TrackDisplayState implements WireEnum {

    @NotNull
    public static final ProtoAdapter<TrackDisplayState> ADAPTER = new xp(kotlin.jvm.internal.q.a(TrackDisplayState.class), Syntax.PROTO_3, TRACK_DISPLAY_STATE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26812a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static TrackDisplayState a(int i2) {
            if (i2 == 0) {
                return TRACK_DISPLAY_STATE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return TRACK_DISPLAY_STATE_MAPS.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH.INSTANCE;
            }
            return TRACK_DISPLAY_STATE_IMMERSIVE_ADS.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_IMMERSIVE_ADS;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TRACK_DISPLAY_STATE_IMMERSIVE_ADS extends TrackDisplayState {

        @NotNull
        public static final TRACK_DISPLAY_STATE_IMMERSIVE_ADS INSTANCE = new TRACK_DISPLAY_STATE_IMMERSIVE_ADS();

        private TRACK_DISPLAY_STATE_IMMERSIVE_ADS() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TRACK_DISPLAY_STATE_IMMERSIVE_ADS);
        }

        public final int hashCode() {
            return -701741258;
        }

        public final String toString() {
            return "TRACK_DISPLAY_STATE_IMMERSIVE_ADS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TRACK_DISPLAY_STATE_INVALID extends TrackDisplayState {

        @NotNull
        public static final TRACK_DISPLAY_STATE_INVALID INSTANCE = new TRACK_DISPLAY_STATE_INVALID();

        private TRACK_DISPLAY_STATE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TRACK_DISPLAY_STATE_INVALID);
        }

        public final int hashCode() {
            return -1826708575;
        }

        public final String toString() {
            return "TRACK_DISPLAY_STATE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_MAPS;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TRACK_DISPLAY_STATE_MAPS extends TrackDisplayState {

        @NotNull
        public static final TRACK_DISPLAY_STATE_MAPS INSTANCE = new TRACK_DISPLAY_STATE_MAPS();

        private TRACK_DISPLAY_STATE_MAPS() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TRACK_DISPLAY_STATE_MAPS);
        }

        public final int hashCode() {
            return 563461389;
        }

        public final String toString() {
            return "TRACK_DISPLAY_STATE_MAPS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH extends TrackDisplayState {

        @NotNull
        public static final TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH INSTANCE = new TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH();

        private TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH);
        }

        public final int hashCode() {
            return 1635888829;
        }

        public final String toString() {
            return "TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends TrackDisplayState {
        public final int b;

        public Unrecognized(int i2) {
            super(i2, null);
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
        }

        @Override // com.swiggy.gandalf.widgets.v2.TrackDisplayState, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26705a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private TrackDisplayState(int i2) {
        this.f26812a = i2;
    }

    @NotNull
    public static final TrackDisplayState fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26705a() {
        return this.f26812a;
    }

    public /* synthetic */ TrackDisplayState(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
