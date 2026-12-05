package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Image;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "link_type", "", "link", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "getLink_type", "()Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "Ljava/lang/String;", "getLink", "()Ljava/lang/String;", "LinkType", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Image extends Message {

    @NotNull
    public static final ProtoAdapter<Image> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, q.a(Image.class), "type.googleapis.com/com.swiggy.discountgateway.discountshared.v1.Image", Syntax.PROTO_3, null, "com/swiggy/discountgateway/discountshared/v1/offer_comm.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String link;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.Image$LinkType#ADAPTER", jsonName = "linkType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final LinkType link_type;

    public /* synthetic */ Image(LinkType linkType, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? LinkType.LINK_TYPE_INVALID.INSTANCE : linkType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Image a(Image image, ByteString byteString) {
        LinkType linkType = image.link_type;
        String str = image.link;
        image.getClass();
        linkType.getClass();
        str.getClass();
        byteString.getClass();
        return new Image(linkType, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Image)) {
            return false;
        }
        Image image = (Image) obj;
        return Intrinsics.e(unknownFields(), image.unknownFields()) && Intrinsics.e(this.link_type, image.link_type) && Intrinsics.e(this.link, image.link);
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final LinkType getLink_type() {
        return this.link_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.link.hashCode() + ((this.link_type.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("link_type=" + this.link_type);
        com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Image{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LINK_TYPE_INVALID", "LINK_TYPE_CLOUDINARY", "LINK_TYPE_ID", "Unrecognized", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$LINK_TYPE_CLOUDINARY;", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$LINK_TYPE_ID;", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$LINK_TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$Unrecognized;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LinkType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LinkType> ADAPTER = new i(q.a(LinkType.class), Syntax.PROTO_3, LINK_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26669a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$LINK_TYPE_CLOUDINARY;", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LINK_TYPE_CLOUDINARY extends LinkType {

            @NotNull
            public static final LINK_TYPE_CLOUDINARY INSTANCE = new LINK_TYPE_CLOUDINARY();

            private LINK_TYPE_CLOUDINARY() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LINK_TYPE_CLOUDINARY);
            }

            public final int hashCode() {
                return 1904209362;
            }

            public final String toString() {
                return "LINK_TYPE_CLOUDINARY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$LINK_TYPE_ID;", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LINK_TYPE_ID extends LinkType {

            @NotNull
            public static final LINK_TYPE_ID INSTANCE = new LINK_TYPE_ID();

            private LINK_TYPE_ID() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LINK_TYPE_ID);
            }

            public final int hashCode() {
                return 1590375647;
            }

            public final String toString() {
                return "LINK_TYPE_ID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$LINK_TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LINK_TYPE_INVALID extends LinkType {

            @NotNull
            public static final LINK_TYPE_INVALID INSTANCE = new LINK_TYPE_INVALID();

            private LINK_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LINK_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1988693139;
            }

            public final String toString() {
                return "LINK_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType$Unrecognized;", "Lcom/swiggy/discountgateway/discountshared/v1/Image$LinkType;", "", "value", "<init>", "(I)V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LinkType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.discountgateway.discountshared.v1.Image.LinkType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27124a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LinkType(int i2) {
            this.f26669a = i2;
        }

        @NotNull
        public static final LinkType fromValue(int i2) {
            if (i2 == 0) {
                return LINK_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : LINK_TYPE_ID.INSTANCE;
            }
            return LINK_TYPE_CLOUDINARY.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27124a() {
            return this.f26669a;
        }

        public /* synthetic */ LinkType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Image() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Image(@NotNull LinkType linkType, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        linkType.getClass();
        str.getClass();
        byteString.getClass();
        this.link_type = linkType;
        this.link = str;
    }
}
