package com.swiggy.just.v1;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/just/v1/AnchorTag;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "title_color", "sub_title", "sub_title_color", "background_color", "", "jump_to_index", "", "image_ids", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle_color", "getSub_title", "getSub_title_color", "getBackground_color", "I", "getJump_to_index", "()I", "Ljava/util/List;", "getImage_ids", "()Ljava/util/List;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnchorTag extends Message {

    @NotNull
    public static final ProtoAdapter<AnchorTag> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AnchorTag.class), "type.googleapis.com/swiggy.just.v1.AnchorTag", Syntax.PROTO_3, null, "swiggy/just/v1/item_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageIds", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<String> image_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "jumpToIndex", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int jump_to_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_title_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title_color;

    public AnchorTag(String str, String str2, String str3, String str4, String str5, int i2, List list, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? EmptyList.f87280a : list, (i3 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static AnchorTag a(AnchorTag anchorTag, ByteString byteString) {
        String str = anchorTag.title;
        String str2 = anchorTag.title_color;
        String str3 = anchorTag.sub_title;
        String str4 = anchorTag.sub_title_color;
        String str5 = anchorTag.background_color;
        int i2 = anchorTag.jump_to_index;
        List<String> list = anchorTag.image_ids;
        anchorTag.getClass();
        return new AnchorTag(str, str2, str3, str4, str5, i2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnchorTag)) {
            return false;
        }
        AnchorTag anchorTag = (AnchorTag) obj;
        return Intrinsics.e(unknownFields(), anchorTag.unknownFields()) && Intrinsics.e(this.title, anchorTag.title) && Intrinsics.e(this.title_color, anchorTag.title_color) && Intrinsics.e(this.sub_title, anchorTag.sub_title) && Intrinsics.e(this.sub_title_color, anchorTag.sub_title_color) && Intrinsics.e(this.background_color, anchorTag.background_color) && this.jump_to_index == anchorTag.jump_to_index && Intrinsics.e(this.image_ids, anchorTag.image_ids);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final List<String> getImage_ids() {
        return this.image_ids;
    }

    public final int getJump_to_index() {
        return this.jump_to_index;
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
        int iHashCode = this.image_ids.hashCode() + androidx.camera.camera2.internal.l.b(this.jump_to_index, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.title_color), 37, this.sub_title), 37, this.sub_title_color), 37, this.background_color), 37);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title_color=", Internal.sanitize(this.sub_title_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.appsflyer.internal.k.q(this.jump_to_index, "jump_to_index=", arrayList);
        if (!this.image_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("image_ids=", Internal.sanitize(this.image_ids), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "AnchorTag{", "}", null, 56);
    }

    public AnchorTag() {
        this(null, null, null, null, null, 0, null, null, 255, null);
    }

    public AnchorTag(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i2, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.title_color = str2;
        this.sub_title = str3;
        this.sub_title_color = str4;
        this.background_color = str5;
        this.jump_to_index = i2;
        this.image_ids = Internal.immutableCopyOf("image_ids", list);
    }
}
