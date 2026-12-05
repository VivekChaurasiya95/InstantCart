package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MxNFlipTextCardInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MxNFlipTextCardInfo$FlipTextCardInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MxNFlipTextCardInfo$FlipTextCardInfo;Lcom/swiggy/gandalf/widgets/v2/ItemStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MxNFlipTextCardInfo$FlipTextCardInfo;", "getInfo", "()Lcom/swiggy/gandalf/widgets/v2/MxNFlipTextCardInfo$FlipTextCardInfo;", "Lcom/swiggy/gandalf/widgets/v2/ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ItemStyle;", "FlipTextCardInfo", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MxNFlipTextCardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<MxNFlipTextCardInfo> ADAPTER = new qf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MxNFlipTextCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MxNFlipTextCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MxNFlipTextCardInfo$FlipTextCardInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final FlipTextCardInfo info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ItemStyle style;

    public /* synthetic */ MxNFlipTextCardInfo(FlipTextCardInfo flipTextCardInfo, ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : flipTextCardInfo, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MxNFlipTextCardInfo)) {
            return false;
        }
        MxNFlipTextCardInfo mxNFlipTextCardInfo = (MxNFlipTextCardInfo) obj;
        return Intrinsics.e(unknownFields(), mxNFlipTextCardInfo.unknownFields()) && Intrinsics.e(this.info, mxNFlipTextCardInfo.info) && Intrinsics.e(this.style, mxNFlipTextCardInfo.style);
    }

    public final FlipTextCardInfo getInfo() {
        return this.info;
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        FlipTextCardInfo flipTextCardInfo = this.info;
        int iHashCode2 = (iHashCode + (flipTextCardInfo != null ? flipTextCardInfo.hashCode() : 0)) * 37;
        ItemStyle itemStyle = this.style;
        int iHashCode3 = iHashCode2 + (itemStyle != null ? itemStyle.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        FlipTextCardInfo flipTextCardInfo = this.info;
        if (flipTextCardInfo != null) {
            arrayList.add("info=" + flipTextCardInfo);
        }
        ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            arrayList.add("style=" + itemStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "MxNFlipTextCardInfo{", "}", null, 56);
    }

    public MxNFlipTextCardInfo() {
        this(null, null, null, 7, null);
    }

    public MxNFlipTextCardInfo(FlipTextCardInfo flipTextCardInfo, ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = flipTextCardInfo;
        this.style = itemStyle;
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B{\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b!\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\"\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MxNFlipTextCardInfo$FlipTextCardInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "logo_lottie", "", "logo_image", "bg_image", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "banner_id", "secondary_logo_lottie", "secondary_logo_image", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "text_alignment", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "getLogo_lottie", "()Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "Ljava/lang/String;", "getLogo_image", "()Ljava/lang/String;", "getBg_image", "getText", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBanner_id", "getSecondary_logo_lottie", "getSecondary_logo_image", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "getText_alignment", "()Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FlipTextCardInfo extends Message {

        @NotNull
        public static final ProtoAdapter<FlipTextCardInfo> ADAPTER = new rf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FlipTextCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MxNFlipTextCardInfo.FlipTextCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String banner_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String bg_image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String logo_image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteCardInfo#ADAPTER", jsonName = "logoLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final LotteCardInfo logo_lottie;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryLogoImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String secondary_logo_image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteCardInfo#ADAPTER", jsonName = "secondaryLogoLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final LotteCardInfo secondary_logo_lottie;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$Alignment#ADAPTER", jsonName = "textAlignment", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final Label.Alignment text_alignment;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String text_color;

        public /* synthetic */ FlipTextCardInfo(LotteCardInfo lotteCardInfo, String str, String str2, String str3, String str4, Cta cta, String str5, LotteCardInfo lotteCardInfo2, String str6, Label.Alignment alignment, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : lotteCardInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? null : lotteCardInfo2, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? Label.Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
        }

        public static FlipTextCardInfo a(FlipTextCardInfo flipTextCardInfo, LotteCardInfo lotteCardInfo, Cta cta, LotteCardInfo lotteCardInfo2, ByteString byteString) {
            String str = flipTextCardInfo.logo_image;
            String str2 = flipTextCardInfo.bg_image;
            String str3 = flipTextCardInfo.text;
            String str4 = flipTextCardInfo.text_color;
            String str5 = flipTextCardInfo.banner_id;
            String str6 = flipTextCardInfo.secondary_logo_image;
            Label.Alignment alignment = flipTextCardInfo.text_alignment;
            flipTextCardInfo.getClass();
            return new FlipTextCardInfo(lotteCardInfo, str, str2, str3, str4, cta, str5, lotteCardInfo2, str6, alignment, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FlipTextCardInfo)) {
                return false;
            }
            FlipTextCardInfo flipTextCardInfo = (FlipTextCardInfo) obj;
            return Intrinsics.e(unknownFields(), flipTextCardInfo.unknownFields()) && Intrinsics.e(this.logo_lottie, flipTextCardInfo.logo_lottie) && Intrinsics.e(this.logo_image, flipTextCardInfo.logo_image) && Intrinsics.e(this.bg_image, flipTextCardInfo.bg_image) && Intrinsics.e(this.text, flipTextCardInfo.text) && Intrinsics.e(this.text_color, flipTextCardInfo.text_color) && Intrinsics.e(this.cta, flipTextCardInfo.cta) && Intrinsics.e(this.banner_id, flipTextCardInfo.banner_id) && Intrinsics.e(this.secondary_logo_lottie, flipTextCardInfo.secondary_logo_lottie) && Intrinsics.e(this.secondary_logo_image, flipTextCardInfo.secondary_logo_image) && Intrinsics.e(this.text_alignment, flipTextCardInfo.text_alignment);
        }

        @NotNull
        public final String getBanner_id() {
            return this.banner_id;
        }

        @NotNull
        public final String getBg_image() {
            return this.bg_image;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getLogo_image() {
            return this.logo_image;
        }

        public final LotteCardInfo getLogo_lottie() {
            return this.logo_lottie;
        }

        @NotNull
        public final String getSecondary_logo_image() {
            return this.secondary_logo_image;
        }

        public final LotteCardInfo getSecondary_logo_lottie() {
            return this.secondary_logo_lottie;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final Label.Alignment getText_alignment() {
            return this.text_alignment;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            LotteCardInfo lotteCardInfo = this.logo_lottie;
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37, 37, this.logo_image), 37, this.bg_image), 37, this.text), 37, this.text_color);
            Cta cta = this.cta;
            int iB2 = defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.banner_id);
            LotteCardInfo lotteCardInfo2 = this.secondary_logo_lottie;
            int iHashCode2 = this.text_alignment.hashCode() + defpackage.w.b((iB2 + (lotteCardInfo2 != null ? lotteCardInfo2.hashCode() : 0)) * 37, 37, this.secondary_logo_image);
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
            LotteCardInfo lotteCardInfo = this.logo_lottie;
            if (lotteCardInfo != null) {
                arrayList.add("logo_lottie=" + lotteCardInfo);
            }
            com.google.android.gms.internal.ads.a.v("logo_image=", Internal.sanitize(this.logo_image), arrayList);
            com.google.android.gms.internal.ads.a.v("bg_image=", Internal.sanitize(this.bg_image), arrayList);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
            LotteCardInfo lotteCardInfo2 = this.secondary_logo_lottie;
            if (lotteCardInfo2 != null) {
                arrayList.add("secondary_logo_lottie=" + lotteCardInfo2);
            }
            com.google.android.gms.internal.ads.a.v("secondary_logo_image=", Internal.sanitize(this.secondary_logo_image), arrayList);
            arrayList.add("text_alignment=" + this.text_alignment);
            return CollectionsKt.b0(arrayList, ", ", "FlipTextCardInfo{", "}", null, 56);
        }

        public FlipTextCardInfo() {
            this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }

        public FlipTextCardInfo(LotteCardInfo lotteCardInfo, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Cta cta, @NotNull String str5, LotteCardInfo lotteCardInfo2, @NotNull String str6, @NotNull Label.Alignment alignment, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.logo_lottie = lotteCardInfo;
            this.logo_image = str;
            this.bg_image = str2;
            this.text = str3;
            this.text_color = str4;
            this.cta = cta;
            this.banner_id = str5;
            this.secondary_logo_lottie = lotteCardInfo2;
            this.secondary_logo_image = str6;
            this.text_alignment = alignment;
        }
    }
}
