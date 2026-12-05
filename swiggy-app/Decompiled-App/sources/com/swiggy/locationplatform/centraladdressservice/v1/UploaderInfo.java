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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/UploaderInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "user_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "getUser_type", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/UserType;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UploaderInfo extends Message {

    @NotNull
    public static final ProtoAdapter<UploaderInfo> ADAPTER = new g1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UploaderInfo.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.UploaderInfo", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.UserType#ADAPTER", jsonName = "userType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final UserType user_type;

    public /* synthetic */ UploaderInfo(String str, String str2, UserType userType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? UserType.USER_TYPE_INVALID.INSTANCE : userType, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static UploaderInfo a(UploaderInfo uploaderInfo, ByteString byteString) {
        String str = uploaderInfo.id;
        String str2 = uploaderInfo.name;
        UserType userType = uploaderInfo.user_type;
        uploaderInfo.getClass();
        return new UploaderInfo(str, str2, userType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UploaderInfo)) {
            return false;
        }
        UploaderInfo uploaderInfo = (UploaderInfo) obj;
        return Intrinsics.e(unknownFields(), uploaderInfo.unknownFields()) && Intrinsics.e(this.id, uploaderInfo.id) && Intrinsics.e(this.name, uploaderInfo.name) && Intrinsics.e(this.user_type, uploaderInfo.user_type);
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
    public final UserType getUser_type() {
        return this.user_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.user_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        arrayList.add("user_type=" + this.user_type);
        return CollectionsKt.b0(arrayList, ", ", "UploaderInfo{", "}", null, 56);
    }

    public UploaderInfo() {
        this(null, null, null, null, 15, null);
    }

    public UploaderInfo(@NotNull String str, @NotNull String str2, @NotNull UserType userType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.user_type = userType;
    }
}
