package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "GRADIENT_DIRECTION_INVALID", "GRADIENT_DIRECTION_TOP_TO_BOTTOM", "GRADIENT_DIRECTION_LEFT_TO_RIGHT", "GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT", "GRADIENT_DIRECTION_BOTTOM_TO_TOP", "GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT", "GRADIENT_DIRECTION_RIGHT_TO_LEFT", "GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT", "GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_BOTTOM_TO_TOP;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_LEFT_TO_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_RIGHT_TO_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_TOP_TO_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class GradientDirection implements WireEnum {

    @NotNull
    public static final ProtoAdapter<GradientDirection> ADAPTER = new j9(kotlin.jvm.internal.q.a(GradientDirection.class), Syntax.PROTO_3, GRADIENT_DIRECTION_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26735a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static GradientDirection a(int i2) {
            switch (i2) {
                case 0:
                    return GRADIENT_DIRECTION_INVALID.INSTANCE;
                case 1:
                    return GRADIENT_DIRECTION_TOP_TO_BOTTOM.INSTANCE;
                case 2:
                    return GRADIENT_DIRECTION_LEFT_TO_RIGHT.INSTANCE;
                case 3:
                    return GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT.INSTANCE;
                case 4:
                    return GRADIENT_DIRECTION_BOTTOM_TO_TOP.INSTANCE;
                case 5:
                    return GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT.INSTANCE;
                case 6:
                    return GRADIENT_DIRECTION_RIGHT_TO_LEFT.INSTANCE;
                case 7:
                    return GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT.INSTANCE;
                case 8:
                    return GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT INSTANCE = new GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT();

        private GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT);
        }

        public final int hashCode() {
            return -549806721;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_BOTTOM_LEFT_TO_TOP_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT INSTANCE = new GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT();

        private GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT);
        }

        public final int hashCode() {
            return -563822869;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_BOTTOM_RIGHT_TO_TOP_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_BOTTOM_TO_TOP;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_BOTTOM_TO_TOP extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_BOTTOM_TO_TOP INSTANCE = new GRADIENT_DIRECTION_BOTTOM_TO_TOP();

        private GRADIENT_DIRECTION_BOTTOM_TO_TOP() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_BOTTOM_TO_TOP);
        }

        public final int hashCode() {
            return -15563656;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_BOTTOM_TO_TOP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_INVALID extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_INVALID INSTANCE = new GRADIENT_DIRECTION_INVALID();

        private GRADIENT_DIRECTION_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_INVALID);
        }

        public final int hashCode() {
            return 2037289610;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_LEFT_TO_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_LEFT_TO_RIGHT extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_LEFT_TO_RIGHT INSTANCE = new GRADIENT_DIRECTION_LEFT_TO_RIGHT();

        private GRADIENT_DIRECTION_LEFT_TO_RIGHT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_LEFT_TO_RIGHT);
        }

        public final int hashCode() {
            return -1095802141;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_LEFT_TO_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_RIGHT_TO_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_RIGHT_TO_LEFT extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_RIGHT_TO_LEFT INSTANCE = new GRADIENT_DIRECTION_RIGHT_TO_LEFT();

        private GRADIENT_DIRECTION_RIGHT_TO_LEFT() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_RIGHT_TO_LEFT);
        }

        public final int hashCode() {
            return -1683893637;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_RIGHT_TO_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT INSTANCE = new GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT();

        private GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT);
        }

        public final int hashCode() {
            return -137572757;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_TOP_LEFT_TO_BOTTOM_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT INSTANCE = new GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT();

        private GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT);
        }

        public final int hashCode() {
            return 577862385;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_TOP_RIGHT_TO_BOTTOM_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$GRADIENT_DIRECTION_TOP_TO_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class GRADIENT_DIRECTION_TOP_TO_BOTTOM extends GradientDirection {

        @NotNull
        public static final GRADIENT_DIRECTION_TOP_TO_BOTTOM INSTANCE = new GRADIENT_DIRECTION_TOP_TO_BOTTOM();

        private GRADIENT_DIRECTION_TOP_TO_BOTTOM() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof GRADIENT_DIRECTION_TOP_TO_BOTTOM);
        }

        public final int hashCode() {
            return -2042997672;
        }

        public final String toString() {
            return "GRADIENT_DIRECTION_TOP_TO_BOTTOM";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GradientDirection$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/GradientDirection;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends GradientDirection {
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

        @Override // com.swiggy.gandalf.widgets.v2.GradientDirection, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26866a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private GradientDirection(int i2) {
        this.f26735a = i2;
    }

    @NotNull
    public static final GradientDirection fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26866a() {
        return this.f26735a;
    }

    public /* synthetic */ GradientDirection(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
