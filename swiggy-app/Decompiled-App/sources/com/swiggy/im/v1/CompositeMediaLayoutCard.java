package com.swiggy.im.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/CompositeMediaLayoutCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/im/v1/CardInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CompositeMediaLayoutCard extends Message {

    @NotNull
    public static final ProtoAdapter<CompositeMediaLayoutCard> ADAPTER = new t(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CompositeMediaLayoutCard.class), "type.googleapis.com/swiggy.im.v1.CompositeMediaLayoutCard", Syntax.PROTO_3, null, "swiggy/im/v1/composite_media_layout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.CardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<CardInfo> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ImageInfoLayoutCard.ItemStyle style;

    public CompositeMediaLayoutCard(List list, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CompositeMediaLayoutCard)) {
            return false;
        }
        CompositeMediaLayoutCard compositeMediaLayoutCard = (CompositeMediaLayoutCard) obj;
        return Intrinsics.e(unknownFields(), compositeMediaLayoutCard.unknownFields()) && Intrinsics.e(this.info, compositeMediaLayoutCard.info) && Intrinsics.e(this.style, compositeMediaLayoutCard.style);
    }

    @NotNull
    public final List<CardInfo> getInfo() {
        return this.info;
    }

    public final ImageInfoLayoutCard.ItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        int iHashCode = iD + (itemStyle != null ? itemStyle.hashCode() : 0);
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
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CompositeMediaLayoutCard{", "}", null, 56);
    }

    public CompositeMediaLayoutCard(@NotNull List<CardInfo> list, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = itemStyle;
        this.info = Internal.immutableCopyOf("info", list);
    }

    public CompositeMediaLayoutCard() {
        this(null, null, null, 7, null);
    }
}
