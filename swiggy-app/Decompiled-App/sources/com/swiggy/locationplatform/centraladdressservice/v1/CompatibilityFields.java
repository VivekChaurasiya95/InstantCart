package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/CompatibilityFields;", "Lcom/squareup/wire/Message;", "", "", "user_created_at", "user_updated_at", "", "user_updated_by", "client_address_id", "", "default", "reverse_geo_code_failed", "Lokio/ByteString;", "unknownFields", "<init>", "(JJLjava/lang/String;Ljava/lang/String;ZZLokio/ByteString;)V", "J", "getUser_created_at", "()J", "getUser_updated_at", "Ljava/lang/String;", "getUser_updated_by", "()Ljava/lang/String;", "getClient_address_id", "Z", "getDefault", "()Z", "getReverse_geo_code_failed", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CompatibilityFields extends Message {

    @NotNull
    public static final ProtoAdapter<CompatibilityFields> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CompatibilityFields.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.CompatibilityFields", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "clientAddressId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String client_address_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean default;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "reverseGeoCodeFailed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean reverse_geo_code_failed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "userCreatedAt", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long user_created_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "userUpdatedAt", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long user_updated_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "userUpdatedBy", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String user_updated_by;

    public /* synthetic */ CompatibilityFields(long j2, long j3, String str, String str2, boolean z, boolean z2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : j3, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static CompatibilityFields a(CompatibilityFields compatibilityFields, ByteString byteString) {
        long j2 = compatibilityFields.user_created_at;
        long j3 = compatibilityFields.user_updated_at;
        String str = compatibilityFields.user_updated_by;
        String str2 = compatibilityFields.client_address_id;
        boolean z = compatibilityFields.default;
        boolean z2 = compatibilityFields.reverse_geo_code_failed;
        compatibilityFields.getClass();
        return new CompatibilityFields(j2, j3, str, str2, z, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CompatibilityFields)) {
            return false;
        }
        CompatibilityFields compatibilityFields = (CompatibilityFields) obj;
        return Intrinsics.e(unknownFields(), compatibilityFields.unknownFields()) && this.user_created_at == compatibilityFields.user_created_at && this.user_updated_at == compatibilityFields.user_updated_at && Intrinsics.e(this.user_updated_by, compatibilityFields.user_updated_by) && Intrinsics.e(this.client_address_id, compatibilityFields.client_address_id) && this.default == compatibilityFields.default && this.reverse_geo_code_failed == compatibilityFields.reverse_geo_code_failed;
    }

    @NotNull
    public final String getClient_address_id() {
        return this.client_address_id;
    }

    public final boolean getDefault() {
        return this.default;
    }

    public final boolean getReverse_geo_code_failed() {
        return this.reverse_geo_code_failed;
    }

    public final long getUser_created_at() {
        return this.user_created_at;
    }

    public final long getUser_updated_at() {
        return this.user_updated_at;
    }

    @NotNull
    public final String getUser_updated_by() {
        return this.user_updated_by;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.reverse_geo_code_failed) + defpackage.w.c(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.user_created_at), 37, this.user_updated_at), 37, this.user_updated_by), 37, this.client_address_id), 37, this.default);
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
        com.google.android.gms.internal.ads.a.o(this.user_created_at, "user_created_at=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.user_updated_at, "user_updated_at=", arrayList);
        com.google.android.gms.internal.ads.a.v("user_updated_by=", Internal.sanitize(this.user_updated_by), arrayList);
        com.google.android.gms.internal.ads.a.v("client_address_id=", Internal.sanitize(this.client_address_id), arrayList);
        com.appsflyer.internal.k.y("default=", arrayList, this.default);
        com.appsflyer.internal.k.y("reverse_geo_code_failed=", arrayList, this.reverse_geo_code_failed);
        return CollectionsKt.b0(arrayList, ", ", "CompatibilityFields{", "}", null, 56);
    }

    public CompatibilityFields() {
        this(0L, 0L, null, null, false, false, null, 127, null);
    }

    public CompatibilityFields(long j2, long j3, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_created_at = j2;
        this.user_updated_at = j3;
        this.user_updated_by = str;
        this.client_address_id = str2;
        this.default = z;
        this.reverse_geo_code_failed = z2;
    }
}
