package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_SUB_TYPE_INVALID", "OFFER_SUB_TYPE_TOTAL_BILL", "OFFER_SUB_TYPE_BUFFET", "Unrecognized", "Lcom/swiggy/dinersone/deals/v1/OfferSubType$OFFER_SUB_TYPE_BUFFET;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType$OFFER_SUB_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType$OFFER_SUB_TYPE_TOTAL_BILL;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OfferSubType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OfferSubType> ADAPTER = new s(kotlin.jvm.internal.q.a(OfferSubType.class), Syntax.PROTO_3, OFFER_SUB_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26662a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferSubType$OFFER_SUB_TYPE_BUFFET;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_SUB_TYPE_BUFFET extends OfferSubType {

        @NotNull
        public static final OFFER_SUB_TYPE_BUFFET INSTANCE = new OFFER_SUB_TYPE_BUFFET();

        private OFFER_SUB_TYPE_BUFFET() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_SUB_TYPE_BUFFET);
        }

        public final int hashCode() {
            return -1272362833;
        }

        public final String toString() {
            return "OFFER_SUB_TYPE_BUFFET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferSubType$OFFER_SUB_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_SUB_TYPE_INVALID extends OfferSubType {

        @NotNull
        public static final OFFER_SUB_TYPE_INVALID INSTANCE = new OFFER_SUB_TYPE_INVALID();

        private OFFER_SUB_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_SUB_TYPE_INVALID);
        }

        public final int hashCode() {
            return 943246090;
        }

        public final String toString() {
            return "OFFER_SUB_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferSubType$OFFER_SUB_TYPE_TOTAL_BILL;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_SUB_TYPE_TOTAL_BILL extends OfferSubType {

        @NotNull
        public static final OFFER_SUB_TYPE_TOTAL_BILL INSTANCE = new OFFER_SUB_TYPE_TOTAL_BILL();

        private OFFER_SUB_TYPE_TOTAL_BILL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_SUB_TYPE_TOTAL_BILL);
        }

        public final int hashCode() {
            return -571209169;
        }

        public final String toString() {
            return "OFFER_SUB_TYPE_TOTAL_BILL";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferSubType$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/OfferSubType;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OfferSubType {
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

        @Override // com.swiggy.dinersone.deals.v1.OfferSubType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26654a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OfferSubType(int i2) {
        this.f26662a = i2;
    }

    @NotNull
    public static final OfferSubType fromValue(int i2) {
        if (i2 == 0) {
            return OFFER_SUB_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : OFFER_SUB_TYPE_BUFFET.INSTANCE;
        }
        return OFFER_SUB_TYPE_TOTAL_BILL.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26654a() {
        return this.f26662a;
    }

    public /* synthetic */ OfferSubType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
