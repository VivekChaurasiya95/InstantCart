package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/TimingsInfo;", "Lcom/squareup/wire/Message;", "", "", "status", "message", "Lcom/swiggy/presentation/food/v2/InfoList;", "outlet_timing", "Lcom/swiggy/presentation/food/v2/StyleInfo;", "style_info", EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/InfoList;Lcom/swiggy/presentation/food/v2/StyleInfo;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "getMessage", "Lcom/swiggy/presentation/food/v2/InfoList;", "getOutlet_timing", "()Lcom/swiggy/presentation/food/v2/InfoList;", "Lcom/swiggy/presentation/food/v2/StyleInfo;", "getStyle_info", "()Lcom/swiggy/presentation/food/v2/StyleInfo;", "getTitle", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimingsInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TimingsInfo> ADAPTER = new cd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TimingsInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.TimingsInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.InfoList#ADAPTER", jsonName = "outletTiming", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final InfoList outlet_timing;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String status;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StyleInfo#ADAPTER", jsonName = "styleInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StyleInfo style_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String title;

    public /* synthetic */ TimingsInfo(String str, String str2, InfoList infoList, StyleInfo styleInfo, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : infoList, (i2 & 8) != 0 ? null : styleInfo, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimingsInfo a(TimingsInfo timingsInfo, InfoList infoList, StyleInfo styleInfo, ByteString byteString) {
        String str = timingsInfo.status;
        String str2 = timingsInfo.message;
        String str3 = timingsInfo.title;
        timingsInfo.getClass();
        return new TimingsInfo(str, str2, infoList, styleInfo, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimingsInfo)) {
            return false;
        }
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        return Intrinsics.e(unknownFields(), timingsInfo.unknownFields()) && Intrinsics.e(this.status, timingsInfo.status) && Intrinsics.e(this.message, timingsInfo.message) && Intrinsics.e(this.outlet_timing, timingsInfo.outlet_timing) && Intrinsics.e(this.style_info, timingsInfo.style_info) && Intrinsics.e(this.title, timingsInfo.title);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final InfoList getOutlet_timing() {
        return this.outlet_timing;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final StyleInfo getStyle_info() {
        return this.style_info;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status), 37, this.message);
        InfoList infoList = this.outlet_timing;
        int iHashCode = (iB + (infoList != null ? infoList.hashCode() : 0)) * 37;
        StyleInfo styleInfo = this.style_info;
        int iHashCode2 = this.title.hashCode() + ((iHashCode + (styleInfo != null ? styleInfo.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("status=", Internal.sanitize(this.status), arrayList);
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        InfoList infoList = this.outlet_timing;
        if (infoList != null) {
            arrayList.add("outlet_timing=" + infoList);
        }
        StyleInfo styleInfo = this.style_info;
        if (styleInfo != null) {
            arrayList.add("style_info=" + styleInfo);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TimingsInfo{", "}", null, 56);
    }

    public TimingsInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public TimingsInfo(@NotNull String str, @NotNull String str2, InfoList infoList, StyleInfo styleInfo, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = str;
        this.message = str2;
        this.outlet_timing = infoList;
        this.style_info = styleInfo;
        this.title = str3;
    }
}
