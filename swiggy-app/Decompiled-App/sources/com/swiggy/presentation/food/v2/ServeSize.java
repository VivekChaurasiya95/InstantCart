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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/ServeSize;", "Lcom/squareup/wire/Message;", "", "", "variant_id", "variant_group_id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_style", "text_color", "background_color", "tail_image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getVariant_id", "()Ljava/lang/String;", "getVariant_group_id", "getText", "getText_style", "getText_color", "getBackground_color", "getTail_image_id", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ServeSize extends Message {

    @NotNull
    public static final ProtoAdapter<ServeSize> ADAPTER = new za(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ServeSize.class), "type.googleapis.com/swiggy.presentation.food.v2.ServeSize", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tailImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String tail_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "variantGroupId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String variant_group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "variantId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String variant_id;

    public /* synthetic */ ServeSize(String str, String str2, String str3, String str4, String str5, String str6, String str7, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static ServeSize a(ServeSize serveSize, ByteString byteString) {
        String str = serveSize.variant_id;
        String str2 = serveSize.variant_group_id;
        String str3 = serveSize.text;
        String str4 = serveSize.text_style;
        String str5 = serveSize.text_color;
        String str6 = serveSize.background_color;
        String str7 = serveSize.tail_image_id;
        serveSize.getClass();
        return new ServeSize(str, str2, str3, str4, str5, str6, str7, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServeSize)) {
            return false;
        }
        ServeSize serveSize = (ServeSize) obj;
        return Intrinsics.e(unknownFields(), serveSize.unknownFields()) && Intrinsics.e(this.variant_id, serveSize.variant_id) && Intrinsics.e(this.variant_group_id, serveSize.variant_group_id) && Intrinsics.e(this.text, serveSize.text) && Intrinsics.e(this.text_style, serveSize.text_style) && Intrinsics.e(this.text_color, serveSize.text_color) && Intrinsics.e(this.background_color, serveSize.background_color) && Intrinsics.e(this.tail_image_id, serveSize.tail_image_id);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getTail_image_id() {
        return this.tail_image_id;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final String getText_style() {
        return this.text_style;
    }

    @NotNull
    public final String getVariant_group_id() {
        return this.variant_group_id;
    }

    @NotNull
    public final String getVariant_id() {
        return this.variant_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.tail_image_id.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.variant_id), 37, this.variant_group_id), 37, this.text), 37, this.text_style), 37, this.text_color), 37, this.background_color);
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
        com.google.android.gms.internal.ads.a.v("variant_id=", Internal.sanitize(this.variant_id), arrayList);
        com.google.android.gms.internal.ads.a.v("variant_group_id=", Internal.sanitize(this.variant_group_id), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("text_style=", Internal.sanitize(this.text_style), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("tail_image_id=", Internal.sanitize(this.tail_image_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ServeSize{", "}", null, 56);
    }

    public ServeSize() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public ServeSize(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.variant_id = str;
        this.variant_group_id = str2;
        this.text = str3;
        this.text_style = str4;
        this.text_color = str5;
        this.background_color = str6;
        this.tail_image_id = str7;
    }
}
