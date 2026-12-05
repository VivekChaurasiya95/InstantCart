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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/DLSIconType;", "icon", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "view_config", "", "tint_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/DLSIconType;Lcom/swiggy/gandalf/widgets/v2/ViewConfig;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/DLSIconType;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/DLSIconType;", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "getView_config", "()Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "Ljava/lang/String;", "getTint_color", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IconConfig extends Message {

    @NotNull
    public static final ProtoAdapter<IconConfig> ADAPTER = new oa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IconConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IconConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DLSIconType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final DLSIconType icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tintColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String tint_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ViewConfig#ADAPTER", jsonName = "viewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ViewConfig view_config;

    public /* synthetic */ IconConfig(DLSIconType dLSIconType, ViewConfig viewConfig, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? DLSIconType.DLS_ICON_TYPE_INVALID.INSTANCE : dLSIconType, (i2 & 2) != 0 ? null : viewConfig, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static IconConfig a(IconConfig iconConfig, ViewConfig viewConfig, ByteString byteString) {
        DLSIconType dLSIconType = iconConfig.icon;
        String str = iconConfig.tint_color;
        iconConfig.getClass();
        return new IconConfig(dLSIconType, viewConfig, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IconConfig)) {
            return false;
        }
        IconConfig iconConfig = (IconConfig) obj;
        return Intrinsics.e(unknownFields(), iconConfig.unknownFields()) && Intrinsics.e(this.icon, iconConfig.icon) && Intrinsics.e(this.view_config, iconConfig.view_config) && Intrinsics.e(this.tint_color, iconConfig.tint_color);
    }

    @NotNull
    public final DLSIconType getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getTint_color() {
        return this.tint_color;
    }

    public final ViewConfig getView_config() {
        return this.view_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.icon.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        ViewConfig viewConfig = this.view_config;
        int iHashCode2 = this.tint_color.hashCode() + ((iHashCode + (viewConfig != null ? viewConfig.hashCode() : 0)) * 37);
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
        arrayList.add("icon=" + this.icon);
        ViewConfig viewConfig = this.view_config;
        if (viewConfig != null) {
            arrayList.add("view_config=" + viewConfig);
        }
        com.google.android.gms.internal.ads.a.v("tint_color=", Internal.sanitize(this.tint_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "IconConfig{", "}", null, 56);
    }

    public IconConfig() {
        this(null, null, null, null, 15, null);
    }

    public IconConfig(@NotNull DLSIconType dLSIconType, ViewConfig viewConfig, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = dLSIconType;
        this.view_config = viewConfig;
        this.tint_color = str;
    }
}
