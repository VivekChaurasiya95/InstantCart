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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Styles;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/SlotStyle;", "default", "selected", "disabled", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/SlotStyle;Lcom/swiggy/presentation/dinersone/v1/SlotStyle;Lcom/swiggy/presentation/dinersone/v1/SlotStyle;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/SlotStyle;", "getDefault", "()Lcom/swiggy/presentation/dinersone/v1/SlotStyle;", "getSelected", "getDisabled", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Styles extends Message {

    @NotNull
    public static final ProtoAdapter<Styles> ADAPTER = new n3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Styles.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Styles", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SlotStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final SlotStyle default;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SlotStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final SlotStyle disabled;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.SlotStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final SlotStyle selected;

    public /* synthetic */ Styles(SlotStyle slotStyle, SlotStyle slotStyle2, SlotStyle slotStyle3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : slotStyle, (i2 & 2) != 0 ? null : slotStyle2, (i2 & 4) != 0 ? null : slotStyle3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Styles)) {
            return false;
        }
        Styles styles = (Styles) obj;
        return Intrinsics.e(unknownFields(), styles.unknownFields()) && Intrinsics.e(this.default, styles.default) && Intrinsics.e(this.selected, styles.selected) && Intrinsics.e(this.disabled, styles.disabled);
    }

    public final SlotStyle getDefault() {
        return this.default;
    }

    public final SlotStyle getDisabled() {
        return this.disabled;
    }

    public final SlotStyle getSelected() {
        return this.selected;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        SlotStyle slotStyle = this.default;
        int iHashCode2 = (iHashCode + (slotStyle != null ? slotStyle.hashCode() : 0)) * 37;
        SlotStyle slotStyle2 = this.selected;
        int iHashCode3 = (iHashCode2 + (slotStyle2 != null ? slotStyle2.hashCode() : 0)) * 37;
        SlotStyle slotStyle3 = this.disabled;
        int iHashCode4 = iHashCode3 + (slotStyle3 != null ? slotStyle3.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        SlotStyle slotStyle = this.default;
        if (slotStyle != null) {
            arrayList.add("default=" + slotStyle);
        }
        SlotStyle slotStyle2 = this.selected;
        if (slotStyle2 != null) {
            arrayList.add("selected=" + slotStyle2);
        }
        SlotStyle slotStyle3 = this.disabled;
        if (slotStyle3 != null) {
            arrayList.add("disabled=" + slotStyle3);
        }
        return CollectionsKt.b0(arrayList, ", ", "Styles{", "}", null, 56);
    }

    public Styles() {
        this(null, null, null, null, 15, null);
    }

    public Styles(SlotStyle slotStyle, SlotStyle slotStyle2, SlotStyle slotStyle3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.default = slotStyle;
        this.selected = slotStyle2;
        this.disabled = slotStyle3;
    }
}
