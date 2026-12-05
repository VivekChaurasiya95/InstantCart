package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.payu.threeDS2.constants.LoggingConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B»\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u000f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b4\u00103R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b5\u0010$R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b6\u0010$R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\bC\u0010$R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EnrichedAddress;", "Lcom/squareup/wire/Message;", "", "", "id", "", LoggingConstants.VERSION_KEY, "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "actual_address", "Lcom/swiggy/locationplatform/centraladdressservice/v1/SuggestedAddress;", "suggested_address", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressIntelligence;", "intelligence_block", "", "created_at", "updated_at", "created_by", "updated_by", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "entity_ctx", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDefaulting;", "defaulting_info", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CustomerEnrichmentBlock;", "customer_enrichment_block", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GeoTags;", "geo_tags", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/POIInfo;", "poi_info", "display_address", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILcom/swiggy/locationplatform/centraladdressservice/v1/Address;Lcom/swiggy/locationplatform/centraladdressservice/v1/SuggestedAddress;Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressIntelligence;JJLjava/lang/String;Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDefaulting;Lcom/swiggy/locationplatform/centraladdressservice/v1/CustomerEnrichmentBlock;Lcom/swiggy/locationplatform/centraladdressservice/v1/GeoTags;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getVersion", "()I", "Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "getActual_address", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/Address;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/SuggestedAddress;", "getSuggested_address", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/SuggestedAddress;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressIntelligence;", "getIntelligence_block", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressIntelligence;", "J", "getCreated_at", "()J", "getUpdated_at", "getCreated_by", "getUpdated_by", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "getEntity_ctx", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityCtx;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDefaulting;", "getDefaulting_info", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressDefaulting;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/CustomerEnrichmentBlock;", "getCustomer_enrichment_block", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/CustomerEnrichmentBlock;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/GeoTags;", "getGeo_tags", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/GeoTags;", "getDisplay_address", "Ljava/util/List;", "getPoi_info", "()Ljava/util/List;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EnrichedAddress extends Message {

    @NotNull
    public static final ProtoAdapter<EnrichedAddress> ADAPTER = new u(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EnrichedAddress.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.EnrichedAddress", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.Address#ADAPTER", jsonName = "actualAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Address actual_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "createdAt", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final long created_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "createdBy", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String created_by;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.CustomerEnrichmentBlock#ADAPTER", jsonName = "customerEnrichmentBlock", oneofName = "entity_enrichment_block", schemaIndex = 11, tag = 12)
    private final CustomerEnrichmentBlock customer_enrichment_block;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressDefaulting#ADAPTER", jsonName = "defaultingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final AddressDefaulting defaulting_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String display_address;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.EntityCtx#ADAPTER", jsonName = "entityCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final EntityCtx entity_ctx;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.GeoTags#ADAPTER", jsonName = "geoTags", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final GeoTags geo_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressIntelligence#ADAPTER", jsonName = "intelligenceBlock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final AddressIntelligence intelligence_block;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.POIInfo#ADAPTER", jsonName = "poiInfo", label = WireField.Label.REPEATED, schemaIndex = 13, tag = 14)
    @NotNull
    private final List<POIInfo> poi_info;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.SuggestedAddress#ADAPTER", jsonName = "suggestedAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final SuggestedAddress suggested_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "updatedAt", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final long updated_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "updatedBy", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String updated_by;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int version;

    public EnrichedAddress(String str, int i2, Address address, SuggestedAddress suggestedAddress, AddressIntelligence addressIntelligence, long j2, long j3, String str2, String str3, EntityCtx entityCtx, AddressDefaulting addressDefaulting, CustomerEnrichmentBlock customerEnrichmentBlock, GeoTags geoTags, List list, String str4, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : address, (i3 & 8) != 0 ? null : suggestedAddress, (i3 & 16) != 0 ? null : addressIntelligence, (i3 & 32) != 0 ? 0L : j2, (i3 & 64) == 0 ? j3 : 0L, (i3 & 128) != 0 ? "" : str2, (i3 & 256) != 0 ? "" : str3, (i3 & 512) != 0 ? null : entityCtx, (i3 & 1024) != 0 ? null : addressDefaulting, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : customerEnrichmentBlock, (i3 & 4096) != 0 ? null : geoTags, (i3 & 8192) != 0 ? EmptyList.f87280a : list, (i3 & 16384) == 0 ? str4 : "", (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static EnrichedAddress a(EnrichedAddress enrichedAddress, Address address, SuggestedAddress suggestedAddress, AddressIntelligence addressIntelligence, EntityCtx entityCtx, AddressDefaulting addressDefaulting, CustomerEnrichmentBlock customerEnrichmentBlock, GeoTags geoTags, List list, ByteString byteString) {
        String str = enrichedAddress.id;
        int i2 = enrichedAddress.version;
        long j2 = enrichedAddress.created_at;
        long j3 = enrichedAddress.updated_at;
        String str2 = enrichedAddress.created_by;
        String str3 = enrichedAddress.updated_by;
        String str4 = enrichedAddress.display_address;
        enrichedAddress.getClass();
        return new EnrichedAddress(str, i2, address, suggestedAddress, addressIntelligence, j2, j3, str2, str3, entityCtx, addressDefaulting, customerEnrichmentBlock, geoTags, list, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EnrichedAddress)) {
            return false;
        }
        EnrichedAddress enrichedAddress = (EnrichedAddress) obj;
        return Intrinsics.e(unknownFields(), enrichedAddress.unknownFields()) && Intrinsics.e(this.id, enrichedAddress.id) && this.version == enrichedAddress.version && Intrinsics.e(this.actual_address, enrichedAddress.actual_address) && Intrinsics.e(this.suggested_address, enrichedAddress.suggested_address) && Intrinsics.e(this.intelligence_block, enrichedAddress.intelligence_block) && this.created_at == enrichedAddress.created_at && this.updated_at == enrichedAddress.updated_at && Intrinsics.e(this.created_by, enrichedAddress.created_by) && Intrinsics.e(this.updated_by, enrichedAddress.updated_by) && Intrinsics.e(this.entity_ctx, enrichedAddress.entity_ctx) && Intrinsics.e(this.defaulting_info, enrichedAddress.defaulting_info) && Intrinsics.e(this.customer_enrichment_block, enrichedAddress.customer_enrichment_block) && Intrinsics.e(this.geo_tags, enrichedAddress.geo_tags) && Intrinsics.e(this.poi_info, enrichedAddress.poi_info) && Intrinsics.e(this.display_address, enrichedAddress.display_address);
    }

    public final Address getActual_address() {
        return this.actual_address;
    }

    public final long getCreated_at() {
        return this.created_at;
    }

    @NotNull
    public final String getCreated_by() {
        return this.created_by;
    }

    public final CustomerEnrichmentBlock getCustomer_enrichment_block() {
        return this.customer_enrichment_block;
    }

    public final AddressDefaulting getDefaulting_info() {
        return this.defaulting_info;
    }

    @NotNull
    public final String getDisplay_address() {
        return this.display_address;
    }

    public final EntityCtx getEntity_ctx() {
        return this.entity_ctx;
    }

    public final GeoTags getGeo_tags() {
        return this.geo_tags;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final AddressIntelligence getIntelligence_block() {
        return this.intelligence_block;
    }

    @NotNull
    public final List<POIInfo> getPoi_info() {
        return this.poi_info;
    }

    public final SuggestedAddress getSuggested_address() {
        return this.suggested_address;
    }

    public final long getUpdated_at() {
        return this.updated_at;
    }

    @NotNull
    public final String getUpdated_by() {
        return this.updated_by;
    }

    public final int getVersion() {
        return this.version;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.version, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37);
        Address address = this.actual_address;
        int iHashCode = (iB + (address != null ? address.hashCode() : 0)) * 37;
        SuggestedAddress suggestedAddress = this.suggested_address;
        int iHashCode2 = (iHashCode + (suggestedAddress != null ? suggestedAddress.hashCode() : 0)) * 37;
        AddressIntelligence addressIntelligence = this.intelligence_block;
        int iB2 = defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((iHashCode2 + (addressIntelligence != null ? addressIntelligence.hashCode() : 0)) * 37, 37, this.created_at), 37, this.updated_at), 37, this.created_by), 37, this.updated_by);
        EntityCtx entityCtx = this.entity_ctx;
        int iHashCode3 = (iB2 + (entityCtx != null ? entityCtx.hashCode() : 0)) * 37;
        AddressDefaulting addressDefaulting = this.defaulting_info;
        int iHashCode4 = (iHashCode3 + (addressDefaulting != null ? addressDefaulting.hashCode() : 0)) * 37;
        CustomerEnrichmentBlock customerEnrichmentBlock = this.customer_enrichment_block;
        int iHashCode5 = (iHashCode4 + (customerEnrichmentBlock != null ? customerEnrichmentBlock.hashCode() : 0)) * 37;
        GeoTags geoTags = this.geo_tags;
        int iHashCode6 = this.display_address.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode5 + (geoTags != null ? geoTags.hashCode() : 0)) * 37, 37, this.poi_info);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.q(this.version, "version=", arrayList);
        Address address = this.actual_address;
        if (address != null) {
            arrayList.add("actual_address=" + address);
        }
        SuggestedAddress suggestedAddress = this.suggested_address;
        if (suggestedAddress != null) {
            arrayList.add("suggested_address=" + suggestedAddress);
        }
        AddressIntelligence addressIntelligence = this.intelligence_block;
        if (addressIntelligence != null) {
            arrayList.add("intelligence_block=" + addressIntelligence);
        }
        com.google.android.gms.internal.ads.a.o(this.created_at, "created_at=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.updated_at, "updated_at=", arrayList);
        com.google.android.gms.internal.ads.a.v("created_by=", Internal.sanitize(this.created_by), arrayList);
        com.google.android.gms.internal.ads.a.v("updated_by=", Internal.sanitize(this.updated_by), arrayList);
        EntityCtx entityCtx = this.entity_ctx;
        if (entityCtx != null) {
            arrayList.add("entity_ctx=" + entityCtx);
        }
        AddressDefaulting addressDefaulting = this.defaulting_info;
        if (addressDefaulting != null) {
            arrayList.add("defaulting_info=" + addressDefaulting);
        }
        CustomerEnrichmentBlock customerEnrichmentBlock = this.customer_enrichment_block;
        if (customerEnrichmentBlock != null) {
            arrayList.add("customer_enrichment_block=" + customerEnrichmentBlock);
        }
        GeoTags geoTags = this.geo_tags;
        if (geoTags != null) {
            arrayList.add("geo_tags=" + geoTags);
        }
        if (!this.poi_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("poi_info=", arrayList, this.poi_info);
        }
        com.google.android.gms.internal.ads.a.v("display_address=", Internal.sanitize(this.display_address), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "EnrichedAddress{", "}", null, 56);
    }

    public EnrichedAddress() {
        this(null, 0, null, null, null, 0L, 0L, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public EnrichedAddress(@NotNull String str, int i2, Address address, SuggestedAddress suggestedAddress, AddressIntelligence addressIntelligence, long j2, long j3, @NotNull String str2, @NotNull String str3, EntityCtx entityCtx, AddressDefaulting addressDefaulting, CustomerEnrichmentBlock customerEnrichmentBlock, GeoTags geoTags, @NotNull List<POIInfo> list, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.version = i2;
        this.actual_address = address;
        this.suggested_address = suggestedAddress;
        this.intelligence_block = addressIntelligence;
        this.created_at = j2;
        this.updated_at = j3;
        this.created_by = str2;
        this.updated_by = str3;
        this.entity_ctx = entityCtx;
        this.defaulting_info = addressDefaulting;
        this.customer_enrichment_block = customerEnrichmentBlock;
        this.geo_tags = geoTags;
        this.display_address = str4;
        this.poi_info = Internal.immutableCopyOf("poi_info", list);
    }
}
