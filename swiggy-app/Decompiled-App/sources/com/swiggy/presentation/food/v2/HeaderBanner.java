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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderBanner;", "Lcom/squareup/wire/Message;", "", "", "image_id", PaymentConstants.URL, "", "aspect_ratio", "", "aspect_ratio_float", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;IFLokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "getUrl", "I", "getAspect_ratio", "()I", "getAspect_ratio$annotations", "()V", "F", "getAspect_ratio_float", "()F", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeaderBanner extends Message {

    @NotNull
    public static final ProtoAdapter<HeaderBanner> ADAPTER = new b5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderBanner.class), "type.googleapis.com/swiggy.presentation.food.v2.HeaderBanner", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatioFloat", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final float aspect_ratio_float;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String url;

    public /* synthetic */ HeaderBanner(String str, String str2, int i2, float f2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static HeaderBanner a(HeaderBanner headerBanner, ByteString byteString) {
        String str = headerBanner.image_id;
        String str2 = headerBanner.url;
        int i2 = headerBanner.aspect_ratio;
        float f2 = headerBanner.aspect_ratio_float;
        headerBanner.getClass();
        return new HeaderBanner(str, str2, i2, f2, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAspect_ratio$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderBanner)) {
            return false;
        }
        HeaderBanner headerBanner = (HeaderBanner) obj;
        return Intrinsics.e(unknownFields(), headerBanner.unknownFields()) && Intrinsics.e(this.image_id, headerBanner.image_id) && Intrinsics.e(this.url, headerBanner.url) && this.aspect_ratio == headerBanner.aspect_ratio && this.aspect_ratio_float == headerBanner.aspect_ratio_float;
    }

    public final int getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final float getAspect_ratio_float() {
        return this.aspect_ratio_float;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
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
        int iHashCode = Float.hashCode(this.aspect_ratio_float) + androidx.camera.camera2.internal.l.b(this.aspect_ratio, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id), 37, this.url), 37);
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
        com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
        com.appsflyer.internal.k.q(this.aspect_ratio, "aspect_ratio=", arrayList);
        com.google.android.gms.internal.ads.a.p("aspect_ratio_float=", this.aspect_ratio_float, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "HeaderBanner{", "}", null, 56);
    }

    public HeaderBanner() {
        this(null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
    }

    public HeaderBanner(@NotNull String str, @NotNull String str2, int i2, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image_id = str;
        this.url = str2;
        this.aspect_ratio = i2;
        this.aspect_ratio_float = f2;
    }
}
