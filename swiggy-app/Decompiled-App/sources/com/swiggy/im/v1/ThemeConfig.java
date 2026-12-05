package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/ThemeConfig;", "Lcom/squareup/wire/Message;", "", "", "background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemeConfig extends Message {

    @NotNull
    public static final ProtoAdapter<ThemeConfig> ADAPTER = new n5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemeConfig.class), "type.googleapis.com/swiggy.im.v1.ThemeConfig", Syntax.PROTO_3, null, "swiggy/im/v1/page_configs.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String background_color;

    public /* synthetic */ ThemeConfig(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static ThemeConfig a(ThemeConfig themeConfig, ByteString byteString) {
        String str = themeConfig.background_color;
        themeConfig.getClass();
        return new ThemeConfig(str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThemeConfig)) {
            return false;
        }
        ThemeConfig themeConfig = (ThemeConfig) obj;
        return Intrinsics.e(unknownFields(), themeConfig.unknownFields()) && Intrinsics.e(this.background_color, themeConfig.background_color);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.background_color.hashCode() + (unknownFields().hashCode() * 37);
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
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ThemeConfig{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThemeConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ThemeConfig(@NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.background_color = str;
    }
}
