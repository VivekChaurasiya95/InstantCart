package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\t\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PAST_ORDER_CTA_ENUM_INVALID", "PAST_ORDER_CTA_ENUM_REORDER", "PAST_ORDER_CTA_ENUM_RATE_ORDER", "PAST_ORDER_CTA_ENUM_RATE_DELIVERY", "PAST_ORDER_CTA_ENUM_RATE_FOOD", "PAST_ORDER_CTA_ENUM_REFUND_DETAILS", "PAST_ORDER_CTA_ENUM_TRACK_ORDER", "PAST_ORDER_CTA_ENUM_HELP", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_HELP;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_RATE_DELIVERY;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_RATE_FOOD;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_RATE_ORDER;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_REFUND_DETAILS;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_REORDER;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_TRACK_ORDER;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class PastOrderCTAEnum implements WireEnum {

    @NotNull
    public static final ProtoAdapter<PastOrderCTAEnum> ADAPTER = new kh(kotlin.jvm.internal.q.a(PastOrderCTAEnum.class), Syntax.PROTO_3, PAST_ORDER_CTA_ENUM_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26774a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static PastOrderCTAEnum a(int i2) {
            switch (i2) {
                case 0:
                    return PAST_ORDER_CTA_ENUM_INVALID.INSTANCE;
                case 1:
                    return PAST_ORDER_CTA_ENUM_REORDER.INSTANCE;
                case 2:
                    return PAST_ORDER_CTA_ENUM_RATE_ORDER.INSTANCE;
                case 3:
                    return PAST_ORDER_CTA_ENUM_RATE_DELIVERY.INSTANCE;
                case 4:
                    return PAST_ORDER_CTA_ENUM_RATE_FOOD.INSTANCE;
                case 5:
                    return PAST_ORDER_CTA_ENUM_REFUND_DETAILS.INSTANCE;
                case 6:
                    return PAST_ORDER_CTA_ENUM_TRACK_ORDER.INSTANCE;
                case 7:
                    return PAST_ORDER_CTA_ENUM_HELP.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_HELP;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_HELP extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_HELP INSTANCE = new PAST_ORDER_CTA_ENUM_HELP();

        private PAST_ORDER_CTA_ENUM_HELP() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_HELP);
        }

        public final int hashCode() {
            return -323261208;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_HELP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_INVALID extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_INVALID INSTANCE = new PAST_ORDER_CTA_ENUM_INVALID();

        private PAST_ORDER_CTA_ENUM_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_INVALID);
        }

        public final int hashCode() {
            return 196059856;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_RATE_DELIVERY;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_RATE_DELIVERY extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_RATE_DELIVERY INSTANCE = new PAST_ORDER_CTA_ENUM_RATE_DELIVERY();

        private PAST_ORDER_CTA_ENUM_RATE_DELIVERY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_RATE_DELIVERY);
        }

        public final int hashCode() {
            return 1398946476;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_RATE_DELIVERY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_RATE_FOOD;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_RATE_FOOD extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_RATE_FOOD INSTANCE = new PAST_ORDER_CTA_ENUM_RATE_FOOD();

        private PAST_ORDER_CTA_ENUM_RATE_FOOD() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_RATE_FOOD);
        }

        public final int hashCode() {
            return 1817988886;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_RATE_FOOD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_RATE_ORDER;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_RATE_ORDER extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_RATE_ORDER INSTANCE = new PAST_ORDER_CTA_ENUM_RATE_ORDER();

        private PAST_ORDER_CTA_ENUM_RATE_ORDER() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_RATE_ORDER);
        }

        public final int hashCode() {
            return 531471222;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_RATE_ORDER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_REFUND_DETAILS;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_REFUND_DETAILS extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_REFUND_DETAILS INSTANCE = new PAST_ORDER_CTA_ENUM_REFUND_DETAILS();

        private PAST_ORDER_CTA_ENUM_REFUND_DETAILS() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_REFUND_DETAILS);
        }

        public final int hashCode() {
            return 1533018434;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_REFUND_DETAILS";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_REORDER;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_REORDER extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_REORDER INSTANCE = new PAST_ORDER_CTA_ENUM_REORDER();

        private PAST_ORDER_CTA_ENUM_REORDER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_REORDER);
        }

        public final int hashCode() {
            return -669969964;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_REORDER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$PAST_ORDER_CTA_ENUM_TRACK_ORDER;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_CTA_ENUM_TRACK_ORDER extends PastOrderCTAEnum {

        @NotNull
        public static final PAST_ORDER_CTA_ENUM_TRACK_ORDER INSTANCE = new PAST_ORDER_CTA_ENUM_TRACK_ORDER();

        private PAST_ORDER_CTA_ENUM_TRACK_ORDER() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_CTA_ENUM_TRACK_ORDER);
        }

        public final int hashCode() {
            return 1627791251;
        }

        public final String toString() {
            return "PAST_ORDER_CTA_ENUM_TRACK_ORDER";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderCTAEnum;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends PastOrderCTAEnum {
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

        @Override // com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26702a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private PastOrderCTAEnum(int i2) {
        this.f26774a = i2;
    }

    @NotNull
    public static final PastOrderCTAEnum fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26702a() {
        return this.f26774a;
    }

    public /* synthetic */ PastOrderCTAEnum(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
