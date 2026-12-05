package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BillingDetails;", "Lcom/squareup/wire/Message;", "", "", "total_bill_text", "", "Lcom/swiggy/gandalf/widgets/v2/LineItem;", "line_items", "Lcom/swiggy/gandalf/widgets/v2/FooterInfo;", "footer_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/FooterInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getTotal_bill_text", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FooterInfo;", "getFooter_info", "()Lcom/swiggy/gandalf/widgets/v2/FooterInfo;", "Ljava/util/List;", "getLine_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BillingDetails extends Message {

    @NotNull
    public static final ProtoAdapter<BillingDetails> ADAPTER = new y0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BillingDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BillingDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details_billing_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FooterInfo#ADAPTER", jsonName = "footerInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final FooterInfo footer_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LineItem#ADAPTER", jsonName = "lineItems", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<LineItem> line_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "totalBillText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String total_bill_text;

    public BillingDetails(String str, List list, FooterInfo footerInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : footerInfo, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static BillingDetails a(BillingDetails billingDetails, List list, FooterInfo footerInfo, ByteString byteString) {
        String str = billingDetails.total_bill_text;
        billingDetails.getClass();
        return new BillingDetails(str, list, footerInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BillingDetails)) {
            return false;
        }
        BillingDetails billingDetails = (BillingDetails) obj;
        return Intrinsics.e(unknownFields(), billingDetails.unknownFields()) && Intrinsics.e(this.total_bill_text, billingDetails.total_bill_text) && Intrinsics.e(this.line_items, billingDetails.line_items) && Intrinsics.e(this.footer_info, billingDetails.footer_info);
    }

    public final FooterInfo getFooter_info() {
        return this.footer_info;
    }

    @NotNull
    public final List<LineItem> getLine_items() {
        return this.line_items;
    }

    @NotNull
    public final String getTotal_bill_text() {
        return this.total_bill_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.total_bill_text), 37, this.line_items);
        FooterInfo footerInfo = this.footer_info;
        int iHashCode = iD + (footerInfo != null ? footerInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("total_bill_text=", Internal.sanitize(this.total_bill_text), arrayList);
        if (!this.line_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("line_items=", arrayList, this.line_items);
        }
        FooterInfo footerInfo = this.footer_info;
        if (footerInfo != null) {
            arrayList.add("footer_info=" + footerInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "BillingDetails{", "}", null, 56);
    }

    public BillingDetails() {
        this(null, null, null, null, 15, null);
    }

    public BillingDetails(@NotNull String str, @NotNull List<LineItem> list, FooterInfo footerInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.total_bill_text = str;
        this.footer_info = footerInfo;
        this.line_items = Internal.immutableCopyOf("line_items", list);
    }
}
