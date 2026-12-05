package com.swiggy.assure.v1;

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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/assure/v1/StealDealInfo;", "Lcom/squareup/wire/Message;", "", "", "offer_id", "Lcom/swiggy/assure/v1/StealDealStatus;", "status", "Lcom/swiggy/assure/v1/StealDealComm;", "disabled_toast_msg", "status_comm", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/assure/v1/StealDealStatus;Lcom/swiggy/assure/v1/StealDealComm;Lcom/swiggy/assure/v1/StealDealComm;Lokio/ByteString;)V", "Ljava/lang/String;", "getOffer_id", "()Ljava/lang/String;", "Lcom/swiggy/assure/v1/StealDealStatus;", "getStatus", "()Lcom/swiggy/assure/v1/StealDealStatus;", "Lcom/swiggy/assure/v1/StealDealComm;", "getDisabled_toast_msg", "()Lcom/swiggy/assure/v1/StealDealComm;", "getStatus_comm", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StealDealInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StealDealInfo> ADAPTER = new y(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StealDealInfo.class), "type.googleapis.com/swiggy.assure.v1.StealDealInfo", Syntax.PROTO_3, null, "swiggy/assure/v1/item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.assure.v1.StealDealComm#ADAPTER", jsonName = "disabledToastMsg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StealDealComm disabled_toast_msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String offer_id;

    @WireField(adapter = "com.swiggy.assure.v1.StealDealStatus#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final StealDealStatus status;

    @WireField(adapter = "com.swiggy.assure.v1.StealDealComm#ADAPTER", jsonName = "statusComm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StealDealComm status_comm;

    public /* synthetic */ StealDealInfo(String str, StealDealStatus stealDealStatus, StealDealComm stealDealComm, StealDealComm stealDealComm2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE : stealDealStatus, (i2 & 4) != 0 ? null : stealDealComm, (i2 & 8) != 0 ? null : stealDealComm2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static StealDealInfo a(StealDealInfo stealDealInfo, StealDealComm stealDealComm, StealDealComm stealDealComm2, ByteString byteString) {
        String str = stealDealInfo.offer_id;
        StealDealStatus stealDealStatus = stealDealInfo.status;
        stealDealInfo.getClass();
        return new StealDealInfo(str, stealDealStatus, stealDealComm, stealDealComm2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StealDealInfo)) {
            return false;
        }
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        return Intrinsics.e(unknownFields(), stealDealInfo.unknownFields()) && Intrinsics.e(this.offer_id, stealDealInfo.offer_id) && Intrinsics.e(this.status, stealDealInfo.status) && Intrinsics.e(this.disabled_toast_msg, stealDealInfo.disabled_toast_msg) && Intrinsics.e(this.status_comm, stealDealInfo.status_comm);
    }

    public final StealDealComm getDisabled_toast_msg() {
        return this.disabled_toast_msg;
    }

    @NotNull
    public final String getOffer_id() {
        return this.offer_id;
    }

    @NotNull
    public final StealDealStatus getStatus() {
        return this.status;
    }

    public final StealDealComm getStatus_comm() {
        return this.status_comm;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.status.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.offer_id)) * 37;
        StealDealComm stealDealComm = this.disabled_toast_msg;
        int iHashCode2 = (iHashCode + (stealDealComm != null ? stealDealComm.hashCode() : 0)) * 37;
        StealDealComm stealDealComm2 = this.status_comm;
        int iHashCode3 = iHashCode2 + (stealDealComm2 != null ? stealDealComm2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
        arrayList.add("status=" + this.status);
        StealDealComm stealDealComm = this.disabled_toast_msg;
        if (stealDealComm != null) {
            arrayList.add("disabled_toast_msg=" + stealDealComm);
        }
        StealDealComm stealDealComm2 = this.status_comm;
        if (stealDealComm2 != null) {
            arrayList.add("status_comm=" + stealDealComm2);
        }
        return CollectionsKt.b0(arrayList, ", ", "StealDealInfo{", "}", null, 56);
    }

    public StealDealInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public StealDealInfo(@NotNull String str, @NotNull StealDealStatus stealDealStatus, StealDealComm stealDealComm, StealDealComm stealDealComm2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer_id = str;
        this.status = stealDealStatus;
        this.disabled_toast_msg = stealDealComm;
        this.status_comm = stealDealComm2;
    }
}
