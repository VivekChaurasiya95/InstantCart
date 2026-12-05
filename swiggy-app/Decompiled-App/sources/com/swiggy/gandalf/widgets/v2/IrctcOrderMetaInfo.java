package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo$MetainfoHeader;", "metainfo_header", "", "Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo$IrctcOrderDetails;", "irctc_order_details", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo$MetainfoHeader;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo$MetainfoHeader;", "getMetainfo_header", "()Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo$MetainfoHeader;", "Ljava/util/List;", "getIrctc_order_details", "()Ljava/util/List;", "MetainfoHeader", "IrctcOrderDetails", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IrctcOrderMetaInfo extends Message {

    @NotNull
    public static final ProtoAdapter<IrctcOrderMetaInfo> ADAPTER = new bc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IrctcOrderMetaInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/irctc_header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo$IrctcOrderDetails#ADAPTER", jsonName = "irctcOrderDetails", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<IrctcOrderDetails> irctc_order_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo$MetainfoHeader#ADAPTER", jsonName = "metainfoHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final MetainfoHeader metainfo_header;

    public IrctcOrderMetaInfo(MetainfoHeader metainfoHeader, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : metainfoHeader, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IrctcOrderMetaInfo)) {
            return false;
        }
        IrctcOrderMetaInfo irctcOrderMetaInfo = (IrctcOrderMetaInfo) obj;
        return Intrinsics.e(unknownFields(), irctcOrderMetaInfo.unknownFields()) && Intrinsics.e(this.metainfo_header, irctcOrderMetaInfo.metainfo_header) && Intrinsics.e(this.irctc_order_details, irctcOrderMetaInfo.irctc_order_details);
    }

    @NotNull
    public final List<IrctcOrderDetails> getIrctc_order_details() {
        return this.irctc_order_details;
    }

    public final MetainfoHeader getMetainfo_header() {
        return this.metainfo_header;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        MetainfoHeader metainfoHeader = this.metainfo_header;
        int iHashCode2 = this.irctc_order_details.hashCode() + ((iHashCode + (metainfoHeader != null ? metainfoHeader.hashCode() : 0)) * 37);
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
        MetainfoHeader metainfoHeader = this.metainfo_header;
        if (metainfoHeader != null) {
            arrayList.add("metainfo_header=" + metainfoHeader);
        }
        if (!this.irctc_order_details.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("irctc_order_details=", arrayList, this.irctc_order_details);
        }
        return CollectionsKt.b0(arrayList, ", ", "IrctcOrderMetaInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo$IrctcOrderDetails;", "Lcom/squareup/wire/Message;", "", "", "image_id", EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "getTitle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class IrctcOrderDetails extends Message {

        @NotNull
        public static final ProtoAdapter<IrctcOrderDetails> ADAPTER = new cc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IrctcOrderDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo.IrctcOrderDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/irctc_header.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String title;

        public /* synthetic */ IrctcOrderDetails(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static IrctcOrderDetails a(IrctcOrderDetails irctcOrderDetails, ByteString byteString) {
            String str = irctcOrderDetails.image_id;
            String str2 = irctcOrderDetails.title;
            irctcOrderDetails.getClass();
            return new IrctcOrderDetails(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IrctcOrderDetails)) {
                return false;
            }
            IrctcOrderDetails irctcOrderDetails = (IrctcOrderDetails) obj;
            return Intrinsics.e(unknownFields(), irctcOrderDetails.unknownFields()) && Intrinsics.e(this.image_id, irctcOrderDetails.image_id) && Intrinsics.e(this.title, irctcOrderDetails.title);
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.title.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id);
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
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "IrctcOrderDetails{", "}", null, 56);
        }

        public IrctcOrderDetails() {
            this(null, null, null, 7, null);
        }

        public IrctcOrderDetails(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_id = str;
            this.title = str2;
        }
    }

    public IrctcOrderMetaInfo(MetainfoHeader metainfoHeader, @NotNull List<IrctcOrderDetails> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.metainfo_header = metainfoHeader;
        this.irctc_order_details = Internal.immutableCopyOf("irctc_order_details", list);
    }

    public IrctcOrderMetaInfo() {
        this(null, null, null, 7, null);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IrctcOrderMetaInfo$MetainfoHeader;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "top_text", "top_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTop_text", "getTop_image_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MetainfoHeader extends Message {

        @NotNull
        public static final ProtoAdapter<MetainfoHeader> ADAPTER = new dc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MetainfoHeader.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IrctcOrderMetaInfo.MetainfoHeader", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/irctc_header.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "topImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String top_image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "topText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String top_text;

        public /* synthetic */ MetainfoHeader(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static MetainfoHeader a(MetainfoHeader metainfoHeader, ByteString byteString) {
            String str = metainfoHeader.title;
            String str2 = metainfoHeader.top_text;
            String str3 = metainfoHeader.top_image_id;
            metainfoHeader.getClass();
            return new MetainfoHeader(str, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MetainfoHeader)) {
                return false;
            }
            MetainfoHeader metainfoHeader = (MetainfoHeader) obj;
            return Intrinsics.e(unknownFields(), metainfoHeader.unknownFields()) && Intrinsics.e(this.title, metainfoHeader.title) && Intrinsics.e(this.top_text, metainfoHeader.top_text) && Intrinsics.e(this.top_image_id, metainfoHeader.top_image_id);
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTop_image_id() {
            return this.top_image_id;
        }

        @NotNull
        public final String getTop_text() {
            return this.top_text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.top_image_id.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.top_text);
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
            com.google.android.gms.internal.ads.a.v("top_text=", Internal.sanitize(this.top_text), arrayList);
            com.google.android.gms.internal.ads.a.v("top_image_id=", Internal.sanitize(this.top_image_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "MetainfoHeader{", "}", null, 56);
        }

        public MetainfoHeader() {
            this(null, null, null, null, 15, null);
        }

        public MetainfoHeader(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.top_text = str2;
            this.top_image_id = str3;
        }
    }
}
