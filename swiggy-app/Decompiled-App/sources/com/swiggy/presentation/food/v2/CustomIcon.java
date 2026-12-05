package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/food/v2/CustomIcon;", "Lcom/squareup/wire/Message;", "", "", "bg_gradient_color_start", "bg_gradient_color_end", "icon_image", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBg_gradient_color_start", "()Ljava/lang/String;", "getBg_gradient_color_end", "getIcon_image", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CustomIcon extends Message {

    @NotNull
    public static final ProtoAdapter<CustomIcon> ADAPTER = new v1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CustomIcon.class), "type.googleapis.com/swiggy.presentation.food.v2.CustomIcon", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/communications.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgGradientColorEnd", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String bg_gradient_color_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgGradientColorStart", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String bg_gradient_color_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String icon_image;

    public /* synthetic */ CustomIcon(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static CustomIcon a(CustomIcon customIcon, ByteString byteString) {
        String str = customIcon.bg_gradient_color_start;
        String str2 = customIcon.bg_gradient_color_end;
        String str3 = customIcon.icon_image;
        customIcon.getClass();
        return new CustomIcon(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CustomIcon)) {
            return false;
        }
        CustomIcon customIcon = (CustomIcon) obj;
        return Intrinsics.e(unknownFields(), customIcon.unknownFields()) && Intrinsics.e(this.bg_gradient_color_start, customIcon.bg_gradient_color_start) && Intrinsics.e(this.bg_gradient_color_end, customIcon.bg_gradient_color_end) && Intrinsics.e(this.icon_image, customIcon.icon_image);
    }

    @NotNull
    public final String getBg_gradient_color_end() {
        return this.bg_gradient_color_end;
    }

    @NotNull
    public final String getBg_gradient_color_start() {
        return this.bg_gradient_color_start;
    }

    @NotNull
    public final String getIcon_image() {
        return this.icon_image;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.icon_image.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.bg_gradient_color_start), 37, this.bg_gradient_color_end);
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
        com.google.android.gms.internal.ads.a.v("bg_gradient_color_start=", Internal.sanitize(this.bg_gradient_color_start), arrayList);
        com.google.android.gms.internal.ads.a.v("bg_gradient_color_end=", Internal.sanitize(this.bg_gradient_color_end), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_image=", Internal.sanitize(this.icon_image), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CustomIcon{", "}", null, 56);
    }

    public CustomIcon() {
        this(null, null, null, null, 15, null);
    }

    public CustomIcon(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.bg_gradient_color_start = str;
        this.bg_gradient_color_end = str2;
        this.icon_image = str3;
    }
}
