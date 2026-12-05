package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SERVICEABILITY_TYPE_INVALID", "SERVICEABILITY_TYPE_DEFAULT", "SERVICEABILITY_TYPE_FAST_SERVICEABLE", "SERVICEABILITY_TYPE_REGULAR_SERVICEABLE", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_DEFAULT;", "Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_FAST_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_INVALID;", "Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_REGULAR_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ServiceabilityType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ServiceabilityType> ADAPTER = new u4(kotlin.jvm.internal.q.a(ServiceabilityType.class), Syntax.PROTO_3, SERVICEABILITY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26873a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/ServiceabilityType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ServiceabilityType a(int i2) {
            if (i2 == 0) {
                return SERVICEABILITY_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return SERVICEABILITY_TYPE_DEFAULT.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : SERVICEABILITY_TYPE_REGULAR_SERVICEABLE.INSTANCE;
            }
            return SERVICEABILITY_TYPE_FAST_SERVICEABLE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_DEFAULT;", "Lcom/swiggy/im/v1/ServiceabilityType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_TYPE_DEFAULT extends ServiceabilityType {

        @NotNull
        public static final SERVICEABILITY_TYPE_DEFAULT INSTANCE = new SERVICEABILITY_TYPE_DEFAULT();

        private SERVICEABILITY_TYPE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_TYPE_DEFAULT);
        }

        public final int hashCode() {
            return 190008061;
        }

        public final String toString() {
            return "SERVICEABILITY_TYPE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_FAST_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_TYPE_FAST_SERVICEABLE extends ServiceabilityType {

        @NotNull
        public static final SERVICEABILITY_TYPE_FAST_SERVICEABLE INSTANCE = new SERVICEABILITY_TYPE_FAST_SERVICEABLE();

        private SERVICEABILITY_TYPE_FAST_SERVICEABLE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_TYPE_FAST_SERVICEABLE);
        }

        public final int hashCode() {
            return 794976432;
        }

        public final String toString() {
            return "SERVICEABILITY_TYPE_FAST_SERVICEABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_INVALID;", "Lcom/swiggy/im/v1/ServiceabilityType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_TYPE_INVALID extends ServiceabilityType {

        @NotNull
        public static final SERVICEABILITY_TYPE_INVALID INSTANCE = new SERVICEABILITY_TYPE_INVALID();

        private SERVICEABILITY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_TYPE_INVALID);
        }

        public final int hashCode() {
            return 604989107;
        }

        public final String toString() {
            return "SERVICEABILITY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityType$SERVICEABILITY_TYPE_REGULAR_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_TYPE_REGULAR_SERVICEABLE extends ServiceabilityType {

        @NotNull
        public static final SERVICEABILITY_TYPE_REGULAR_SERVICEABLE INSTANCE = new SERVICEABILITY_TYPE_REGULAR_SERVICEABLE();

        private SERVICEABILITY_TYPE_REGULAR_SERVICEABLE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_TYPE_REGULAR_SERVICEABLE);
        }

        public final int hashCode() {
            return -1683833848;
        }

        public final String toString() {
            return "SERVICEABILITY_TYPE_REGULAR_SERVICEABLE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityType$Unrecognized;", "Lcom/swiggy/im/v1/ServiceabilityType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ServiceabilityType {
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

        @Override // com.swiggy.im.v1.ServiceabilityType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26870a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ServiceabilityType(int i2) {
        this.f26873a = i2;
    }

    @NotNull
    public static final ServiceabilityType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26870a() {
        return this.f26873a;
    }

    public /* synthetic */ ServiceabilityType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
