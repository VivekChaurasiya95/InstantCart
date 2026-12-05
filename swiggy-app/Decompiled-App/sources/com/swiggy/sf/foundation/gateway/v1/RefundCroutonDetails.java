package com.swiggy.sf.foundation.gateway.v1;

import com.newrelic.agent.android.agentdata.HexAttribute;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetails;", "Lcom/squareup/wire/Message;", "", "", "status", EntityTileTextContainer.TITLE, "sub_title", "", HexAttribute.HEX_ATTR_THREAD_PRI, "refund_id", "Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetailsCTA;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetailsCTA;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "getTitle", "getSub_title", "I", "getPriority", "()I", "getRefund_id", "Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetailsCTA;", "getCta", "()Lcom/swiggy/sf/foundation/gateway/v1/RefundCroutonDetailsCTA;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RefundCroutonDetails extends Message {

    @NotNull
    public static final ProtoAdapter<RefundCroutonDetails> ADAPTER = new m0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RefundCroutonDetails.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.RefundCroutonDetails", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.RefundCroutonDetailsCTA#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final RefundCroutonDetailsCTA cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "refundId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String refund_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ RefundCroutonDetails(String str, String str2, String str3, int i2, String str4, RefundCroutonDetailsCTA refundCroutonDetailsCTA, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? null : refundCroutonDetailsCTA, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static RefundCroutonDetails a(RefundCroutonDetails refundCroutonDetails, RefundCroutonDetailsCTA refundCroutonDetailsCTA, ByteString byteString) {
        String str = refundCroutonDetails.status;
        String str2 = refundCroutonDetails.title;
        String str3 = refundCroutonDetails.sub_title;
        int i2 = refundCroutonDetails.priority;
        String str4 = refundCroutonDetails.refund_id;
        refundCroutonDetails.getClass();
        return new RefundCroutonDetails(str, str2, str3, i2, str4, refundCroutonDetailsCTA, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RefundCroutonDetails)) {
            return false;
        }
        RefundCroutonDetails refundCroutonDetails = (RefundCroutonDetails) obj;
        return Intrinsics.e(unknownFields(), refundCroutonDetails.unknownFields()) && Intrinsics.e(this.status, refundCroutonDetails.status) && Intrinsics.e(this.title, refundCroutonDetails.title) && Intrinsics.e(this.sub_title, refundCroutonDetails.sub_title) && this.priority == refundCroutonDetails.priority && Intrinsics.e(this.refund_id, refundCroutonDetails.refund_id) && Intrinsics.e(this.cta, refundCroutonDetails.cta);
    }

    public final RefundCroutonDetailsCTA getCta() {
        return this.cta;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getRefund_id() {
        return this.refund_id;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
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
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.priority, defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status), 37, this.title), 37, this.sub_title), 37), 37, this.refund_id);
        RefundCroutonDetailsCTA refundCroutonDetailsCTA = this.cta;
        int iHashCode = iB + (refundCroutonDetailsCTA != null ? refundCroutonDetailsCTA.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("status=", Internal.sanitize(this.status), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.appsflyer.internal.k.q(this.priority, "priority=", arrayList);
        com.google.android.gms.internal.ads.a.v("refund_id=", Internal.sanitize(this.refund_id), arrayList);
        RefundCroutonDetailsCTA refundCroutonDetailsCTA = this.cta;
        if (refundCroutonDetailsCTA != null) {
            arrayList.add("cta=" + refundCroutonDetailsCTA);
        }
        return CollectionsKt.b0(arrayList, ", ", "RefundCroutonDetails{", "}", null, 56);
    }

    public RefundCroutonDetails() {
        this(null, null, null, 0, null, null, null, 127, null);
    }

    public RefundCroutonDetails(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, RefundCroutonDetailsCTA refundCroutonDetailsCTA, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = str;
        this.title = str2;
        this.sub_title = str3;
        this.priority = i2;
        this.refund_id = str4;
        this.cta = refundCroutonDetailsCTA;
    }
}
