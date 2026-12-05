package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "POSITION_INVALID", "POSITION_TOP_LEFT", "POSITION_TOP_RIGHT", "POSITION_BOTTOM_LEFT", "POSITION_BOTTOM_RIGHT", "POSITION_CENTER_RIGHT", "POSITION_CENTER_LEFT", "POSITION_TOP", "POSITION_BOTTOM", "POSITION_CENTER", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_CENTER_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_CENTER_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_TOP;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Position$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class Position implements WireEnum {

    @NotNull
    public static final ProtoAdapter<Position> ADAPTER = new ki(kotlin.jvm.internal.q.a(Position.class), Syntax.PROTO_3, POSITION_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26782a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static Position a(int i2) {
            switch (i2) {
                case 0:
                    return POSITION_INVALID.INSTANCE;
                case 1:
                    return POSITION_TOP_LEFT.INSTANCE;
                case 2:
                    return POSITION_TOP_RIGHT.INSTANCE;
                case 3:
                    return POSITION_BOTTOM_LEFT.INSTANCE;
                case 4:
                    return POSITION_BOTTOM_RIGHT.INSTANCE;
                case 5:
                    return POSITION_CENTER_RIGHT.INSTANCE;
                case 6:
                    return POSITION_CENTER_LEFT.INSTANCE;
                case 7:
                    return POSITION_TOP.INSTANCE;
                case 8:
                    return POSITION_BOTTOM.INSTANCE;
                case 9:
                    return POSITION_CENTER.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_BOTTOM extends Position {

        @NotNull
        public static final POSITION_BOTTOM INSTANCE = new POSITION_BOTTOM();

        private POSITION_BOTTOM() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_BOTTOM);
        }

        public final int hashCode() {
            return -900546433;
        }

        public final String toString() {
            return "POSITION_BOTTOM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_BOTTOM_LEFT extends Position {

        @NotNull
        public static final POSITION_BOTTOM_LEFT INSTANCE = new POSITION_BOTTOM_LEFT();

        private POSITION_BOTTOM_LEFT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_BOTTOM_LEFT);
        }

        public final int hashCode() {
            return 1501235143;
        }

        public final String toString() {
            return "POSITION_BOTTOM_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_BOTTOM_RIGHT extends Position {

        @NotNull
        public static final POSITION_BOTTOM_RIGHT INSTANCE = new POSITION_BOTTOM_RIGHT();

        private POSITION_BOTTOM_RIGHT() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_BOTTOM_RIGHT);
        }

        public final int hashCode() {
            return -700689860;
        }

        public final String toString() {
            return "POSITION_BOTTOM_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_CENTER;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_CENTER extends Position {

        @NotNull
        public static final POSITION_CENTER INSTANCE = new POSITION_CENTER();

        private POSITION_CENTER() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_CENTER);
        }

        public final int hashCode() {
            return -881331543;
        }

        public final String toString() {
            return "POSITION_CENTER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_CENTER_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_CENTER_LEFT extends Position {

        @NotNull
        public static final POSITION_CENTER_LEFT INSTANCE = new POSITION_CENTER_LEFT();

        private POSITION_CENTER_LEFT() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_CENTER_LEFT);
        }

        public final int hashCode() {
            return -512712739;
        }

        public final String toString() {
            return "POSITION_CENTER_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_CENTER_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_CENTER_RIGHT extends Position {

        @NotNull
        public static final POSITION_CENTER_RIGHT INSTANCE = new POSITION_CENTER_RIGHT();

        private POSITION_CENTER_RIGHT() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_CENTER_RIGHT);
        }

        public final int hashCode() {
            return 1291435238;
        }

        public final String toString() {
            return "POSITION_CENTER_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_INVALID extends Position {

        @NotNull
        public static final POSITION_INVALID INSTANCE = new POSITION_INVALID();

        private POSITION_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_INVALID);
        }

        public final int hashCode() {
            return -256928253;
        }

        public final String toString() {
            return "POSITION_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_TOP;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_TOP extends Position {

        @NotNull
        public static final POSITION_TOP INSTANCE = new POSITION_TOP();

        private POSITION_TOP() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_TOP);
        }

        public final int hashCode() {
            return 283136865;
        }

        public final String toString() {
            return "POSITION_TOP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_TOP_LEFT extends Position {

        @NotNull
        public static final POSITION_TOP_LEFT INSTANCE = new POSITION_TOP_LEFT();

        private POSITION_TOP_LEFT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_TOP_LEFT);
        }

        public final int hashCode() {
            return -935333339;
        }

        public final String toString() {
            return "POSITION_TOP_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class POSITION_TOP_RIGHT extends Position {

        @NotNull
        public static final POSITION_TOP_RIGHT INSTANCE = new POSITION_TOP_RIGHT();

        private POSITION_TOP_RIGHT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof POSITION_TOP_RIGHT);
        }

        public final int hashCode() {
            return 1075098526;
        }

        public final String toString() {
            return "POSITION_TOP_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Position$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends Position {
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

        @Override // com.swiggy.gandalf.widgets.v2.Position, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26702a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private Position(int i2) {
        this.f26782a = i2;
    }

    @NotNull
    public static final Position fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26702a() {
        return this.f26782a;
    }

    public /* synthetic */ Position(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
