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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/NotificationBody;", "Lcom/squareup/wire/Message;", "", "", "nudge_priority", "nudge_type", "target_screen", "trigger_name", "Lcom/swiggy/sf/foundation/gateway/v1/NudgeInfo;", "nudge_info", "target_address_id", "trigger_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/sf/foundation/gateway/v1/NudgeInfo;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getNudge_priority", "()Ljava/lang/String;", "getNudge_type", "getTarget_screen", "getTrigger_name", "Lcom/swiggy/sf/foundation/gateway/v1/NudgeInfo;", "getNudge_info", "()Lcom/swiggy/sf/foundation/gateway/v1/NudgeInfo;", "getTarget_address_id", "getTrigger_type", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NotificationBody extends Message {

    @NotNull
    public static final ProtoAdapter<NotificationBody> ADAPTER = new v(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NotificationBody.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.NotificationBody", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.NudgeInfo#ADAPTER", jsonName = "nudge_data", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final NudgeInfo nudge_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nudgePriority", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String nudge_priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nudgeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String nudge_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "targetAddressId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String target_address_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "targetScreen", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String target_screen;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "triggerName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String trigger_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "triggerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String trigger_type;

    public /* synthetic */ NotificationBody(String str, String str2, String str3, String str4, NudgeInfo nudgeInfo, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : nudgeInfo, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static NotificationBody a(NotificationBody notificationBody, NudgeInfo nudgeInfo, ByteString byteString) {
        String str = notificationBody.nudge_priority;
        String str2 = notificationBody.nudge_type;
        String str3 = notificationBody.target_screen;
        String str4 = notificationBody.trigger_name;
        String str5 = notificationBody.target_address_id;
        String str6 = notificationBody.trigger_type;
        notificationBody.getClass();
        return new NotificationBody(str, str2, str3, str4, nudgeInfo, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NotificationBody)) {
            return false;
        }
        NotificationBody notificationBody = (NotificationBody) obj;
        return Intrinsics.e(unknownFields(), notificationBody.unknownFields()) && Intrinsics.e(this.nudge_priority, notificationBody.nudge_priority) && Intrinsics.e(this.nudge_type, notificationBody.nudge_type) && Intrinsics.e(this.target_screen, notificationBody.target_screen) && Intrinsics.e(this.trigger_name, notificationBody.trigger_name) && Intrinsics.e(this.nudge_info, notificationBody.nudge_info) && Intrinsics.e(this.target_address_id, notificationBody.target_address_id) && Intrinsics.e(this.trigger_type, notificationBody.trigger_type);
    }

    public final NudgeInfo getNudge_info() {
        return this.nudge_info;
    }

    @NotNull
    public final String getNudge_priority() {
        return this.nudge_priority;
    }

    @NotNull
    public final String getNudge_type() {
        return this.nudge_type;
    }

    @NotNull
    public final String getTarget_address_id() {
        return this.target_address_id;
    }

    @NotNull
    public final String getTarget_screen() {
        return this.target_screen;
    }

    @NotNull
    public final String getTrigger_name() {
        return this.trigger_name;
    }

    @NotNull
    public final String getTrigger_type() {
        return this.trigger_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.nudge_priority), 37, this.nudge_type), 37, this.target_screen), 37, this.trigger_name);
        NudgeInfo nudgeInfo = this.nudge_info;
        int iHashCode = this.trigger_type.hashCode() + defpackage.w.b((iB + (nudgeInfo != null ? nudgeInfo.hashCode() : 0)) * 37, 37, this.target_address_id);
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
        com.google.android.gms.internal.ads.a.v("nudge_priority=", Internal.sanitize(this.nudge_priority), arrayList);
        com.google.android.gms.internal.ads.a.v("nudge_type=", Internal.sanitize(this.nudge_type), arrayList);
        com.google.android.gms.internal.ads.a.v("target_screen=", Internal.sanitize(this.target_screen), arrayList);
        com.google.android.gms.internal.ads.a.v("trigger_name=", Internal.sanitize(this.trigger_name), arrayList);
        NudgeInfo nudgeInfo = this.nudge_info;
        if (nudgeInfo != null) {
            arrayList.add("nudge_info=" + nudgeInfo);
        }
        com.google.android.gms.internal.ads.a.v("target_address_id=", Internal.sanitize(this.target_address_id), arrayList);
        com.google.android.gms.internal.ads.a.v("trigger_type=", Internal.sanitize(this.trigger_type), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "NotificationBody{", "}", null, 56);
    }

    public NotificationBody() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public NotificationBody(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, NudgeInfo nudgeInfo, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.nudge_priority = str;
        this.nudge_type = str2;
        this.target_screen = str3;
        this.trigger_name = str4;
        this.nudge_info = nudgeInfo;
        this.target_address_id = str5;
        this.trigger_type = str6;
    }
}
