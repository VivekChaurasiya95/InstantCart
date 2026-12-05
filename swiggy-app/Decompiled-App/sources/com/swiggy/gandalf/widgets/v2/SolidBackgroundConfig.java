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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SolidBackgroundConfig;", "Lcom/squareup/wire/Message;", "", "", "color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SolidBackgroundConfig extends Message {

    @NotNull
    public static final ProtoAdapter<SolidBackgroundConfig> ADAPTER = new tl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SolidBackgroundConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SolidBackgroundConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String color;

    public /* synthetic */ SolidBackgroundConfig(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static SolidBackgroundConfig a(SolidBackgroundConfig solidBackgroundConfig, ByteString byteString) {
        String str = solidBackgroundConfig.color;
        solidBackgroundConfig.getClass();
        return new SolidBackgroundConfig(str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SolidBackgroundConfig)) {
            return false;
        }
        SolidBackgroundConfig solidBackgroundConfig = (SolidBackgroundConfig) obj;
        return Intrinsics.e(unknownFields(), solidBackgroundConfig.unknownFields()) && Intrinsics.e(this.color, solidBackgroundConfig.color);
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.color.hashCode() + (unknownFields().hashCode() * 37);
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
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SolidBackgroundConfig{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SolidBackgroundConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public SolidBackgroundConfig(@NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
    }
}
