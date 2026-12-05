package com.swiggy.presentation.stores.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo;", "Lcom/squareup/wire/Message;", "", "", "serviceability", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "non_serviceable_reason", "last_mile_distance_string", "sla_string", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getServiceability", "()Ljava/lang/String;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "getNon_serviceable_reason", "()Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "getLast_mile_distance_string", "getSla_string", "NonServiceableReason", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoreServiceabilityInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StoreServiceabilityInfo> ADAPTER = new g(FieldEncoding.LENGTH_DELIMITED, q.a(StoreServiceabilityInfo.class), "type.googleapis.com/swiggy.presentation.stores.v1.StoreServiceabilityInfo", Syntax.PROTO_3, null, "swiggy/presentation/stores/v1/store.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lastMileDistanceString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String last_mile_distance_string;

    @WireField(adapter = "com.swiggy.presentation.stores.v1.StoreServiceabilityInfo$NonServiceableReason#ADAPTER", jsonName = "nonServiceableReason", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final NonServiceableReason non_serviceable_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String serviceability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slaString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sla_string;

    public /* synthetic */ StoreServiceabilityInfo(String str, NonServiceableReason nonServiceableReason, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE : nonServiceableReason, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static StoreServiceabilityInfo a(StoreServiceabilityInfo storeServiceabilityInfo, ByteString byteString) {
        String str = storeServiceabilityInfo.serviceability;
        NonServiceableReason nonServiceableReason = storeServiceabilityInfo.non_serviceable_reason;
        String str2 = storeServiceabilityInfo.last_mile_distance_string;
        String str3 = storeServiceabilityInfo.sla_string;
        storeServiceabilityInfo.getClass();
        return new StoreServiceabilityInfo(str, nonServiceableReason, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoreServiceabilityInfo)) {
            return false;
        }
        StoreServiceabilityInfo storeServiceabilityInfo = (StoreServiceabilityInfo) obj;
        return Intrinsics.e(unknownFields(), storeServiceabilityInfo.unknownFields()) && Intrinsics.e(this.serviceability, storeServiceabilityInfo.serviceability) && Intrinsics.e(this.non_serviceable_reason, storeServiceabilityInfo.non_serviceable_reason) && Intrinsics.e(this.last_mile_distance_string, storeServiceabilityInfo.last_mile_distance_string) && Intrinsics.e(this.sla_string, storeServiceabilityInfo.sla_string);
    }

    @NotNull
    public final String getLast_mile_distance_string() {
        return this.last_mile_distance_string;
    }

    @NotNull
    public final NonServiceableReason getNon_serviceable_reason() {
        return this.non_serviceable_reason;
    }

    @NotNull
    public final String getServiceability() {
        return this.serviceability;
    }

    @NotNull
    public final String getSla_string() {
        return this.sla_string;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.sla_string.hashCode() + w.b((this.non_serviceable_reason.hashCode() + w.b(unknownFields().hashCode() * 37, 37, this.serviceability)) * 37, 37, this.last_mile_distance_string);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("serviceability=", Internal.sanitize(this.serviceability), arrayList);
        arrayList.add("non_serviceable_reason=" + this.non_serviceable_reason);
        com.google.android.gms.internal.ads.a.v("last_mile_distance_string=", Internal.sanitize(this.last_mile_distance_string), arrayList);
        com.google.android.gms.internal.ads.a.v("sla_string=", Internal.sanitize(this.sla_string), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StoreServiceabilityInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0015\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0014\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-.¨\u0006/"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "NON_SERVICEABLE_REASON_INVALID", "NON_SERVICEABLE_REASON_LAST_MILE", "NON_SERVICEABLE_REASON_MAX_SLA", "NON_SERVICEABLE_REASON_ITEMS_EXCEED", "NON_SERVICEABLE_REASON_RAIN", "NON_SERVICEABLE_REASON_TEMP_LAST_MILE", "NON_SERVICEABLE_REASON_ZONE_NOT_OPEN", "NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN", "NON_SERVICEABLE_REASON_BANNER_FACTOR", "NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER", "NON_SERVICEABLE_REASON_BLACK_ZONE", "NON_SERVICEABLE_REASON_SERVICE_DOWN", "NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT", "NON_SERVICEABLE_REASON_REASON_NOT_FOUND", "NON_SERVICEABLE_REASON_MULTI_CITY", "NON_SERVICEABLE_REASON_ZONE_NOT_FOUND", "NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED", "NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED", "NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED", "Unrecognized", "Companion", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_BANNER_FACTOR;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_BLACK_ZONE;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_INVALID;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_ITEMS_EXCEED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_LAST_MILE;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_MAX_SLA;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_MULTI_CITY;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_RAIN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_REASON_NOT_FOUND;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_SERVICE_DOWN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_TEMP_LAST_MILE;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_ZONE_NOT_FOUND;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_ZONE_NOT_OPEN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$Unrecognized;", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class NonServiceableReason implements WireEnum {

        @NotNull
        public static final ProtoAdapter<NonServiceableReason> ADAPTER = new h(q.a(NonServiceableReason.class), Syntax.PROTO_3, NON_SERVICEABLE_REASON_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27145a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static NonServiceableReason a(int i2) {
                switch (i2) {
                    case 0:
                        return NON_SERVICEABLE_REASON_INVALID.INSTANCE;
                    case 1:
                        return NON_SERVICEABLE_REASON_LAST_MILE.INSTANCE;
                    case 2:
                        return NON_SERVICEABLE_REASON_MAX_SLA.INSTANCE;
                    case 3:
                        return NON_SERVICEABLE_REASON_ITEMS_EXCEED.INSTANCE;
                    case 4:
                        return NON_SERVICEABLE_REASON_RAIN.INSTANCE;
                    case 5:
                        return NON_SERVICEABLE_REASON_TEMP_LAST_MILE.INSTANCE;
                    case 6:
                        return NON_SERVICEABLE_REASON_ZONE_NOT_OPEN.INSTANCE;
                    case 7:
                        return NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN.INSTANCE;
                    case 8:
                        return NON_SERVICEABLE_REASON_BANNER_FACTOR.INSTANCE;
                    case 9:
                        return NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER.INSTANCE;
                    case 10:
                        return NON_SERVICEABLE_REASON_BLACK_ZONE.INSTANCE;
                    case 11:
                        return NON_SERVICEABLE_REASON_SERVICE_DOWN.INSTANCE;
                    case 12:
                        return NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT.INSTANCE;
                    case 13:
                        return NON_SERVICEABLE_REASON_REASON_NOT_FOUND.INSTANCE;
                    case 14:
                        return NON_SERVICEABLE_REASON_MULTI_CITY.INSTANCE;
                    case 15:
                        return NON_SERVICEABLE_REASON_ZONE_NOT_FOUND.INSTANCE;
                    case 16:
                        return NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED.INSTANCE;
                    case 17:
                        return NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED.INSTANCE;
                    case 18:
                        return NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_BANNER_FACTOR;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_BANNER_FACTOR extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_BANNER_FACTOR INSTANCE = new NON_SERVICEABLE_REASON_BANNER_FACTOR();

            private NON_SERVICEABLE_REASON_BANNER_FACTOR() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_BANNER_FACTOR);
            }

            public final int hashCode() {
                return 211319145;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_BANNER_FACTOR";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_BLACK_ZONE;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_BLACK_ZONE extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_BLACK_ZONE INSTANCE = new NON_SERVICEABLE_REASON_BLACK_ZONE();

            private NON_SERVICEABLE_REASON_BLACK_ZONE() {
                super(10, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_BLACK_ZONE);
            }

            public final int hashCode() {
                return -1014653499;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_BLACK_ZONE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT INSTANCE = new NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT();

            private NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT() {
                super(12, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT);
            }

            public final int hashCode() {
                return -1606878681;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED INSTANCE = new NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED();

            private NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED() {
                super(17, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED);
            }

            public final int hashCode() {
                return 1960634498;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_DROP_LOCATION_NOT_ENABLED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_INVALID;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_INVALID extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_INVALID INSTANCE = new NON_SERVICEABLE_REASON_INVALID();

            private NON_SERVICEABLE_REASON_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_INVALID);
            }

            public final int hashCode() {
                return 1091613374;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_ITEMS_EXCEED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_ITEMS_EXCEED extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_ITEMS_EXCEED INSTANCE = new NON_SERVICEABLE_REASON_ITEMS_EXCEED();

            private NON_SERVICEABLE_REASON_ITEMS_EXCEED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_ITEMS_EXCEED);
            }

            public final int hashCode() {
                return -1927940948;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_ITEMS_EXCEED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_LAST_MILE;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_LAST_MILE extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_LAST_MILE INSTANCE = new NON_SERVICEABLE_REASON_LAST_MILE();

            private NON_SERVICEABLE_REASON_LAST_MILE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_LAST_MILE);
            }

            public final int hashCode() {
                return 953421637;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_LAST_MILE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_MAX_SLA;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_MAX_SLA extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_MAX_SLA INSTANCE = new NON_SERVICEABLE_REASON_MAX_SLA();

            private NON_SERVICEABLE_REASON_MAX_SLA() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_MAX_SLA);
            }

            public final int hashCode() {
                return -22770572;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_MAX_SLA";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_MULTI_CITY;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_MULTI_CITY extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_MULTI_CITY INSTANCE = new NON_SERVICEABLE_REASON_MULTI_CITY();

            private NON_SERVICEABLE_REASON_MULTI_CITY() {
                super(14, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_MULTI_CITY);
            }

            public final int hashCode() {
                return 1872233098;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_MULTI_CITY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER INSTANCE = new NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER();

            private NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER() {
                super(9, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER);
            }

            public final int hashCode() {
                return 590453035;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED INSTANCE = new NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED();

            private NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED() {
                super(16, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED);
            }

            public final int hashCode() {
                return -1071411883;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_PICKUP_LOCATION_NOT_ENABLED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED INSTANCE = new NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED();

            private NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED() {
                super(18, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED);
            }

            public final int hashCode() {
                return 595658752;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_POD_CAPACITY_REACHED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_RAIN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_RAIN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_RAIN INSTANCE = new NON_SERVICEABLE_REASON_RAIN();

            private NON_SERVICEABLE_REASON_RAIN() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_RAIN);
            }

            public final int hashCode() {
                return 1320456205;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_RAIN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_REASON_NOT_FOUND;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_REASON_NOT_FOUND extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_REASON_NOT_FOUND INSTANCE = new NON_SERVICEABLE_REASON_REASON_NOT_FOUND();

            private NON_SERVICEABLE_REASON_REASON_NOT_FOUND() {
                super(13, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_REASON_NOT_FOUND);
            }

            public final int hashCode() {
                return 1406269844;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_REASON_NOT_FOUND";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN INSTANCE = new NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN();

            private NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN);
            }

            public final int hashCode() {
                return 961528191;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_SERVICE_DOWN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_SERVICE_DOWN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_SERVICE_DOWN INSTANCE = new NON_SERVICEABLE_REASON_SERVICE_DOWN();

            private NON_SERVICEABLE_REASON_SERVICE_DOWN() {
                super(11, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_SERVICE_DOWN);
            }

            public final int hashCode() {
                return -416572539;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_SERVICE_DOWN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_TEMP_LAST_MILE;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_TEMP_LAST_MILE extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_TEMP_LAST_MILE INSTANCE = new NON_SERVICEABLE_REASON_TEMP_LAST_MILE();

            private NON_SERVICEABLE_REASON_TEMP_LAST_MILE() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_TEMP_LAST_MILE);
            }

            public final int hashCode() {
                return 1062125228;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_TEMP_LAST_MILE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_ZONE_NOT_FOUND;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_ZONE_NOT_FOUND extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_ZONE_NOT_FOUND INSTANCE = new NON_SERVICEABLE_REASON_ZONE_NOT_FOUND();

            private NON_SERVICEABLE_REASON_ZONE_NOT_FOUND() {
                super(15, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_ZONE_NOT_FOUND);
            }

            public final int hashCode() {
                return -1700571332;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_ZONE_NOT_FOUND";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$NON_SERVICEABLE_REASON_ZONE_NOT_OPEN;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "<init>", "()V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_ZONE_NOT_OPEN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_ZONE_NOT_OPEN INSTANCE = new NON_SERVICEABLE_REASON_ZONE_NOT_OPEN();

            private NON_SERVICEABLE_REASON_ZONE_NOT_OPEN() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_ZONE_NOT_OPEN);
            }

            public final int hashCode() {
                return 2023621424;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_ZONE_NOT_OPEN";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason$Unrecognized;", "Lcom/swiggy/presentation/stores/v1/StoreServiceabilityInfo$NonServiceableReason;", "", "value", "<init>", "(I)V", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends NonServiceableReason {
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

            @Override // com.swiggy.presentation.stores.v1.StoreServiceabilityInfo.NonServiceableReason, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26765a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private NonServiceableReason(int i2) {
            this.f27145a = i2;
        }

        @NotNull
        public static final NonServiceableReason fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26765a() {
            return this.f27145a;
        }

        public /* synthetic */ NonServiceableReason(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public StoreServiceabilityInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public StoreServiceabilityInfo(@NotNull String str, @NotNull NonServiceableReason nonServiceableReason, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.serviceability = str;
        this.non_serviceable_reason = nonServiceableReason;
        this.last_mile_distance_string = str2;
        this.sla_string = str3;
    }
}
