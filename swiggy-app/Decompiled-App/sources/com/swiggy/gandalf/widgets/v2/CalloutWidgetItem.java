package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CalloutWidgetItem;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", EntityTileTextContainer.TITLE, "sub_title", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "button", "", "show_divider", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/SuperButton;ZLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getSub_title", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "getButton", "()Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "Z", "getShow_divider", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CalloutWidgetItem extends Message {

    @NotNull
    public static final ProtoAdapter<CalloutWidgetItem> ADAPTER = new x2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CalloutWidgetItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CalloutWidgetItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/callout_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButton#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final SuperButton button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showDivider", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_divider;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StylizedText sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StylizedText title;

    public /* synthetic */ CalloutWidgetItem(StylizedText stylizedText, StylizedText stylizedText2, SuperButton superButton, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : stylizedText, (i2 & 2) != 0 ? null : stylizedText2, (i2 & 4) != 0 ? null : superButton, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static CalloutWidgetItem a(CalloutWidgetItem calloutWidgetItem, StylizedText stylizedText, StylizedText stylizedText2, SuperButton superButton, ByteString byteString) {
        boolean z = calloutWidgetItem.show_divider;
        calloutWidgetItem.getClass();
        return new CalloutWidgetItem(stylizedText, stylizedText2, superButton, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CalloutWidgetItem)) {
            return false;
        }
        CalloutWidgetItem calloutWidgetItem = (CalloutWidgetItem) obj;
        return Intrinsics.e(unknownFields(), calloutWidgetItem.unknownFields()) && Intrinsics.e(this.title, calloutWidgetItem.title) && Intrinsics.e(this.sub_title, calloutWidgetItem.sub_title) && Intrinsics.e(this.button, calloutWidgetItem.button) && this.show_divider == calloutWidgetItem.show_divider;
    }

    public final SuperButton getButton() {
        return this.button;
    }

    public final boolean getShow_divider() {
        return this.show_divider;
    }

    public final StylizedText getSub_title() {
        return this.sub_title;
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
        int iHashCode2 = (iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.sub_title;
        int iHashCode3 = (iHashCode2 + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37;
        SuperButton superButton = this.button;
        int iHashCode4 = Boolean.hashCode(this.show_divider) + ((iHashCode3 + (superButton != null ? superButton.hashCode() : 0)) * 37);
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
        StylizedText stylizedText = this.title;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("title=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.sub_title;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("sub_title=", stylizedText2, arrayList);
        }
        SuperButton superButton = this.button;
        if (superButton != null) {
            arrayList.add("button=" + superButton);
        }
        com.appsflyer.internal.k.y("show_divider=", arrayList, this.show_divider);
        return CollectionsKt.b0(arrayList, ", ", "CalloutWidgetItem{", "}", null, 56);
    }

    public CalloutWidgetItem() {
        this(null, null, null, false, null, 31, null);
    }

    public CalloutWidgetItem(StylizedText stylizedText, StylizedText stylizedText2, SuperButton superButton, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = stylizedText;
        this.sub_title = stylizedText2;
        this.button = superButton;
        this.show_divider = z;
    }
}
