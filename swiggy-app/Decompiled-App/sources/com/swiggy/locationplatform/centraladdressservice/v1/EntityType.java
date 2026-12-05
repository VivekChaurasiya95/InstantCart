package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\n\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ENTITY_TYPE_INVALID", "ENTITY_TYPE_CUSTOMER", "ENTITY_TYPE_STORE", "ENTITY_TYPE_RESTAURANT", "ENTITY_TYPE_SWIGGY_WAREHOUSE", "ENTITY_TYPE_POI", "ENTITY_TYPE_RAILWAY_STATION", "ENTITY_TYPE_SOUCHALAYA", "ENTITY_TYPE_HOTEL", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_CUSTOMER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_HOTEL;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_POI;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_RAILWAY_STATION;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_RESTAURANT;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_SOUCHALAYA;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_STORE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_SWIGGY_WAREHOUSE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class EntityType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<EntityType> ADAPTER = new x(kotlin.jvm.internal.q.a(EntityType.class), Syntax.PROTO_3, ENTITY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26919a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static EntityType a(int i2) {
            switch (i2) {
                case 0:
                    return ENTITY_TYPE_INVALID.INSTANCE;
                case 1:
                    return ENTITY_TYPE_CUSTOMER.INSTANCE;
                case 2:
                    return ENTITY_TYPE_STORE.INSTANCE;
                case 3:
                    return ENTITY_TYPE_RESTAURANT.INSTANCE;
                case 4:
                    return ENTITY_TYPE_SWIGGY_WAREHOUSE.INSTANCE;
                case 5:
                    return ENTITY_TYPE_POI.INSTANCE;
                case 6:
                    return ENTITY_TYPE_RAILWAY_STATION.INSTANCE;
                case 7:
                    return ENTITY_TYPE_SOUCHALAYA.INSTANCE;
                case 8:
                    return ENTITY_TYPE_HOTEL.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_CUSTOMER;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_CUSTOMER extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_CUSTOMER INSTANCE = new ENTITY_TYPE_CUSTOMER();

        private ENTITY_TYPE_CUSTOMER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_CUSTOMER);
        }

        public final int hashCode() {
            return 1418517046;
        }

        public final String toString() {
            return "ENTITY_TYPE_CUSTOMER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_HOTEL;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_HOTEL extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_HOTEL INSTANCE = new ENTITY_TYPE_HOTEL();

        private ENTITY_TYPE_HOTEL() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_HOTEL);
        }

        public final int hashCode() {
            return -1608630724;
        }

        public final String toString() {
            return "ENTITY_TYPE_HOTEL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_INVALID extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_INVALID INSTANCE = new ENTITY_TYPE_INVALID();

        private ENTITY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1154705535;
        }

        public final String toString() {
            return "ENTITY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_POI;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_POI extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_POI INSTANCE = new ENTITY_TYPE_POI();

        private ENTITY_TYPE_POI() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_POI);
        }

        public final int hashCode() {
            return -135744302;
        }

        public final String toString() {
            return "ENTITY_TYPE_POI";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_RAILWAY_STATION;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_RAILWAY_STATION extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_RAILWAY_STATION INSTANCE = new ENTITY_TYPE_RAILWAY_STATION();

        private ENTITY_TYPE_RAILWAY_STATION() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_RAILWAY_STATION);
        }

        public final int hashCode() {
            return 951661434;
        }

        public final String toString() {
            return "ENTITY_TYPE_RAILWAY_STATION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_RESTAURANT;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_RESTAURANT extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_RESTAURANT INSTANCE = new ENTITY_TYPE_RESTAURANT();

        private ENTITY_TYPE_RESTAURANT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_RESTAURANT);
        }

        public final int hashCode() {
            return 1498966933;
        }

        public final String toString() {
            return "ENTITY_TYPE_RESTAURANT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_SOUCHALAYA;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_SOUCHALAYA extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_SOUCHALAYA INSTANCE = new ENTITY_TYPE_SOUCHALAYA();

        private ENTITY_TYPE_SOUCHALAYA() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_SOUCHALAYA);
        }

        public final int hashCode() {
            return 1872493176;
        }

        public final String toString() {
            return "ENTITY_TYPE_SOUCHALAYA";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_STORE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_STORE extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_STORE INSTANCE = new ENTITY_TYPE_STORE();

        private ENTITY_TYPE_STORE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_STORE);
        }

        public final int hashCode() {
            return -1598327447;
        }

        public final String toString() {
            return "ENTITY_TYPE_STORE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$ENTITY_TYPE_SWIGGY_WAREHOUSE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_SWIGGY_WAREHOUSE extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_SWIGGY_WAREHOUSE INSTANCE = new ENTITY_TYPE_SWIGGY_WAREHOUSE();

        private ENTITY_TYPE_SWIGGY_WAREHOUSE() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_SWIGGY_WAREHOUSE);
        }

        public final int hashCode() {
            return -1329450640;
        }

        public final String toString() {
            return "ENTITY_TYPE_SWIGGY_WAREHOUSE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityType;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends EntityType {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.EntityType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26922a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private EntityType(int i2) {
        this.f26919a = i2;
    }

    @NotNull
    public static final EntityType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26922a() {
        return this.f26919a;
    }

    public /* synthetic */ EntityType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
