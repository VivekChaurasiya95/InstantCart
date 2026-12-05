package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/ScanWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "Lcom/swiggy/presentation/dinersone/v1/ScanBox;", "scan_box", "Lcom/swiggy/presentation/dinersone/v1/AccessInfo;", "error_state", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/ScanBox;Lcom/swiggy/presentation/dinersone/v1/AccessInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "Lcom/swiggy/presentation/dinersone/v1/ScanBox;", "getScan_box", "()Lcom/swiggy/presentation/dinersone/v1/ScanBox;", "Lcom/swiggy/presentation/dinersone/v1/AccessInfo;", "getError_state", "()Lcom/swiggy/presentation/dinersone/v1/AccessInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScanWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ScanWidget> ADAPTER = new c3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScanWidget.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.ScanWidget", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.AccessInfo#ADAPTER", jsonName = "errorState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final AccessInfo error_state;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ScanBox#ADAPTER", jsonName = "scanBox", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ScanBox scan_box;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo text;

    public /* synthetic */ ScanWidget(TextInfo textInfo, TextInfo textInfo2, ScanBox scanBox, AccessInfo accessInfo, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : scanBox, (i2 & 8) != 0 ? null : accessInfo, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScanWidget)) {
            return false;
        }
        ScanWidget scanWidget = (ScanWidget) obj;
        return Intrinsics.e(unknownFields(), scanWidget.unknownFields()) && Intrinsics.e(this.text, scanWidget.text) && Intrinsics.e(this.subtext, scanWidget.subtext) && Intrinsics.e(this.scan_box, scanWidget.scan_box) && Intrinsics.e(this.error_state, scanWidget.error_state) && Intrinsics.e(this.analytics, scanWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AccessInfo getError_state() {
        return this.error_state;
    }

    public final ScanBox getScan_box() {
        return this.scan_box;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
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
        TextInfo textInfo = this.text;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtext;
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        ScanBox scanBox = this.scan_box;
        int iHashCode4 = (iHashCode3 + (scanBox != null ? scanBox.hashCode() : 0)) * 37;
        AccessInfo accessInfo = this.error_state;
        int iHashCode5 = (iHashCode4 + (accessInfo != null ? accessInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode6 = iHashCode5 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtext;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("subtext=", textInfo2, arrayList);
        }
        ScanBox scanBox = this.scan_box;
        if (scanBox != null) {
            arrayList.add("scan_box=" + scanBox);
        }
        AccessInfo accessInfo = this.error_state;
        if (accessInfo != null) {
            arrayList.add("error_state=" + accessInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ScanWidget{", "}", null, 56);
    }

    public ScanWidget() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ScanWidget(TextInfo textInfo, TextInfo textInfo2, ScanBox scanBox, AccessInfo accessInfo, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textInfo;
        this.subtext = textInfo2;
        this.scan_box = scanBox;
        this.error_state = accessInfo;
        this.analytics = analytics;
    }
}
