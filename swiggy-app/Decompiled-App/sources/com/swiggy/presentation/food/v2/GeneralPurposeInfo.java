package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/GeneralPurposeInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "font_color", "link_type", "Lcom/swiggy/presentation/food/v2/GeneralPurposeInnerInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "link_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/GeneralPurposeInnerInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getFont_color", "getLink_type", "Lcom/swiggy/presentation/food/v2/GeneralPurposeInnerInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/GeneralPurposeInnerInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getLink_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GeneralPurposeInfo extends Message {

    @NotNull
    public static final ProtoAdapter<GeneralPurposeInfo> ADAPTER = new s4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GeneralPurposeInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.GeneralPurposeInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fontColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String font_color;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GeneralPurposeInnerInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final GeneralPurposeInnerInfo info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "linkCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta link_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "linkType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String link_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ GeneralPurposeInfo(String str, String str2, String str3, GeneralPurposeInnerInfo generalPurposeInnerInfo, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : generalPurposeInnerInfo, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static GeneralPurposeInfo a(GeneralPurposeInfo generalPurposeInfo, GeneralPurposeInnerInfo generalPurposeInnerInfo, Cta cta, ByteString byteString) {
        String str = generalPurposeInfo.text;
        String str2 = generalPurposeInfo.font_color;
        String str3 = generalPurposeInfo.link_type;
        generalPurposeInfo.getClass();
        return new GeneralPurposeInfo(str, str2, str3, generalPurposeInnerInfo, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeneralPurposeInfo)) {
            return false;
        }
        GeneralPurposeInfo generalPurposeInfo = (GeneralPurposeInfo) obj;
        return Intrinsics.e(unknownFields(), generalPurposeInfo.unknownFields()) && Intrinsics.e(this.text, generalPurposeInfo.text) && Intrinsics.e(this.font_color, generalPurposeInfo.font_color) && Intrinsics.e(this.link_type, generalPurposeInfo.link_type) && Intrinsics.e(this.info, generalPurposeInfo.info) && Intrinsics.e(this.link_cta, generalPurposeInfo.link_cta);
    }

    @NotNull
    public final String getFont_color() {
        return this.font_color;
    }

    public final GeneralPurposeInnerInfo getInfo() {
        return this.info;
    }

    public final Cta getLink_cta() {
        return this.link_cta;
    }

    @NotNull
    public final String getLink_type() {
        return this.link_type;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.font_color), 37, this.link_type);
        GeneralPurposeInnerInfo generalPurposeInnerInfo = this.info;
        int iHashCode = (iB + (generalPurposeInnerInfo != null ? generalPurposeInnerInfo.hashCode() : 0)) * 37;
        Cta cta = this.link_cta;
        int iHashCode2 = iHashCode + (cta != null ? cta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("font_color=", Internal.sanitize(this.font_color), arrayList);
        com.google.android.gms.internal.ads.a.v("link_type=", Internal.sanitize(this.link_type), arrayList);
        GeneralPurposeInnerInfo generalPurposeInnerInfo = this.info;
        if (generalPurposeInnerInfo != null) {
            arrayList.add("info=" + generalPurposeInnerInfo);
        }
        Cta cta = this.link_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("link_cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "GeneralPurposeInfo{", "}", null, 56);
    }

    public GeneralPurposeInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public GeneralPurposeInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, GeneralPurposeInnerInfo generalPurposeInnerInfo, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.font_color = str2;
        this.link_type = str3;
        this.info = generalPurposeInnerInfo;
        this.link_cta = cta;
    }
}
