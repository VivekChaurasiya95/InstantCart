package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TileMediaSection;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/TileMedia;", "media", "Lcom/swiggy/presentation/dinersone/v1/Overlay;", "overlay", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/TileMedia;Lcom/swiggy/presentation/dinersone/v1/Overlay;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/TileMedia;", "getMedia", "()Lcom/swiggy/presentation/dinersone/v1/TileMedia;", "Lcom/swiggy/presentation/dinersone/v1/Overlay;", "getOverlay", "()Lcom/swiggy/presentation/dinersone/v1/Overlay;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TileMediaSection extends Message {

    @NotNull
    public static final ProtoAdapter<TileMediaSection> ADAPTER = new y3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TileMediaSection.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.TileMediaSection", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/entity_tile.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TileMedia#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TileMedia media;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Overlay#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Overlay overlay;

    public /* synthetic */ TileMediaSection(TileMedia tileMedia, Overlay overlay, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : tileMedia, (i2 & 2) != 0 ? null : overlay, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TileMediaSection)) {
            return false;
        }
        TileMediaSection tileMediaSection = (TileMediaSection) obj;
        return Intrinsics.e(unknownFields(), tileMediaSection.unknownFields()) && Intrinsics.e(this.media, tileMediaSection.media) && Intrinsics.e(this.overlay, tileMediaSection.overlay);
    }

    public final TileMedia getMedia() {
        return this.media;
    }

    public final Overlay getOverlay() {
        return this.overlay;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TileMedia tileMedia = this.media;
        int iHashCode2 = (iHashCode + (tileMedia != null ? tileMedia.hashCode() : 0)) * 37;
        Overlay overlay = this.overlay;
        int iHashCode3 = iHashCode2 + (overlay != null ? overlay.hashCode() : 0);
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
        TileMedia tileMedia = this.media;
        if (tileMedia != null) {
            arrayList.add("media=" + tileMedia);
        }
        Overlay overlay = this.overlay;
        if (overlay != null) {
            arrayList.add("overlay=" + overlay);
        }
        return CollectionsKt.b0(arrayList, ", ", "TileMediaSection{", "}", null, 56);
    }

    public TileMediaSection() {
        this(null, null, null, 7, null);
    }

    public TileMediaSection(TileMedia tileMedia, Overlay overlay, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.media = tileMedia;
        this.overlay = overlay;
    }
}
