package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/DocumentInfo;", "Lcom/squareup/wire/Message;", "", "", "doc_id", "doc_type", "thumbnail_url", "name", "", "page_count", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getDoc_id", "()Ljava/lang/String;", "getDoc_type", "getThumbnail_url", "getName", "I", "getPage_count", "()I", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DocumentInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DocumentInfo> ADAPTER = new g0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DocumentInfo.class), "type.googleapis.com/swiggy.im.v1.DocumentInfo", Syntax.PROTO_3, null, "swiggy/im/v1/print_preview_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "docId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String doc_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "docType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String doc_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "pageCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int page_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thumbnailUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String thumbnail_url;

    public /* synthetic */ DocumentInfo(String str, String str2, String str3, String str4, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DocumentInfo a(DocumentInfo documentInfo, ByteString byteString) {
        String str = documentInfo.doc_id;
        String str2 = documentInfo.doc_type;
        String str3 = documentInfo.thumbnail_url;
        String str4 = documentInfo.name;
        int i2 = documentInfo.page_count;
        documentInfo.getClass();
        return new DocumentInfo(str, str2, str3, str4, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DocumentInfo)) {
            return false;
        }
        DocumentInfo documentInfo = (DocumentInfo) obj;
        return Intrinsics.e(unknownFields(), documentInfo.unknownFields()) && Intrinsics.e(this.doc_id, documentInfo.doc_id) && Intrinsics.e(this.doc_type, documentInfo.doc_type) && Intrinsics.e(this.thumbnail_url, documentInfo.thumbnail_url) && Intrinsics.e(this.name, documentInfo.name) && this.page_count == documentInfo.page_count;
    }

    @NotNull
    public final String getDoc_id() {
        return this.doc_id;
    }

    @NotNull
    public final String getDoc_type() {
        return this.doc_type;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPage_count() {
        return this.page_count;
    }

    @NotNull
    public final String getThumbnail_url() {
        return this.thumbnail_url;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.page_count) + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.doc_id), 37, this.doc_type), 37, this.thumbnail_url), 37, this.name);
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
        com.google.android.gms.internal.ads.a.v("doc_id=", Internal.sanitize(this.doc_id), arrayList);
        com.google.android.gms.internal.ads.a.v("doc_type=", Internal.sanitize(this.doc_type), arrayList);
        com.google.android.gms.internal.ads.a.v("thumbnail_url=", Internal.sanitize(this.thumbnail_url), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.appsflyer.internal.k.q(this.page_count, "page_count=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DocumentInfo{", "}", null, 56);
    }

    public DocumentInfo() {
        this(null, null, null, null, 0, null, 63, null);
    }

    public DocumentInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.doc_id = str;
        this.doc_type = str2;
        this.thumbnail_url = str3;
        this.name = str4;
        this.page_count = i2;
    }
}
