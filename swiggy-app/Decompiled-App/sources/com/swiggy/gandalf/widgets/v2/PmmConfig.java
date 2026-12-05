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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PmmConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "pmm_asset", "", "pmm_scroll_threshold", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/GridElements;ILokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/GridElements;", "getPmm_asset", "()Lcom/swiggy/gandalf/widgets/v2/GridElements;", "I", "getPmm_scroll_threshold", "()I", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PmmConfig extends Message {

    @NotNull
    public static final ProtoAdapter<PmmConfig> ADAPTER = new vh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PmmConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PmmConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridElements#ADAPTER", jsonName = "pmmAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final GridElements pmm_asset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "pmmScrollThreshold", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int pmm_scroll_threshold;

    public /* synthetic */ PmmConfig(GridElements gridElements, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : gridElements, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static PmmConfig a(PmmConfig pmmConfig, GridElements gridElements, ByteString byteString) {
        int i2 = pmmConfig.pmm_scroll_threshold;
        pmmConfig.getClass();
        return new PmmConfig(gridElements, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PmmConfig)) {
            return false;
        }
        PmmConfig pmmConfig = (PmmConfig) obj;
        return Intrinsics.e(unknownFields(), pmmConfig.unknownFields()) && Intrinsics.e(this.pmm_asset, pmmConfig.pmm_asset) && this.pmm_scroll_threshold == pmmConfig.pmm_scroll_threshold;
    }

    public final GridElements getPmm_asset() {
        return this.pmm_asset;
    }

    public final int getPmm_scroll_threshold() {
        return this.pmm_scroll_threshold;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        GridElements gridElements = this.pmm_asset;
        int iHashCode2 = Integer.hashCode(this.pmm_scroll_threshold) + ((iHashCode + (gridElements != null ? gridElements.hashCode() : 0)) * 37);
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
        GridElements gridElements = this.pmm_asset;
        if (gridElements != null) {
            arrayList.add("pmm_asset=" + gridElements);
        }
        com.appsflyer.internal.k.q(this.pmm_scroll_threshold, "pmm_scroll_threshold=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PmmConfig{", "}", null, 56);
    }

    public PmmConfig() {
        this(null, 0, null, 7, null);
    }

    public PmmConfig(GridElements gridElements, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.pmm_asset = gridElements;
        this.pmm_scroll_threshold = i2;
    }
}
