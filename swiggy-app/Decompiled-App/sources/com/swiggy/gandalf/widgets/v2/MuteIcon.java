package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MuteIcon;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Asset;", "icon_asset", "Lcom/swiggy/gandalf/widgets/v2/IconStyle;", "icon_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Asset;Lcom/swiggy/gandalf/widgets/v2/IconStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Asset;", "getIcon_asset", "()Lcom/swiggy/gandalf/widgets/v2/Asset;", "Lcom/swiggy/gandalf/widgets/v2/IconStyle;", "getIcon_style", "()Lcom/swiggy/gandalf/widgets/v2/IconStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MuteIcon extends Message {

    @NotNull
    public static final ProtoAdapter<MuteIcon> ADAPTER = new pf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MuteIcon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MuteIcon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/icon.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Asset#ADAPTER", jsonName = "iconAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Asset icon_asset;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IconStyle#ADAPTER", jsonName = "iconStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final IconStyle icon_style;

    public /* synthetic */ MuteIcon(Asset asset, IconStyle iconStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : asset, (i2 & 2) != 0 ? null : iconStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MuteIcon)) {
            return false;
        }
        MuteIcon muteIcon = (MuteIcon) obj;
        return Intrinsics.e(unknownFields(), muteIcon.unknownFields()) && Intrinsics.e(this.icon_asset, muteIcon.icon_asset) && Intrinsics.e(this.icon_style, muteIcon.icon_style);
    }

    public final Asset getIcon_asset() {
        return this.icon_asset;
    }

    public final IconStyle getIcon_style() {
        return this.icon_style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Asset asset = this.icon_asset;
        int iHashCode2 = (iHashCode + (asset != null ? asset.hashCode() : 0)) * 37;
        IconStyle iconStyle = this.icon_style;
        int iHashCode3 = iHashCode2 + (iconStyle != null ? iconStyle.hashCode() : 0);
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
        Asset asset = this.icon_asset;
        if (asset != null) {
            arrayList.add("icon_asset=" + asset);
        }
        IconStyle iconStyle = this.icon_style;
        if (iconStyle != null) {
            arrayList.add("icon_style=" + iconStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "MuteIcon{", "}", null, 56);
    }

    public MuteIcon() {
        this(null, null, null, 7, null);
    }

    public MuteIcon(Asset asset, IconStyle iconStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon_asset = asset;
        this.icon_style = iconStyle;
    }
}
