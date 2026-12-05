package com.swiggy.presentation.food.v2;

import com.google.type.LatLng;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/GroupCartInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/presentation/food/v2/GroupUserType;", "group_user_type", "", "status_code", "status_message", "Lcom/google/type/LatLng;", "host_location", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/GroupUserType;ILjava/lang/String;Lcom/google/type/LatLng;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/GroupUserType;", "getGroup_user_type", "()Lcom/swiggy/presentation/food/v2/GroupUserType;", "I", "getStatus_code", "()I", "getStatus_message", "Lcom/google/type/LatLng;", "getHost_location", "()Lcom/google/type/LatLng;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GroupCartInfo extends Message {

    @NotNull
    public static final ProtoAdapter<GroupCartInfo> ADAPTER = new w4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GroupCartInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.GroupCartInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GroupUserType#ADAPTER", jsonName = "groupUserType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final GroupUserType group_user_type;

    @WireField(adapter = "com.google.type.LatLng#ADAPTER", jsonName = "hostLocation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final LatLng host_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "statusCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int status_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "statusMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String status_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public /* synthetic */ GroupCartInfo(String str, GroupUserType groupUserType, int i2, String str2, LatLng latLng, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? GroupUserType.GROUP_USER_TYPE_INVALID.INSTANCE : groupUserType, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? null : latLng, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static GroupCartInfo a(GroupCartInfo groupCartInfo, LatLng latLng, ByteString byteString) {
        String str = groupCartInfo.title;
        GroupUserType groupUserType = groupCartInfo.group_user_type;
        int i2 = groupCartInfo.status_code;
        String str2 = groupCartInfo.status_message;
        groupCartInfo.getClass();
        return new GroupCartInfo(str, groupUserType, i2, str2, latLng, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GroupCartInfo)) {
            return false;
        }
        GroupCartInfo groupCartInfo = (GroupCartInfo) obj;
        return Intrinsics.e(unknownFields(), groupCartInfo.unknownFields()) && Intrinsics.e(this.title, groupCartInfo.title) && Intrinsics.e(this.group_user_type, groupCartInfo.group_user_type) && this.status_code == groupCartInfo.status_code && Intrinsics.e(this.status_message, groupCartInfo.status_message) && Intrinsics.e(this.host_location, groupCartInfo.host_location);
    }

    @NotNull
    public final GroupUserType getGroup_user_type() {
        return this.group_user_type;
    }

    public final LatLng getHost_location() {
        return this.host_location;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    @NotNull
    public final String getStatus_message() {
        return this.status_message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.status_code, (this.group_user_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title)) * 37, 37), 37, this.status_message);
        LatLng latLng = this.host_location;
        int iHashCode = iB + (latLng != null ? latLng.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        arrayList.add("group_user_type=" + this.group_user_type);
        com.appsflyer.internal.k.q(this.status_code, "status_code=", arrayList);
        com.google.android.gms.internal.ads.a.v("status_message=", Internal.sanitize(this.status_message), arrayList);
        LatLng latLng = this.host_location;
        if (latLng != null) {
            arrayList.add("host_location=" + latLng);
        }
        return CollectionsKt.b0(arrayList, ", ", "GroupCartInfo{", "}", null, 56);
    }

    public GroupCartInfo() {
        this(null, null, 0, null, null, null, 63, null);
    }

    public GroupCartInfo(@NotNull String str, @NotNull GroupUserType groupUserType, int i2, @NotNull String str2, LatLng latLng, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.group_user_type = groupUserType;
        this.status_code = i2;
        this.status_message = str2;
        this.host_location = latLng;
    }
}
