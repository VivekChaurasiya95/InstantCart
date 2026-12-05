package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/PrintPreviewConfigItem;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/InlineConfig;", "inline_config", "Lcom/swiggy/im/v1/SelectionGroup;", "selection_group", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/InlineConfig;Lcom/swiggy/im/v1/SelectionGroup;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/InlineConfig;", "getInline_config", "()Lcom/swiggy/im/v1/InlineConfig;", "Lcom/swiggy/im/v1/SelectionGroup;", "getSelection_group", "()Lcom/swiggy/im/v1/SelectionGroup;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PrintPreviewConfigItem extends Message {

    @NotNull
    public static final ProtoAdapter<PrintPreviewConfigItem> ADAPTER = new y3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PrintPreviewConfigItem.class), "type.googleapis.com/swiggy.im.v1.PrintPreviewConfigItem", Syntax.PROTO_3, null, "swiggy/im/v1/print_preview_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.InlineConfig#ADAPTER", jsonName = "inlineConfig", oneofName = PaymentConstants.Category.CONFIG, schemaIndex = 0, tag = 1)
    private final InlineConfig inline_config;

    @WireField(adapter = "com.swiggy.im.v1.SelectionGroup#ADAPTER", jsonName = "selectionGroup", oneofName = PaymentConstants.Category.CONFIG, schemaIndex = 1, tag = 2)
    private final SelectionGroup selection_group;

    public PrintPreviewConfigItem(InlineConfig inlineConfig, SelectionGroup selectionGroup, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.inline_config = inlineConfig;
        this.selection_group = selectionGroup;
        if (Internal.countNonNull(inlineConfig, selectionGroup) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of inline_config, selection_group may be non-null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrintPreviewConfigItem)) {
            return false;
        }
        PrintPreviewConfigItem printPreviewConfigItem = (PrintPreviewConfigItem) obj;
        return Intrinsics.e(unknownFields(), printPreviewConfigItem.unknownFields()) && Intrinsics.e(this.inline_config, printPreviewConfigItem.inline_config) && Intrinsics.e(this.selection_group, printPreviewConfigItem.selection_group);
    }

    public final InlineConfig getInline_config() {
        return this.inline_config;
    }

    public final SelectionGroup getSelection_group() {
        return this.selection_group;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        InlineConfig inlineConfig = this.inline_config;
        int iHashCode2 = (iHashCode + (inlineConfig != null ? inlineConfig.hashCode() : 0)) * 37;
        SelectionGroup selectionGroup = this.selection_group;
        int iHashCode3 = iHashCode2 + (selectionGroup != null ? selectionGroup.hashCode() : 0);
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
        InlineConfig inlineConfig = this.inline_config;
        if (inlineConfig != null) {
            arrayList.add("inline_config=" + inlineConfig);
        }
        SelectionGroup selectionGroup = this.selection_group;
        if (selectionGroup != null) {
            arrayList.add("selection_group=" + selectionGroup);
        }
        return CollectionsKt.b0(arrayList, ", ", "PrintPreviewConfigItem{", "}", null, 56);
    }

    public /* synthetic */ PrintPreviewConfigItem(InlineConfig inlineConfig, SelectionGroup selectionGroup, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : inlineConfig, (i2 & 2) != 0 ? null : selectionGroup, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public PrintPreviewConfigItem() {
        this(null, null, null, 7, null);
    }
}
