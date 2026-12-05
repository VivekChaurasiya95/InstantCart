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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CtaIconStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "", "color", "", "show_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Ljava/lang/String;ZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "Z", "getShow_icon", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CtaIconStyle extends Message {

    @NotNull
    public static final ProtoAdapter<CtaIconStyle> ADAPTER = new l5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CtaIconStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CtaIconStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Dimension height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Dimension width;

    public /* synthetic */ CtaIconStyle(Dimension dimension, Dimension dimension2, String str, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static CtaIconStyle a(CtaIconStyle ctaIconStyle, Dimension dimension, Dimension dimension2, ByteString byteString) {
        String str = ctaIconStyle.color;
        boolean z = ctaIconStyle.show_icon;
        ctaIconStyle.getClass();
        return new CtaIconStyle(dimension, dimension2, str, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CtaIconStyle)) {
            return false;
        }
        CtaIconStyle ctaIconStyle = (CtaIconStyle) obj;
        return Intrinsics.e(unknownFields(), ctaIconStyle.unknownFields()) && Intrinsics.e(this.height, ctaIconStyle.height) && Intrinsics.e(this.width, ctaIconStyle.width) && Intrinsics.e(this.color, ctaIconStyle.color) && this.show_icon == ctaIconStyle.show_icon;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final boolean getShow_icon() {
        return this.show_icon;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Dimension dimension = this.height;
        int iHashCode2 = (iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37;
        Dimension dimension2 = this.width;
        int iHashCode3 = Boolean.hashCode(this.show_icon) + defpackage.w.b((iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0)) * 37, 37, this.color);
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
        Dimension dimension = this.height;
        if (dimension != null) {
            com.swiggy.assure.v1.x0.y("height=", dimension, arrayList);
        }
        Dimension dimension2 = this.width;
        if (dimension2 != null) {
            com.swiggy.assure.v1.x0.y("width=", dimension2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        com.appsflyer.internal.k.y("show_icon=", arrayList, this.show_icon);
        return CollectionsKt.b0(arrayList, ", ", "CtaIconStyle{", "}", null, 56);
    }

    public CtaIconStyle() {
        this(null, null, null, false, null, 31, null);
    }

    public CtaIconStyle(Dimension dimension, Dimension dimension2, @NotNull String str, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.height = dimension;
        this.width = dimension2;
        this.color = str;
        this.show_icon = z;
    }
}
