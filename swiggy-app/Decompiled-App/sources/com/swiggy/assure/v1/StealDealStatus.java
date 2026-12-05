package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/assure/v1/StealDealStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "STEAL_DEAL_STATUS_INVALID", "STEAL_DEAL_STATUS_CLAIMABLE", "STEAL_DEAL_STATUS_UNCLAIMABLE", "Unrecognized", "Lcom/swiggy/assure/v1/StealDealStatus$STEAL_DEAL_STATUS_CLAIMABLE;", "Lcom/swiggy/assure/v1/StealDealStatus$STEAL_DEAL_STATUS_INVALID;", "Lcom/swiggy/assure/v1/StealDealStatus$STEAL_DEAL_STATUS_UNCLAIMABLE;", "Lcom/swiggy/assure/v1/StealDealStatus$Unrecognized;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class StealDealStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<StealDealStatus> ADAPTER = new z(kotlin.jvm.internal.q.a(StealDealStatus.class), Syntax.PROTO_3, STEAL_DEAL_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26647a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/StealDealStatus$STEAL_DEAL_STATUS_CLAIMABLE;", "Lcom/swiggy/assure/v1/StealDealStatus;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class STEAL_DEAL_STATUS_CLAIMABLE extends StealDealStatus {

        @NotNull
        public static final STEAL_DEAL_STATUS_CLAIMABLE INSTANCE = new STEAL_DEAL_STATUS_CLAIMABLE();

        private STEAL_DEAL_STATUS_CLAIMABLE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof STEAL_DEAL_STATUS_CLAIMABLE);
        }

        public final int hashCode() {
            return 1347645394;
        }

        public final String toString() {
            return "STEAL_DEAL_STATUS_CLAIMABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/StealDealStatus$STEAL_DEAL_STATUS_INVALID;", "Lcom/swiggy/assure/v1/StealDealStatus;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class STEAL_DEAL_STATUS_INVALID extends StealDealStatus {

        @NotNull
        public static final STEAL_DEAL_STATUS_INVALID INSTANCE = new STEAL_DEAL_STATUS_INVALID();

        private STEAL_DEAL_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof STEAL_DEAL_STATUS_INVALID);
        }

        public final int hashCode() {
            return 1148093747;
        }

        public final String toString() {
            return "STEAL_DEAL_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/StealDealStatus$STEAL_DEAL_STATUS_UNCLAIMABLE;", "Lcom/swiggy/assure/v1/StealDealStatus;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class STEAL_DEAL_STATUS_UNCLAIMABLE extends StealDealStatus {

        @NotNull
        public static final STEAL_DEAL_STATUS_UNCLAIMABLE INSTANCE = new STEAL_DEAL_STATUS_UNCLAIMABLE();

        private STEAL_DEAL_STATUS_UNCLAIMABLE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof STEAL_DEAL_STATUS_UNCLAIMABLE);
        }

        public final int hashCode() {
            return -579036583;
        }

        public final String toString() {
            return "STEAL_DEAL_STATUS_UNCLAIMABLE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/StealDealStatus$Unrecognized;", "Lcom/swiggy/assure/v1/StealDealStatus;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends StealDealStatus {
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

        @Override // com.swiggy.assure.v1.StealDealStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26647a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private StealDealStatus(int i2) {
        this.f26647a = i2;
    }

    @NotNull
    public static final StealDealStatus fromValue(int i2) {
        if (i2 == 0) {
            return STEAL_DEAL_STATUS_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : STEAL_DEAL_STATUS_UNCLAIMABLE.INSTANCE;
        }
        return STEAL_DEAL_STATUS_CLAIMABLE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26647a() {
        return this.f26647a;
    }

    public /* synthetic */ StealDealStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
