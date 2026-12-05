package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ImageConfig;", "Lcom/squareup/wire/Message;", "", "", PaymentConstants.URL, "", "image_meta_info", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "view_config", "tint_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/ViewConfig;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "getView_config", "()Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "getTint_color", "Ljava/util/Map;", "getImage_meta_info", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageConfig extends Message {

    @NotNull
    public static final ProtoAdapter<ImageConfig> ADAPTER = new ua(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ImageConfig.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageMetaInfo", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, String> image_meta_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tintColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String tint_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ViewConfig#ADAPTER", jsonName = "viewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ViewConfig view_config;

    public /* synthetic */ ImageConfig(String str, Map map, ViewConfig viewConfig, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? kotlin.collections.p0.c() : map, (i2 & 4) != 0 ? null : viewConfig, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ImageConfig a(ImageConfig imageConfig, ViewConfig viewConfig, ByteString byteString) {
        String str = imageConfig.url;
        Map<String, String> map = imageConfig.image_meta_info;
        String str2 = imageConfig.tint_color;
        imageConfig.getClass();
        return new ImageConfig(str, map, viewConfig, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageConfig)) {
            return false;
        }
        ImageConfig imageConfig = (ImageConfig) obj;
        return Intrinsics.e(unknownFields(), imageConfig.unknownFields()) && Intrinsics.e(this.url, imageConfig.url) && Intrinsics.e(this.image_meta_info, imageConfig.image_meta_info) && Intrinsics.e(this.view_config, imageConfig.view_config) && Intrinsics.e(this.tint_color, imageConfig.tint_color);
    }

    @NotNull
    public final Map<String, String> getImage_meta_info() {
        return this.image_meta_info;
    }

    @NotNull
    public final String getTint_color() {
        return this.tint_color;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final ViewConfig getView_config() {
        return this.view_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.activity.a.d(this.image_meta_info, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.url), 37);
        ViewConfig viewConfig = this.view_config;
        int iHashCode = this.tint_color.hashCode() + ((iD + (viewConfig != null ? viewConfig.hashCode() : 0)) * 37);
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
        if (!this.image_meta_info.isEmpty()) {
            com.swiggy.assure.v1.x0.A("image_meta_info=", this.image_meta_info, arrayList);
        }
        ViewConfig viewConfig = this.view_config;
        if (viewConfig != null) {
            arrayList.add("view_config=" + viewConfig);
        }
        com.google.android.gms.internal.ads.a.v("tint_color=", Internal.sanitize(this.tint_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ImageConfig{", "}", null, 56);
    }

    public ImageConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public ImageConfig(@NotNull String str, @NotNull Map<String, String> map, ViewConfig viewConfig, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.url = str;
        this.view_config = viewConfig;
        this.tint_color = str2;
        this.image_meta_info = Internal.immutableCopyOf("image_meta_info", map);
    }
}
