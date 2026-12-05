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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_colour", "bg_colour", "text_font_name", "", "frequency_capping", "duration", "icon", "id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_colour", "getBg_colour", "getText_font_name", "I", "getFrequency_capping", "()I", "getDuration", "getIcon", "getId", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TooltipInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TooltipInfo> ADAPTER = new up(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TooltipInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TooltipInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tooltipinfo.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String bg_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_colour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_font_name;

    public /* synthetic */ TooltipInfo(String str, String str2, String str3, String str4, int i2, int i3, String str5, String str6, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? "" : str5, (i4 & 128) != 0 ? "" : str6, (i4 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static TooltipInfo a(TooltipInfo tooltipInfo, ByteString byteString) {
        String str = tooltipInfo.text;
        String str2 = tooltipInfo.text_colour;
        String str3 = tooltipInfo.bg_colour;
        String str4 = tooltipInfo.text_font_name;
        int i2 = tooltipInfo.frequency_capping;
        int i3 = tooltipInfo.duration;
        String str5 = tooltipInfo.icon;
        String str6 = tooltipInfo.id;
        tooltipInfo.getClass();
        return new TooltipInfo(str, str2, str3, str4, i2, i3, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TooltipInfo)) {
            return false;
        }
        TooltipInfo tooltipInfo = (TooltipInfo) obj;
        return Intrinsics.e(unknownFields(), tooltipInfo.unknownFields()) && Intrinsics.e(this.text, tooltipInfo.text) && Intrinsics.e(this.text_colour, tooltipInfo.text_colour) && Intrinsics.e(this.bg_colour, tooltipInfo.bg_colour) && Intrinsics.e(this.text_font_name, tooltipInfo.text_font_name) && this.frequency_capping == tooltipInfo.frequency_capping && this.duration == tooltipInfo.duration && Intrinsics.e(this.icon, tooltipInfo.icon) && Intrinsics.e(this.id, tooltipInfo.id);
    }

    @NotNull
    public final String getBg_colour() {
        return this.bg_colour;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_colour() {
        return this.text_colour;
    }

    @NotNull
    public final String getText_font_name() {
        return this.text_font_name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.id.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.duration, androidx.camera.camera2.internal.l.b(this.frequency_capping, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_colour), 37, this.bg_colour), 37, this.text_font_name), 37), 37), 37, this.icon);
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
        com.google.android.gms.internal.ads.a.v("text_colour=", Internal.sanitize(this.text_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_colour=", Internal.sanitize(this.bg_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("text_font_name=", Internal.sanitize(this.text_font_name), arrayList);
        com.appsflyer.internal.k.q(this.frequency_capping, "frequency_capping=", arrayList);
        com.appsflyer.internal.k.q(this.duration, "duration=", arrayList);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TooltipInfo{", "}", null, 56);
    }

    public TooltipInfo() {
        this(null, null, null, null, 0, 0, null, null, null, 511, null);
    }

    public TooltipInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, int i3, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.text_colour = str2;
        this.bg_colour = str3;
        this.text_font_name = str4;
        this.frequency_capping = i2;
        this.duration = i3;
        this.icon = str5;
        this.id = str6;
    }
}
