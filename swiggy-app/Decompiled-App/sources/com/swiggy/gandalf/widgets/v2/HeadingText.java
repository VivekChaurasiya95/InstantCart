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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HeadingText;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "color", "variant", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getColor", "getVariant", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeadingText extends Message {

    @NotNull
    public static final ProtoAdapter<HeadingText> ADAPTER = new ia(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeadingText.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HeadingText", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final FontName font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String variant;

    public /* synthetic */ HeadingText(String str, String str2, String str3, FontName fontName, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static HeadingText a(HeadingText headingText, ByteString byteString) {
        String str = headingText.text;
        String str2 = headingText.color;
        String str3 = headingText.variant;
        FontName fontName = headingText.font;
        headingText.getClass();
        return new HeadingText(str, str2, str3, fontName, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeadingText)) {
            return false;
        }
        HeadingText headingText = (HeadingText) obj;
        return Intrinsics.e(unknownFields(), headingText.unknownFields()) && Intrinsics.e(this.text, headingText.text) && Intrinsics.e(this.color, headingText.color) && Intrinsics.e(this.variant, headingText.variant) && Intrinsics.e(this.font, headingText.font);
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final FontName getFont() {
        return this.font;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getVariant() {
        return this.variant;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.font.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.color), 37, this.variant);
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
        com.google.android.gms.internal.ads.a.v("variant=", Internal.sanitize(this.variant), arrayList);
        com.google.android.gms.internal.ads.a.s("font=", this.font, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "HeadingText{", "}", null, 56);
    }

    public HeadingText() {
        this(null, null, null, null, null, 31, null);
    }

    public HeadingText(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull FontName fontName, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.color = str2;
        this.variant = str3;
        this.font = fontName;
    }
}
