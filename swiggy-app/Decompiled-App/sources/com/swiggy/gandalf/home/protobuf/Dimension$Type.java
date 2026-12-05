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
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"com/swiggy/gandalf/home/protobuf/Dimension$Type", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_RELATIVE", "TYPE_ABSOLUTE", "Unrecognized", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$TYPE_ABSOLUTE;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$TYPE_RELATIVE;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$Unrecognized;", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class Dimension$Type implements WireEnum {

    @NotNull
    public static final ProtoAdapter<Dimension$Type> ADAPTER = new b(q.a(Dimension$Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26674a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$TYPE_ABSOLUTE;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TYPE_ABSOLUTE extends Dimension$Type {

        @NotNull
        public static final TYPE_ABSOLUTE INSTANCE = new TYPE_ABSOLUTE();

        private TYPE_ABSOLUTE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TYPE_ABSOLUTE);
        }

        public final int hashCode() {
            return -1259526668;
        }

        public final String toString() {
            return "TYPE_ABSOLUTE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TYPE_INVALID extends Dimension$Type {

        @NotNull
        public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

        private TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TYPE_INVALID);
        }

        public final int hashCode() {
            return -1461726790;
        }

        public final String toString() {
            return "TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$TYPE_RELATIVE;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type;", "<init>", "()V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TYPE_RELATIVE extends Dimension$Type {

        @NotNull
        public static final TYPE_RELATIVE INSTANCE = new TYPE_RELATIVE();

        private TYPE_RELATIVE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof TYPE_RELATIVE);
        }

        public final int hashCode() {
            return 752882505;
        }

        public final String toString() {
            return "TYPE_RELATIVE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/home/protobuf/Dimension$Type$Unrecognized;", "Lcom/swiggy/gandalf/home/protobuf/Dimension$Type;", "", "value", "<init>", "(I)V", "gandalf.swiggy.wire_release"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends Dimension$Type {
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

        @Override // com.swiggy.gandalf.home.protobuf.Dimension$Type, com.squareup.wire.WireEnum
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

    private Dimension$Type(int i2) {
        this.f26674a = i2;
    }

    @NotNull
    public static final Dimension$Type fromValue(int i2) {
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
    public int getF26697a() {
        return this.f26674a;
    }

    public /* synthetic */ Dimension$Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
