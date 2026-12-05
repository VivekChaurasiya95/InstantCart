package com.swiggy.im.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/im/v1/TextStyleInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getColor", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextStyleInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TextStyleInfo> ADAPTER = new m5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextStyleInfo.class), "type.googleapis.com/swiggy.im.v1.TextStyleInfo", Syntax.PROTO_3, null, "swiggy/im/v1/category_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final FontName font;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LinearGradient gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ TextStyleInfo(String str, String str2, FontName fontName, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 8) != 0 ? null : linearGradient, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextStyleInfo a(TextStyleInfo textStyleInfo, LinearGradient linearGradient, ByteString byteString) {
        String str = textStyleInfo.text;
        String str2 = textStyleInfo.color;
        FontName fontName = textStyleInfo.font;
        textStyleInfo.getClass();
        return new TextStyleInfo(str, str2, fontName, linearGradient, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextStyleInfo)) {
            return false;
        }
        TextStyleInfo textStyleInfo = (TextStyleInfo) obj;
        return Intrinsics.e(unknownFields(), textStyleInfo.unknownFields()) && Intrinsics.e(this.text, textStyleInfo.text) && Intrinsics.e(this.color, textStyleInfo.color) && Intrinsics.e(this.font, textStyleInfo.font) && Intrinsics.e(this.gradient, textStyleInfo.gradient);
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final FontName getFont() {
        return this.font;
    }

    public final LinearGradient getGradient() {
        return this.gradient;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iA = com.swiggy.assure.v1.x0.a(this.font, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.color), 37);
        LinearGradient linearGradient = this.gradient;
        int iHashCode = iA + (linearGradient != null ? linearGradient.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        com.google.android.gms.internal.ads.a.s("font=", this.font, arrayList);
        LinearGradient linearGradient = this.gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "TextStyleInfo{", "}", null, 56);
    }

    public TextStyleInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public TextStyleInfo(@NotNull String str, @NotNull String str2, @NotNull FontName fontName, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.color = str2;
        this.font = fontName;
        this.gradient = linearGradient;
    }
}
