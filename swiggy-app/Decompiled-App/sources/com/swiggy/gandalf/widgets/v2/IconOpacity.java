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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IconOpacity;", "Lcom/squareup/wire/Message;", "", "", "overlay", "shadow", "Lokio/ByteString;", "unknownFields", "<init>", "(FFLokio/ByteString;)V", "F", "getOverlay", "()F", "getShadow", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IconOpacity extends Message {

    @NotNull
    public static final ProtoAdapter<IconOpacity> ADAPTER = new pa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IconOpacity.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IconOpacity", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/theme_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final float overlay;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float shadow;

    public /* synthetic */ IconOpacity(float f2, float f3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static IconOpacity a(IconOpacity iconOpacity, ByteString byteString) {
        float f2 = iconOpacity.overlay;
        float f3 = iconOpacity.shadow;
        iconOpacity.getClass();
        return new IconOpacity(f2, f3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IconOpacity)) {
            return false;
        }
        IconOpacity iconOpacity = (IconOpacity) obj;
        return Intrinsics.e(unknownFields(), iconOpacity.unknownFields()) && this.overlay == iconOpacity.overlay && this.shadow == iconOpacity.shadow;
    }

    public final float getOverlay() {
        return this.overlay;
    }

    public final float getShadow() {
        return this.shadow;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Float.hashCode(this.shadow) + androidx.appcompat.widget.a1.c(this.overlay, unknownFields().hashCode() * 37, 37);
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
        com.google.android.gms.internal.ads.a.p("overlay=", this.overlay, arrayList);
        com.google.android.gms.internal.ads.a.p("shadow=", this.shadow, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "IconOpacity{", "}", null, 56);
    }

    public IconOpacity() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null);
    }

    public IconOpacity(float f2, float f3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.overlay = f2;
        this.shadow = f3;
    }
}
