package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/ActionCardItem;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/im/v1/ActionCardItemMeta;", "meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/im/v1/ActionCardItemMeta;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/ActionCardItemMeta;", "getMeta", "()Lcom/swiggy/im/v1/ActionCardItemMeta;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionCardItem extends Message {

    @NotNull
    public static final ProtoAdapter<ActionCardItem> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ActionCardItem.class), "type.googleapis.com/swiggy.im.v1.ActionCardItem", Syntax.PROTO_3, null, "swiggy/im/v1/action_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.ActionCardItemMeta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ActionCardItemMeta meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public /* synthetic */ ActionCardItem(String str, ActionCardItemMeta actionCardItemMeta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : actionCardItemMeta, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static ActionCardItem a(ActionCardItem actionCardItem, ActionCardItemMeta actionCardItemMeta, ByteString byteString) {
        String str = actionCardItem.title;
        actionCardItem.getClass();
        return new ActionCardItem(str, actionCardItemMeta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActionCardItem)) {
            return false;
        }
        ActionCardItem actionCardItem = (ActionCardItem) obj;
        return Intrinsics.e(unknownFields(), actionCardItem.unknownFields()) && Intrinsics.e(this.title, actionCardItem.title) && Intrinsics.e(this.meta, actionCardItem.meta);
    }

    public final ActionCardItemMeta getMeta() {
        return this.meta;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
        ActionCardItemMeta actionCardItemMeta = this.meta;
        int iHashCode = iB + (actionCardItemMeta != null ? actionCardItemMeta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        ActionCardItemMeta actionCardItemMeta = this.meta;
        if (actionCardItemMeta != null) {
            arrayList.add("meta=" + actionCardItemMeta);
        }
        return CollectionsKt.b0(arrayList, ", ", "ActionCardItem{", "}", null, 56);
    }

    public ActionCardItem() {
        this(null, null, null, 7, null);
    }

    public ActionCardItem(@NotNull String str, ActionCardItemMeta actionCardItemMeta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.meta = actionCardItemMeta;
    }
}
