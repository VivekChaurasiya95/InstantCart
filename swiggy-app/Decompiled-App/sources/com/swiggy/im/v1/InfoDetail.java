package com.swiggy.im.v1;

import com.google.firebase.messaging.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Label;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/InfoDetail;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Label;", Constants.ScionAnalytics.PARAM_LABEL, "value_", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Label;Lcom/swiggy/gandalf/widgets/v2/Label;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Label;", "getLabel", "()Lcom/swiggy/gandalf/widgets/v2/Label;", "getValue_", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InfoDetail extends Message {

    @NotNull
    public static final ProtoAdapter<InfoDetail> ADAPTER = new y0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InfoDetail.class), "type.googleapis.com/swiggy.im.v1.InfoDetail", Syntax.PROTO_3, null, "swiggy/im/v1/info_detail_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Label label;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label#ADAPTER", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Label value_;

    public /* synthetic */ InfoDetail(Label label, Label label2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : label, (i2 & 2) != 0 ? null : label2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InfoDetail)) {
            return false;
        }
        InfoDetail infoDetail = (InfoDetail) obj;
        return Intrinsics.e(unknownFields(), infoDetail.unknownFields()) && Intrinsics.e(this.label, infoDetail.label) && Intrinsics.e(this.value_, infoDetail.value_);
    }

    public final Label getLabel() {
        return this.label;
    }

    public final Label getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Label label = this.label;
        int iHashCode2 = (iHashCode + (label != null ? label.hashCode() : 0)) * 37;
        Label label2 = this.value_;
        int iHashCode3 = iHashCode2 + (label2 != null ? label2.hashCode() : 0);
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
        Label label = this.label;
        if (label != null) {
            arrayList.add("label=" + label);
        }
        Label label2 = this.value_;
        if (label2 != null) {
            arrayList.add("value_=" + label2);
        }
        return CollectionsKt.b0(arrayList, ", ", "InfoDetail{", "}", null, 56);
    }

    public InfoDetail() {
        this(null, null, null, 7, null);
    }

    public InfoDetail(Label label, Label label2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.label = label;
        this.value_ = label2;
    }
}
