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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;", "Lcom/squareup/wire/Message;", "", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreativeInfo extends Message {

    @NotNull
    public static final ProtoAdapter<CreativeInfo> ADAPTER = new x4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CreativeInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CreativeInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/creative_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.ItemStyle style;

    public /* synthetic */ CreativeInfo(String str, CreativeType creativeType, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CreativeInfo a(CreativeInfo creativeInfo, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
        String str = creativeInfo.creative_id;
        CreativeType creativeType = creativeInfo.creative_type;
        creativeInfo.getClass();
        return new CreativeInfo(str, creativeType, itemStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreativeInfo)) {
            return false;
        }
        CreativeInfo creativeInfo = (CreativeInfo) obj;
        return Intrinsics.e(unknownFields(), creativeInfo.unknownFields()) && Intrinsics.e(this.creative_id, creativeInfo.creative_id) && Intrinsics.e(this.creative_type, creativeInfo.creative_type) && Intrinsics.e(this.style, creativeInfo.style);
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    public final ImageInfoLayoutCard.ItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.creative_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.creative_id)) * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        int iHashCode2 = iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        arrayList.add("creative_type=" + this.creative_type);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CreativeInfo{", "}", null, 56);
    }

    public CreativeInfo() {
        this(null, null, null, null, 15, null);
    }

    public CreativeInfo(@NotNull String str, @NotNull CreativeType creativeType, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.creative_id = str;
        this.creative_type = creativeType;
        this.style = itemStyle;
    }
}
