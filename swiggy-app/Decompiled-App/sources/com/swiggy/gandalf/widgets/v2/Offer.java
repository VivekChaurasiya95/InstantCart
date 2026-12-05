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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Offer;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/LogoCtx;", "logo_ctx", "one_exclusive", "text_colour", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LogoCtx;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/gandalf/widgets/v2/LogoCtx;", "getOne_exclusive", "getText_colour", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Offer extends Message {

    @NotNull
    public static final ProtoAdapter<Offer> ADAPTER = new dg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Offer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Offer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final FontName font;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LogoCtx logo_ctx;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "oneExclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String one_exclusive;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_colour;

    public /* synthetic */ Offer(String str, LogoCtx logoCtx, String str2, String str3, FontName fontName, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : logoCtx, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static Offer a(Offer offer, LogoCtx logoCtx, ByteString byteString) {
        String str = offer.text;
        String str2 = offer.one_exclusive;
        String str3 = offer.text_colour;
        FontName fontName = offer.font;
        offer.getClass();
        return new Offer(str, logoCtx, str2, str3, fontName, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) obj;
        return Intrinsics.e(unknownFields(), offer.unknownFields()) && Intrinsics.e(this.text, offer.text) && Intrinsics.e(this.logo_ctx, offer.logo_ctx) && Intrinsics.e(this.one_exclusive, offer.one_exclusive) && Intrinsics.e(this.text_colour, offer.text_colour) && Intrinsics.e(this.font, offer.font);
    }

    @NotNull
    public final FontName getFont() {
        return this.font;
    }

    public final LogoCtx getLogo_ctx() {
        return this.logo_ctx;
    }

    @NotNull
    public final String getOne_exclusive() {
        return this.one_exclusive;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_colour() {
        return this.text_colour;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
        LogoCtx logoCtx = this.logo_ctx;
        int iHashCode = this.font.hashCode() + defpackage.w.b(defpackage.w.b((iB + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.one_exclusive), 37, this.text_colour);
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
        LogoCtx logoCtx = this.logo_ctx;
        if (logoCtx != null) {
            arrayList.add("logo_ctx=" + logoCtx);
        }
        com.google.android.gms.internal.ads.a.v("one_exclusive=", Internal.sanitize(this.one_exclusive), arrayList);
        com.google.android.gms.internal.ads.a.v("text_colour=", Internal.sanitize(this.text_colour), arrayList);
        com.google.android.gms.internal.ads.a.s("font=", this.font, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Offer{", "}", null, 56);
    }

    public Offer() {
        this(null, null, null, null, null, null, 63, null);
    }

    public Offer(@NotNull String str, LogoCtx logoCtx, @NotNull String str2, @NotNull String str3, @NotNull FontName fontName, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.logo_ctx = logoCtx;
        this.one_exclusive = str2;
        this.text_colour = str3;
        this.font = fontName;
    }
}
