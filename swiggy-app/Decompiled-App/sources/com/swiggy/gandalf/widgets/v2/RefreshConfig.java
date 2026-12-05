package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;", "Lcom/squareup/wire/Message;", "", "", "lottie_url", "endpoint", "placeholder_key", "image_url", "Lcom/swiggy/gandalf/widgets/v2/ProgressBarConfig;", "progress_bar_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ProgressBarConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getLottie_url", "()Ljava/lang/String;", "getEndpoint", "getPlaceholder_key", "getImage_url", "Lcom/swiggy/gandalf/widgets/v2/ProgressBarConfig;", "getProgress_bar_config", "()Lcom/swiggy/gandalf/widgets/v2/ProgressBarConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RefreshConfig extends Message {

    @NotNull
    public static final ProtoAdapter<RefreshConfig> ADAPTER = new qj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RefreshConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RefreshConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_data.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String endpoint;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String image_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String lottie_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "placeholderKey", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String placeholder_key;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ProgressBarConfig#ADAPTER", jsonName = "progressBarConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ProgressBarConfig progress_bar_config;

    public /* synthetic */ RefreshConfig(String str, String str2, String str3, String str4, ProgressBarConfig progressBarConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : progressBarConfig, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static RefreshConfig a(RefreshConfig refreshConfig, ProgressBarConfig progressBarConfig, ByteString byteString) {
        String str = refreshConfig.lottie_url;
        String str2 = refreshConfig.endpoint;
        String str3 = refreshConfig.placeholder_key;
        String str4 = refreshConfig.image_url;
        refreshConfig.getClass();
        return new RefreshConfig(str, str2, str3, str4, progressBarConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RefreshConfig)) {
            return false;
        }
        RefreshConfig refreshConfig = (RefreshConfig) obj;
        return Intrinsics.e(unknownFields(), refreshConfig.unknownFields()) && Intrinsics.e(this.lottie_url, refreshConfig.lottie_url) && Intrinsics.e(this.endpoint, refreshConfig.endpoint) && Intrinsics.e(this.placeholder_key, refreshConfig.placeholder_key) && Intrinsics.e(this.image_url, refreshConfig.image_url) && Intrinsics.e(this.progress_bar_config, refreshConfig.progress_bar_config);
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final String getImage_url() {
        return this.image_url;
    }

    @NotNull
    public final String getLottie_url() {
        return this.lottie_url;
    }

    @NotNull
    public final String getPlaceholder_key() {
        return this.placeholder_key;
    }

    public final ProgressBarConfig getProgress_bar_config() {
        return this.progress_bar_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.lottie_url), 37, this.endpoint), 37, this.placeholder_key), 37, this.image_url);
        ProgressBarConfig progressBarConfig = this.progress_bar_config;
        int iHashCode = iB + (progressBarConfig != null ? progressBarConfig.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
        com.google.android.gms.internal.ads.a.v("endpoint=", Internal.sanitize(this.endpoint), arrayList);
        com.google.android.gms.internal.ads.a.v("placeholder_key=", Internal.sanitize(this.placeholder_key), arrayList);
        com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
        ProgressBarConfig progressBarConfig = this.progress_bar_config;
        if (progressBarConfig != null) {
            arrayList.add("progress_bar_config=" + progressBarConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "RefreshConfig{", "}", null, 56);
    }

    public RefreshConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public RefreshConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, ProgressBarConfig progressBarConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.lottie_url = str;
        this.endpoint = str2;
        this.placeholder_key = str3;
        this.image_url = str4;
        this.progress_bar_config = progressBarConfig;
    }
}
