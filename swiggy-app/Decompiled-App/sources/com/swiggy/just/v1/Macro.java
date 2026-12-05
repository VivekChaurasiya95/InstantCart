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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/just/v1/Macro;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/just/v1/Macro$Header;", "header_", "", "Lcom/swiggy/just/v1/Macro$Info;", "infos", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/just/v1/Macro$Header;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/just/v1/Macro$Header;", "getHeader_", "()Lcom/swiggy/just/v1/Macro$Header;", "Ljava/util/List;", "getInfos", "()Ljava/util/List;", "Header", "Info", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Macro extends Message {

    @NotNull
    public static final ProtoAdapter<Macro> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Macro.class), "type.googleapis.com/swiggy.just.v1.Macro", Syntax.PROTO_3, null, "swiggy/just/v1/item_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.just.v1.Macro$Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.swiggy.just.v1.Macro$Info#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Info> infos;

    public Macro(Header header, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Macro)) {
            return false;
        }
        Macro macro = (Macro) obj;
        return Intrinsics.e(unknownFields(), macro.unknownFields()) && Intrinsics.e(this.header_, macro.header_) && Intrinsics.e(this.infos, macro.infos);
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final List<Info> getInfos() {
        return this.infos;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Header header = this.header_;
        int iHashCode2 = this.infos.hashCode() + ((iHashCode + (header != null ? header.hashCode() : 0)) * 37);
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
        Header header = this.header_;
        if (header != null) {
            arrayList.add("header_=" + header);
        }
        if (!this.infos.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("infos=", arrayList, this.infos);
        }
        return CollectionsKt.b0(arrayList, ", ", "Macro{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/just/v1/Macro$Header;", "Lcom/squareup/wire/Message;", "", "", "icon", EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "getTitle", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Header extends Message {

        @NotNull
        public static final ProtoAdapter<Header> ADAPTER = new t(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Header.class), "type.googleapis.com/swiggy.just.v1.Macro.Header", Syntax.PROTO_3, null, "swiggy/just/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String title;

        public /* synthetic */ Header(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Header a(Header header, ByteString byteString) {
            String str = header.icon;
            String str2 = header.title;
            header.getClass();
            return new Header(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return Intrinsics.e(unknownFields(), header.unknownFields()) && Intrinsics.e(this.icon, header.icon) && Intrinsics.e(this.title, header.title);
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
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
            int iHashCode = this.title.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon);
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
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Header{", "}", null, 56);
        }

        public Header() {
            this(null, null, null, 7, null);
        }

        public Header(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.icon = str;
            this.title = str2;
        }
    }

    public Macro(Header header, @NotNull List<Info> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.infos = Internal.immutableCopyOf("infos", list);
    }

    public Macro() {
        this(null, null, null, 7, null);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/just/v1/Macro$Info;", "Lcom/squareup/wire/Message;", "", "", "name", "value_", "unit", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getValue_", "getUnit", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Info extends Message {

        @NotNull
        public static final ProtoAdapter<Info> ADAPTER = new u(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Info.class), "type.googleapis.com/swiggy.just.v1.Macro.Info", Syntax.PROTO_3, null, "swiggy/just/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String unit;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String value_;

        public /* synthetic */ Info(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Info a(Info info, ByteString byteString) {
            String str = info.name;
            String str2 = info.value_;
            String str3 = info.unit;
            info.getClass();
            return new Info(str, str2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Info)) {
                return false;
            }
            Info info = (Info) obj;
            return Intrinsics.e(unknownFields(), info.unknownFields()) && Intrinsics.e(this.name, info.name) && Intrinsics.e(this.value_, info.value_) && Intrinsics.e(this.unit, info.unit);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getUnit() {
            return this.unit;
        }

        @NotNull
        public final String getValue_() {
            return this.value_;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.unit.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.value_);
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
            com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
            com.google.android.gms.internal.ads.a.v("value_=", Internal.sanitize(this.value_), arrayList);
            com.google.android.gms.internal.ads.a.v("unit=", Internal.sanitize(this.unit), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Info{", "}", null, 56);
        }

        public Info() {
            this(null, null, null, null, 15, null);
        }

        public Info(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.name = str;
            this.value_ = str2;
            this.unit = str3;
        }
    }
}
