package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FooterInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "linear_gradient", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getLinear_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FooterInfo extends Message {

    @NotNull
    public static final ProtoAdapter<FooterInfo> ADAPTER = new j8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FooterInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FooterInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details_billing_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "linearGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LinearGradient linear_gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo text;

    public /* synthetic */ FooterInfo(LinearGradient linearGradient, TextInfo textInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : linearGradient, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FooterInfo)) {
            return false;
        }
        FooterInfo footerInfo = (FooterInfo) obj;
        return Intrinsics.e(unknownFields(), footerInfo.unknownFields()) && Intrinsics.e(this.linear_gradient, footerInfo.linear_gradient) && Intrinsics.e(this.text, footerInfo.text);
    }

    public final LinearGradient getLinear_gradient() {
        return this.linear_gradient;
    }

    public final TextInfo getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LinearGradient linearGradient = this.linear_gradient;
        int iHashCode2 = (iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
        TextInfo textInfo = this.text;
        int iHashCode3 = iHashCode2 + (textInfo != null ? textInfo.hashCode() : 0);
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
        LinearGradient linearGradient = this.linear_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("linear_gradient=", linearGradient, arrayList);
        }
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            h.z("text=", textInfo, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "FooterInfo{", "}", null, 56);
    }

    public FooterInfo() {
        this(null, null, null, 7, null);
    }

    public FooterInfo(LinearGradient linearGradient, TextInfo textInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.linear_gradient = linearGradient;
        this.text = textInfo;
    }
}
