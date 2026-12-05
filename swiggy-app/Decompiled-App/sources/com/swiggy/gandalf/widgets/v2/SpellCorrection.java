package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¡\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b \u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b'\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b+\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b,\u0010*R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b-\u0010\u001bR\u001a\u0010\u0014\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010(\u001a\u0004\b.\u0010*¨\u0006/"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpellCorrection;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "title_pre_string", "title_post_string", "sub_title", "sub_title_pre_string", "sub_title_post_string", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "title_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "title_font", "sub_title_color", "sub_title_font", "sub_title_highlight_color", "sub_title_highlight_font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle_pre_string", "getTitle_post_string", "getSub_title", "getSub_title_pre_string", "getSub_title_post_string", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getTitle_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getTitle_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getSub_title_color", "getSub_title_font", "getSub_title_highlight_color", "getSub_title_highlight_font", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SpellCorrection extends Message {

    @NotNull
    public static final ProtoAdapter<SpellCorrection> ADAPTER = new yl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SpellCorrection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SpellCorrection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/spell_correction.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String sub_title_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "subTitleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final FontName sub_title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitleHighlightColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String sub_title_highlight_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "subTitleHighlightFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final FontName sub_title_highlight_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitlePostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String sub_title_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitlePreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String sub_title_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String title_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "titleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final FontName title_font;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titlePostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titlePreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title_pre_string;

    public /* synthetic */ SpellCorrection(String str, String str2, String str3, String str4, String str5, String str6, Cta cta, Analytics analytics, String str7, FontName fontName, String str8, FontName fontName2, String str9, FontName fontName3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? null : cta, (i2 & 128) == 0 ? analytics : null, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 1024) != 0 ? "" : str8, (i2 & Barcode.FORMAT_PDF417) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 4096) == 0 ? str9 : "", (i2 & 8192) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName3, (i2 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static SpellCorrection a(SpellCorrection spellCorrection, Cta cta, Analytics analytics, ByteString byteString) {
        String str = spellCorrection.title;
        String str2 = spellCorrection.title_pre_string;
        String str3 = spellCorrection.title_post_string;
        String str4 = spellCorrection.sub_title;
        String str5 = spellCorrection.sub_title_pre_string;
        String str6 = spellCorrection.sub_title_post_string;
        String str7 = spellCorrection.title_color;
        FontName fontName = spellCorrection.title_font;
        String str8 = spellCorrection.sub_title_color;
        FontName fontName2 = spellCorrection.sub_title_font;
        String str9 = spellCorrection.sub_title_highlight_color;
        FontName fontName3 = spellCorrection.sub_title_highlight_font;
        spellCorrection.getClass();
        return new SpellCorrection(str, str2, str3, str4, str5, str6, cta, analytics, str7, fontName, str8, fontName2, str9, fontName3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpellCorrection)) {
            return false;
        }
        SpellCorrection spellCorrection = (SpellCorrection) obj;
        return Intrinsics.e(unknownFields(), spellCorrection.unknownFields()) && Intrinsics.e(this.title, spellCorrection.title) && Intrinsics.e(this.title_pre_string, spellCorrection.title_pre_string) && Intrinsics.e(this.title_post_string, spellCorrection.title_post_string) && Intrinsics.e(this.sub_title, spellCorrection.sub_title) && Intrinsics.e(this.sub_title_pre_string, spellCorrection.sub_title_pre_string) && Intrinsics.e(this.sub_title_post_string, spellCorrection.sub_title_post_string) && Intrinsics.e(this.cta, spellCorrection.cta) && Intrinsics.e(this.analytics, spellCorrection.analytics) && Intrinsics.e(this.title_color, spellCorrection.title_color) && Intrinsics.e(this.title_font, spellCorrection.title_font) && Intrinsics.e(this.sub_title_color, spellCorrection.sub_title_color) && Intrinsics.e(this.sub_title_font, spellCorrection.sub_title_font) && Intrinsics.e(this.sub_title_highlight_color, spellCorrection.sub_title_highlight_color) && Intrinsics.e(this.sub_title_highlight_font, spellCorrection.sub_title_highlight_font);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getSub_title_color() {
        return this.sub_title_color;
    }

    @NotNull
    public final FontName getSub_title_font() {
        return this.sub_title_font;
    }

    @NotNull
    public final String getSub_title_highlight_color() {
        return this.sub_title_highlight_color;
    }

    @NotNull
    public final FontName getSub_title_highlight_font() {
        return this.sub_title_highlight_font;
    }

    @NotNull
    public final String getSub_title_post_string() {
        return this.sub_title_post_string;
    }

    @NotNull
    public final String getSub_title_pre_string() {
        return this.sub_title_pre_string;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_color() {
        return this.title_color;
    }

    @NotNull
    public final FontName getTitle_font() {
        return this.title_font;
    }

    @NotNull
    public final String getTitle_post_string() {
        return this.title_post_string;
    }

    @NotNull
    public final String getTitle_pre_string() {
        return this.title_pre_string;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.title_pre_string), 37, this.title_post_string), 37, this.sub_title), 37, this.sub_title_pre_string), 37, this.sub_title_post_string);
        Cta cta = this.cta;
        int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = this.sub_title_highlight_font.hashCode() + defpackage.w.b(com.swiggy.assure.v1.x0.a(this.sub_title_font, defpackage.w.b(com.swiggy.assure.v1.x0.a(this.title_font, defpackage.w.b((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.title_color), 37), 37, this.sub_title_color), 37), 37, this.sub_title_highlight_color);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("title_pre_string=", Internal.sanitize(this.title_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("title_post_string=", Internal.sanitize(this.title_post_string), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title_pre_string=", Internal.sanitize(this.sub_title_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title_post_string=", Internal.sanitize(this.sub_title_post_string), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
        com.google.android.gms.internal.ads.a.s("title_font=", this.title_font, arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title_color=", Internal.sanitize(this.sub_title_color), arrayList);
        com.google.android.gms.internal.ads.a.s("sub_title_font=", this.sub_title_font, arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title_highlight_color=", Internal.sanitize(this.sub_title_highlight_color), arrayList);
        com.google.android.gms.internal.ads.a.s("sub_title_highlight_font=", this.sub_title_highlight_font, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SpellCorrection{", "}", null, 56);
    }

    public SpellCorrection() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    public SpellCorrection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, Cta cta, Analytics analytics, @NotNull String str7, @NotNull FontName fontName, @NotNull String str8, @NotNull FontName fontName2, @NotNull String str9, @NotNull FontName fontName3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.title_pre_string = str2;
        this.title_post_string = str3;
        this.sub_title = str4;
        this.sub_title_pre_string = str5;
        this.sub_title_post_string = str6;
        this.cta = cta;
        this.analytics = analytics;
        this.title_color = str7;
        this.title_font = fontName;
        this.sub_title_color = str8;
        this.sub_title_font = fontName2;
        this.sub_title_highlight_color = str9;
        this.sub_title_highlight_font = fontName3;
    }
}
