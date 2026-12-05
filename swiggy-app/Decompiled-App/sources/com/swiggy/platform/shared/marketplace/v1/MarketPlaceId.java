package com.swiggy.platform.shared.marketplace.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MARKET_PLACE_ID_INVALID", "MARKET_PLACE_ID_SWIGGY_IN", "MARKET_PLACE_ID_SUPER_DAILY", "MARKET_PLACE_ID_SCOOTSY", "Unrecognized", "Companion", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_INVALID;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_SCOOTSY;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_SUPER_DAILY;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_SWIGGY_IN;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$Unrecognized;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MarketPlaceId implements WireEnum {

    @NotNull
    public static final ProtoAdapter<MarketPlaceId> ADAPTER = new d(q.a(MarketPlaceId.class), Syntax.PROTO_3, MARKET_PLACE_ID_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27026a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static MarketPlaceId a(int i2) {
            if (i2 == 0) {
                return MARKET_PLACE_ID_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return MARKET_PLACE_ID_SWIGGY_IN.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : MARKET_PLACE_ID_SCOOTSY.INSTANCE;
            }
            return MARKET_PLACE_ID_SUPER_DAILY.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_INVALID;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKET_PLACE_ID_INVALID extends MarketPlaceId {

        @NotNull
        public static final MARKET_PLACE_ID_INVALID INSTANCE = new MARKET_PLACE_ID_INVALID();

        private MARKET_PLACE_ID_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKET_PLACE_ID_INVALID);
        }

        public final int hashCode() {
            return 1385207057;
        }

        public final String toString() {
            return "MARKET_PLACE_ID_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_SCOOTSY;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKET_PLACE_ID_SCOOTSY extends MarketPlaceId {

        @NotNull
        public static final MARKET_PLACE_ID_SCOOTSY INSTANCE = new MARKET_PLACE_ID_SCOOTSY();

        private MARKET_PLACE_ID_SCOOTSY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKET_PLACE_ID_SCOOTSY);
        }

        public final int hashCode() {
            return 1349349060;
        }

        public final String toString() {
            return "MARKET_PLACE_ID_SCOOTSY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_SUPER_DAILY;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKET_PLACE_ID_SUPER_DAILY extends MarketPlaceId {

        @NotNull
        public static final MARKET_PLACE_ID_SUPER_DAILY INSTANCE = new MARKET_PLACE_ID_SUPER_DAILY();

        private MARKET_PLACE_ID_SUPER_DAILY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKET_PLACE_ID_SUPER_DAILY);
        }

        public final int hashCode() {
            return -954762673;
        }

        public final String toString() {
            return "MARKET_PLACE_ID_SUPER_DAILY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$MARKET_PLACE_ID_SWIGGY_IN;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MARKET_PLACE_ID_SWIGGY_IN extends MarketPlaceId {

        @NotNull
        public static final MARKET_PLACE_ID_SWIGGY_IN INSTANCE = new MARKET_PLACE_ID_SWIGGY_IN();

        private MARKET_PLACE_ID_SWIGGY_IN() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MARKET_PLACE_ID_SWIGGY_IN);
        }

        public final int hashCode() {
            return -1130115318;
        }

        public final String toString() {
            return "MARKET_PLACE_ID_SWIGGY_IN";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId$Unrecognized;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlaceId;", "", "value", "<init>", "(I)V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends MarketPlaceId {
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

        @Override // com.swiggy.platform.shared.marketplace.v1.MarketPlaceId, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27022a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private MarketPlaceId(int i2) {
        this.f27026a = i2;
    }

    @NotNull
    public static final MarketPlaceId fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27022a() {
        return this.f27026a;
    }

    public /* synthetic */ MarketPlaceId(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
