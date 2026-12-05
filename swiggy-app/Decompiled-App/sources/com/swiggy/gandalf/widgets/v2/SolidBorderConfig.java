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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SolidBorderConfig;", "Lcom/squareup/wire/Message;", "", "", "color", "", ComposeSessionReplayConstants.CSS.WIDTH, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FLokio/ByteString;)V", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "F", "getWidth", "()F", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SolidBorderConfig extends Message {

    @NotNull
    public static final ProtoAdapter<SolidBorderConfig> ADAPTER = new ul(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SolidBorderConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SolidBorderConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float width;

    public /* synthetic */ SolidBorderConfig(String str, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static SolidBorderConfig a(SolidBorderConfig solidBorderConfig, ByteString byteString) {
        String str = solidBorderConfig.color;
        float f2 = solidBorderConfig.width;
        solidBorderConfig.getClass();
        return new SolidBorderConfig(str, f2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SolidBorderConfig)) {
            return false;
        }
        SolidBorderConfig solidBorderConfig = (SolidBorderConfig) obj;
        return Intrinsics.e(unknownFields(), solidBorderConfig.unknownFields()) && Intrinsics.e(this.color, solidBorderConfig.color) && this.width == solidBorderConfig.width;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Float.hashCode(this.width) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.color);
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
        com.google.android.gms.internal.ads.a.p("width=", this.width, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SolidBorderConfig{", "}", null, 56);
    }

    public SolidBorderConfig() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null);
    }

    public SolidBorderConfig(@NotNull String str, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.color = str;
        this.width = f2;
    }
}
