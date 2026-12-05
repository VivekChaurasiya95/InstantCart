package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;", "content_block", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "text_info_list", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "content_block_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;", "getContent_block", "()Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getText_info_list", "()Ljava/util/List;", "getContent_block_list", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExtendedContentBlock extends Message {

    @NotNull
    public static final ProtoAdapter<ExtendedContentBlock> ADAPTER = new m6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ExtendedContentBlock.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ExtendedContentBlock", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/content_block_v2.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBlockV2#ADAPTER", jsonName = "contentBlock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ContentBlockV2 content_block;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBlockV2#ADAPTER", jsonName = "contentBlockList", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<ContentBlockV2> content_block_list;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "textInfoList", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<TextInfo> text_info_list;

    public ExtendedContentBlock(ContentBlockV2 contentBlockV2, List list, Cta cta, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : contentBlockV2, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? EmptyList.f87280a : list2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExtendedContentBlock)) {
            return false;
        }
        ExtendedContentBlock extendedContentBlock = (ExtendedContentBlock) obj;
        return Intrinsics.e(unknownFields(), extendedContentBlock.unknownFields()) && Intrinsics.e(this.content_block, extendedContentBlock.content_block) && Intrinsics.e(this.text_info_list, extendedContentBlock.text_info_list) && Intrinsics.e(this.cta, extendedContentBlock.cta) && Intrinsics.e(this.content_block_list, extendedContentBlock.content_block_list);
    }

    public final ContentBlockV2 getContent_block() {
        return this.content_block;
    }

    @NotNull
    public final List<ContentBlockV2> getContent_block_list() {
        return this.content_block_list;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<TextInfo> getText_info_list() {
        return this.text_info_list;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ContentBlockV2 contentBlockV2 = this.content_block;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (contentBlockV2 != null ? contentBlockV2.hashCode() : 0)) * 37, 37, this.text_info_list);
        Cta cta = this.cta;
        int iHashCode2 = this.content_block_list.hashCode() + ((iD + (cta != null ? cta.hashCode() : 0)) * 37);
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
        ContentBlockV2 contentBlockV2 = this.content_block;
        if (contentBlockV2 != null) {
            arrayList.add("content_block=" + contentBlockV2);
        }
        if (!this.text_info_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("text_info_list=", arrayList, this.text_info_list);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        if (!this.content_block_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("content_block_list=", arrayList, this.content_block_list);
        }
        return CollectionsKt.b0(arrayList, ", ", "ExtendedContentBlock{", "}", null, 56);
    }

    public ExtendedContentBlock(ContentBlockV2 contentBlockV2, @NotNull List<TextInfo> list, Cta cta, @NotNull List<ContentBlockV2> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.content_block = contentBlockV2;
        this.cta = cta;
        this.text_info_list = Internal.immutableCopyOf("text_info_list", list);
        this.content_block_list = Internal.immutableCopyOf("content_block_list", list2);
    }

    public ExtendedContentBlock() {
        this(null, null, null, null, null, 31, null);
    }
}
