package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/im/v1/PrintPreviewDocument;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/DocumentInfo;", "document_info", "Lcom/swiggy/im/v1/ItemInfo;", "item_info", "Lcom/swiggy/im/v1/PrintPreviewConfig;", "print_preview_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/DocumentInfo;Lcom/swiggy/im/v1/ItemInfo;Lcom/swiggy/im/v1/PrintPreviewConfig;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/DocumentInfo;", "getDocument_info", "()Lcom/swiggy/im/v1/DocumentInfo;", "Lcom/swiggy/im/v1/ItemInfo;", "getItem_info", "()Lcom/swiggy/im/v1/ItemInfo;", "Lcom/swiggy/im/v1/PrintPreviewConfig;", "getPrint_preview_config", "()Lcom/swiggy/im/v1/PrintPreviewConfig;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrintPreviewDocument extends Message {

    @NotNull
    public static final ProtoAdapter<PrintPreviewDocument> ADAPTER = new z3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PrintPreviewDocument.class), "type.googleapis.com/swiggy.im.v1.PrintPreviewDocument", Syntax.PROTO_3, null, "swiggy/im/v1/print_preview_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.DocumentInfo#ADAPTER", jsonName = "documentInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DocumentInfo document_info;

    @WireField(adapter = "com.swiggy.im.v1.ItemInfo#ADAPTER", jsonName = "itemInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ItemInfo item_info;

    @WireField(adapter = "com.swiggy.im.v1.PrintPreviewConfig#ADAPTER", jsonName = "printPreviewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final PrintPreviewConfig print_preview_config;

    public /* synthetic */ PrintPreviewDocument(DocumentInfo documentInfo, ItemInfo itemInfo, PrintPreviewConfig printPreviewConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : documentInfo, (i2 & 2) != 0 ? null : itemInfo, (i2 & 4) != 0 ? null : printPreviewConfig, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrintPreviewDocument)) {
            return false;
        }
        PrintPreviewDocument printPreviewDocument = (PrintPreviewDocument) obj;
        return Intrinsics.e(unknownFields(), printPreviewDocument.unknownFields()) && Intrinsics.e(this.document_info, printPreviewDocument.document_info) && Intrinsics.e(this.item_info, printPreviewDocument.item_info) && Intrinsics.e(this.print_preview_config, printPreviewDocument.print_preview_config);
    }

    public final DocumentInfo getDocument_info() {
        return this.document_info;
    }

    public final ItemInfo getItem_info() {
        return this.item_info;
    }

    public final PrintPreviewConfig getPrint_preview_config() {
        return this.print_preview_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DocumentInfo documentInfo = this.document_info;
        int iHashCode2 = (iHashCode + (documentInfo != null ? documentInfo.hashCode() : 0)) * 37;
        ItemInfo itemInfo = this.item_info;
        int iHashCode3 = (iHashCode2 + (itemInfo != null ? itemInfo.hashCode() : 0)) * 37;
        PrintPreviewConfig printPreviewConfig = this.print_preview_config;
        int iHashCode4 = iHashCode3 + (printPreviewConfig != null ? printPreviewConfig.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        DocumentInfo documentInfo = this.document_info;
        if (documentInfo != null) {
            arrayList.add("document_info=" + documentInfo);
        }
        ItemInfo itemInfo = this.item_info;
        if (itemInfo != null) {
            arrayList.add("item_info=" + itemInfo);
        }
        PrintPreviewConfig printPreviewConfig = this.print_preview_config;
        if (printPreviewConfig != null) {
            arrayList.add("print_preview_config=" + printPreviewConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "PrintPreviewDocument{", "}", null, 56);
    }

    public PrintPreviewDocument() {
        this(null, null, null, null, 15, null);
    }

    public PrintPreviewDocument(DocumentInfo documentInfo, ItemInfo itemInfo, PrintPreviewConfig printPreviewConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.document_info = documentInfo;
        this.item_info = itemInfo;
        this.print_preview_config = printPreviewConfig;
    }
}
