package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageViewToggle;", "Lcom/squareup/wire/Message;", "", "", "is_selected", "Lcom/swiggy/presentation/food/v2/ImageView;", "image_view", "", "display_text", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLcom/swiggy/presentation/food/v2/ImageView;Ljava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "Lcom/swiggy/presentation/food/v2/ImageView;", "getImage_view", "()Lcom/swiggy/presentation/food/v2/ImageView;", "Ljava/lang/String;", "getDisplay_text", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageViewToggle extends Message {

    @NotNull
    public static final ProtoAdapter<ImageViewToggle> ADAPTER = new l5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageViewToggle.class), "type.googleapis.com/swiggy.presentation.food.v2.ImageViewToggle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String display_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageView#ADAPTER", jsonName = "imageView", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final ImageView image_view;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_selected;

    public /* synthetic */ ImageViewToggle(boolean z, ImageView imageView, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? ImageView.IMAGE_VIEW_INVALID.INSTANCE : imageView, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ImageViewToggle a(ImageViewToggle imageViewToggle, ByteString byteString) {
        boolean z = imageViewToggle.is_selected;
        ImageView imageView = imageViewToggle.image_view;
        String str = imageViewToggle.display_text;
        imageViewToggle.getClass();
        return new ImageViewToggle(z, imageView, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageViewToggle)) {
            return false;
        }
        ImageViewToggle imageViewToggle = (ImageViewToggle) obj;
        return Intrinsics.e(unknownFields(), imageViewToggle.unknownFields()) && this.is_selected == imageViewToggle.is_selected && Intrinsics.e(this.image_view, imageViewToggle.image_view) && Intrinsics.e(this.display_text, imageViewToggle.display_text);
    }

    @NotNull
    public final String getDisplay_text() {
        return this.display_text;
    }

    @NotNull
    public final ImageView getImage_view() {
        return this.image_view;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.display_text.hashCode() + ((this.image_view.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_selected)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_selected, reason: from getter */
    public final boolean getIs_selected() {
        return this.is_selected;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_selected=", arrayList, this.is_selected);
        arrayList.add("image_view=" + this.image_view);
        com.google.android.gms.internal.ads.a.v("display_text=", Internal.sanitize(this.display_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ImageViewToggle{", "}", null, 56);
    }

    public ImageViewToggle() {
        this(false, null, null, null, 15, null);
    }

    public ImageViewToggle(boolean z, @NotNull ImageView imageView, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_selected = z;
        this.image_view = imageView;
        this.display_text = str;
    }
}
