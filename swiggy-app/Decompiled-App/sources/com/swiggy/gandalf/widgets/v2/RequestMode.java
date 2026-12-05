package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "REQUEST_MODE_INVALID", "REQUEST_MODE_MANUAL_REFRESH", "REQUEST_MODE_AUTO_REFRESH", "REQUEST_MODE_LOCATION_UPDATE", "REQUEST_MODE_VEG_MODE_UPDATE", "REQUEST_MODE_TAB_CLICK", "REQUEST_MODE_BL_LAUNCH", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_AUTO_REFRESH;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_BL_LAUNCH;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_LOCATION_UPDATE;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_MANUAL_REFRESH;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_TAB_CLICK;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_VEG_MODE_UPDATE;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RequestMode implements WireEnum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26790a;
    public static final Companion b = new Companion();

    @NotNull
    public static final ProtoAdapter<RequestMode> ADAPTER = new fk(kotlin.jvm.internal.q.a(RequestMode.class), Syntax.PROTO_3, REQUEST_MODE_INVALID.INSTANCE);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_AUTO_REFRESH;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REQUEST_MODE_AUTO_REFRESH extends RequestMode {

        @NotNull
        public static final REQUEST_MODE_AUTO_REFRESH INSTANCE = new REQUEST_MODE_AUTO_REFRESH();

        private REQUEST_MODE_AUTO_REFRESH() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REQUEST_MODE_AUTO_REFRESH);
        }

        public final int hashCode() {
            return 1661282552;
        }

        public final String toString() {
            return "REQUEST_MODE_AUTO_REFRESH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_BL_LAUNCH;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REQUEST_MODE_BL_LAUNCH extends RequestMode {

        @NotNull
        public static final REQUEST_MODE_BL_LAUNCH INSTANCE = new REQUEST_MODE_BL_LAUNCH();

        private REQUEST_MODE_BL_LAUNCH() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REQUEST_MODE_BL_LAUNCH);
        }

        public final int hashCode() {
            return -350268517;
        }

        public final String toString() {
            return "REQUEST_MODE_BL_LAUNCH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REQUEST_MODE_INVALID extends RequestMode {

        @NotNull
        public static final REQUEST_MODE_INVALID INSTANCE = new REQUEST_MODE_INVALID();

        private REQUEST_MODE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REQUEST_MODE_INVALID);
        }

        public final int hashCode() {
            return -1091156758;
        }

        public final String toString() {
            return "REQUEST_MODE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_LOCATION_UPDATE;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REQUEST_MODE_LOCATION_UPDATE extends RequestMode {

        @NotNull
        public static final REQUEST_MODE_LOCATION_UPDATE INSTANCE = new REQUEST_MODE_LOCATION_UPDATE();

        private REQUEST_MODE_LOCATION_UPDATE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REQUEST_MODE_LOCATION_UPDATE);
        }

        public final int hashCode() {
            return 1013676198;
        }

        public final String toString() {
            return "REQUEST_MODE_LOCATION_UPDATE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_MANUAL_REFRESH;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REQUEST_MODE_MANUAL_REFRESH extends RequestMode {

        @NotNull
        public static final REQUEST_MODE_MANUAL_REFRESH INSTANCE = new REQUEST_MODE_MANUAL_REFRESH();

        private REQUEST_MODE_MANUAL_REFRESH() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REQUEST_MODE_MANUAL_REFRESH);
        }

        public final int hashCode() {
            return -787732273;
        }

        public final String toString() {
            return "REQUEST_MODE_MANUAL_REFRESH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_TAB_CLICK;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REQUEST_MODE_TAB_CLICK extends RequestMode {

        @NotNull
        public static final REQUEST_MODE_TAB_CLICK INSTANCE = new REQUEST_MODE_TAB_CLICK();

        private REQUEST_MODE_TAB_CLICK() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REQUEST_MODE_TAB_CLICK);
        }

        public final int hashCode() {
            return 61970033;
        }

        public final String toString() {
            return "REQUEST_MODE_TAB_CLICK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$REQUEST_MODE_VEG_MODE_UPDATE;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class REQUEST_MODE_VEG_MODE_UPDATE extends RequestMode {

        @NotNull
        public static final REQUEST_MODE_VEG_MODE_UPDATE INSTANCE = new REQUEST_MODE_VEG_MODE_UPDATE();

        private REQUEST_MODE_VEG_MODE_UPDATE() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof REQUEST_MODE_VEG_MODE_UPDATE);
        }

        public final int hashCode() {
            return 785228977;
        }

        public final String toString() {
            return "REQUEST_MODE_VEG_MODE_UPDATE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RequestMode$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/RequestMode;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RequestMode {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f26791c;

        public Unrecognized(int i2) {
            super(i2, null);
            this.f26791c = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.f26791c == ((Unrecognized) obj).f26791c;
        }

        @Override // com.swiggy.gandalf.widgets.v2.RequestMode, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27078a() {
            return this.f26791c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f26791c);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.f26791c, "Unrecognized(value=", ")");
        }
    }

    private RequestMode(int i2) {
        this.f26790a = i2;
    }

    @NotNull
    public static final RequestMode fromValue(int i2) {
        switch (i2) {
            case 0:
                return REQUEST_MODE_INVALID.INSTANCE;
            case 1:
                return REQUEST_MODE_MANUAL_REFRESH.INSTANCE;
            case 2:
                return REQUEST_MODE_AUTO_REFRESH.INSTANCE;
            case 3:
                return REQUEST_MODE_LOCATION_UPDATE.INSTANCE;
            case 4:
                return REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE;
            case 5:
                return REQUEST_MODE_TAB_CLICK.INSTANCE;
            case 6:
                return REQUEST_MODE_BL_LAUNCH.INSTANCE;
            default:
                return new Unrecognized(i2);
        }
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27078a() {
        return this.f26790a;
    }

    public /* synthetic */ RequestMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
