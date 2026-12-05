package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/LastActiveOrder;", "Lcom/squareup/wire/Message;", "", "", "order_job_id", EntityTileTextContainer.TITLE, "subtitle", DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "", "eta_in_minutes", "order_job_status", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_job_id", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getOrder_type", "I", "getEta_in_minutes", "()I", "getOrder_job_status", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LastActiveOrder extends Message {

    @NotNull
    public static final ProtoAdapter<LastActiveOrder> ADAPTER = new n(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LastActiveOrder.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.LastActiveOrder", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "etaInMinutes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int eta_in_minutes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderJobId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_job_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderJobStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String order_job_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String order_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ LastActiveOrder(String str, String str2, String str3, String str4, int i2, String str5, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? "" : str5, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static LastActiveOrder a(LastActiveOrder lastActiveOrder, ByteString byteString) {
        String str = lastActiveOrder.order_job_id;
        String str2 = lastActiveOrder.title;
        String str3 = lastActiveOrder.subtitle;
        String str4 = lastActiveOrder.order_type;
        int i2 = lastActiveOrder.eta_in_minutes;
        String str5 = lastActiveOrder.order_job_status;
        lastActiveOrder.getClass();
        return new LastActiveOrder(str, str2, str3, str4, i2, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LastActiveOrder)) {
            return false;
        }
        LastActiveOrder lastActiveOrder = (LastActiveOrder) obj;
        return Intrinsics.e(unknownFields(), lastActiveOrder.unknownFields()) && Intrinsics.e(this.order_job_id, lastActiveOrder.order_job_id) && Intrinsics.e(this.title, lastActiveOrder.title) && Intrinsics.e(this.subtitle, lastActiveOrder.subtitle) && Intrinsics.e(this.order_type, lastActiveOrder.order_type) && this.eta_in_minutes == lastActiveOrder.eta_in_minutes && Intrinsics.e(this.order_job_status, lastActiveOrder.order_job_status);
    }

    public final int getEta_in_minutes() {
        return this.eta_in_minutes;
    }

    @NotNull
    public final String getOrder_job_id() {
        return this.order_job_id;
    }

    @NotNull
    public final String getOrder_job_status() {
        return this.order_job_status;
    }

    @NotNull
    public final String getOrder_type() {
        return this.order_type;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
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
        int iHashCode = this.order_job_status.hashCode() + androidx.camera.camera2.internal.l.b(this.eta_in_minutes, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_job_id), 37, this.title), 37, this.subtitle), 37, this.order_type), 37);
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
        com.google.android.gms.internal.ads.a.v("order_job_id=", Internal.sanitize(this.order_job_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("order_type=", Internal.sanitize(this.order_type), arrayList);
        com.appsflyer.internal.k.q(this.eta_in_minutes, "eta_in_minutes=", arrayList);
        com.google.android.gms.internal.ads.a.v("order_job_status=", Internal.sanitize(this.order_job_status), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "LastActiveOrder{", "}", null, 56);
    }

    public LastActiveOrder() {
        this(null, null, null, null, 0, null, null, 127, null);
    }

    public LastActiveOrder(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_job_id = str;
        this.title = str2;
        this.subtitle = str3;
        this.order_type = str4;
        this.eta_in_minutes = i2;
        this.order_job_status = str5;
    }
}
