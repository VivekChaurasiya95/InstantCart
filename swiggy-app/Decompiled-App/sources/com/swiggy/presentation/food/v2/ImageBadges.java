package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageBadges;", "Lcom/squareup/wire/Message;", "", "", "name", "image_id", "Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;", "size", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;Lcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getImage_id", "Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;", "getSize", "()Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "RelativeSize", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageBadges extends Message {

    @NotNull
    public static final ProtoAdapter<ImageBadges> ADAPTER = new g5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageBadges.class), "type.googleapis.com/swiggy.presentation.food.v2.ImageBadges", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Padding padding;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageBadges$RelativeSize#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final RelativeSize size;

    public /* synthetic */ ImageBadges(String str, String str2, RelativeSize relativeSize, Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : relativeSize, (i2 & 8) != 0 ? null : padding, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ImageBadges a(ImageBadges imageBadges, RelativeSize relativeSize, Padding padding, ByteString byteString) {
        String str = imageBadges.name;
        String str2 = imageBadges.image_id;
        imageBadges.getClass();
        return new ImageBadges(str, str2, relativeSize, padding, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageBadges)) {
            return false;
        }
        ImageBadges imageBadges = (ImageBadges) obj;
        return Intrinsics.e(unknownFields(), imageBadges.unknownFields()) && Intrinsics.e(this.name, imageBadges.name) && Intrinsics.e(this.image_id, imageBadges.image_id) && Intrinsics.e(this.size, imageBadges.size) && Intrinsics.e(this.padding, imageBadges.padding);
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final RelativeSize getSize() {
        return this.size;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.image_id);
        RelativeSize relativeSize = this.size;
        int iHashCode = (iB + (relativeSize != null ? relativeSize.hashCode() : 0)) * 37;
        Padding padding = this.padding;
        int iHashCode2 = iHashCode + (padding != null ? padding.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        RelativeSize relativeSize = this.size;
        if (relativeSize != null) {
            arrayList.add("size=" + relativeSize);
        }
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ImageBadges{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/ImageBadges$RelativeSize;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(FFLokio/ByteString;)V", "F", "getWidth", "()F", "getHeight", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RelativeSize extends Message {

        @NotNull
        public static final ProtoAdapter<RelativeSize> ADAPTER = new h5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RelativeSize.class), "type.googleapis.com/swiggy.presentation.food.v2.ImageBadges.RelativeSize", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float height;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final float width;

        public /* synthetic */ RelativeSize(float f2, float f3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static RelativeSize a(RelativeSize relativeSize, ByteString byteString) {
            float f2 = relativeSize.width;
            float f3 = relativeSize.height;
            relativeSize.getClass();
            return new RelativeSize(f2, f3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RelativeSize)) {
                return false;
            }
            RelativeSize relativeSize = (RelativeSize) obj;
            return Intrinsics.e(unknownFields(), relativeSize.unknownFields()) && this.width == relativeSize.width && this.height == relativeSize.height;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Float.hashCode(this.height) + androidx.appcompat.widget.a1.c(this.width, unknownFields().hashCode() * 37, 37);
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
            com.google.android.gms.internal.ads.a.p("width=", this.width, arrayList);
            com.google.android.gms.internal.ads.a.p("height=", this.height, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "RelativeSize{", "}", null, 56);
        }

        public RelativeSize() {
            this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null);
        }

        public RelativeSize(float f2, float f3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = f2;
            this.height = f3;
        }
    }

    public ImageBadges() {
        this(null, null, null, null, null, 31, null);
    }

    public ImageBadges(@NotNull String str, @NotNull String str2, RelativeSize relativeSize, Padding padding, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.image_id = str2;
        this.size = relativeSize;
        this.padding = padding;
    }
}
