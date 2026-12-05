package com.swiggy.locationplatform.placesmanager.v1;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\"\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001!()*+,-./0123456789:;<=>?@ABCDEFGH¨\u0006I"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PLACE_TYPE_INVALID", "PLACE_TYPE_SWIGGY_CITY", "PLACE_TYPE_SOCIETY", "PLACE_TYPE_TECH_PARK", "PLACE_TYPE_MALL", "PLACE_TYPE_HOSTEL", "PLACE_TYPE_HOTEL", "PLACE_TYPE_COMMERCIAL_CENTRE", "PLACE_TYPE_EDUCATIONAL_INSTITUTE", "PLACE_TYPE_HOSPITAL", "PLACE_TYPE_GOVERNMENT_OFFICE", "PLACE_TYPE_BANK", "PLACE_TYPE_SPORTS_COMPLEX", "PLACE_TYPE_PLACE_OF_WORSHIP", "PLACE_TYPE_FACTORY", "PLACE_TYPE_SHOWROOM", "PLACE_TYPE_BANQUET_HALL", "PLACE_TYPE_LOCAL_STORE", "PLACE_TYPE_LOCALITY", "PLACE_TYPE_RAILWAY_STATION", "PLACE_TYPE_AIRPORT", "PLACE_TYPE_METRO_STATION", "PLACE_TYPE_BUS_STATION", "PLACE_TYPE_RESORT", "PLACE_TYPE_INDUSTRIAL_PARK", "PLACE_TYPE_WAREHOUSE", "PLACE_TYPE_COMMERCIAL_STREET", "PLACE_TYPE_GATED_COMMUNITY", "PLACE_TYPE_COMMERCIAL_MARKET", "PLACE_TYPE_DEFENCE_AREA", "PLACE_TYPE_VEG_ONLY", "PLACE_TYPE_POINT_OF_INTEREST", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_AIRPORT;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_BANK;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_BANQUET_HALL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_BUS_STATION;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_COMMERCIAL_CENTRE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_COMMERCIAL_MARKET;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_COMMERCIAL_STREET;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_DEFENCE_AREA;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_EDUCATIONAL_INSTITUTE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_FACTORY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_GATED_COMMUNITY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_GOVERNMENT_OFFICE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_HOSPITAL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_HOSTEL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_HOTEL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_INDUSTRIAL_PARK;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_INVALID;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_LOCALITY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_LOCAL_STORE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_MALL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_METRO_STATION;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_PLACE_OF_WORSHIP;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_POINT_OF_INTEREST;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_RAILWAY_STATION;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_RESORT;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SHOWROOM;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SOCIETY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SPORTS_COMPLEX;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SWIGGY_CITY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_TECH_PARK;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_VEG_ONLY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_WAREHOUSE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$Unrecognized;", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class PlaceType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<PlaceType> ADAPTER = new a(q.a(PlaceType.class), Syntax.PROTO_3, PLACE_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26928a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static PlaceType a(int i2) {
            if (i2 == 1001) {
                return PLACE_TYPE_POINT_OF_INTEREST.INSTANCE;
            }
            switch (i2) {
                case 0:
                    return PLACE_TYPE_INVALID.INSTANCE;
                case 1:
                    return PLACE_TYPE_SWIGGY_CITY.INSTANCE;
                case 2:
                    return PLACE_TYPE_SOCIETY.INSTANCE;
                case 3:
                    return PLACE_TYPE_TECH_PARK.INSTANCE;
                case 4:
                    return PLACE_TYPE_MALL.INSTANCE;
                case 5:
                    return PLACE_TYPE_HOSTEL.INSTANCE;
                case 6:
                    return PLACE_TYPE_HOTEL.INSTANCE;
                case 7:
                    return PLACE_TYPE_COMMERCIAL_CENTRE.INSTANCE;
                case 8:
                    return PLACE_TYPE_EDUCATIONAL_INSTITUTE.INSTANCE;
                case 9:
                    return PLACE_TYPE_HOSPITAL.INSTANCE;
                case 10:
                    return PLACE_TYPE_GOVERNMENT_OFFICE.INSTANCE;
                case 11:
                    return PLACE_TYPE_BANK.INSTANCE;
                case 12:
                    return PLACE_TYPE_SPORTS_COMPLEX.INSTANCE;
                case 13:
                    return PLACE_TYPE_PLACE_OF_WORSHIP.INSTANCE;
                case 14:
                    return PLACE_TYPE_FACTORY.INSTANCE;
                case 15:
                    return PLACE_TYPE_SHOWROOM.INSTANCE;
                case 16:
                    return PLACE_TYPE_BANQUET_HALL.INSTANCE;
                case 17:
                    return PLACE_TYPE_LOCAL_STORE.INSTANCE;
                case 18:
                    return PLACE_TYPE_LOCALITY.INSTANCE;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    return PLACE_TYPE_RAILWAY_STATION.INSTANCE;
                case 20:
                    return PLACE_TYPE_AIRPORT.INSTANCE;
                case 21:
                    return PLACE_TYPE_METRO_STATION.INSTANCE;
                case 22:
                    return PLACE_TYPE_BUS_STATION.INSTANCE;
                case 23:
                    return PLACE_TYPE_RESORT.INSTANCE;
                case 24:
                    return PLACE_TYPE_INDUSTRIAL_PARK.INSTANCE;
                case 25:
                    return PLACE_TYPE_WAREHOUSE.INSTANCE;
                case 26:
                    return PLACE_TYPE_COMMERCIAL_STREET.INSTANCE;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    return PLACE_TYPE_GATED_COMMUNITY.INSTANCE;
                case 28:
                    return PLACE_TYPE_COMMERCIAL_MARKET.INSTANCE;
                case 29:
                    return PLACE_TYPE_DEFENCE_AREA.INSTANCE;
                case 30:
                    return PLACE_TYPE_VEG_ONLY.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_AIRPORT;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_AIRPORT extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_AIRPORT INSTANCE = new PLACE_TYPE_AIRPORT();

        private PLACE_TYPE_AIRPORT() {
            super(20, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_AIRPORT);
        }

        public final int hashCode() {
            return 1649547544;
        }

        public final String toString() {
            return "PLACE_TYPE_AIRPORT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_BANK;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_BANK extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_BANK INSTANCE = new PLACE_TYPE_BANK();

        private PLACE_TYPE_BANK() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_BANK);
        }

        public final int hashCode() {
            return 567241967;
        }

        public final String toString() {
            return "PLACE_TYPE_BANK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_BANQUET_HALL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_BANQUET_HALL extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_BANQUET_HALL INSTANCE = new PLACE_TYPE_BANQUET_HALL();

        private PLACE_TYPE_BANQUET_HALL() {
            super(16, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_BANQUET_HALL);
        }

        public final int hashCode() {
            return -72938551;
        }

        public final String toString() {
            return "PLACE_TYPE_BANQUET_HALL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_BUS_STATION;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_BUS_STATION extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_BUS_STATION INSTANCE = new PLACE_TYPE_BUS_STATION();

        private PLACE_TYPE_BUS_STATION() {
            super(22, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_BUS_STATION);
        }

        public final int hashCode() {
            return -740685790;
        }

        public final String toString() {
            return "PLACE_TYPE_BUS_STATION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_COMMERCIAL_CENTRE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_COMMERCIAL_CENTRE extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_COMMERCIAL_CENTRE INSTANCE = new PLACE_TYPE_COMMERCIAL_CENTRE();

        private PLACE_TYPE_COMMERCIAL_CENTRE() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_COMMERCIAL_CENTRE);
        }

        public final int hashCode() {
            return -81363811;
        }

        public final String toString() {
            return "PLACE_TYPE_COMMERCIAL_CENTRE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_COMMERCIAL_MARKET;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_COMMERCIAL_MARKET extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_COMMERCIAL_MARKET INSTANCE = new PLACE_TYPE_COMMERCIAL_MARKET();

        private PLACE_TYPE_COMMERCIAL_MARKET() {
            super(28, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_COMMERCIAL_MARKET);
        }

        public final int hashCode() {
            return 201343742;
        }

        public final String toString() {
            return "PLACE_TYPE_COMMERCIAL_MARKET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_COMMERCIAL_STREET;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_COMMERCIAL_STREET extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_COMMERCIAL_STREET INSTANCE = new PLACE_TYPE_COMMERCIAL_STREET();

        private PLACE_TYPE_COMMERCIAL_STREET() {
            super(26, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_COMMERCIAL_STREET);
        }

        public final int hashCode() {
            return 390659781;
        }

        public final String toString() {
            return "PLACE_TYPE_COMMERCIAL_STREET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_DEFENCE_AREA;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_DEFENCE_AREA extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_DEFENCE_AREA INSTANCE = new PLACE_TYPE_DEFENCE_AREA();

        private PLACE_TYPE_DEFENCE_AREA() {
            super(29, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_DEFENCE_AREA);
        }

        public final int hashCode() {
            return 1854673647;
        }

        public final String toString() {
            return "PLACE_TYPE_DEFENCE_AREA";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_EDUCATIONAL_INSTITUTE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_EDUCATIONAL_INSTITUTE extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_EDUCATIONAL_INSTITUTE INSTANCE = new PLACE_TYPE_EDUCATIONAL_INSTITUTE();

        private PLACE_TYPE_EDUCATIONAL_INSTITUTE() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_EDUCATIONAL_INSTITUTE);
        }

        public final int hashCode() {
            return 854043670;
        }

        public final String toString() {
            return "PLACE_TYPE_EDUCATIONAL_INSTITUTE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_FACTORY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_FACTORY extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_FACTORY INSTANCE = new PLACE_TYPE_FACTORY();

        private PLACE_TYPE_FACTORY() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_FACTORY);
        }

        public final int hashCode() {
            return 1549331799;
        }

        public final String toString() {
            return "PLACE_TYPE_FACTORY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_GATED_COMMUNITY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_GATED_COMMUNITY extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_GATED_COMMUNITY INSTANCE = new PLACE_TYPE_GATED_COMMUNITY();

        private PLACE_TYPE_GATED_COMMUNITY() {
            super(27, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_GATED_COMMUNITY);
        }

        public final int hashCode() {
            return -1015183536;
        }

        public final String toString() {
            return "PLACE_TYPE_GATED_COMMUNITY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_GOVERNMENT_OFFICE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_GOVERNMENT_OFFICE extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_GOVERNMENT_OFFICE INSTANCE = new PLACE_TYPE_GOVERNMENT_OFFICE();

        private PLACE_TYPE_GOVERNMENT_OFFICE() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_GOVERNMENT_OFFICE);
        }

        public final int hashCode() {
            return 810013943;
        }

        public final String toString() {
            return "PLACE_TYPE_GOVERNMENT_OFFICE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_HOSPITAL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_HOSPITAL extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_HOSPITAL INSTANCE = new PLACE_TYPE_HOSPITAL();

        private PLACE_TYPE_HOSPITAL() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_HOSPITAL);
        }

        public final int hashCode() {
            return -30356627;
        }

        public final String toString() {
            return "PLACE_TYPE_HOSPITAL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_HOSTEL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_HOSTEL extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_HOSTEL INSTANCE = new PLACE_TYPE_HOSTEL();

        private PLACE_TYPE_HOSTEL() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_HOSTEL);
        }

        public final int hashCode() {
            return -156452286;
        }

        public final String toString() {
            return "PLACE_TYPE_HOSTEL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_HOTEL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_HOTEL extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_HOTEL INSTANCE = new PLACE_TYPE_HOTEL();

        private PLACE_TYPE_HOTEL() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_HOTEL);
        }

        public final int hashCode() {
            return 410595649;
        }

        public final String toString() {
            return "PLACE_TYPE_HOTEL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_INDUSTRIAL_PARK;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_INDUSTRIAL_PARK extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_INDUSTRIAL_PARK INSTANCE = new PLACE_TYPE_INDUSTRIAL_PARK();

        private PLACE_TYPE_INDUSTRIAL_PARK() {
            super(24, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_INDUSTRIAL_PARK);
        }

        public final int hashCode() {
            return -2123780771;
        }

        public final String toString() {
            return "PLACE_TYPE_INDUSTRIAL_PARK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_INVALID;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_INVALID extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_INVALID INSTANCE = new PLACE_TYPE_INVALID();

        private PLACE_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_INVALID);
        }

        public final int hashCode() {
            return 306032196;
        }

        public final String toString() {
            return "PLACE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_LOCALITY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_LOCALITY extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_LOCALITY INSTANCE = new PLACE_TYPE_LOCALITY();

        private PLACE_TYPE_LOCALITY() {
            super(18, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_LOCALITY);
        }

        public final int hashCode() {
            return -2120889706;
        }

        public final String toString() {
            return "PLACE_TYPE_LOCALITY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_LOCAL_STORE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_LOCAL_STORE extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_LOCAL_STORE INSTANCE = new PLACE_TYPE_LOCAL_STORE();

        private PLACE_TYPE_LOCAL_STORE() {
            super(17, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_LOCAL_STORE);
        }

        public final int hashCode() {
            return 467507386;
        }

        public final String toString() {
            return "PLACE_TYPE_LOCAL_STORE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_MALL;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_MALL extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_MALL INSTANCE = new PLACE_TYPE_MALL();

        private PLACE_TYPE_MALL() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_MALL);
        }

        public final int hashCode() {
            return 567569607;
        }

        public final String toString() {
            return "PLACE_TYPE_MALL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_METRO_STATION;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_METRO_STATION extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_METRO_STATION INSTANCE = new PLACE_TYPE_METRO_STATION();

        private PLACE_TYPE_METRO_STATION() {
            super(21, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_METRO_STATION);
        }

        public final int hashCode() {
            return 344345211;
        }

        public final String toString() {
            return "PLACE_TYPE_METRO_STATION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_PLACE_OF_WORSHIP;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_PLACE_OF_WORSHIP extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_PLACE_OF_WORSHIP INSTANCE = new PLACE_TYPE_PLACE_OF_WORSHIP();

        private PLACE_TYPE_PLACE_OF_WORSHIP() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_PLACE_OF_WORSHIP);
        }

        public final int hashCode() {
            return 1876158425;
        }

        public final String toString() {
            return "PLACE_TYPE_PLACE_OF_WORSHIP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_POINT_OF_INTEREST;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_POINT_OF_INTEREST extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_POINT_OF_INTEREST INSTANCE = new PLACE_TYPE_POINT_OF_INTEREST();

        private PLACE_TYPE_POINT_OF_INTEREST() {
            super(1001, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_POINT_OF_INTEREST);
        }

        public final int hashCode() {
            return -874430352;
        }

        public final String toString() {
            return "PLACE_TYPE_POINT_OF_INTEREST";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_RAILWAY_STATION;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_RAILWAY_STATION extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_RAILWAY_STATION INSTANCE = new PLACE_TYPE_RAILWAY_STATION();

        private PLACE_TYPE_RAILWAY_STATION() {
            super(19, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_RAILWAY_STATION);
        }

        public final int hashCode() {
            return -2034768833;
        }

        public final String toString() {
            return "PLACE_TYPE_RAILWAY_STATION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_RESORT;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_RESORT extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_RESORT INSTANCE = new PLACE_TYPE_RESORT();

        private PLACE_TYPE_RESORT() {
            super(23, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_RESORT);
        }

        public final int hashCode() {
            return 120599620;
        }

        public final String toString() {
            return "PLACE_TYPE_RESORT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SHOWROOM;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_SHOWROOM extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_SHOWROOM INSTANCE = new PLACE_TYPE_SHOWROOM();

        private PLACE_TYPE_SHOWROOM() {
            super(15, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_SHOWROOM);
        }

        public final int hashCode() {
            return -64658805;
        }

        public final String toString() {
            return "PLACE_TYPE_SHOWROOM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SOCIETY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_SOCIETY extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_SOCIETY INSTANCE = new PLACE_TYPE_SOCIETY();

        private PLACE_TYPE_SOCIETY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_SOCIETY);
        }

        public final int hashCode() {
            return 602448629;
        }

        public final String toString() {
            return "PLACE_TYPE_SOCIETY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SPORTS_COMPLEX;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_SPORTS_COMPLEX extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_SPORTS_COMPLEX INSTANCE = new PLACE_TYPE_SPORTS_COMPLEX();

        private PLACE_TYPE_SPORTS_COMPLEX() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_SPORTS_COMPLEX);
        }

        public final int hashCode() {
            return 631328451;
        }

        public final String toString() {
            return "PLACE_TYPE_SPORTS_COMPLEX";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_SWIGGY_CITY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_SWIGGY_CITY extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_SWIGGY_CITY INSTANCE = new PLACE_TYPE_SWIGGY_CITY();

        private PLACE_TYPE_SWIGGY_CITY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_SWIGGY_CITY);
        }

        public final int hashCode() {
            return -1489978941;
        }

        public final String toString() {
            return "PLACE_TYPE_SWIGGY_CITY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_TECH_PARK;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_TECH_PARK extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_TECH_PARK INSTANCE = new PLACE_TYPE_TECH_PARK();

        private PLACE_TYPE_TECH_PARK() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_TECH_PARK);
        }

        public final int hashCode() {
            return 1367068960;
        }

        public final String toString() {
            return "PLACE_TYPE_TECH_PARK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_VEG_ONLY;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_VEG_ONLY extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_VEG_ONLY INSTANCE = new PLACE_TYPE_VEG_ONLY();

        private PLACE_TYPE_VEG_ONLY() {
            super(30, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_VEG_ONLY);
        }

        public final int hashCode() {
            return -2015441594;
        }

        public final String toString() {
            return "PLACE_TYPE_VEG_ONLY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$PLACE_TYPE_WAREHOUSE;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "<init>", "()V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PLACE_TYPE_WAREHOUSE extends PlaceType {

        @NotNull
        public static final PLACE_TYPE_WAREHOUSE INSTANCE = new PLACE_TYPE_WAREHOUSE();

        private PLACE_TYPE_WAREHOUSE() {
            super(25, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PLACE_TYPE_WAREHOUSE);
        }

        public final int hashCode() {
            return -2116086832;
        }

        public final String toString() {
            return "PLACE_TYPE_WAREHOUSE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType$Unrecognized;", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "", "value", "<init>", "(I)V", "places-manager"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends PlaceType {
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

        @Override // com.swiggy.locationplatform.placesmanager.v1.PlaceType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26925a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private PlaceType(int i2) {
        this.f26928a = i2;
    }

    @NotNull
    public static final PlaceType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26925a() {
        return this.f26928a;
    }

    public /* synthetic */ PlaceType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
