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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AssetColorAttributes;", "Lcom/squareup/wire/Message;", "", "", "selected_asset_title_color", "unselected_asset_title_color", "unselected_bar_color", "selected_asset_background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSelected_asset_title_color", "()Ljava/lang/String;", "getUnselected_asset_title_color", "getUnselected_bar_color", "getSelected_asset_background_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AssetColorAttributes extends Message {

    @NotNull
    public static final ProtoAdapter<AssetColorAttributes> ADAPTER = new e0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AssetColorAttributes.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AssetColorAttributes", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/pathway.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedAssetBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String selected_asset_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedAssetTitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String selected_asset_title_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedAssetTitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String unselected_asset_title_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBarColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String unselected_bar_color;

    public /* synthetic */ AssetColorAttributes(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static AssetColorAttributes a(AssetColorAttributes assetColorAttributes, ByteString byteString) {
        String str = assetColorAttributes.selected_asset_title_color;
        String str2 = assetColorAttributes.unselected_asset_title_color;
        String str3 = assetColorAttributes.unselected_bar_color;
        String str4 = assetColorAttributes.selected_asset_background_color;
        assetColorAttributes.getClass();
        return new AssetColorAttributes(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AssetColorAttributes)) {
            return false;
        }
        AssetColorAttributes assetColorAttributes = (AssetColorAttributes) obj;
        return Intrinsics.e(unknownFields(), assetColorAttributes.unknownFields()) && Intrinsics.e(this.selected_asset_title_color, assetColorAttributes.selected_asset_title_color) && Intrinsics.e(this.unselected_asset_title_color, assetColorAttributes.unselected_asset_title_color) && Intrinsics.e(this.unselected_bar_color, assetColorAttributes.unselected_bar_color) && Intrinsics.e(this.selected_asset_background_color, assetColorAttributes.selected_asset_background_color);
    }

    @NotNull
    public final String getSelected_asset_background_color() {
        return this.selected_asset_background_color;
    }

    @NotNull
    public final String getSelected_asset_title_color() {
        return this.selected_asset_title_color;
    }

    @NotNull
    public final String getUnselected_asset_title_color() {
        return this.unselected_asset_title_color;
    }

    @NotNull
    public final String getUnselected_bar_color() {
        return this.unselected_bar_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.selected_asset_background_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.selected_asset_title_color), 37, this.unselected_asset_title_color), 37, this.unselected_bar_color);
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
        com.google.android.gms.internal.ads.a.v("selected_asset_title_color=", Internal.sanitize(this.selected_asset_title_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_asset_title_color=", Internal.sanitize(this.unselected_asset_title_color), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_bar_color=", Internal.sanitize(this.unselected_bar_color), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_asset_background_color=", Internal.sanitize(this.selected_asset_background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AssetColorAttributes{", "}", null, 56);
    }

    public AssetColorAttributes() {
        this(null, null, null, null, null, 31, null);
    }

    public AssetColorAttributes(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.selected_asset_title_color = str;
        this.unselected_asset_title_color = str2;
        this.unselected_bar_color = str3;
        this.selected_asset_background_color = str4;
    }
}
