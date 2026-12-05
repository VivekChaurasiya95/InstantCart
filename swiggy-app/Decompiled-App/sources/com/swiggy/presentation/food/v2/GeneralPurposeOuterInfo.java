package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/GeneralPurposeOuterInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "image_id", "font_color", "Lcom/swiggy/presentation/food/v2/GeneralPurposeInfo;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/GeneralPurposeInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getImage_id", "getFont_color", "Lcom/swiggy/presentation/food/v2/GeneralPurposeInfo;", "getCta", "()Lcom/swiggy/presentation/food/v2/GeneralPurposeInfo;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GeneralPurposeOuterInfo extends Message {

    @NotNull
    public static final ProtoAdapter<GeneralPurposeOuterInfo> ADAPTER = new u4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GeneralPurposeOuterInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.GeneralPurposeOuterInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GeneralPurposeInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final GeneralPurposeInfo cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fontColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ GeneralPurposeOuterInfo(String str, String str2, String str3, GeneralPurposeInfo generalPurposeInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : generalPurposeInfo, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static GeneralPurposeOuterInfo a(GeneralPurposeOuterInfo generalPurposeOuterInfo, GeneralPurposeInfo generalPurposeInfo, ByteString byteString) {
        String str = generalPurposeOuterInfo.text;
        String str2 = generalPurposeOuterInfo.image_id;
        String str3 = generalPurposeOuterInfo.font_color;
        generalPurposeOuterInfo.getClass();
        return new GeneralPurposeOuterInfo(str, str2, str3, generalPurposeInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeneralPurposeOuterInfo)) {
            return false;
        }
        GeneralPurposeOuterInfo generalPurposeOuterInfo = (GeneralPurposeOuterInfo) obj;
        return Intrinsics.e(unknownFields(), generalPurposeOuterInfo.unknownFields()) && Intrinsics.e(this.text, generalPurposeOuterInfo.text) && Intrinsics.e(this.image_id, generalPurposeOuterInfo.image_id) && Intrinsics.e(this.font_color, generalPurposeOuterInfo.font_color) && Intrinsics.e(this.cta, generalPurposeOuterInfo.cta);
    }

    public final GeneralPurposeInfo getCta() {
        return this.cta;
    }

    @NotNull
    public final String getFont_color() {
        return this.font_color;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.image_id), 37, this.font_color);
        GeneralPurposeInfo generalPurposeInfo = this.cta;
        int iHashCode = iB + (generalPurposeInfo != null ? generalPurposeInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("font_color=", Internal.sanitize(this.font_color), arrayList);
        GeneralPurposeInfo generalPurposeInfo = this.cta;
        if (generalPurposeInfo != null) {
            arrayList.add("cta=" + generalPurposeInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "GeneralPurposeOuterInfo{", "}", null, 56);
    }

    public GeneralPurposeOuterInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public GeneralPurposeOuterInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, GeneralPurposeInfo generalPurposeInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.image_id = str2;
        this.font_color = str3;
        this.cta = generalPurposeInfo;
    }
}
