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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/Nudge;", "Lcom/squareup/wire/Message;", "", "", "nudge_id", "Lcom/swiggy/sf/foundation/gateway/v1/NotificationBody;", "notification_body", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/sf/foundation/gateway/v1/NotificationBody;Lokio/ByteString;)V", "Ljava/lang/String;", "getNudge_id", "()Ljava/lang/String;", "Lcom/swiggy/sf/foundation/gateway/v1/NotificationBody;", "getNotification_body", "()Lcom/swiggy/sf/foundation/gateway/v1/NotificationBody;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Nudge extends Message {

    @NotNull
    public static final ProtoAdapter<Nudge> ADAPTER = new w(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Nudge.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.Nudge", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.NotificationBody#ADAPTER", jsonName = "notificationBody", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final NotificationBody notification_body;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nudgeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String nudge_id;

    public /* synthetic */ Nudge(String str, NotificationBody notificationBody, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : notificationBody, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Nudge a(Nudge nudge, NotificationBody notificationBody, ByteString byteString) {
        String str = nudge.nudge_id;
        nudge.getClass();
        return new Nudge(str, notificationBody, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Nudge)) {
            return false;
        }
        Nudge nudge = (Nudge) obj;
        return Intrinsics.e(unknownFields(), nudge.unknownFields()) && Intrinsics.e(this.nudge_id, nudge.nudge_id) && Intrinsics.e(this.notification_body, nudge.notification_body);
    }

    public final NotificationBody getNotification_body() {
        return this.notification_body;
    }

    @NotNull
    public final String getNudge_id() {
        return this.nudge_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.nudge_id);
        NotificationBody notificationBody = this.notification_body;
        int iHashCode = iB + (notificationBody != null ? notificationBody.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("nudge_id=", Internal.sanitize(this.nudge_id), arrayList);
        NotificationBody notificationBody = this.notification_body;
        if (notificationBody != null) {
            arrayList.add("notification_body=" + notificationBody);
        }
        return CollectionsKt.b0(arrayList, ", ", "Nudge{", "}", null, 56);
    }

    public Nudge() {
        this(null, null, null, 7, null);
    }

    public Nudge(@NotNull String str, NotificationBody notificationBody, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.nudge_id = str;
        this.notification_body = notificationBody;
    }
}
