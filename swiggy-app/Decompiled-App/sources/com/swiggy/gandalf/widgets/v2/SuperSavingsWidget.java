package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B½\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b)\u0010\u001eR \u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b-\u0010\u001eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b1\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b2\u0010\u001eR\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b3\u0010\u001eR\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b4\u0010\u001eR \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00105\u001a\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperSavingsWidget;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "background_color", "title_color", "subtitle_color", "Lcom/squareup/wire/AnyMessage;", "savings_comm", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "amount", "savings_highlight_text", "savings_highlight_text_color", "Lcom/swiggy/gandalf/widgets/v2/SavingsBreakup;", "savings_breakup", "background_image", "border_color", "savings_highlight_background_color", "box_shadow", "", "lifetime_benefits_highlight_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/squareup/wire/AnyMessage;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/SavingsBreakup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getBackground_color", "getTitle_color", "getSubtitle_color", "Lcom/squareup/wire/AnyMessage;", "getSavings_comm", "()Lcom/squareup/wire/AnyMessage;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAmount", "getSavings_highlight_text", "getSavings_highlight_text$annotations", "()V", "getSavings_highlight_text_color", "Lcom/swiggy/gandalf/widgets/v2/SavingsBreakup;", "getSavings_breakup", "()Lcom/swiggy/gandalf/widgets/v2/SavingsBreakup;", "getBackground_image", "getBorder_color", "getSavings_highlight_background_color", "getBox_shadow", "Ljava/util/List;", "getLifetime_benefits_highlight_text", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuperSavingsWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SuperSavingsWidget> ADAPTER = new rn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SuperSavingsWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SuperSavingsWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String border_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "boxShadow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String box_shadow;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lifetimeBenefitsHighlightText", label = WireField.Label.REPEATED, schemaIndex = 15, tag = 16)
    @NotNull
    private final List<String> lifetime_benefits_highlight_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SavingsBreakup#ADAPTER", jsonName = "savingsBreakup", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final SavingsBreakup savings_breakup;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "savingsComm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final AnyMessage savings_comm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "savingsHighlightBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String savings_highlight_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "savingsHighlightText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String savings_highlight_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "savingsHighlightTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String savings_highlight_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String subtitle_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String title_color;

    public SuperSavingsWidget(String str, String str2, String str3, String str4, String str5, AnyMessage anyMessage, Cta cta, String str6, String str7, String str8, SavingsBreakup savingsBreakup, String str9, String str10, String str11, String str12, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : anyMessage, (i2 & 64) != 0 ? null : cta, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? "" : str7, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) == 0 ? savingsBreakup : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str9, (i2 & 4096) != 0 ? "" : str10, (i2 & 8192) != 0 ? "" : str11, (i2 & 16384) == 0 ? str12 : "", (32768 & i2) != 0 ? EmptyList.f87280a : list, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static SuperSavingsWidget a(SuperSavingsWidget superSavingsWidget, AnyMessage anyMessage, Cta cta, SavingsBreakup savingsBreakup, ByteString byteString) {
        String str = superSavingsWidget.title;
        String str2 = superSavingsWidget.subtitle;
        String str3 = superSavingsWidget.background_color;
        String str4 = superSavingsWidget.title_color;
        String str5 = superSavingsWidget.subtitle_color;
        String str6 = superSavingsWidget.amount;
        String str7 = superSavingsWidget.savings_highlight_text;
        String str8 = superSavingsWidget.savings_highlight_text_color;
        String str9 = superSavingsWidget.background_image;
        String str10 = superSavingsWidget.border_color;
        String str11 = superSavingsWidget.savings_highlight_background_color;
        String str12 = superSavingsWidget.box_shadow;
        List<String> list = superSavingsWidget.lifetime_benefits_highlight_text;
        superSavingsWidget.getClass();
        return new SuperSavingsWidget(str, str2, str3, str4, str5, anyMessage, cta, str6, str7, str8, savingsBreakup, str9, str10, str11, str12, list, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getSavings_highlight_text$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuperSavingsWidget)) {
            return false;
        }
        SuperSavingsWidget superSavingsWidget = (SuperSavingsWidget) obj;
        return Intrinsics.e(unknownFields(), superSavingsWidget.unknownFields()) && Intrinsics.e(this.title, superSavingsWidget.title) && Intrinsics.e(this.subtitle, superSavingsWidget.subtitle) && Intrinsics.e(this.background_color, superSavingsWidget.background_color) && Intrinsics.e(this.title_color, superSavingsWidget.title_color) && Intrinsics.e(this.subtitle_color, superSavingsWidget.subtitle_color) && Intrinsics.e(this.savings_comm, superSavingsWidget.savings_comm) && Intrinsics.e(this.cta, superSavingsWidget.cta) && Intrinsics.e(this.amount, superSavingsWidget.amount) && Intrinsics.e(this.savings_highlight_text, superSavingsWidget.savings_highlight_text) && Intrinsics.e(this.savings_highlight_text_color, superSavingsWidget.savings_highlight_text_color) && Intrinsics.e(this.savings_breakup, superSavingsWidget.savings_breakup) && Intrinsics.e(this.background_image, superSavingsWidget.background_image) && Intrinsics.e(this.border_color, superSavingsWidget.border_color) && Intrinsics.e(this.savings_highlight_background_color, superSavingsWidget.savings_highlight_background_color) && Intrinsics.e(this.box_shadow, superSavingsWidget.box_shadow) && Intrinsics.e(this.lifetime_benefits_highlight_text, superSavingsWidget.lifetime_benefits_highlight_text);
    }

    @NotNull
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    @NotNull
    public final String getBorder_color() {
        return this.border_color;
    }

    @NotNull
    public final String getBox_shadow() {
        return this.box_shadow;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> getLifetime_benefits_highlight_text() {
        return this.lifetime_benefits_highlight_text;
    }

    public final SavingsBreakup getSavings_breakup() {
        return this.savings_breakup;
    }

    public final AnyMessage getSavings_comm() {
        return this.savings_comm;
    }

    @NotNull
    public final String getSavings_highlight_background_color() {
        return this.savings_highlight_background_color;
    }

    @NotNull
    public final String getSavings_highlight_text() {
        return this.savings_highlight_text;
    }

    @NotNull
    public final String getSavings_highlight_text_color() {
        return this.savings_highlight_text_color;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getSubtitle_color() {
        return this.subtitle_color;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_color() {
        return this.title_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle), 37, this.background_color), 37, this.title_color), 37, this.subtitle_color);
        AnyMessage anyMessage = this.savings_comm;
        int iHashCode = (iB + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.amount), 37, this.savings_highlight_text), 37, this.savings_highlight_text_color);
        SavingsBreakup savingsBreakup = this.savings_breakup;
        int iHashCode2 = this.lifetime_benefits_highlight_text.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iB2 + (savingsBreakup != null ? savingsBreakup.hashCode() : 0)) * 37, 37, this.background_image), 37, this.border_color), 37, this.savings_highlight_background_color), 37, this.box_shadow);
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
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle_color=", Internal.sanitize(this.subtitle_color), arrayList);
        AnyMessage anyMessage = this.savings_comm;
        if (anyMessage != null) {
            arrayList.add("savings_comm=" + anyMessage);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("amount=", Internal.sanitize(this.amount), arrayList);
        com.google.android.gms.internal.ads.a.v("savings_highlight_text=", Internal.sanitize(this.savings_highlight_text), arrayList);
        com.google.android.gms.internal.ads.a.v("savings_highlight_text_color=", Internal.sanitize(this.savings_highlight_text_color), arrayList);
        SavingsBreakup savingsBreakup = this.savings_breakup;
        if (savingsBreakup != null) {
            arrayList.add("savings_breakup=" + savingsBreakup);
        }
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
        com.google.android.gms.internal.ads.a.v("savings_highlight_background_color=", Internal.sanitize(this.savings_highlight_background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("box_shadow=", Internal.sanitize(this.box_shadow), arrayList);
        if (!this.lifetime_benefits_highlight_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("lifetime_benefits_highlight_text=", Internal.sanitize(this.lifetime_benefits_highlight_text), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "SuperSavingsWidget{", "}", null, 56);
    }

    public SuperSavingsWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public SuperSavingsWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, AnyMessage anyMessage, Cta cta, @NotNull String str6, @NotNull String str7, @NotNull String str8, SavingsBreakup savingsBreakup, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.background_color = str3;
        this.title_color = str4;
        this.subtitle_color = str5;
        this.savings_comm = anyMessage;
        this.cta = cta;
        this.amount = str6;
        this.savings_highlight_text = str7;
        this.savings_highlight_text_color = str8;
        this.savings_breakup = savingsBreakup;
        this.background_image = str9;
        this.border_color = str10;
        this.savings_highlight_background_color = str11;
        this.box_shadow = str12;
        this.lifetime_benefits_highlight_text = Internal.immutableCopyOf("lifetime_benefits_highlight_text", list);
    }
}
