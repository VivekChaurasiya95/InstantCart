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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/AddressComponent;", "Lcom/squareup/wire/Message;", "", "", "long_name", "short_name", "", "types", "Lcom/swiggy/locationplatform/centraladdressservice/v1/IntelligenceBlock;", "intelligence_block", "place_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/locationplatform/centraladdressservice/v1/IntelligenceBlock;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLong_name", "()Ljava/lang/String;", "getShort_name", "Lcom/swiggy/locationplatform/centraladdressservice/v1/IntelligenceBlock;", "getIntelligence_block", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/IntelligenceBlock;", "getPlace_id", "Ljava/util/List;", "getTypes", "()Ljava/util/List;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressComponent extends Message {

    @NotNull
    public static final ProtoAdapter<AddressComponent> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddressComponent.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.AddressComponent", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.IntelligenceBlock#ADAPTER", jsonName = "intelligenceBlock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final IntelligenceBlock intelligence_block;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "longName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String long_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "placeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String place_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shortName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String short_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<String> types;

    public AddressComponent(String str, String str2, List list, IntelligenceBlock intelligenceBlock, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : intelligenceBlock, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddressComponent a(AddressComponent addressComponent, IntelligenceBlock intelligenceBlock, ByteString byteString) {
        String str = addressComponent.long_name;
        String str2 = addressComponent.short_name;
        List<String> list = addressComponent.types;
        String str3 = addressComponent.place_id;
        addressComponent.getClass();
        return new AddressComponent(str, str2, list, intelligenceBlock, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressComponent)) {
            return false;
        }
        AddressComponent addressComponent = (AddressComponent) obj;
        return Intrinsics.e(unknownFields(), addressComponent.unknownFields()) && Intrinsics.e(this.long_name, addressComponent.long_name) && Intrinsics.e(this.short_name, addressComponent.short_name) && Intrinsics.e(this.types, addressComponent.types) && Intrinsics.e(this.intelligence_block, addressComponent.intelligence_block) && Intrinsics.e(this.place_id, addressComponent.place_id);
    }

    public final IntelligenceBlock getIntelligence_block() {
        return this.intelligence_block;
    }

    @NotNull
    public final String getLong_name() {
        return this.long_name;
    }

    @NotNull
    public final String getPlace_id() {
        return this.place_id;
    }

    @NotNull
    public final String getShort_name() {
        return this.short_name;
    }

    @NotNull
    public final List<String> getTypes() {
        return this.types;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.long_name), 37, this.short_name), 37, this.types);
        IntelligenceBlock intelligenceBlock = this.intelligence_block;
        int iHashCode = this.place_id.hashCode() + ((iD + (intelligenceBlock != null ? intelligenceBlock.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("long_name=", Internal.sanitize(this.long_name), arrayList);
        com.google.android.gms.internal.ads.a.v("short_name=", Internal.sanitize(this.short_name), arrayList);
        if (!this.types.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("types=", Internal.sanitize(this.types), arrayList);
        }
        IntelligenceBlock intelligenceBlock = this.intelligence_block;
        if (intelligenceBlock != null) {
            arrayList.add("intelligence_block=" + intelligenceBlock);
        }
        com.google.android.gms.internal.ads.a.v("place_id=", Internal.sanitize(this.place_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AddressComponent{", "}", null, 56);
    }

    public AddressComponent() {
        this(null, null, null, null, null, null, 63, null);
    }

    public AddressComponent(@NotNull String str, @NotNull String str2, @NotNull List<String> list, IntelligenceBlock intelligenceBlock, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.long_name = str;
        this.short_name = str2;
        this.intelligence_block = intelligenceBlock;
        this.place_id = str3;
        this.types = Internal.immutableCopyOf("types", list);
    }
}
