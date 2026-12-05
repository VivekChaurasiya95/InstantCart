package com.swiggy.presentation.dinersone.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Content;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "content_block", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "text_container", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/ContentBlock;Lcom/swiggy/gandalf/widgets/v2/TextContainer;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "getContent_block", "()Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "getText_container", "()Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Content extends Message {

    @NotNull
    public static final ProtoAdapter<Content> ADAPTER = new k(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Content.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Content", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/content.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ContentBlock#ADAPTER", jsonName = "contentBlock", oneofName = FirebaseAnalytics.Param.CONTENT, schemaIndex = 0, tag = 1)
    private final ContentBlock content_block;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextContainer#ADAPTER", jsonName = "textContainer", oneofName = FirebaseAnalytics.Param.CONTENT, schemaIndex = 1, tag = 2)
    private final TextContainer text_container;

    public Content(ContentBlock contentBlock, TextContainer textContainer, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.content_block = contentBlock;
        this.text_container = textContainer;
        if (Internal.countNonNull(contentBlock, textContainer) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of content_block, text_container may be non-null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Content)) {
            return false;
        }
        Content content = (Content) obj;
        return Intrinsics.e(unknownFields(), content.unknownFields()) && Intrinsics.e(this.content_block, content.content_block) && Intrinsics.e(this.text_container, content.text_container);
    }

    public final ContentBlock getContent_block() {
        return this.content_block;
    }

    public final TextContainer getText_container() {
        return this.text_container;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ContentBlock contentBlock = this.content_block;
        int iHashCode2 = (iHashCode + (contentBlock != null ? contentBlock.hashCode() : 0)) * 37;
        TextContainer textContainer = this.text_container;
        int iHashCode3 = iHashCode2 + (textContainer != null ? textContainer.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        ContentBlock contentBlock = this.content_block;
        if (contentBlock != null) {
            arrayList.add("content_block=" + contentBlock);
        }
        TextContainer textContainer = this.text_container;
        if (textContainer != null) {
            arrayList.add("text_container=" + textContainer);
        }
        return CollectionsKt.b0(arrayList, ", ", "Content{", "}", null, 56);
    }

    public /* synthetic */ Content(ContentBlock contentBlock, TextContainer textContainer, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : contentBlock, (i2 & 2) != 0 ? null : textContainer, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public Content() {
        this(null, null, null, 7, null);
    }
}
