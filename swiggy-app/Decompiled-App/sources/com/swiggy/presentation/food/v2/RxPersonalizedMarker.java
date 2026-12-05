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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/food/v2/RxPersonalizedMarker;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/presentation/food/v2/MarkerType;", "marker_type", "deeplink", "left_icon_id", "info_icon_id", "background_color", "lottie_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/MarkerType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/MarkerType;", "getMarker_type", "()Lcom/swiggy/presentation/food/v2/MarkerType;", "getDeeplink", "getLeft_icon_id", "getInfo_icon_id", "getBackground_color", "getLottie_url", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RxPersonalizedMarker extends Message {

    @NotNull
    public static final ProtoAdapter<RxPersonalizedMarker> ADAPTER = new wa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RxPersonalizedMarker.class), "type.googleapis.com/swiggy.presentation.food.v2.RxPersonalizedMarker", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/rx_personalized_marker.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 7)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
    @NotNull
    private final String deeplink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "infoIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 6)
    @NotNull
    private final String info_icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leftIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 5)
    @NotNull
    private final String left_icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 8)
    @NotNull
    private final String lottie_url;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MarkerType#ADAPTER", jsonName = "markerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final MarkerType marker_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ RxPersonalizedMarker(String str, MarkerType markerType, String str2, String str3, String str4, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? MarkerType.MARKER_TYPE_INVALID.INSTANCE : markerType, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static RxPersonalizedMarker a(RxPersonalizedMarker rxPersonalizedMarker, ByteString byteString) {
        String str = rxPersonalizedMarker.text;
        MarkerType markerType = rxPersonalizedMarker.marker_type;
        String str2 = rxPersonalizedMarker.deeplink;
        String str3 = rxPersonalizedMarker.left_icon_id;
        String str4 = rxPersonalizedMarker.info_icon_id;
        String str5 = rxPersonalizedMarker.background_color;
        String str6 = rxPersonalizedMarker.lottie_url;
        rxPersonalizedMarker.getClass();
        return new RxPersonalizedMarker(str, markerType, str2, str3, str4, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RxPersonalizedMarker)) {
            return false;
        }
        RxPersonalizedMarker rxPersonalizedMarker = (RxPersonalizedMarker) obj;
        return Intrinsics.e(unknownFields(), rxPersonalizedMarker.unknownFields()) && Intrinsics.e(this.text, rxPersonalizedMarker.text) && Intrinsics.e(this.marker_type, rxPersonalizedMarker.marker_type) && Intrinsics.e(this.deeplink, rxPersonalizedMarker.deeplink) && Intrinsics.e(this.left_icon_id, rxPersonalizedMarker.left_icon_id) && Intrinsics.e(this.info_icon_id, rxPersonalizedMarker.info_icon_id) && Intrinsics.e(this.background_color, rxPersonalizedMarker.background_color) && Intrinsics.e(this.lottie_url, rxPersonalizedMarker.lottie_url);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final String getInfo_icon_id() {
        return this.info_icon_id;
    }

    @NotNull
    public final String getLeft_icon_id() {
        return this.left_icon_id;
    }

    @NotNull
    public final String getLottie_url() {
        return this.lottie_url;
    }

    @NotNull
    public final MarkerType getMarker_type() {
        return this.marker_type;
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
        int iHashCode = this.lottie_url.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.marker_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text)) * 37, 37, this.deeplink), 37, this.left_icon_id), 37, this.info_icon_id), 37, this.background_color);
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
        arrayList.add("marker_type=" + this.marker_type);
        com.google.android.gms.internal.ads.a.v("deeplink=", Internal.sanitize(this.deeplink), arrayList);
        com.google.android.gms.internal.ads.a.v("left_icon_id=", Internal.sanitize(this.left_icon_id), arrayList);
        com.google.android.gms.internal.ads.a.v("info_icon_id=", Internal.sanitize(this.info_icon_id), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RxPersonalizedMarker{", "}", null, 56);
    }

    public RxPersonalizedMarker() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public RxPersonalizedMarker(@NotNull String str, @NotNull MarkerType markerType, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.marker_type = markerType;
        this.deeplink = str2;
        this.left_icon_id = str3;
        this.info_icon_id = str4;
        this.background_color = str5;
        this.lottie_url = str6;
    }
}
