package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/im/v1/CreativeAsset;", "Lcom/squareup/wire/Message;", "", "", "asset_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "asset_media_type", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "lotte_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getAsset_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getAsset_media_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getLotte_style", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreativeAsset extends Message {

    @NotNull
    public static final ProtoAdapter<CreativeAsset> ADAPTER = new v(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CreativeAsset.class), "type.googleapis.com/swiggy.im.v1.CreativeAsset", Syntax.PROTO_3, null, "swiggy/im/v1/stacked_discovery_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String asset_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "assetMediaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final com.swiggy.gandalf.widgets.v2.CreativeType asset_media_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteStyle#ADAPTER", jsonName = "lotteStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final LotteInfoLayoutCard.LotteStyle lotte_style;

    public /* synthetic */ CreativeAsset(String str, com.swiggy.gandalf.widgets.v2.CreativeType creativeType, LotteInfoLayoutCard.LotteStyle lotteStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? com.swiggy.gandalf.widgets.v2.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 4) != 0 ? null : lotteStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CreativeAsset a(CreativeAsset creativeAsset, LotteInfoLayoutCard.LotteStyle lotteStyle, ByteString byteString) {
        String str = creativeAsset.asset_id;
        com.swiggy.gandalf.widgets.v2.CreativeType creativeType = creativeAsset.asset_media_type;
        creativeAsset.getClass();
        return new CreativeAsset(str, creativeType, lotteStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreativeAsset)) {
            return false;
        }
        CreativeAsset creativeAsset = (CreativeAsset) obj;
        return Intrinsics.e(unknownFields(), creativeAsset.unknownFields()) && Intrinsics.e(this.asset_id, creativeAsset.asset_id) && Intrinsics.e(this.asset_media_type, creativeAsset.asset_media_type) && Intrinsics.e(this.lotte_style, creativeAsset.lotte_style);
    }

    @NotNull
    public final String getAsset_id() {
        return this.asset_id;
    }

    @NotNull
    public final com.swiggy.gandalf.widgets.v2.CreativeType getAsset_media_type() {
        return this.asset_media_type;
    }

    public final LotteInfoLayoutCard.LotteStyle getLotte_style() {
        return this.lotte_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.asset_media_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.asset_id)) * 37;
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lotte_style;
        int iHashCode2 = iHashCode + (lotteStyle != null ? lotteStyle.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
        arrayList.add("asset_media_type=" + this.asset_media_type);
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lotte_style;
        if (lotteStyle != null) {
            arrayList.add("lotte_style=" + lotteStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "CreativeAsset{", "}", null, 56);
    }

    public CreativeAsset() {
        this(null, null, null, null, 15, null);
    }

    public CreativeAsset(@NotNull String str, @NotNull com.swiggy.gandalf.widgets.v2.CreativeType creativeType, LotteInfoLayoutCard.LotteStyle lotteStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.asset_id = str;
        this.asset_media_type = creativeType;
        this.lotte_style = lotteStyle;
    }
}
