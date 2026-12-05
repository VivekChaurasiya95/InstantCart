package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/LastCompletedOrder;", "Lcom/squareup/wire/Message;", "", "", "order_job_id", "feedback_title", "feedback_sub_title", "", "Lcom/swiggy/sf/foundation/gateway/v1/RatingDispositions;", "rating_dispositions", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_job_id", "()Ljava/lang/String;", "getFeedback_title", "getFeedback_sub_title", "Ljava/util/List;", "getRating_dispositions", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LastCompletedOrder extends Message {

    @NotNull
    public static final ProtoAdapter<LastCompletedOrder> ADAPTER = new o(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LastCompletedOrder.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.LastCompletedOrder", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "feedbackSubTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String feedback_sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "feedbackTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String feedback_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderJobId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_job_id;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.RatingDispositions#ADAPTER", jsonName = "ratingDispositions", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<RatingDispositions> rating_dispositions;

    public LastCompletedOrder(String str, String str2, String str3, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static LastCompletedOrder a(LastCompletedOrder lastCompletedOrder, List list, ByteString byteString) {
        String str = lastCompletedOrder.order_job_id;
        String str2 = lastCompletedOrder.feedback_title;
        String str3 = lastCompletedOrder.feedback_sub_title;
        lastCompletedOrder.getClass();
        return new LastCompletedOrder(str, str2, str3, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LastCompletedOrder)) {
            return false;
        }
        LastCompletedOrder lastCompletedOrder = (LastCompletedOrder) obj;
        return Intrinsics.e(unknownFields(), lastCompletedOrder.unknownFields()) && Intrinsics.e(this.order_job_id, lastCompletedOrder.order_job_id) && Intrinsics.e(this.feedback_title, lastCompletedOrder.feedback_title) && Intrinsics.e(this.feedback_sub_title, lastCompletedOrder.feedback_sub_title) && Intrinsics.e(this.rating_dispositions, lastCompletedOrder.rating_dispositions);
    }

    @NotNull
    public final String getFeedback_sub_title() {
        return this.feedback_sub_title;
    }

    @NotNull
    public final String getFeedback_title() {
        return this.feedback_title;
    }

    @NotNull
    public final String getOrder_job_id() {
        return this.order_job_id;
    }

    @NotNull
    public final List<RatingDispositions> getRating_dispositions() {
        return this.rating_dispositions;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.rating_dispositions.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_job_id), 37, this.feedback_title), 37, this.feedback_sub_title);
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
        com.google.android.gms.internal.ads.a.v("feedback_title=", Internal.sanitize(this.feedback_title), arrayList);
        com.google.android.gms.internal.ads.a.v("feedback_sub_title=", Internal.sanitize(this.feedback_sub_title), arrayList);
        if (!this.rating_dispositions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("rating_dispositions=", arrayList, this.rating_dispositions);
        }
        return CollectionsKt.b0(arrayList, ", ", "LastCompletedOrder{", "}", null, 56);
    }

    public LastCompletedOrder() {
        this(null, null, null, null, null, 31, null);
    }

    public LastCompletedOrder(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<RatingDispositions> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_job_id = str;
        this.feedback_title = str2;
        this.feedback_sub_title = str3;
        this.rating_dispositions = Internal.immutableCopyOf("rating_dispositions", list);
    }
}
