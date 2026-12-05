package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/assure/v1/InventoryStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "INVENTORY_STATUS_INVALID", "INVENTORY_STATUS_IN_STOCK", "INVENTORY_STATUS_SOLD_OUT", "INVENTORY_STATUS_NOT_IN_ASSORTMENT", "Unrecognized", "Companion", "Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_INVALID;", "Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_IN_STOCK;", "Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_NOT_IN_ASSORTMENT;", "Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_SOLD_OUT;", "Lcom/swiggy/assure/v1/InventoryStatus$Unrecognized;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class InventoryStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<InventoryStatus> ADAPTER = new h(kotlin.jvm.internal.q.a(InventoryStatus.class), Syntax.PROTO_3, INVENTORY_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26641a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/InventoryStatus$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/assure/v1/InventoryStatus;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static InventoryStatus a(int i2) {
            if (i2 == 0) {
                return INVENTORY_STATUS_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return INVENTORY_STATUS_IN_STOCK.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : INVENTORY_STATUS_NOT_IN_ASSORTMENT.INSTANCE;
            }
            return INVENTORY_STATUS_SOLD_OUT.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_INVALID;", "Lcom/swiggy/assure/v1/InventoryStatus;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INVENTORY_STATUS_INVALID extends InventoryStatus {

        @NotNull
        public static final INVENTORY_STATUS_INVALID INSTANCE = new INVENTORY_STATUS_INVALID();

        private INVENTORY_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INVENTORY_STATUS_INVALID);
        }

        public final int hashCode() {
            return -1584670074;
        }

        public final String toString() {
            return "INVENTORY_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_IN_STOCK;", "Lcom/swiggy/assure/v1/InventoryStatus;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INVENTORY_STATUS_IN_STOCK extends InventoryStatus {

        @NotNull
        public static final INVENTORY_STATUS_IN_STOCK INSTANCE = new INVENTORY_STATUS_IN_STOCK();

        private INVENTORY_STATUS_IN_STOCK() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INVENTORY_STATUS_IN_STOCK);
        }

        public final int hashCode() {
            return -1605602163;
        }

        public final String toString() {
            return "INVENTORY_STATUS_IN_STOCK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_NOT_IN_ASSORTMENT;", "Lcom/swiggy/assure/v1/InventoryStatus;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INVENTORY_STATUS_NOT_IN_ASSORTMENT extends InventoryStatus {

        @NotNull
        public static final INVENTORY_STATUS_NOT_IN_ASSORTMENT INSTANCE = new INVENTORY_STATUS_NOT_IN_ASSORTMENT();

        private INVENTORY_STATUS_NOT_IN_ASSORTMENT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INVENTORY_STATUS_NOT_IN_ASSORTMENT);
        }

        public final int hashCode() {
            return 310746859;
        }

        public final String toString() {
            return "INVENTORY_STATUS_NOT_IN_ASSORTMENT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/InventoryStatus$INVENTORY_STATUS_SOLD_OUT;", "Lcom/swiggy/assure/v1/InventoryStatus;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INVENTORY_STATUS_SOLD_OUT extends InventoryStatus {

        @NotNull
        public static final INVENTORY_STATUS_SOLD_OUT INSTANCE = new INVENTORY_STATUS_SOLD_OUT();

        private INVENTORY_STATUS_SOLD_OUT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INVENTORY_STATUS_SOLD_OUT);
        }

        public final int hashCode() {
            return -1027342732;
        }

        public final String toString() {
            return "INVENTORY_STATUS_SOLD_OUT";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/InventoryStatus$Unrecognized;", "Lcom/swiggy/assure/v1/InventoryStatus;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends InventoryStatus {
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

        @Override // com.swiggy.assure.v1.InventoryStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26641a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private InventoryStatus(int i2) {
        this.f26641a = i2;
    }

    @NotNull
    public static final InventoryStatus fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26641a() {
        return this.f26641a;
    }

    public /* synthetic */ InventoryStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
