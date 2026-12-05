package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "type", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "position", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "margin", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;Lcom/swiggy/gandalf/widgets/v2/Margin;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Margin;", "Type", "Position", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IconStyle extends Message {

    @NotNull
    public static final ProtoAdapter<IconStyle> ADAPTER = new qa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IconStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IconStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/icon.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Margin#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Margin margin;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IconStyle$Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final Position position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IconStyle$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Type type;

    public /* synthetic */ IconStyle(Type type, Position position, Margin margin, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 2) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 4) != 0 ? null : margin, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static IconStyle a(IconStyle iconStyle, Margin margin, ByteString byteString) {
        Type type = iconStyle.type;
        Position position = iconStyle.position;
        iconStyle.getClass();
        return new IconStyle(type, position, margin, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IconStyle)) {
            return false;
        }
        IconStyle iconStyle = (IconStyle) obj;
        return Intrinsics.e(unknownFields(), iconStyle.unknownFields()) && Intrinsics.e(this.type, iconStyle.type) && Intrinsics.e(this.position, iconStyle.position) && Intrinsics.e(this.margin, iconStyle.margin);
    }

    public final Margin getMargin() {
        return this.margin;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.position.hashCode() + ((this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37)) * 37;
        Margin margin = this.margin;
        int iHashCode2 = iHashCode + (margin != null ? margin.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("type=" + this.type);
        arrayList.add("position=" + this.position);
        Margin margin = this.margin;
        if (margin != null) {
            arrayList.add("margin=" + margin);
        }
        return CollectionsKt.b0(arrayList, ", ", "IconStyle{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "POSITION_INVALID", "POSITION_TOP_LEFT", "POSITION_TOP_RIGHT", "POSITION_BOTTOM_LEFT", "POSITION_BOTTOM_RIGHT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Position implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Position> ADAPTER = new ra(kotlin.jvm.internal.q.a(Position.class), Syntax.PROTO_3, POSITION_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26740a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Position a(int i2) {
                if (i2 == 0) {
                    return POSITION_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return POSITION_TOP_LEFT.INSTANCE;
                }
                if (i2 == 2) {
                    return POSITION_TOP_RIGHT.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : POSITION_BOTTOM_RIGHT.INSTANCE;
                }
                return POSITION_BOTTOM_LEFT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_BOTTOM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -894390095;
            }

            public final String toString() {
                return "POSITION_BOTTOM_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -1950628206;
            }

            public final String toString() {
                return "POSITION_BOTTOM_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -668843027;
            }

            public final String toString() {
                return "POSITION_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_TOP_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -819789445;
            }

            public final String toString() {
                return "POSITION_TOP_LEFT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$POSITION_TOP_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 361991944;
            }

            public final String toString() {
                return "POSITION_TOP_RIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Position;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.gandalf.widgets.v2.IconStyle.Position, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26737a() {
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
            this.f26740a = i2;
        }

        @NotNull
        public static final Position fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26737a() {
            return this.f26740a;
        }

        public /* synthetic */ Position(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_V1", "TYPE_V2", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$TYPE_V1;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$TYPE_V2;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new sa(kotlin.jvm.internal.q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26741a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_INVALID extends Type {

            @NotNull
            public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

            private TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_INVALID);
            }

            public final int hashCode() {
                return -2138922995;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$TYPE_V1;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_V1 extends Type {

            @NotNull
            public static final TYPE_V1 INSTANCE = new TYPE_V1();

            private TYPE_V1() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_V1);
            }

            public final int hashCode() {
                return -1213342043;
            }

            public final String toString() {
                return "TYPE_V1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$TYPE_V2;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_V2 extends Type {

            @NotNull
            public static final TYPE_V2 INSTANCE = new TYPE_V2();

            private TYPE_V2() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_V2);
            }

            public final int hashCode() {
                return -1213342042;
            }

            public final String toString() {
                return "TYPE_V2";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle$Type;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Type {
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

            @Override // com.swiggy.gandalf.widgets.v2.IconStyle.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26737a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Type(int i2) {
            this.f26741a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            if (i2 == 0) {
                return TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : TYPE_V2.INSTANCE;
            }
            return TYPE_V1.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26737a() {
            return this.f26741a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public IconStyle() {
        this(null, null, null, null, 15, null);
    }

    public IconStyle(@NotNull Type type, @NotNull Position position, Margin margin, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = type;
        this.position = position;
        this.margin = margin;
    }
}
