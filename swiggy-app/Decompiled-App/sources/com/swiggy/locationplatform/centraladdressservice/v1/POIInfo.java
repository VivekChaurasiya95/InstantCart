package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.locationplatform.placesmanager.v1.PlaceType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/POIInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "place_type", "Lcom/swiggy/locationplatform/centraladdressservice/v1/VendorMeta;", "vendor_meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;Lcom/swiggy/locationplatform/centraladdressservice/v1/VendorMeta;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "getPlace_type", "()Lcom/swiggy/locationplatform/placesmanager/v1/PlaceType;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/VendorMeta;", "getVendor_meta", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/VendorMeta;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class POIInfo extends Message {

    @NotNull
    public static final ProtoAdapter<POIInfo> ADAPTER = new s0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(POIInfo.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.POIInfo", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.locationplatform.placesmanager.v1.PlaceType#ADAPTER", jsonName = "placeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final PlaceType place_type;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.VendorMeta#ADAPTER", jsonName = "vendorMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final VendorMeta vendor_meta;

    public /* synthetic */ POIInfo(String str, String str2, PlaceType placeType, VendorMeta vendorMeta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? PlaceType.PLACE_TYPE_INVALID.INSTANCE : placeType, (i2 & 8) != 0 ? null : vendorMeta, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static POIInfo a(POIInfo pOIInfo, VendorMeta vendorMeta, ByteString byteString) {
        String str = pOIInfo.id;
        String str2 = pOIInfo.name;
        PlaceType placeType = pOIInfo.place_type;
        pOIInfo.getClass();
        return new POIInfo(str, str2, placeType, vendorMeta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof POIInfo)) {
            return false;
        }
        POIInfo pOIInfo = (POIInfo) obj;
        return Intrinsics.e(unknownFields(), pOIInfo.unknownFields()) && Intrinsics.e(this.id, pOIInfo.id) && Intrinsics.e(this.name, pOIInfo.name) && Intrinsics.e(this.place_type, pOIInfo.place_type) && Intrinsics.e(this.vendor_meta, pOIInfo.vendor_meta);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final PlaceType getPlace_type() {
        return this.place_type;
    }

    public final VendorMeta getVendor_meta() {
        return this.vendor_meta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.place_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name)) * 37;
        VendorMeta vendorMeta = this.vendor_meta;
        int iHashCode2 = iHashCode + (vendorMeta != null ? vendorMeta.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        arrayList.add("place_type=" + this.place_type);
        VendorMeta vendorMeta = this.vendor_meta;
        if (vendorMeta != null) {
            arrayList.add("vendor_meta=" + vendorMeta);
        }
        return CollectionsKt.b0(arrayList, ", ", "POIInfo{", "}", null, 56);
    }

    public POIInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public POIInfo(@NotNull String str, @NotNull String str2, @NotNull PlaceType placeType, VendorMeta vendorMeta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.place_type = placeType;
        this.vendor_meta = vendorMeta;
    }
}
