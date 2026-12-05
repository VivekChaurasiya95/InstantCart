package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b!\u0010 R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\"\u0010 ¨\u0006#"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PositionNetflixStyle;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "asset_id", "", "outer_stroke", "inner_stroke", "", "outer_gradient_colours", "inner_gradient_colours", "fill_gradient_colours", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getAsset_id", "I", "getOuter_stroke", "()I", "getInner_stroke", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Ljava/util/List;", "getOuter_gradient_colours", "()Ljava/util/List;", "getInner_gradient_colours", "getFill_gradient_colours", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PositionNetflixStyle extends Message {

    @NotNull
    public static final ProtoAdapter<PositionNetflixStyle> ADAPTER = new li(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PositionNetflixStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PositionNetflixStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/position_style.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fillGradientColours", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<String> fill_gradient_colours;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "fontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final FontName font_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "innerGradientColours", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<String> inner_gradient_colours;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "innerStroke", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int inner_stroke;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "outerGradientColours", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<String> outer_gradient_colours;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "outerStroke", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int outer_stroke;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public PositionNetflixStyle(String str, String str2, int i2, int i3, List list, List list2, List list3, FontName fontName, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? EmptyList.f87280a : list, (i4 & 32) != 0 ? EmptyList.f87280a : list2, (i4 & 64) != 0 ? EmptyList.f87280a : list3, (i4 & 128) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i4 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static PositionNetflixStyle a(PositionNetflixStyle positionNetflixStyle, ByteString byteString) {
        String str = positionNetflixStyle.text;
        String str2 = positionNetflixStyle.asset_id;
        int i2 = positionNetflixStyle.outer_stroke;
        int i3 = positionNetflixStyle.inner_stroke;
        List<String> list = positionNetflixStyle.outer_gradient_colours;
        List<String> list2 = positionNetflixStyle.inner_gradient_colours;
        List<String> list3 = positionNetflixStyle.fill_gradient_colours;
        FontName fontName = positionNetflixStyle.font_name;
        positionNetflixStyle.getClass();
        return new PositionNetflixStyle(str, str2, i2, i3, list, list2, list3, fontName, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PositionNetflixStyle)) {
            return false;
        }
        PositionNetflixStyle positionNetflixStyle = (PositionNetflixStyle) obj;
        return Intrinsics.e(unknownFields(), positionNetflixStyle.unknownFields()) && Intrinsics.e(this.text, positionNetflixStyle.text) && Intrinsics.e(this.asset_id, positionNetflixStyle.asset_id) && this.outer_stroke == positionNetflixStyle.outer_stroke && this.inner_stroke == positionNetflixStyle.inner_stroke && Intrinsics.e(this.outer_gradient_colours, positionNetflixStyle.outer_gradient_colours) && Intrinsics.e(this.inner_gradient_colours, positionNetflixStyle.inner_gradient_colours) && Intrinsics.e(this.fill_gradient_colours, positionNetflixStyle.fill_gradient_colours) && Intrinsics.e(this.font_name, positionNetflixStyle.font_name);
    }

    @NotNull
    public final String getAsset_id() {
        return this.asset_id;
    }

    @NotNull
    public final List<String> getFill_gradient_colours() {
        return this.fill_gradient_colours;
    }

    @NotNull
    public final FontName getFont_name() {
        return this.font_name;
    }

    @NotNull
    public final List<String> getInner_gradient_colours() {
        return this.inner_gradient_colours;
    }

    public final int getInner_stroke() {
        return this.inner_stroke;
    }

    @NotNull
    public final List<String> getOuter_gradient_colours() {
        return this.outer_gradient_colours;
    }

    public final int getOuter_stroke() {
        return this.outer_stroke;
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
        int iHashCode = this.font_name.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.inner_stroke, androidx.camera.camera2.internal.l.b(this.outer_stroke, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.asset_id), 37), 37), 37, this.outer_gradient_colours), 37, this.inner_gradient_colours), 37, this.fill_gradient_colours);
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
        com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
        com.appsflyer.internal.k.q(this.outer_stroke, "outer_stroke=", arrayList);
        com.appsflyer.internal.k.q(this.inner_stroke, "inner_stroke=", arrayList);
        if (!this.outer_gradient_colours.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("outer_gradient_colours=", Internal.sanitize(this.outer_gradient_colours), arrayList);
        }
        if (!this.inner_gradient_colours.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("inner_gradient_colours=", Internal.sanitize(this.inner_gradient_colours), arrayList);
        }
        if (!this.fill_gradient_colours.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("fill_gradient_colours=", Internal.sanitize(this.fill_gradient_colours), arrayList);
        }
        com.google.android.gms.internal.ads.a.s("font_name=", this.font_name, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PositionNetflixStyle{", "}", null, 56);
    }

    public PositionNetflixStyle() {
        this(null, null, 0, 0, null, null, null, null, null, 511, null);
    }

    public PositionNetflixStyle(@NotNull String str, @NotNull String str2, int i2, int i3, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull FontName fontName, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.asset_id = str2;
        this.outer_stroke = i2;
        this.inner_stroke = i3;
        this.font_name = fontName;
        this.outer_gradient_colours = Internal.immutableCopyOf("outer_gradient_colours", list);
        this.inner_gradient_colours = Internal.immutableCopyOf("inner_gradient_colours", list2);
        this.fill_gradient_colours = Internal.immutableCopyOf("fill_gradient_colours", list3);
    }
}
