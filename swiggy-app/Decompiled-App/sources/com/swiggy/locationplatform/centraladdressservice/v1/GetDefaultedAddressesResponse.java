package com.swiggy.locationplatform.centraladdressservice.v1;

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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/GetDefaultedAddressesResponse;", "Lcom/squareup/wire/Message;", "", "", "pagination_key", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "defaulting_type", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingInfo;", "defaulting_info", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/EnrichedAddress;", "addresses", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingInfo;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getPagination_key", "()Ljava/lang/String;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "getDefaulting_type", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingInfo;", "getDefaulting_info", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingInfo;", "Ljava/util/List;", "getAddresses", "()Ljava/util/List;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GetDefaultedAddressesResponse extends Message {

    @NotNull
    public static final ProtoAdapter<GetDefaultedAddressesResponse> ADAPTER = new f0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GetDefaultedAddressesResponse.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.GetDefaultedAddressesResponse", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.EnrichedAddress#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<EnrichedAddress> addresses;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.DefaultingInfo#ADAPTER", jsonName = "defaultingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final DefaultingInfo defaulting_info;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.DefaultingType#ADAPTER", jsonName = "defaultingType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final DefaultingType defaulting_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "paginationKey", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String pagination_key;

    public GetDefaultedAddressesResponse(String str, DefaultingType defaultingType, DefaultingInfo defaultingInfo, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? DefaultingType.DEFAULTING_TYPE_INVALID.INSTANCE : defaultingType, (i2 & 4) != 0 ? null : defaultingInfo, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static GetDefaultedAddressesResponse a(GetDefaultedAddressesResponse getDefaultedAddressesResponse, DefaultingInfo defaultingInfo, List list, ByteString byteString) {
        String str = getDefaultedAddressesResponse.pagination_key;
        DefaultingType defaultingType = getDefaultedAddressesResponse.defaulting_type;
        getDefaultedAddressesResponse.getClass();
        return new GetDefaultedAddressesResponse(str, defaultingType, defaultingInfo, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetDefaultedAddressesResponse)) {
            return false;
        }
        GetDefaultedAddressesResponse getDefaultedAddressesResponse = (GetDefaultedAddressesResponse) obj;
        return Intrinsics.e(unknownFields(), getDefaultedAddressesResponse.unknownFields()) && Intrinsics.e(this.pagination_key, getDefaultedAddressesResponse.pagination_key) && Intrinsics.e(this.defaulting_type, getDefaultedAddressesResponse.defaulting_type) && Intrinsics.e(this.defaulting_info, getDefaultedAddressesResponse.defaulting_info) && Intrinsics.e(this.addresses, getDefaultedAddressesResponse.addresses);
    }

    @NotNull
    public final List<EnrichedAddress> getAddresses() {
        return this.addresses;
    }

    public final DefaultingInfo getDefaulting_info() {
        return this.defaulting_info;
    }

    @NotNull
    public final DefaultingType getDefaulting_type() {
        return this.defaulting_type;
    }

    @NotNull
    public final String getPagination_key() {
        return this.pagination_key;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.defaulting_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.pagination_key)) * 37;
        DefaultingInfo defaultingInfo = this.defaulting_info;
        int iHashCode2 = this.addresses.hashCode() + ((iHashCode + (defaultingInfo != null ? defaultingInfo.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("pagination_key=", Internal.sanitize(this.pagination_key), arrayList);
        arrayList.add("defaulting_type=" + this.defaulting_type);
        DefaultingInfo defaultingInfo = this.defaulting_info;
        if (defaultingInfo != null) {
            arrayList.add("defaulting_info=" + defaultingInfo);
        }
        if (!this.addresses.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("addresses=", arrayList, this.addresses);
        }
        return CollectionsKt.b0(arrayList, ", ", "GetDefaultedAddressesResponse{", "}", null, 56);
    }

    public GetDefaultedAddressesResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public GetDefaultedAddressesResponse(@NotNull String str, @NotNull DefaultingType defaultingType, DefaultingInfo defaultingInfo, @NotNull List<EnrichedAddress> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.pagination_key = str;
        this.defaulting_type = defaultingType;
        this.defaulting_info = defaultingInfo;
        this.addresses = Internal.immutableCopyOf("addresses", list);
    }
}
