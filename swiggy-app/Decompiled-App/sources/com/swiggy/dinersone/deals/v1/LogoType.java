package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LogoType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LOGO_TYPE_INVALID", "LOGO_TYPE_RX_TILE", "LOGO_TYPE_SEARCH_SUGGESTION", "LOGO_TYPE_PAY_BILL", "Unrecognized", "Companion", "Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_PAY_BILL;", "Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_RX_TILE;", "Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_SEARCH_SUGGESTION;", "Lcom/swiggy/dinersone/deals/v1/LogoType$Unrecognized;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class LogoType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<LogoType> ADAPTER = new n(kotlin.jvm.internal.q.a(LogoType.class), Syntax.PROTO_3, LOGO_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26660a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LogoType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/dinersone/deals/v1/LogoType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static LogoType a(int i2) {
            if (i2 == 0) {
                return LOGO_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return LOGO_TYPE_RX_TILE.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : LOGO_TYPE_PAY_BILL.INSTANCE;
            }
            return LOGO_TYPE_SEARCH_SUGGESTION.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_INVALID;", "Lcom/swiggy/dinersone/deals/v1/LogoType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LOGO_TYPE_INVALID extends LogoType {

        @NotNull
        public static final LOGO_TYPE_INVALID INSTANCE = new LOGO_TYPE_INVALID();

        private LOGO_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LOGO_TYPE_INVALID);
        }

        public final int hashCode() {
            return 915832183;
        }

        public final String toString() {
            return "LOGO_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_PAY_BILL;", "Lcom/swiggy/dinersone/deals/v1/LogoType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LOGO_TYPE_PAY_BILL extends LogoType {

        @NotNull
        public static final LOGO_TYPE_PAY_BILL INSTANCE = new LOGO_TYPE_PAY_BILL();

        private LOGO_TYPE_PAY_BILL() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LOGO_TYPE_PAY_BILL);
        }

        public final int hashCode() {
            return -898553410;
        }

        public final String toString() {
            return "LOGO_TYPE_PAY_BILL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_RX_TILE;", "Lcom/swiggy/dinersone/deals/v1/LogoType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LOGO_TYPE_RX_TILE extends LogoType {

        @NotNull
        public static final LOGO_TYPE_RX_TILE INSTANCE = new LOGO_TYPE_RX_TILE();

        private LOGO_TYPE_RX_TILE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LOGO_TYPE_RX_TILE);
        }

        public final int hashCode() {
            return 608597159;
        }

        public final String toString() {
            return "LOGO_TYPE_RX_TILE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LogoType$LOGO_TYPE_SEARCH_SUGGESTION;", "Lcom/swiggy/dinersone/deals/v1/LogoType;", "<init>", "()V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LOGO_TYPE_SEARCH_SUGGESTION extends LogoType {

        @NotNull
        public static final LOGO_TYPE_SEARCH_SUGGESTION INSTANCE = new LOGO_TYPE_SEARCH_SUGGESTION();

        private LOGO_TYPE_SEARCH_SUGGESTION() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LOGO_TYPE_SEARCH_SUGGESTION);
        }

        public final int hashCode() {
            return -603352933;
        }

        public final String toString() {
            return "LOGO_TYPE_SEARCH_SUGGESTION";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/dinersone/deals/v1/LogoType$Unrecognized;", "Lcom/swiggy/dinersone/deals/v1/LogoType;", "", "value", "<init>", "(I)V", "deals"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends LogoType {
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

        @Override // com.swiggy.dinersone.deals.v1.LogoType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26658a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private LogoType(int i2) {
        this.f26660a = i2;
    }

    @NotNull
    public static final LogoType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26658a() {
        return this.f26660a;
    }

    public /* synthetic */ LogoType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
