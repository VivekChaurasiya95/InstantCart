package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LottieConfig;", "Lcom/squareup/wire/Message;", "", "", PaymentConstants.URL, "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "lottie_style", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;", "dynamic_text", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "view_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ViewConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getLottie_style", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "getView_config", "()Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "Ljava/util/List;", "getDynamic_text", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LottieConfig extends Message {

    @NotNull
    public static final ProtoAdapter<LottieConfig> ADAPTER = new wd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LottieConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LottieConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfo#ADAPTER", jsonName = "dynamicText", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<DynamicInfo> dynamic_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteStyle#ADAPTER", jsonName = "lottieStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LotteInfoLayoutCard.LotteStyle lottie_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ViewConfig#ADAPTER", jsonName = "viewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ViewConfig view_config;

    public LottieConfig(String str, LotteInfoLayoutCard.LotteStyle lotteStyle, List list, ViewConfig viewConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : lotteStyle, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : viewConfig, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static LottieConfig a(LottieConfig lottieConfig, LotteInfoLayoutCard.LotteStyle lotteStyle, List list, ViewConfig viewConfig, ByteString byteString) {
        String str = lottieConfig.url;
        lottieConfig.getClass();
        return new LottieConfig(str, lotteStyle, list, viewConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LottieConfig)) {
            return false;
        }
        LottieConfig lottieConfig = (LottieConfig) obj;
        return Intrinsics.e(unknownFields(), lottieConfig.unknownFields()) && Intrinsics.e(this.url, lottieConfig.url) && Intrinsics.e(this.lottie_style, lottieConfig.lottie_style) && Intrinsics.e(this.dynamic_text, lottieConfig.dynamic_text) && Intrinsics.e(this.view_config, lottieConfig.view_config);
    }

    @NotNull
    public final List<DynamicInfo> getDynamic_text() {
        return this.dynamic_text;
    }

    public final LotteInfoLayoutCard.LotteStyle getLottie_style() {
        return this.lottie_style;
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
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.url);
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lottie_style;
        int iD = androidx.camera.camera2.internal.l.d((iB + (lotteStyle != null ? lotteStyle.hashCode() : 0)) * 37, 37, this.dynamic_text);
        ViewConfig viewConfig = this.view_config;
        int iHashCode = iD + (viewConfig != null ? viewConfig.hashCode() : 0);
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
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lottie_style;
        if (lotteStyle != null) {
            arrayList.add("lottie_style=" + lotteStyle);
        }
        if (!this.dynamic_text.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_text=", arrayList, this.dynamic_text);
        }
        ViewConfig viewConfig = this.view_config;
        if (viewConfig != null) {
            arrayList.add("view_config=" + viewConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "LottieConfig{", "}", null, 56);
    }

    public LottieConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public LottieConfig(@NotNull String str, LotteInfoLayoutCard.LotteStyle lotteStyle, @NotNull List<DynamicInfo> list, ViewConfig viewConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.url = str;
        this.lottie_style = lotteStyle;
        this.view_config = viewConfig;
        this.dynamic_text = Internal.immutableCopyOf("dynamic_text", list);
    }
}
