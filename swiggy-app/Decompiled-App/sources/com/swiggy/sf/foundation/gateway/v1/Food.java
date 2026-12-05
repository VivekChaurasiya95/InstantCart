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
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/Food;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/sf/foundation/gateway/v1/FoodLaunchInfo;", "info", "", "tid", "sid", "device_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/sf/foundation/gateway/v1/FoodLaunchInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/FoodLaunchInfo;", "getInfo", "()Lcom/swiggy/sf/foundation/gateway/v1/FoodLaunchInfo;", "Ljava/lang/String;", "getTid", "()Ljava/lang/String;", "getSid", "getDevice_id", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Food extends Message {

    @NotNull
    public static final ProtoAdapter<Food> ADAPTER = new j(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Food.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.Food", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = CLConstants.SALT_FIELD_DEVICE_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String device_id;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.FoodLaunchInfo#ADAPTER", jsonName = "data", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final FoodLaunchInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String tid;

    public /* synthetic */ Food(FoodLaunchInfo foodLaunchInfo, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : foodLaunchInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Food a(Food food, FoodLaunchInfo foodLaunchInfo, ByteString byteString) {
        String str = food.tid;
        String str2 = food.sid;
        String str3 = food.device_id;
        food.getClass();
        return new Food(foodLaunchInfo, str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Food)) {
            return false;
        }
        Food food = (Food) obj;
        return Intrinsics.e(unknownFields(), food.unknownFields()) && Intrinsics.e(this.info, food.info) && Intrinsics.e(this.tid, food.tid) && Intrinsics.e(this.sid, food.sid) && Intrinsics.e(this.device_id, food.device_id);
    }

    @NotNull
    public final String getDevice_id() {
        return this.device_id;
    }

    public final FoodLaunchInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    @NotNull
    public final String getTid() {
        return this.tid;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        FoodLaunchInfo foodLaunchInfo = this.info;
        int iHashCode2 = this.device_id.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode + (foodLaunchInfo != null ? foodLaunchInfo.hashCode() : 0)) * 37, 37, this.tid), 37, this.sid);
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
        FoodLaunchInfo foodLaunchInfo = this.info;
        if (foodLaunchInfo != null) {
            arrayList.add("info=" + foodLaunchInfo);
        }
        com.google.android.gms.internal.ads.a.v("tid=", Internal.sanitize(this.tid), arrayList);
        com.google.android.gms.internal.ads.a.v("sid=", Internal.sanitize(this.sid), arrayList);
        com.google.android.gms.internal.ads.a.v("device_id=", Internal.sanitize(this.device_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Food{", "}", null, 56);
    }

    public Food() {
        this(null, null, null, null, null, 31, null);
    }

    public Food(FoodLaunchInfo foodLaunchInfo, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = foodLaunchInfo;
        this.tid = str;
        this.sid = str2;
        this.device_id = str3;
    }
}
