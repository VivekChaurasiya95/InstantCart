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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GestureConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;", "gesture_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;", "getGesture_type", "()Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;", "GestureType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GestureConfig extends Message {

    @NotNull
    public static final ProtoAdapter<GestureConfig> ADAPTER = new s8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GestureConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GestureConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gesture.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GestureConfig$GestureType#ADAPTER", jsonName = "gestureType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final GestureType gesture_type;

    public /* synthetic */ GestureConfig(GestureType gestureType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? GestureType.GESTURE_TYPE_INVALID.INSTANCE : gestureType, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static GestureConfig a(GestureConfig gestureConfig, ByteString byteString) {
        GestureType gestureType = gestureConfig.gesture_type;
        gestureConfig.getClass();
        return new GestureConfig(gestureType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GestureConfig)) {
            return false;
        }
        GestureConfig gestureConfig = (GestureConfig) obj;
        return Intrinsics.e(unknownFields(), gestureConfig.unknownFields()) && Intrinsics.e(this.gesture_type, gestureConfig.gesture_type);
    }

    @NotNull
    public final GestureType getGesture_type() {
        return this.gesture_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.gesture_type.hashCode() + (unknownFields().hashCode() * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("gesture_type=" + this.gesture_type);
        return CollectionsKt.b0(arrayList, ", ", "GestureConfig{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "GESTURE_TYPE_INVALID", "GESTURE_TYPE_PINCH_ZOOM", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType$GESTURE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType$GESTURE_TYPE_PINCH_ZOOM;", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class GestureType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<GestureType> ADAPTER = new t8(kotlin.jvm.internal.q.a(GestureType.class), Syntax.PROTO_3, GESTURE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26732a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType$GESTURE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GESTURE_TYPE_INVALID extends GestureType {

            @NotNull
            public static final GESTURE_TYPE_INVALID INSTANCE = new GESTURE_TYPE_INVALID();

            private GESTURE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GESTURE_TYPE_INVALID);
            }

            public final int hashCode() {
                return -235941159;
            }

            public final String toString() {
                return "GESTURE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType$GESTURE_TYPE_PINCH_ZOOM;", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GESTURE_TYPE_PINCH_ZOOM extends GestureType {

            @NotNull
            public static final GESTURE_TYPE_PINCH_ZOOM INSTANCE = new GESTURE_TYPE_PINCH_ZOOM();

            private GESTURE_TYPE_PINCH_ZOOM() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GESTURE_TYPE_PINCH_ZOOM);
            }

            public final int hashCode() {
                return 1634100246;
            }

            public final String toString() {
                return "GESTURE_TYPE_PINCH_ZOOM";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/GestureConfig$GestureType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends GestureType {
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

            @Override // com.swiggy.gandalf.widgets.v2.GestureConfig.GestureType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26788a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private GestureType(int i2) {
            this.f26732a = i2;
        }

        @NotNull
        public static final GestureType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : GESTURE_TYPE_PINCH_ZOOM.INSTANCE;
            }
            return GESTURE_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26788a() {
            return this.f26732a;
        }

        public /* synthetic */ GestureType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GestureConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public GestureConfig(@NotNull GestureType gestureType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.gesture_type = gestureType;
    }
}
