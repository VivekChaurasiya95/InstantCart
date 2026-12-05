package com.swiggy.gandalf.home.protobuf;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"com/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RELATIVE_DIMENSION_REFERENCE_INVALID", "RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH", "RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT", "RELATIVE_DIMENSION_REFERENCE_WIDTH", "RELATIVE_DIMENSION_REFERENCE_HEIGHT", "RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_HEIGHT;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_INVALID;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_WIDTH;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$Unrecognized;", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class Dimension$RelativeDimensionReference implements WireEnum {

    @NotNull
    public static final ProtoAdapter<Dimension$RelativeDimensionReference> ADAPTER = new a(q.a(Dimension$RelativeDimensionReference.class), Syntax.PROTO_3, RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26673a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static Dimension$RelativeDimensionReference a(int i2) {
            if (i2 == 0) {
                return RELATIVE_DIMENSION_REFERENCE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH.INSTANCE;
            }
            if (i2 == 2) {
                return RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT.INSTANCE;
            }
            if (i2 == 3) {
                return RELATIVE_DIMENSION_REFERENCE_WIDTH.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH.INSTANCE;
            }
            return RELATIVE_DIMENSION_REFERENCE_HEIGHT.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH extends Dimension$RelativeDimensionReference {

        @NotNull
        public static final RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH INSTANCE = new RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH();

        private RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH);
        }

        public final int hashCode() {
            return -1334862183;
        }

        public final String toString() {
            return "RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT extends Dimension$RelativeDimensionReference {

        @NotNull
        public static final RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT INSTANCE = new RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT();

        private RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT);
        }

        public final int hashCode() {
            return -782509631;
        }

        public final String toString() {
            return "RELATIVE_DIMENSION_REFERENCE_DEVICE_HEIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH extends Dimension$RelativeDimensionReference {

        @NotNull
        public static final RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH INSTANCE = new RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH();

        private RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH);
        }

        public final int hashCode() {
            return -149822004;
        }

        public final String toString() {
            return "RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_HEIGHT;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_HEIGHT extends Dimension$RelativeDimensionReference {

        @NotNull
        public static final RELATIVE_DIMENSION_REFERENCE_HEIGHT INSTANCE = new RELATIVE_DIMENSION_REFERENCE_HEIGHT();

        private RELATIVE_DIMENSION_REFERENCE_HEIGHT() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_HEIGHT);
        }

        public final int hashCode() {
            return -1232289866;
        }

        public final String toString() {
            return "RELATIVE_DIMENSION_REFERENCE_HEIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_INVALID;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_INVALID extends Dimension$RelativeDimensionReference {

        @NotNull
        public static final RELATIVE_DIMENSION_REFERENCE_INVALID INSTANCE = new RELATIVE_DIMENSION_REFERENCE_INVALID();

        private RELATIVE_DIMENSION_REFERENCE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_INVALID);
        }

        public final int hashCode() {
            return 1610716456;
        }

        public final String toString() {
            return "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$RELATIVE_DIMENSION_REFERENCE_WIDTH;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RELATIVE_DIMENSION_REFERENCE_WIDTH extends Dimension$RelativeDimensionReference {

        @NotNull
        public static final RELATIVE_DIMENSION_REFERENCE_WIDTH INSTANCE = new RELATIVE_DIMENSION_REFERENCE_WIDTH();

        private RELATIVE_DIMENSION_REFERENCE_WIDTH() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RELATIVE_DIMENSION_REFERENCE_WIDTH);
        }

        public final int hashCode() {
            return -1411257033;
        }

        public final String toString() {
            return "RELATIVE_DIMENSION_REFERENCE_WIDTH";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference$Unrecognized;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$RelativeDimensionReference;", "", "value", "<init>", "(I)V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends Dimension$RelativeDimensionReference {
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

        @Override // com.swiggy.gandalf.home.protobuf.Dimension$RelativeDimensionReference, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26697a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private Dimension$RelativeDimensionReference(int i2) {
        this.f26673a = i2;
    }

    @NotNull
    public static final Dimension$RelativeDimensionReference fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26697a() {
        return this.f26673a;
    }

    public /* synthetic */ Dimension$RelativeDimensionReference(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
