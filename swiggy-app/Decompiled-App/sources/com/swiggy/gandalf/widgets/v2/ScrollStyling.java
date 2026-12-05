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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollStyling;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "", "offset", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Padding;FLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "F", "getOffset", "()F", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScrollStyling extends Message {

    @NotNull
    public static final ProtoAdapter<ScrollStyling> ADAPTER = new cl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScrollStyling.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ScrollStyling", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float offset;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Padding padding;

    public /* synthetic */ ScrollStyling(Padding padding, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : padding, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static ScrollStyling a(ScrollStyling scrollStyling, Padding padding, ByteString byteString) {
        float f2 = scrollStyling.offset;
        scrollStyling.getClass();
        return new ScrollStyling(padding, f2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScrollStyling)) {
            return false;
        }
        ScrollStyling scrollStyling = (ScrollStyling) obj;
        return Intrinsics.e(unknownFields(), scrollStyling.unknownFields()) && Intrinsics.e(this.padding, scrollStyling.padding) && this.offset == scrollStyling.offset;
    }

    public final float getOffset() {
        return this.offset;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Padding padding = this.padding;
        int iHashCode2 = Float.hashCode(this.offset) + ((iHashCode + (padding != null ? padding.hashCode() : 0)) * 37);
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
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        com.google.android.gms.internal.ads.a.p("offset=", this.offset, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ScrollStyling{", "}", null, 56);
    }

    public ScrollStyling() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7, null);
    }

    public ScrollStyling(Padding padding, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.padding = padding;
        this.offset = f2;
    }
}
