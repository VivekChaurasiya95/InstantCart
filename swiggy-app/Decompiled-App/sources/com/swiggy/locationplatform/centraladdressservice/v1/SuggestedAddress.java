package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.locationplatform.shared.v1.Location;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/SuggestedAddress;", "Lcom/squareup/wire/Message;", "", "", "formatted_address", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressComponent;", "address_components", "Lcom/swiggy/locationplatform/shared/v1/Location;", FirebaseAnalytics.Param.LOCATION, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/locationplatform/shared/v1/Location;Lokio/ByteString;)V", "Ljava/lang/String;", "getFormatted_address", "()Ljava/lang/String;", "Lcom/swiggy/locationplatform/shared/v1/Location;", "getLocation", "()Lcom/swiggy/locationplatform/shared/v1/Location;", "Ljava/util/List;", "getAddress_components", "()Ljava/util/List;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuggestedAddress extends Message {

    @NotNull
    public static final ProtoAdapter<SuggestedAddress> ADAPTER = new x0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SuggestedAddress.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.SuggestedAddress", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.AddressComponent#ADAPTER", jsonName = "addressComponents", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<AddressComponent> address_components;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "formattedAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String formatted_address;

    @WireField(adapter = "com.swiggy.locationplatform.shared.v1.Location#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Location location;

    public SuggestedAddress(String str, List list, Location location, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : location, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static SuggestedAddress a(SuggestedAddress suggestedAddress, List list, Location location, ByteString byteString) {
        String str = suggestedAddress.formatted_address;
        suggestedAddress.getClass();
        return new SuggestedAddress(str, list, location, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuggestedAddress)) {
            return false;
        }
        SuggestedAddress suggestedAddress = (SuggestedAddress) obj;
        return Intrinsics.e(unknownFields(), suggestedAddress.unknownFields()) && Intrinsics.e(this.formatted_address, suggestedAddress.formatted_address) && Intrinsics.e(this.address_components, suggestedAddress.address_components) && Intrinsics.e(this.location, suggestedAddress.location);
    }

    @NotNull
    public final List<AddressComponent> getAddress_components() {
        return this.address_components;
    }

    @NotNull
    public final String getFormatted_address() {
        return this.formatted_address;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.formatted_address), 37, this.address_components);
        Location location = this.location;
        int iHashCode = iD + (location != null ? location.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("formatted_address=", Internal.sanitize(this.formatted_address), arrayList);
        if (!this.address_components.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("address_components=", arrayList, this.address_components);
        }
        Location location = this.location;
        if (location != null) {
            arrayList.add("location=" + location);
        }
        return CollectionsKt.b0(arrayList, ", ", "SuggestedAddress{", "}", null, 56);
    }

    public SuggestedAddress() {
        this(null, null, null, null, 15, null);
    }

    public SuggestedAddress(@NotNull String str, @NotNull List<AddressComponent> list, Location location, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.formatted_address = str;
        this.location = location;
        this.address_components = Internal.immutableCopyOf("address_components", list);
    }
}
