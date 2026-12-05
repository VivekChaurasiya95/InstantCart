package com.swiggy.sf.foundation.gateway.v1;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/UserServiceInfo;", "Lcom/squareup/wire/Message;", "", "", "swiggy_one_abuse_breach", "", "swiggy_one_device_limit", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lokio/ByteString;)V", "Z", "getSwiggy_one_abuse_breach", "()Z", "Ljava/lang/String;", "getSwiggy_one_device_limit", "()Ljava/lang/String;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserServiceInfo extends Message {

    @NotNull
    public static final ProtoAdapter<UserServiceInfo> ADAPTER = new b1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(UserServiceInfo.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.UserServiceInfo", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "swiggyOneAbuseBreach", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean swiggy_one_abuse_breach;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "swiggyOneDeviceLimit", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String swiggy_one_device_limit;

    public /* synthetic */ UserServiceInfo(boolean z, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static UserServiceInfo a(UserServiceInfo userServiceInfo, ByteString byteString) {
        boolean z = userServiceInfo.swiggy_one_abuse_breach;
        String str = userServiceInfo.swiggy_one_device_limit;
        userServiceInfo.getClass();
        return new UserServiceInfo(z, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserServiceInfo)) {
            return false;
        }
        UserServiceInfo userServiceInfo = (UserServiceInfo) obj;
        return Intrinsics.e(unknownFields(), userServiceInfo.unknownFields()) && this.swiggy_one_abuse_breach == userServiceInfo.swiggy_one_abuse_breach && Intrinsics.e(this.swiggy_one_device_limit, userServiceInfo.swiggy_one_device_limit);
    }

    public final boolean getSwiggy_one_abuse_breach() {
        return this.swiggy_one_abuse_breach;
    }

    @NotNull
    public final String getSwiggy_one_device_limit() {
        return this.swiggy_one_device_limit;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.swiggy_one_device_limit.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.swiggy_one_abuse_breach);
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
        com.appsflyer.internal.k.y("swiggy_one_abuse_breach=", arrayList, this.swiggy_one_abuse_breach);
        com.google.android.gms.internal.ads.a.v("swiggy_one_device_limit=", Internal.sanitize(this.swiggy_one_device_limit), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "UserServiceInfo{", "}", null, 56);
    }

    public UserServiceInfo() {
        this(false, null, null, 7, null);
    }

    public UserServiceInfo(boolean z, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.swiggy_one_abuse_breach = z;
        this.swiggy_one_device_limit = str;
    }
}
