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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/OfferIcon;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/IconSource;", "source", "", "relative_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/IconSource;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/IconSource;", "getSource", "()Lcom/swiggy/presentation/food/v2/IconSource;", "Ljava/lang/String;", "getRelative_url", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferIcon extends Message {

    @NotNull
    public static final ProtoAdapter<OfferIcon> ADAPTER = new y7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferIcon.class), "type.googleapis.com/swiggy.presentation.food.v2.OfferIcon", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "relativeUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String relative_url;

    @WireField(adapter = "com.swiggy.presentation.food.v2.IconSource#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final IconSource source;

    public /* synthetic */ OfferIcon(IconSource iconSource, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? IconSource.ICON_SOURCE_INVALID.INSTANCE : iconSource, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferIcon a(OfferIcon offerIcon, ByteString byteString) {
        IconSource iconSource = offerIcon.source;
        String str = offerIcon.relative_url;
        offerIcon.getClass();
        return new OfferIcon(iconSource, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferIcon)) {
            return false;
        }
        OfferIcon offerIcon = (OfferIcon) obj;
        return Intrinsics.e(unknownFields(), offerIcon.unknownFields()) && Intrinsics.e(this.source, offerIcon.source) && Intrinsics.e(this.relative_url, offerIcon.relative_url);
    }

    @NotNull
    public final String getRelative_url() {
        return this.relative_url;
    }

    @NotNull
    public final IconSource getSource() {
        return this.source;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.relative_url.hashCode() + ((this.source.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("source=" + this.source);
        com.google.android.gms.internal.ads.a.v("relative_url=", Internal.sanitize(this.relative_url), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferIcon{", "}", null, 56);
    }

    public OfferIcon() {
        this(null, null, null, 7, null);
    }

    public OfferIcon(@NotNull IconSource iconSource, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.source = iconSource;
        this.relative_url = str;
    }
}
