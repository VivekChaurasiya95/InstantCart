package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.PositionNetflixStyle;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Overlay;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/Ribbon;", "ribbons", "Lcom/swiggy/gandalf/widgets/v2/PositionNetflixStyle;", "position_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/PositionNetflixStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/PositionNetflixStyle;", "getPosition_style", "()Lcom/swiggy/gandalf/widgets/v2/PositionNetflixStyle;", "Ljava/util/List;", "getRibbons", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Overlay extends Message {

    @NotNull
    public static final ProtoAdapter<Overlay> ADAPTER = new i2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Overlay.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Overlay", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/entity_tile.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PositionNetflixStyle#ADAPTER", jsonName = "positionStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final PositionNetflixStyle position_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Ribbon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Ribbon> ribbons;

    public Overlay(List list, PositionNetflixStyle positionNetflixStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : positionNetflixStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Overlay)) {
            return false;
        }
        Overlay overlay = (Overlay) obj;
        return Intrinsics.e(unknownFields(), overlay.unknownFields()) && Intrinsics.e(this.ribbons, overlay.ribbons) && Intrinsics.e(this.position_style, overlay.position_style);
    }

    public final PositionNetflixStyle getPosition_style() {
        return this.position_style;
    }

    @NotNull
    public final List<Ribbon> getRibbons() {
        return this.ribbons;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.ribbons);
        PositionNetflixStyle positionNetflixStyle = this.position_style;
        int iHashCode = iD + (positionNetflixStyle != null ? positionNetflixStyle.hashCode() : 0);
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
        if (!this.ribbons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ribbons=", arrayList, this.ribbons);
        }
        PositionNetflixStyle positionNetflixStyle = this.position_style;
        if (positionNetflixStyle != null) {
            arrayList.add("position_style=" + positionNetflixStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "Overlay{", "}", null, 56);
    }

    public Overlay(@NotNull List<Ribbon> list, PositionNetflixStyle positionNetflixStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.position_style = positionNetflixStyle;
        this.ribbons = Internal.immutableCopyOf("ribbons", list);
    }

    public Overlay() {
        this(null, null, null, 7, null);
    }
}
