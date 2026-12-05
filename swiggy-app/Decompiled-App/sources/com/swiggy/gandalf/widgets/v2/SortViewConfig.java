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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SortViewConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/VisibilityType;", "visibility_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/VisibilityType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/VisibilityType;", "getVisibility_type", "()Lcom/swiggy/gandalf/widgets/v2/VisibilityType;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SortViewConfig extends Message {

    @NotNull
    public static final ProtoAdapter<SortViewConfig> ADAPTER = new wl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SortViewConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SortViewConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VisibilityType#ADAPTER", jsonName = "visibilityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final VisibilityType visibility_type;

    public /* synthetic */ SortViewConfig(VisibilityType visibilityType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? VisibilityType.VISIBILITY_TYPE_INVALID.INSTANCE : visibilityType, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static SortViewConfig a(SortViewConfig sortViewConfig, ByteString byteString) {
        VisibilityType visibilityType = sortViewConfig.visibility_type;
        sortViewConfig.getClass();
        return new SortViewConfig(visibilityType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SortViewConfig)) {
            return false;
        }
        SortViewConfig sortViewConfig = (SortViewConfig) obj;
        return Intrinsics.e(unknownFields(), sortViewConfig.unknownFields()) && Intrinsics.e(this.visibility_type, sortViewConfig.visibility_type);
    }

    @NotNull
    public final VisibilityType getVisibility_type() {
        return this.visibility_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.visibility_type.hashCode() + (unknownFields().hashCode() * 37);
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
        arrayList.add("visibility_type=" + this.visibility_type);
        return CollectionsKt.b0(arrayList, ", ", "SortViewConfig{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SortViewConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public SortViewConfig(@NotNull VisibilityType visibilityType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.visibility_type = visibilityType;
    }
}
