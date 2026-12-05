package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidgetImmersiveAdsContainer;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "media_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "getMedia_card", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MapWidgetImmersiveAdsContainer extends Message {

    @NotNull
    public static final ProtoAdapter<MapWidgetImmersiveAdsContainer> ADAPTER = new de(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MapWidgetImmersiveAdsContainer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MapWidgetImmersiveAdsContainer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media_info_layout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard#ADAPTER", jsonName = CardContainer.Types.TYPE_MEDIA, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final MediaInfoLayoutCard media_card;

    public /* synthetic */ MapWidgetImmersiveAdsContainer(MediaInfoLayoutCard mediaInfoLayoutCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : mediaInfoLayoutCard, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapWidgetImmersiveAdsContainer)) {
            return false;
        }
        MapWidgetImmersiveAdsContainer mapWidgetImmersiveAdsContainer = (MapWidgetImmersiveAdsContainer) obj;
        return Intrinsics.e(unknownFields(), mapWidgetImmersiveAdsContainer.unknownFields()) && Intrinsics.e(this.media_card, mapWidgetImmersiveAdsContainer.media_card);
    }

    public final MediaInfoLayoutCard getMedia_card() {
        return this.media_card;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_card;
        int iHashCode2 = iHashCode + (mediaInfoLayoutCard != null ? mediaInfoLayoutCard.hashCode() : 0);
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
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_card;
        if (mediaInfoLayoutCard != null) {
            arrayList.add("media_card=" + mediaInfoLayoutCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "MapWidgetImmersiveAdsContainer{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MapWidgetImmersiveAdsContainer() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public MapWidgetImmersiveAdsContainer(MediaInfoLayoutCard mediaInfoLayoutCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.media_card = mediaInfoLayoutCard;
    }
}
