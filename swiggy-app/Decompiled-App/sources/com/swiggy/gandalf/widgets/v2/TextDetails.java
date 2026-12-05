package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextDetails;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Spacing;", "margin", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "align", ComposeSessionReplayConstants.CSS.WIDTH, "text_color", "text_variant", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Spacing;Lcom/swiggy/gandalf/widgets/v2/Alignment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Spacing;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Spacing;", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getAlign", "()Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getWidth", "getText_color", "getText_variant", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextDetails extends Message {

    @NotNull
    public static final ProtoAdapter<TextDetails> ADAPTER = new ap(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/masthead.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final Alignment align;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Spacing#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Spacing margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textVariant", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String text_variant;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String width;

    public /* synthetic */ TextDetails(String str, Spacing spacing, Alignment alignment, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : spacing, (i2 & 4) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextDetails a(TextDetails textDetails, Spacing spacing, ByteString byteString) {
        String str = textDetails.text;
        Alignment alignment = textDetails.align;
        String str2 = textDetails.width;
        String str3 = textDetails.text_color;
        String str4 = textDetails.text_variant;
        textDetails.getClass();
        return new TextDetails(str, spacing, alignment, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextDetails)) {
            return false;
        }
        TextDetails textDetails = (TextDetails) obj;
        return Intrinsics.e(unknownFields(), textDetails.unknownFields()) && Intrinsics.e(this.text, textDetails.text) && Intrinsics.e(this.margin, textDetails.margin) && Intrinsics.e(this.align, textDetails.align) && Intrinsics.e(this.width, textDetails.width) && Intrinsics.e(this.text_color, textDetails.text_color) && Intrinsics.e(this.text_variant, textDetails.text_variant);
    }

    @NotNull
    public final Alignment getAlign() {
        return this.align;
    }

    public final Spacing getMargin() {
        return this.margin;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final String getText_variant() {
        return this.text_variant;
    }

    @NotNull
    public final String getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
        Spacing spacing = this.margin;
        int iHashCode = this.text_variant.hashCode() + defpackage.w.b(defpackage.w.b((this.align.hashCode() + ((iB + (spacing != null ? spacing.hashCode() : 0)) * 37)) * 37, 37, this.width), 37, this.text_color);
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
        Spacing spacing = this.margin;
        if (spacing != null) {
            arrayList.add("margin=" + spacing);
        }
        arrayList.add("align=" + this.align);
        com.google.android.gms.internal.ads.a.v("width=", Internal.sanitize(this.width), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_variant=", Internal.sanitize(this.text_variant), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TextDetails{", "}", null, 56);
    }

    public TextDetails() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public TextDetails(@NotNull String str, Spacing spacing, @NotNull Alignment alignment, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.margin = spacing;
        this.align = alignment;
        this.width = str2;
        this.text_color = str3;
        this.text_variant = str4;
    }
}
