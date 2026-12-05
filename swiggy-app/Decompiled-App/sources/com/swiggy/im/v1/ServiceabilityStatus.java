package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SERVICEABILITY_STATUS_INVALID", "SERVICEABILITY_STATUS_NON_SERVICEABLE", "SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER", "SERVICEABILITY_STATUS_SERVICEABLE", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_INVALID;", "Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_NON_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER;", "Lcom/swiggy/im/v1/ServiceabilityStatus$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ServiceabilityStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ServiceabilityStatus> ADAPTER = new t4(kotlin.jvm.internal.q.a(ServiceabilityStatus.class), Syntax.PROTO_3, SERVICEABILITY_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26872a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityStatus$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ServiceabilityStatus a(int i2) {
            if (i2 == 0) {
                return SERVICEABILITY_STATUS_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return SERVICEABILITY_STATUS_NON_SERVICEABLE.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : SERVICEABILITY_STATUS_SERVICEABLE.INSTANCE;
            }
            return SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_INVALID;", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_STATUS_INVALID extends ServiceabilityStatus {

        @NotNull
        public static final SERVICEABILITY_STATUS_INVALID INSTANCE = new SERVICEABILITY_STATUS_INVALID();

        private SERVICEABILITY_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_STATUS_INVALID);
        }

        public final int hashCode() {
            return 1454941987;
        }

        public final String toString() {
            return "SERVICEABILITY_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_NON_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_STATUS_NON_SERVICEABLE extends ServiceabilityStatus {

        @NotNull
        public static final SERVICEABILITY_STATUS_NON_SERVICEABLE INSTANCE = new SERVICEABILITY_STATUS_NON_SERVICEABLE();

        private SERVICEABILITY_STATUS_NON_SERVICEABLE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_STATUS_NON_SERVICEABLE);
        }

        public final int hashCode() {
            return -322855895;
        }

        public final String toString() {
            return "SERVICEABILITY_STATUS_NON_SERVICEABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_SERVICEABLE;", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_STATUS_SERVICEABLE extends ServiceabilityStatus {

        @NotNull
        public static final SERVICEABILITY_STATUS_SERVICEABLE INSTANCE = new SERVICEABILITY_STATUS_SERVICEABLE();

        private SERVICEABILITY_STATUS_SERVICEABLE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_STATUS_SERVICEABLE);
        }

        public final int hashCode() {
            return 871903419;
        }

        public final String toString() {
            return "SERVICEABILITY_STATUS_SERVICEABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityStatus$SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER;", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER extends ServiceabilityStatus {

        @NotNull
        public static final SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER INSTANCE = new SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER();

        private SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER);
        }

        public final int hashCode() {
            return -603075775;
        }

        public final String toString() {
            return "SERVICEABILITY_STATUS_SERVICEABLE_WITH_BANNER";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ServiceabilityStatus$Unrecognized;", "Lcom/swiggy/im/v1/ServiceabilityStatus;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ServiceabilityStatus {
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

        @Override // com.swiggy.im.v1.ServiceabilityStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26848a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ServiceabilityStatus(int i2) {
        this.f26872a = i2;
    }

    @NotNull
    public static final ServiceabilityStatus fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26848a() {
        return this.f26872a;
    }

    public /* synthetic */ ServiceabilityStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
