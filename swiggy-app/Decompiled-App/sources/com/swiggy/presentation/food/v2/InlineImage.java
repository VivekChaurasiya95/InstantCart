package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/InlineImage;", "Lcom/squareup/wire/Message;", "", "", PaymentConstants.URL, "placeholder_text", "Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "image_position", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/InlineImagePosition;Lokio/ByteString;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getPlaceholder_text", "Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "getImage_position", "()Lcom/swiggy/presentation/food/v2/InlineImagePosition;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineImage extends Message {

    @NotNull
    public static final ProtoAdapter<InlineImage> ADAPTER = new n5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineImage.class), "type.googleapis.com/swiggy.presentation.food.v2.InlineImage", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offers_menu_progressbar_nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.InlineImagePosition#ADAPTER", jsonName = "imagePosition", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final InlineImagePosition image_position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "placeholderText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String placeholder_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String url;

    public /* synthetic */ InlineImage(String str, String str2, InlineImagePosition inlineImagePosition, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? InlineImagePosition.INLINE_IMAGE_POSITION_INVALID.INSTANCE : inlineImagePosition, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static InlineImage a(InlineImage inlineImage, ByteString byteString) {
        String str = inlineImage.url;
        String str2 = inlineImage.placeholder_text;
        InlineImagePosition inlineImagePosition = inlineImage.image_position;
        inlineImage.getClass();
        return new InlineImage(str, str2, inlineImagePosition, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineImage)) {
            return false;
        }
        InlineImage inlineImage = (InlineImage) obj;
        return Intrinsics.e(unknownFields(), inlineImage.unknownFields()) && Intrinsics.e(this.url, inlineImage.url) && Intrinsics.e(this.placeholder_text, inlineImage.placeholder_text) && Intrinsics.e(this.image_position, inlineImage.image_position);
    }

    @NotNull
    public final InlineImagePosition getImage_position() {
        return this.image_position;
    }

    @NotNull
    public final String getPlaceholder_text() {
        return this.placeholder_text;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.image_position.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.url), 37, this.placeholder_text);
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
        com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
        com.google.android.gms.internal.ads.a.v("placeholder_text=", Internal.sanitize(this.placeholder_text), arrayList);
        arrayList.add("image_position=" + this.image_position);
        return CollectionsKt.b0(arrayList, ", ", "InlineImage{", "}", null, 56);
    }

    public InlineImage() {
        this(null, null, null, null, 15, null);
    }

    public InlineImage(@NotNull String str, @NotNull String str2, @NotNull InlineImagePosition inlineImagePosition, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.url = str;
        this.placeholder_text = str2;
        this.image_position = inlineImagePosition;
    }
}
