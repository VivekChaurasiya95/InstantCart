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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/StackConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "view_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ViewConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "getView_config", "()Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackConfig extends Message {

    @NotNull
    public static final ProtoAdapter<StackConfig> ADAPTER = new bm(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.StackConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ViewConfig#ADAPTER", jsonName = "viewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ViewConfig view_config;

    public /* synthetic */ StackConfig(ViewConfig viewConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : viewConfig, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackConfig)) {
            return false;
        }
        StackConfig stackConfig = (StackConfig) obj;
        return Intrinsics.e(unknownFields(), stackConfig.unknownFields()) && Intrinsics.e(this.view_config, stackConfig.view_config);
    }

    public final ViewConfig getView_config() {
        return this.view_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ViewConfig viewConfig = this.view_config;
        int iHashCode2 = iHashCode + (viewConfig != null ? viewConfig.hashCode() : 0);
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
        ViewConfig viewConfig = this.view_config;
        if (viewConfig != null) {
            arrayList.add("view_config=" + viewConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackConfig{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StackConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public StackConfig(ViewConfig viewConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_config = viewConfig;
    }
}
