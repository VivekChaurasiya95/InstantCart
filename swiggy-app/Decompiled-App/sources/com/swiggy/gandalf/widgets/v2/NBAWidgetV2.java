package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006$"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NBAWidgetV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;", "header_", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "sub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/LiteMedia;", "media", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "primary_button", "action_image", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/LiteMedia;Lcom/swiggy/gandalf/widgets/v2/SuperButton;Lcom/swiggy/gandalf/widgets/v2/LiteMedia;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/LiteMedia;", "getMedia", "()Lcom/swiggy/gandalf/widgets/v2/LiteMedia;", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getPrimary_button", "()Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getAction_image", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NBAWidgetV2 extends Message {

    @NotNull
    public static final ProtoAdapter<NBAWidgetV2> ADAPTER = new wf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NBAWidgetV2.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.NBAWidgetV2", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/nba_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LiteMedia#ADAPTER", jsonName = "actionImage", oneofName = "action", schemaIndex = 6, tag = 7)
    private final LiteMedia action_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextContentWidget$ContentBlock header_;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LiteMedia#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final LiteMedia media;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", jsonName = "primaryButton", oneofName = "action", schemaIndex = 5, tag = 6)
    private final SuperButton primary_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo title;

    public /* synthetic */ NBAWidgetV2(TextContentWidget$ContentBlock textContentWidget$ContentBlock, TextInfo textInfo, TextInfo textInfo2, Cta cta, LiteMedia liteMedia, SuperButton superButton, LiteMedia liteMedia2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textContentWidget$ContentBlock, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? null : textInfo2, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : liteMedia, (i2 & 32) != 0 ? null : superButton, (i2 & 64) != 0 ? null : liteMedia2, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NBAWidgetV2)) {
            return false;
        }
        NBAWidgetV2 nBAWidgetV2 = (NBAWidgetV2) obj;
        return Intrinsics.e(unknownFields(), nBAWidgetV2.unknownFields()) && Intrinsics.e(this.header_, nBAWidgetV2.header_) && Intrinsics.e(this.title, nBAWidgetV2.title) && Intrinsics.e(this.sub_title, nBAWidgetV2.sub_title) && Intrinsics.e(this.cta, nBAWidgetV2.cta) && Intrinsics.e(this.media, nBAWidgetV2.media) && Intrinsics.e(this.primary_button, nBAWidgetV2.primary_button) && Intrinsics.e(this.action_image, nBAWidgetV2.action_image);
    }

    public final LiteMedia getAction_image() {
        return this.action_image;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final TextContentWidget$ContentBlock getHeader_() {
        return this.header_;
    }

    public final LiteMedia getMedia() {
        return this.media;
    }

    public final SuperButton getPrimary_button() {
        return this.primary_button;
    }

    public final TextInfo getSub_title() {
        return this.sub_title;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextContentWidget$ContentBlock textContentWidget$ContentBlock = this.header_;
        int iHashCode2 = (iHashCode + (textContentWidget$ContentBlock != null ? textContentWidget$ContentBlock.hashCode() : 0)) * 37;
        TextInfo textInfo = this.title;
        int iHashCode3 = (iHashCode2 + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.sub_title;
        int iHashCode4 = (iHashCode3 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 37;
        LiteMedia liteMedia = this.media;
        int iHashCode6 = (iHashCode5 + (liteMedia != null ? liteMedia.hashCode() : 0)) * 37;
        SuperButton superButton = this.primary_button;
        int iHashCode7 = (iHashCode6 + (superButton != null ? superButton.hashCode() : 0)) * 37;
        LiteMedia liteMedia2 = this.action_image;
        int iHashCode8 = iHashCode7 + (liteMedia2 != null ? liteMedia2.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextContentWidget$ContentBlock textContentWidget$ContentBlock = this.header_;
        if (textContentWidget$ContentBlock != null) {
            arrayList.add("header_=" + textContentWidget$ContentBlock);
        }
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.sub_title;
        if (textInfo2 != null) {
            h.z("sub_title=", textInfo2, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        LiteMedia liteMedia = this.media;
        if (liteMedia != null) {
            arrayList.add("media=" + liteMedia);
        }
        SuperButton superButton = this.primary_button;
        if (superButton != null) {
            arrayList.add("primary_button=" + superButton);
        }
        LiteMedia liteMedia2 = this.action_image;
        if (liteMedia2 != null) {
            arrayList.add("action_image=" + liteMedia2);
        }
        return CollectionsKt.b0(arrayList, ", ", "NBAWidgetV2{", "}", null, 56);
    }

    public NBAWidgetV2() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public NBAWidgetV2(TextContentWidget$ContentBlock textContentWidget$ContentBlock, TextInfo textInfo, TextInfo textInfo2, Cta cta, LiteMedia liteMedia, SuperButton superButton, LiteMedia liteMedia2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = textContentWidget$ContentBlock;
        this.title = textInfo;
        this.sub_title = textInfo2;
        this.cta = cta;
        this.media = liteMedia;
        this.primary_button = superButton;
        this.action_image = liteMedia2;
        if (Internal.countNonNull(superButton, liteMedia2) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of primary_button, action_image may be non-null");
        throw null;
    }
}
