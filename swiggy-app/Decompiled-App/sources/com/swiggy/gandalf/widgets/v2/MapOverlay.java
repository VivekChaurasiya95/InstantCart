package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapOverlay;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", EntityTileTextContainer.TITLE, "", "Lcom/swiggy/gandalf/widgets/v2/TextBlock;", "callouts", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "Ljava/util/List;", "getCallouts", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MapOverlay extends Message {

    @NotNull
    public static final ProtoAdapter<MapOverlay> ADAPTER = new zd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MapOverlay.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MapOverlay", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/map_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBlock#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<TextBlock> callouts;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StylizedText title;

    public MapOverlay(StylizedText stylizedText, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stylizedText, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapOverlay)) {
            return false;
        }
        MapOverlay mapOverlay = (MapOverlay) obj;
        return Intrinsics.e(unknownFields(), mapOverlay.unknownFields()) && Intrinsics.e(this.title, mapOverlay.title) && Intrinsics.e(this.callouts, mapOverlay.callouts);
    }

    @NotNull
    public final List<TextBlock> getCallouts() {
        return this.callouts;
    }

    public final StylizedText getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StylizedText stylizedText = this.title;
        int iHashCode2 = this.callouts.hashCode() + ((iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37);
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
        StylizedText stylizedText = this.title;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("title=", stylizedText, arrayList);
        }
        if (!this.callouts.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("callouts=", arrayList, this.callouts);
        }
        return CollectionsKt.b0(arrayList, ", ", "MapOverlay{", "}", null, 56);
    }

    public MapOverlay(StylizedText stylizedText, @NotNull List<TextBlock> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = stylizedText;
        this.callouts = Internal.immutableCopyOf("callouts", list);
    }

    public MapOverlay() {
        this(null, null, null, 7, null);
    }
}
