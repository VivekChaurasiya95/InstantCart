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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FaqUiMetaInfo;", "Lcom/squareup/wire/Message;", "", "", "text_color", "sub_text_color", "background_color", "divider_color", "icon_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "getSub_text_color", "getBackground_color", "getDivider_color", "getIcon_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FaqUiMetaInfo extends Message {

    @NotNull
    public static final ProtoAdapter<FaqUiMetaInfo> ADAPTER = new i7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FaqUiMetaInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FaqUiMetaInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/swiggy_one_faqs.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dividerColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String divider_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String icon_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sub_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text_color;

    public /* synthetic */ FaqUiMetaInfo(String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static FaqUiMetaInfo a(FaqUiMetaInfo faqUiMetaInfo, ByteString byteString) {
        String str = faqUiMetaInfo.text_color;
        String str2 = faqUiMetaInfo.sub_text_color;
        String str3 = faqUiMetaInfo.background_color;
        String str4 = faqUiMetaInfo.divider_color;
        String str5 = faqUiMetaInfo.icon_color;
        faqUiMetaInfo.getClass();
        return new FaqUiMetaInfo(str, str2, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FaqUiMetaInfo)) {
            return false;
        }
        FaqUiMetaInfo faqUiMetaInfo = (FaqUiMetaInfo) obj;
        return Intrinsics.e(unknownFields(), faqUiMetaInfo.unknownFields()) && Intrinsics.e(this.text_color, faqUiMetaInfo.text_color) && Intrinsics.e(this.sub_text_color, faqUiMetaInfo.sub_text_color) && Intrinsics.e(this.background_color, faqUiMetaInfo.background_color) && Intrinsics.e(this.divider_color, faqUiMetaInfo.divider_color) && Intrinsics.e(this.icon_color, faqUiMetaInfo.icon_color);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getDivider_color() {
        return this.divider_color;
    }

    @NotNull
    public final String getIcon_color() {
        return this.icon_color;
    }

    @NotNull
    public final String getSub_text_color() {
        return this.sub_text_color;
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
        int iHashCode = this.icon_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text_color), 37, this.sub_text_color), 37, this.background_color), 37, this.divider_color);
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
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("divider_color=", Internal.sanitize(this.divider_color), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_color=", Internal.sanitize(this.icon_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FaqUiMetaInfo{", "}", null, 56);
    }

    public FaqUiMetaInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public FaqUiMetaInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text_color = str;
        this.sub_text_color = str2;
        this.background_color = str3;
        this.divider_color = str4;
        this.icon_color = str5;
    }
}
