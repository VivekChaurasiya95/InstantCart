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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "type", "", "value_", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "reference", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;FLcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "F", "getValue_", "()F", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "getReference", "()Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "Type", "RelativeDimensionReference", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Dimension extends Message {

    @NotNull
    public static final ProtoAdapter<Dimension> ADAPTER = new p5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Dimension.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Dimension", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension$RelativeDimensionReference#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final RelativeDimensionReference reference;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Type type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float value_;

    public /* synthetic */ Dimension(Type type, float f2, RelativeDimensionReference relativeDimensionReference, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? RelativeDimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE : relativeDimensionReference, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Dimension a(Dimension dimension, ByteString byteString) {
        Type type = dimension.type;
        float f2 = dimension.value_;
        RelativeDimensionReference relativeDimensionReference = dimension.reference;
        dimension.getClass();
        return new Dimension(type, f2, relativeDimensionReference, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Dimension)) {
            return false;
        }
        Dimension dimension = (Dimension) obj;
        return Intrinsics.e(unknownFields(), dimension.unknownFields()) && Intrinsics.e(this.type, dimension.type) && this.value_ == dimension.value_ && Intrinsics.e(this.reference, dimension.reference);
    }

    @NotNull
    public final RelativeDimensionReference getReference() {
        return this.reference;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public final float getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.reference.hashCode() + androidx.appcompat.widget.a1.c(this.value_, (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37);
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
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.p("value_=", this.value_, arrayList);
        arrayList.add("reference=" + this.reference);
        return CollectionsKt.b0(arrayList, ", ", "Dimension{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RELATIVE_DIMENSION_REFERENCE_INVALID", "RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH", "RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT", "RELATIVE_DIMENSION_REFERENCE_WIDTH", "RELATIVE_DIMENSION_REFERENCE_HEIGHT", "RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH", "RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_HEIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_WIDTH;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class RelativeDimensionReference implements WireEnum {

        @NotNull
        public static final ProtoAdapter<RelativeDimensionReference> ADAPTER = new q5(kotlin.jvm.internal.q.a(RelativeDimensionReference.class), Syntax.PROTO_3, RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26712a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH extends RelativeDimensionReference {

            @NotNull
            public static final RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH INSTANCE = new RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH();

            private RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH);
            }

            public final int hashCode() {
                return 1191652186;
            }

            public final String toString() {
                return "RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT extends RelativeDimensionReference {

            @NotNull
            public static final RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT INSTANCE = new RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT();

            private RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT);
            }

            public final int hashCode() {
                return -2119932900;
            }

            public final String toString() {
                return "RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT extends RelativeDimensionReference {

            @NotNull
            public static final RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT INSTANCE = new RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT();

            private RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT);
            }

            public final int hashCode() {
                return 172073666;
            }

            public final String toString() {
                return "RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH extends RelativeDimensionReference {

            @NotNull
            public static final RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH INSTANCE = new RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH();

            private RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH);
            }

            public final int hashCode() {
                return 1404991659;
            }

            public final String toString() {
                return "RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_HEIGHT;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_HEIGHT extends RelativeDimensionReference {

            @NotNull
            public static final RELATIVE_DIMENSION_REFERENCE_HEIGHT INSTANCE = new RELATIVE_DIMENSION_REFERENCE_HEIGHT();

            private RELATIVE_DIMENSION_REFERENCE_HEIGHT() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_HEIGHT);
            }

            public final int hashCode() {
                return 1767679445;
            }

            public final String toString() {
                return "RELATIVE_DIMENSION_REFERENCE_HEIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_INVALID extends RelativeDimensionReference {

            @NotNull
            public static final RELATIVE_DIMENSION_REFERENCE_INVALID INSTANCE = new RELATIVE_DIMENSION_REFERENCE_INVALID();

            private RELATIVE_DIMENSION_REFERENCE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_INVALID);
            }

            public final int hashCode() {
                return 120484585;
            }

            public final String toString() {
                return "RELATIVE_DIMENSION_REFERENCE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_WIDTH;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_WIDTH extends RelativeDimensionReference {

            @NotNull
            public static final RELATIVE_DIMENSION_REFERENCE_WIDTH INSTANCE = new RELATIVE_DIMENSION_REFERENCE_WIDTH();

            private RELATIVE_DIMENSION_REFERENCE_WIDTH() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_WIDTH);
            }

            public final int hashCode() {
                return 209536824;
            }

            public final String toString() {
                return "RELATIVE_DIMENSION_REFERENCE_WIDTH";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$RelativeDimensionReference;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends RelativeDimensionReference {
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

            @Override // com.swiggy.gandalf.widgets.v2.Dimension.RelativeDimensionReference, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26849a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private RelativeDimensionReference(int i2) {
            this.f26712a = i2;
        }

        @NotNull
        public static final RelativeDimensionReference fromValue(int i2) {
            switch (i2) {
                case 0:
                    return RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE;
                case 1:
                    return RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH.INSTANCE;
                case 2:
                    return RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT.INSTANCE;
                case 3:
                    return RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE;
                case 4:
                    return RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE;
                case 5:
                    return RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE;
                case 6:
                    return RELATIVE_DIMENSION_REFERENCE_DEVICE_FULL_HEIGHT.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26849a() {
            return this.f26712a;
        }

        public /* synthetic */ RelativeDimensionReference(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_RELATIVE", "TYPE_ABSOLUTE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$TYPE_ABSOLUTE;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$TYPE_RELATIVE;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new r5(kotlin.jvm.internal.q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26713a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$TYPE_ABSOLUTE;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_ABSOLUTE extends Type {

            @NotNull
            public static final TYPE_ABSOLUTE INSTANCE = new TYPE_ABSOLUTE();

            private TYPE_ABSOLUTE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_ABSOLUTE);
            }

            public final int hashCode() {
                return -131580269;
            }

            public final String toString() {
                return "TYPE_ABSOLUTE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -39868101;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$TYPE_RELATIVE;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_RELATIVE extends Type {

            @NotNull
            public static final TYPE_RELATIVE INSTANCE = new TYPE_RELATIVE();

            private TYPE_RELATIVE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_RELATIVE);
            }

            public final int hashCode() {
                return 1880828904;
            }

            public final String toString() {
                return "TYPE_RELATIVE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Dimension$Type$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Dimension$Type;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.gandalf.widgets.v2.Dimension.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26849a() {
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
            this.f26713a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            if (i2 == 0) {
                return TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : TYPE_ABSOLUTE.INSTANCE;
            }
            return TYPE_RELATIVE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26849a() {
            return this.f26713a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Dimension() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
    }

    public Dimension(@NotNull Type type, float f2, @NotNull RelativeDimensionReference relativeDimensionReference, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = type;
        this.value_ = f2;
        this.reference = relativeDimensionReference;
    }
}
