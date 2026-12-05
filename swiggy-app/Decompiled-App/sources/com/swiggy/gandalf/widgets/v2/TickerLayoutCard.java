package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard$TickerCardInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard$ItemStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard$ItemStyle;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "TickerCardInfo", "ItemStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TickerLayoutCard extends Message {

    @NotNull
    public static final ProtoAdapter<TickerLayoutCard> ADAPTER = new mp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TickerLayoutCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TickerLayoutCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TickerLayoutCard$TickerCardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<TickerCardInfo> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TickerLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ItemStyle style;

    public TickerLayoutCard(List list, ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TickerLayoutCard)) {
            return false;
        }
        TickerLayoutCard tickerLayoutCard = (TickerLayoutCard) obj;
        return Intrinsics.e(unknownFields(), tickerLayoutCard.unknownFields()) && Intrinsics.e(this.info, tickerLayoutCard.info) && Intrinsics.e(this.style, tickerLayoutCard.style);
    }

    @NotNull
    public final List<TickerCardInfo> getInfo() {
        return this.info;
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        ItemStyle itemStyle = this.style;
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
        ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            arrayList.add("style=" + itemStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "TickerLayoutCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard$ItemStyle;", "Lcom/squareup/wire/Message;", "", "", "num_of_lines", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, "Lokio/ByteString;", "unknownFields", "<init>", "(ILcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "I", "getNum_of_lines", "()I", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ItemStyle> ADAPTER = new np(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TickerLayoutCard.ItemStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "numOfLines", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final int num_of_lines;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension width;

        public /* synthetic */ ItemStyle(int i2, Dimension dimension, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : dimension, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static ItemStyle a(ItemStyle itemStyle, Dimension dimension, ByteString byteString) {
            int i2 = itemStyle.num_of_lines;
            itemStyle.getClass();
            return new ItemStyle(i2, dimension, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemStyle)) {
                return false;
            }
            ItemStyle itemStyle = (ItemStyle) obj;
            return Intrinsics.e(unknownFields(), itemStyle.unknownFields()) && this.num_of_lines == itemStyle.num_of_lines && Intrinsics.e(this.width, itemStyle.width);
        }

        public final int getNum_of_lines() {
            return this.num_of_lines;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = androidx.camera.camera2.internal.l.b(this.num_of_lines, unknownFields().hashCode() * 37, 37);
            Dimension dimension = this.width;
            int iHashCode = iB + (dimension != null ? dimension.hashCode() : 0);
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
            com.appsflyer.internal.k.q(this.num_of_lines, "num_of_lines=", arrayList);
            Dimension dimension = this.width;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ItemStyle{", "}", null, 56);
        }

        public ItemStyle() {
            this(0, null, null, 7, null);
        }

        public ItemStyle(int i2, Dimension dimension, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.num_of_lines = i2;
            this.width = dimension;
        }
    }

    public TickerLayoutCard(@NotNull List<TickerCardInfo> list, ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = itemStyle;
        this.info = Internal.immutableCopyOf("info", list);
    }

    public TickerLayoutCard() {
        this(null, null, null, 7, null);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TickerLayoutCard$TickerCardInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "image_id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getImage_id", "getText", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TickerCardInfo extends Message {

        @NotNull
        public static final ProtoAdapter<TickerCardInfo> ADAPTER = new op(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TickerCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TickerLayoutCard.TickerCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Cta action;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text;

        public /* synthetic */ TickerCardInfo(String str, String str2, String str3, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static TickerCardInfo a(TickerCardInfo tickerCardInfo, Cta cta, ByteString byteString) {
            String str = tickerCardInfo.id;
            String str2 = tickerCardInfo.image_id;
            String str3 = tickerCardInfo.text;
            tickerCardInfo.getClass();
            return new TickerCardInfo(str, str2, str3, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TickerCardInfo)) {
                return false;
            }
            TickerCardInfo tickerCardInfo = (TickerCardInfo) obj;
            return Intrinsics.e(unknownFields(), tickerCardInfo.unknownFields()) && Intrinsics.e(this.id, tickerCardInfo.id) && Intrinsics.e(this.image_id, tickerCardInfo.image_id) && Intrinsics.e(this.text, tickerCardInfo.text) && Intrinsics.e(this.action, tickerCardInfo.action);
        }

        public final Cta getAction() {
            return this.action;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.image_id), 37, this.text);
            Cta cta = this.action;
            int iHashCode = iB + (cta != null ? cta.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "TickerCardInfo{", "}", null, 56);
        }

        public TickerCardInfo() {
            this(null, null, null, null, null, 31, null);
        }

        public TickerCardInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.image_id = str2;
            this.text = str3;
            this.action = cta;
        }
    }
}
