package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.util.Constants;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b#\u0010\u0016¨\u0006$"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "Lcom/squareup/wire/Message;", "", "", Constants.SessionReplay.OFFLINE_KEY_BODY, "highlight_pre_string", "highlight_post_string", "highlighted_text_colour", "normal_text_colour", "start_image_id", "end_image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBody", "()Ljava/lang/String;", "getHighlight_pre_string", "getHighlight_post_string", "getHighlighted_text_colour", "getNormal_text_colour", "getStart_image_id", "getEnd_image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getBackground_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StylizedText extends Message {

    @NotNull
    public static final ProtoAdapter<StylizedText> ADAPTER = new dn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StylizedText.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StylizedText", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/map_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String body;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String end_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String highlight_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String highlight_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightedTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String highlighted_text_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "normalTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String normal_text_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "startImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String start_image_id;

    public /* synthetic */ StylizedText(String str, String str2, String str3, String str4, String str5, String str6, String str7, Cta cta, Analytics analytics, String str8, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? null : analytics, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static StylizedText a(StylizedText stylizedText, Cta cta, Analytics analytics, ByteString byteString) {
        String str = stylizedText.body;
        String str2 = stylizedText.highlight_pre_string;
        String str3 = stylizedText.highlight_post_string;
        String str4 = stylizedText.highlighted_text_colour;
        String str5 = stylizedText.normal_text_colour;
        String str6 = stylizedText.start_image_id;
        String str7 = stylizedText.end_image_id;
        String str8 = stylizedText.background_color;
        stylizedText.getClass();
        return new StylizedText(str, str2, str3, str4, str5, str6, str7, cta, analytics, str8, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StylizedText)) {
            return false;
        }
        StylizedText stylizedText = (StylizedText) obj;
        return Intrinsics.e(unknownFields(), stylizedText.unknownFields()) && Intrinsics.e(this.body, stylizedText.body) && Intrinsics.e(this.highlight_pre_string, stylizedText.highlight_pre_string) && Intrinsics.e(this.highlight_post_string, stylizedText.highlight_post_string) && Intrinsics.e(this.highlighted_text_colour, stylizedText.highlighted_text_colour) && Intrinsics.e(this.normal_text_colour, stylizedText.normal_text_colour) && Intrinsics.e(this.start_image_id, stylizedText.start_image_id) && Intrinsics.e(this.end_image_id, stylizedText.end_image_id) && Intrinsics.e(this.cta, stylizedText.cta) && Intrinsics.e(this.analytics, stylizedText.analytics) && Intrinsics.e(this.background_color, stylizedText.background_color);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getEnd_image_id() {
        return this.end_image_id;
    }

    @NotNull
    public final String getHighlight_post_string() {
        return this.highlight_post_string;
    }

    @NotNull
    public final String getHighlight_pre_string() {
        return this.highlight_pre_string;
    }

    @NotNull
    public final String getHighlighted_text_colour() {
        return this.highlighted_text_colour;
    }

    @NotNull
    public final String getNormal_text_colour() {
        return this.normal_text_colour;
    }

    @NotNull
    public final String getStart_image_id() {
        return this.start_image_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.body), 37, this.highlight_pre_string), 37, this.highlight_post_string), 37, this.highlighted_text_colour), 37, this.normal_text_colour), 37, this.start_image_id), 37, this.end_image_id);
        Cta cta = this.cta;
        int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = this.background_color.hashCode() + ((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("body=", Internal.sanitize(this.body), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_pre_string=", Internal.sanitize(this.highlight_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_post_string=", Internal.sanitize(this.highlight_post_string), arrayList);
        com.google.android.gms.internal.ads.a.v("highlighted_text_colour=", Internal.sanitize(this.highlighted_text_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("normal_text_colour=", Internal.sanitize(this.normal_text_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("start_image_id=", Internal.sanitize(this.start_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("end_image_id=", Internal.sanitize(this.end_image_id), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StylizedText{", "}", null, 56);
    }

    public StylizedText() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public StylizedText(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, Cta cta, Analytics analytics, @NotNull String str8, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.body = str;
        this.highlight_pre_string = str2;
        this.highlight_post_string = str3;
        this.highlighted_text_colour = str4;
        this.normal_text_colour = str5;
        this.start_image_id = str6;
        this.end_image_id = str7;
        this.cta = cta;
        this.analytics = analytics;
        this.background_color = str8;
    }
}
