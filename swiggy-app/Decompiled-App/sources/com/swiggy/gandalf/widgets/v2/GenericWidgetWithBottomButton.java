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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GenericWidgetWithBottomButton;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/GridWidget;", "widget", "Lcom/swiggy/gandalf/widgets/v2/GenricBottomButton;", "button", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/GridWidget;Lcom/swiggy/gandalf/widgets/v2/GenricBottomButton;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/GridWidget;", "getWidget", "()Lcom/swiggy/gandalf/widgets/v2/GridWidget;", "Lcom/swiggy/gandalf/widgets/v2/GenricBottomButton;", "getButton", "()Lcom/swiggy/gandalf/widgets/v2/GenricBottomButton;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenericWidgetWithBottomButton extends Message {

    @NotNull
    public static final ProtoAdapter<GenericWidgetWithBottomButton> ADAPTER = new q8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GenericWidgetWithBottomButton.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GenericWidgetWithBottomButton", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/generic_bottom_button.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GenricBottomButton#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final GenricBottomButton button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridWidget#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final GridWidget widget;

    public /* synthetic */ GenericWidgetWithBottomButton(GridWidget gridWidget, GenricBottomButton genricBottomButton, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : gridWidget, (i2 & 2) != 0 ? null : genricBottomButton, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenericWidgetWithBottomButton)) {
            return false;
        }
        GenericWidgetWithBottomButton genericWidgetWithBottomButton = (GenericWidgetWithBottomButton) obj;
        return Intrinsics.e(unknownFields(), genericWidgetWithBottomButton.unknownFields()) && Intrinsics.e(this.widget, genericWidgetWithBottomButton.widget) && Intrinsics.e(this.button, genericWidgetWithBottomButton.button);
    }

    public final GenricBottomButton getButton() {
        return this.button;
    }

    public final GridWidget getWidget() {
        return this.widget;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        GridWidget gridWidget = this.widget;
        int iHashCode2 = (iHashCode + (gridWidget != null ? gridWidget.hashCode() : 0)) * 37;
        GenricBottomButton genricBottomButton = this.button;
        int iHashCode3 = iHashCode2 + (genricBottomButton != null ? genricBottomButton.hashCode() : 0);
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
        GridWidget gridWidget = this.widget;
        if (gridWidget != null) {
            arrayList.add("widget=" + gridWidget);
        }
        GenricBottomButton genricBottomButton = this.button;
        if (genricBottomButton != null) {
            arrayList.add("button=" + genricBottomButton);
        }
        return CollectionsKt.b0(arrayList, ", ", "GenericWidgetWithBottomButton{", "}", null, 56);
    }

    public GenericWidgetWithBottomButton() {
        this(null, null, null, 7, null);
    }

    public GenericWidgetWithBottomButton(GridWidget gridWidget, GenricBottomButton genricBottomButton, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget = gridWidget;
        this.button = genricBottomButton;
    }
}
