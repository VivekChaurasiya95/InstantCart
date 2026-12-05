package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SwiggyOnePotentialSavingsWidget;", "Lcom/squareup/wire/Message;", "", "", "icon_image_id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "highlighted_text_color", "background_color", "Lcom/squareup/wire/AnyMessage;", "savings_breakup", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/squareup/wire/AnyMessage;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon_image_id", "()Ljava/lang/String;", "getText", "getText_color", "getHighlighted_text_color", "getBackground_color", "Lcom/squareup/wire/AnyMessage;", "getSavings_breakup", "()Lcom/squareup/wire/AnyMessage;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwiggyOnePotentialSavingsWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SwiggyOnePotentialSavingsWidget> ADAPTER = new ao(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SwiggyOnePotentialSavingsWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SwiggyOnePotentialSavingsWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String highlighted_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon_image_id;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "savingsBreakup", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final AnyMessage savings_breakup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text_color;

    public /* synthetic */ SwiggyOnePotentialSavingsWidget(String str, String str2, String str3, String str4, String str5, AnyMessage anyMessage, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : anyMessage, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static SwiggyOnePotentialSavingsWidget a(SwiggyOnePotentialSavingsWidget swiggyOnePotentialSavingsWidget, AnyMessage anyMessage, ByteString byteString) {
        String str = swiggyOnePotentialSavingsWidget.icon_image_id;
        String str2 = swiggyOnePotentialSavingsWidget.text;
        String str3 = swiggyOnePotentialSavingsWidget.text_color;
        String str4 = swiggyOnePotentialSavingsWidget.highlighted_text_color;
        String str5 = swiggyOnePotentialSavingsWidget.background_color;
        swiggyOnePotentialSavingsWidget.getClass();
        return new SwiggyOnePotentialSavingsWidget(str, str2, str3, str4, str5, anyMessage, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SwiggyOnePotentialSavingsWidget)) {
            return false;
        }
        SwiggyOnePotentialSavingsWidget swiggyOnePotentialSavingsWidget = (SwiggyOnePotentialSavingsWidget) obj;
        return Intrinsics.e(unknownFields(), swiggyOnePotentialSavingsWidget.unknownFields()) && Intrinsics.e(this.icon_image_id, swiggyOnePotentialSavingsWidget.icon_image_id) && Intrinsics.e(this.text, swiggyOnePotentialSavingsWidget.text) && Intrinsics.e(this.text_color, swiggyOnePotentialSavingsWidget.text_color) && Intrinsics.e(this.highlighted_text_color, swiggyOnePotentialSavingsWidget.highlighted_text_color) && Intrinsics.e(this.background_color, swiggyOnePotentialSavingsWidget.background_color) && Intrinsics.e(this.savings_breakup, swiggyOnePotentialSavingsWidget.savings_breakup);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getHighlighted_text_color() {
        return this.highlighted_text_color;
    }

    @NotNull
    public final String getIcon_image_id() {
        return this.icon_image_id;
    }

    public final AnyMessage getSavings_breakup() {
        return this.savings_breakup;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_image_id), 37, this.text), 37, this.text_color), 37, this.highlighted_text_color), 37, this.background_color);
        AnyMessage anyMessage = this.savings_breakup;
        int iHashCode = iB + (anyMessage != null ? anyMessage.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("icon_image_id=", Internal.sanitize(this.icon_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("highlighted_text_color=", Internal.sanitize(this.highlighted_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        AnyMessage anyMessage = this.savings_breakup;
        if (anyMessage != null) {
            arrayList.add("savings_breakup=" + anyMessage);
        }
        return CollectionsKt.b0(arrayList, ", ", "SwiggyOnePotentialSavingsWidget{", "}", null, 56);
    }

    public SwiggyOnePotentialSavingsWidget() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public SwiggyOnePotentialSavingsWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, AnyMessage anyMessage, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon_image_id = str;
        this.text = str2;
        this.text_color = str3;
        this.highlighted_text_color = str4;
        this.background_color = str5;
        this.savings_breakup = anyMessage;
    }
}
