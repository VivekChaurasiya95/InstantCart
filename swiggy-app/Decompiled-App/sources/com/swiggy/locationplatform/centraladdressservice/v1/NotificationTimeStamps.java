package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/NotificationTimeStamps;", "Lcom/squareup/wire/Message;", "", "", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/TimestampList;", "push_notifications", "Lcom/swiggy/locationplatform/centraladdressservice/v1/ScreenTimeStamps;", "in_app_notifications", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lokio/ByteString;)V", "Ljava/util/Map;", "getPush_notifications", "()Ljava/util/Map;", "getIn_app_notifications", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NotificationTimeStamps extends Message {

    @NotNull
    public static final ProtoAdapter<NotificationTimeStamps> ADAPTER = new p0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NotificationTimeStamps.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.ScreenTimeStamps#ADAPTER", jsonName = "inAppNotifications", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, ScreenTimeStamps> in_app_notifications;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.TimestampList#ADAPTER", jsonName = "pushNotifications", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 0, tag = 1)
    @NotNull
    private final Map<String, TimestampList> push_notifications;

    public /* synthetic */ NotificationTimeStamps(Map map, Map map2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? kotlin.collections.p0.c() : map, (i2 & 2) != 0 ? kotlin.collections.p0.c() : map2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NotificationTimeStamps)) {
            return false;
        }
        NotificationTimeStamps notificationTimeStamps = (NotificationTimeStamps) obj;
        return Intrinsics.e(unknownFields(), notificationTimeStamps.unknownFields()) && Intrinsics.e(this.push_notifications, notificationTimeStamps.push_notifications) && Intrinsics.e(this.in_app_notifications, notificationTimeStamps.in_app_notifications);
    }

    @NotNull
    public final Map<String, ScreenTimeStamps> getIn_app_notifications() {
        return this.in_app_notifications;
    }

    @NotNull
    public final Map<String, TimestampList> getPush_notifications() {
        return this.push_notifications;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.in_app_notifications.hashCode() + androidx.activity.a.d(this.push_notifications, unknownFields().hashCode() * 37, 37);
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
        if (!this.push_notifications.isEmpty()) {
            com.swiggy.assure.v1.x0.A("push_notifications=", this.push_notifications, arrayList);
        }
        if (!this.in_app_notifications.isEmpty()) {
            com.swiggy.assure.v1.x0.A("in_app_notifications=", this.in_app_notifications, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "NotificationTimeStamps{", "}", null, 56);
    }

    public NotificationTimeStamps() {
        this(null, null, null, 7, null);
    }

    public NotificationTimeStamps(@NotNull Map<String, TimestampList> map, @NotNull Map<String, ScreenTimeStamps> map2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.push_notifications = Internal.immutableCopyOf("push_notifications", map);
        this.in_app_notifications = Internal.immutableCopyOf("in_app_notifications", map2);
    }
}
