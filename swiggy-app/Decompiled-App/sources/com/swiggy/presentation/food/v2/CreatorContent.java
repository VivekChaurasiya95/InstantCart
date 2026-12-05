package com.swiggy.presentation.food.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.CreativeType;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aBG\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/food/v2/CreatorContent;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/CreatorContent$ContentCreative;", "creative", "", "testimonial", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/presentation/food/v2/CreatorDetails;", "creator", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/CreatorContent$ContentCreative;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/CreatorDetails;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/CreatorContent$ContentCreative;", "getCreative", "()Lcom/swiggy/presentation/food/v2/CreatorContent$ContentCreative;", "Ljava/lang/String;", "getTestimonial", "()Ljava/lang/String;", "getTitle", "getSubtitle", "Lcom/swiggy/presentation/food/v2/CreatorDetails;", "getCreator", "()Lcom/swiggy/presentation/food/v2/CreatorDetails;", "ContentCreative", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreatorContent extends Message {

    @NotNull
    public static final ProtoAdapter<CreatorContent> ADAPTER = new o1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CreatorContent.class), "type.googleapis.com/swiggy.presentation.food.v2.CreatorContent", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreatorContent$ContentCreative#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ContentCreative creative;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreatorDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final CreatorDetails creator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String testimonial;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String title;

    public /* synthetic */ CreatorContent(ContentCreative contentCreative, String str, String str2, String str3, CreatorDetails creatorDetails, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : contentCreative, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : creatorDetails, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static CreatorContent a(CreatorContent creatorContent, ContentCreative contentCreative, CreatorDetails creatorDetails, ByteString byteString) {
        String str = creatorContent.testimonial;
        String str2 = creatorContent.title;
        String str3 = creatorContent.subtitle;
        creatorContent.getClass();
        return new CreatorContent(contentCreative, str, str2, str3, creatorDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreatorContent)) {
            return false;
        }
        CreatorContent creatorContent = (CreatorContent) obj;
        return Intrinsics.e(unknownFields(), creatorContent.unknownFields()) && Intrinsics.e(this.creative, creatorContent.creative) && Intrinsics.e(this.testimonial, creatorContent.testimonial) && Intrinsics.e(this.title, creatorContent.title) && Intrinsics.e(this.subtitle, creatorContent.subtitle) && Intrinsics.e(this.creator, creatorContent.creator);
    }

    public final ContentCreative getCreative() {
        return this.creative;
    }

    public final CreatorDetails getCreator() {
        return this.creator;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTestimonial() {
        return this.testimonial;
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
        int iHashCode = unknownFields().hashCode() * 37;
        ContentCreative contentCreative = this.creative;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (contentCreative != null ? contentCreative.hashCode() : 0)) * 37, 37, this.testimonial), 37, this.title), 37, this.subtitle);
        CreatorDetails creatorDetails = this.creator;
        int iHashCode2 = iB + (creatorDetails != null ? creatorDetails.hashCode() : 0);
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
        ContentCreative contentCreative = this.creative;
        if (contentCreative != null) {
            arrayList.add("creative=" + contentCreative);
        }
        com.google.android.gms.internal.ads.a.v("testimonial=", Internal.sanitize(this.testimonial), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        CreatorDetails creatorDetails = this.creator;
        if (creatorDetails != null) {
            arrayList.add("creator=" + creatorDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "CreatorContent{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/CreatorContent$ContentCreative;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "Lcom/squareup/wire/AnyMessage;", "card_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/CreativeType;Lcom/squareup/wire/AnyMessage;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "Lcom/squareup/wire/AnyMessage;", "getCard_info", "()Lcom/squareup/wire/AnyMessage;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ContentCreative extends Message {

        @NotNull
        public static final ProtoAdapter<ContentCreative> ADAPTER = new p1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContentCreative.class), "type.googleapis.com/swiggy.presentation.food.v2.CreatorContent.ContentCreative", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "cardInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final AnyMessage card_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final CreativeType creative_type;

        public /* synthetic */ ContentCreative(CreativeType creativeType, AnyMessage anyMessage, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 2) != 0 ? null : anyMessage, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static ContentCreative a(ContentCreative contentCreative, AnyMessage anyMessage, ByteString byteString) {
            CreativeType creativeType = contentCreative.creative_type;
            contentCreative.getClass();
            return new ContentCreative(creativeType, anyMessage, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ContentCreative)) {
                return false;
            }
            ContentCreative contentCreative = (ContentCreative) obj;
            return Intrinsics.e(unknownFields(), contentCreative.unknownFields()) && Intrinsics.e(this.creative_type, contentCreative.creative_type) && Intrinsics.e(this.card_info, contentCreative.card_info);
        }

        public final AnyMessage getCard_info() {
            return this.card_info;
        }

        @NotNull
        public final CreativeType getCreative_type() {
            return this.creative_type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.creative_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
            AnyMessage anyMessage = this.card_info;
            int iHashCode2 = iHashCode + (anyMessage != null ? anyMessage.hashCode() : 0);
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
            arrayList.add("creative_type=" + this.creative_type);
            AnyMessage anyMessage = this.card_info;
            if (anyMessage != null) {
                arrayList.add("card_info=" + anyMessage);
            }
            return CollectionsKt.b0(arrayList, ", ", "ContentCreative{", "}", null, 56);
        }

        public ContentCreative() {
            this(null, null, null, 7, null);
        }

        public ContentCreative(@NotNull CreativeType creativeType, AnyMessage anyMessage, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.creative_type = creativeType;
            this.card_info = anyMessage;
        }
    }

    public CreatorContent() {
        this(null, null, null, null, null, null, 63, null);
    }

    public CreatorContent(ContentCreative contentCreative, @NotNull String str, @NotNull String str2, @NotNull String str3, CreatorDetails creatorDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.creative = contentCreative;
        this.testimonial = str;
        this.title = str2;
        this.subtitle = str3;
        this.creator = creatorDetails;
    }
}
