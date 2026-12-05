package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADDRESS_EDIT_STATE_INVALID", "ADDRESS_EDIT_STATE_DISABLED", "ADDRESS_EDIT_STATE_UNEDITED", "ADDRESS_EDIT_STATE_INELIGIBLE", "ADDRESS_EDIT_STATE_EDITED", "Unrecognized", "Companion", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_DISABLED;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_EDITED;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_INELIGIBLE;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_UNEDITED;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AddressEditState implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AddressEditState> ADAPTER = new c(kotlin.jvm.internal.q.a(AddressEditState.class), Syntax.PROTO_3, ADDRESS_EDIT_STATE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27029a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_DISABLED;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_EDIT_STATE_DISABLED extends AddressEditState {

        @NotNull
        public static final ADDRESS_EDIT_STATE_DISABLED INSTANCE = new ADDRESS_EDIT_STATE_DISABLED();

        private ADDRESS_EDIT_STATE_DISABLED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_EDIT_STATE_DISABLED);
        }

        public final int hashCode() {
            return -865788356;
        }

        public final String toString() {
            return "ADDRESS_EDIT_STATE_DISABLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_EDITED;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_EDIT_STATE_EDITED extends AddressEditState {

        @NotNull
        public static final ADDRESS_EDIT_STATE_EDITED INSTANCE = new ADDRESS_EDIT_STATE_EDITED();

        private ADDRESS_EDIT_STATE_EDITED() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_EDIT_STATE_EDITED);
        }

        public final int hashCode() {
            return -1402865687;
        }

        public final String toString() {
            return "ADDRESS_EDIT_STATE_EDITED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_INELIGIBLE;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_EDIT_STATE_INELIGIBLE extends AddressEditState {

        @NotNull
        public static final ADDRESS_EDIT_STATE_INELIGIBLE INSTANCE = new ADDRESS_EDIT_STATE_INELIGIBLE();

        private ADDRESS_EDIT_STATE_INELIGIBLE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_EDIT_STATE_INELIGIBLE);
        }

        public final int hashCode() {
            return -1784856132;
        }

        public final String toString() {
            return "ADDRESS_EDIT_STATE_INELIGIBLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_EDIT_STATE_INVALID extends AddressEditState {

        @NotNull
        public static final ADDRESS_EDIT_STATE_INVALID INSTANCE = new ADDRESS_EDIT_STATE_INVALID();

        private ADDRESS_EDIT_STATE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_EDIT_STATE_INVALID);
        }

        public final int hashCode() {
            return -986377705;
        }

        public final String toString() {
            return "ADDRESS_EDIT_STATE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState$ADDRESS_EDIT_STATE_UNEDITED;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADDRESS_EDIT_STATE_UNEDITED extends AddressEditState {

        @NotNull
        public static final ADDRESS_EDIT_STATE_UNEDITED INSTANCE = new ADDRESS_EDIT_STATE_UNEDITED();

        private ADDRESS_EDIT_STATE_UNEDITED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADDRESS_EDIT_STATE_UNEDITED);
        }

        public final int hashCode() {
            return -1558053950;
        }

        public final String toString() {
            return "ADDRESS_EDIT_STATE_UNEDITED";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static AddressEditState a(int i2) {
            if (i2 == 0) {
                return ADDRESS_EDIT_STATE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return ADDRESS_EDIT_STATE_DISABLED.INSTANCE;
            }
            if (i2 == 2) {
                return ADDRESS_EDIT_STATE_UNEDITED.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : ADDRESS_EDIT_STATE_EDITED.INSTANCE;
            }
            return ADDRESS_EDIT_STATE_INELIGIBLE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/AddressEditState$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AddressEditState {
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

        @Override // com.swiggy.pos.service.grpc.v1.AddressEditState, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27029a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AddressEditState(int i2) {
        this.f27029a = i2;
    }

    @NotNull
    public static final AddressEditState fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27029a() {
        return this.f27029a;
    }

    public /* synthetic */ AddressEditState(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
