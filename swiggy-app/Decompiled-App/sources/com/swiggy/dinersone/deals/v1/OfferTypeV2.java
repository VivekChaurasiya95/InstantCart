package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "OFFER_TYPE_V2_INVALID", "OFFER_TYPE_V2_REGULAR", "OFFER_TYPE_V2_GIRF", "OFFER_TYPE_V2_PRE_BOOK", "OFFER_TYPE_V2_WALK_IN", "Unrecognized", "Companion", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_GIRF;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_PRE_BOOK;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_REGULAR;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class OfferTypeV2 implements WireEnum {

    @NotNull
    public static final ProtoAdapter<OfferTypeV2> ADAPTER = new v(kotlin.jvm.internal.q.a(OfferTypeV2.class), Syntax.PROTO_3, OFFER_TYPE_V2_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26665a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static OfferTypeV2 a(int i2) {
            if (i2 == 0) {
                return OFFER_TYPE_V2_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return OFFER_TYPE_V2_REGULAR.INSTANCE;
            }
            if (i2 == 2) {
                return OFFER_TYPE_V2_GIRF.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : OFFER_TYPE_V2_WALK_IN.INSTANCE;
            }
            return OFFER_TYPE_V2_PRE_BOOK.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_GIRF;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_V2_GIRF extends OfferTypeV2 {

        @NotNull
        public static final OFFER_TYPE_V2_GIRF INSTANCE = new OFFER_TYPE_V2_GIRF();

        private OFFER_TYPE_V2_GIRF() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_V2_GIRF);
        }

        public final int hashCode() {
            return 1627780301;
        }

        public final String toString() {
            return "OFFER_TYPE_V2_GIRF";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_INVALID;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_V2_INVALID extends OfferTypeV2 {

        @NotNull
        public static final OFFER_TYPE_V2_INVALID INSTANCE = new OFFER_TYPE_V2_INVALID();

        private OFFER_TYPE_V2_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_V2_INVALID);
        }

        public final int hashCode() {
            return 648981568;
        }

        public final String toString() {
            return "OFFER_TYPE_V2_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_PRE_BOOK;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_V2_PRE_BOOK extends OfferTypeV2 {

        @NotNull
        public static final OFFER_TYPE_V2_PRE_BOOK INSTANCE = new OFFER_TYPE_V2_PRE_BOOK();

        private OFFER_TYPE_V2_PRE_BOOK() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_V2_PRE_BOOK);
        }

        public final int hashCode() {
            return 1049095644;
        }

        public final String toString() {
            return "OFFER_TYPE_V2_PRE_BOOK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_REGULAR;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_V2_REGULAR extends OfferTypeV2 {

        @NotNull
        public static final OFFER_TYPE_V2_REGULAR INSTANCE = new OFFER_TYPE_V2_REGULAR();

        private OFFER_TYPE_V2_REGULAR() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_V2_REGULAR);
        }

        public final int hashCode() {
            return -224339483;
        }

        public final String toString() {
            return "OFFER_TYPE_V2_REGULAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$OFFER_TYPE_V2_WALK_IN;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class OFFER_TYPE_V2_WALK_IN extends OfferTypeV2 {

        @NotNull
        public static final OFFER_TYPE_V2_WALK_IN INSTANCE = new OFFER_TYPE_V2_WALK_IN();

        private OFFER_TYPE_V2_WALK_IN() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OFFER_TYPE_V2_WALK_IN);
        }

        public final int hashCode() {
            return -191966780;
        }

        public final String toString() {
            return "OFFER_TYPE_V2_WALK_IN";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/OfferTypeV2$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/OfferTypeV2;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends OfferTypeV2 {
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

        @Override // com.swiggy.dinersone.deals.v1.OfferTypeV2, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26663a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private OfferTypeV2(int i2) {
        this.f26665a = i2;
    }

    @NotNull
    public static final OfferTypeV2 fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26663a() {
        return this.f26665a;
    }

    public /* synthetic */ OfferTypeV2(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
