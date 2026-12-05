package com.swiggy.pos.service.grpc.v1;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.LotteCardInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010%R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/Messages;", "Lcom/squareup/wire/Message;", "", "", "type", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "icon", "", HexAttribute.HEX_ATTR_THREAD_PRI, "", "meta", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "lottie_info", "", "Lcom/swiggy/pos/service/grpc/v1/Button;", "buttons", "Lcom/swiggy/pos/service/grpc/v1/HalfCardInfo;", "half_card_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/Map;Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;Ljava/util/List;Lcom/swiggy/pos/service/grpc/v1/HalfCardInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTitle", "getDescription", "getIcon", "J", "getPriority", "()J", "Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "getLottie_info", "()Lcom/swiggy/gandalf/widgets/v2/LotteCardInfo;", "Lcom/swiggy/pos/service/grpc/v1/HalfCardInfo;", "getHalf_card_info", "()Lcom/swiggy/pos/service/grpc/v1/HalfCardInfo;", "Ljava/util/Map;", "getMeta", "()Ljava/util/Map;", "Ljava/util/List;", "getButtons", "()Ljava/util/List;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Messages extends Message {

    @NotNull
    public static final ProtoAdapter<Messages> ADAPTER = new x(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Messages.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Button#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 7, tag = 8)
    @NotNull
    private final List<Button> buttons;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.HalfCardInfo#ADAPTER", jsonName = "halfCardInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final HalfCardInfo half_card_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteCardInfo#ADAPTER", jsonName = "lottieInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final LotteCardInfo lottie_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 5, tag = 6)
    @NotNull
    private final Map<String, String> meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final long priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public Messages(String str, String str2, String str3, String str4, long j2, Map map, LotteCardInfo lotteCardInfo, List list, HalfCardInfo halfCardInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? 0L : j2, (i2 & 32) != 0 ? kotlin.collections.p0.c() : map, (i2 & 64) != 0 ? null : lotteCardInfo, (i2 & 128) != 0 ? EmptyList.f87280a : list, (i2 & 256) != 0 ? null : halfCardInfo, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static Messages a(Messages messages, LotteCardInfo lotteCardInfo, List list, HalfCardInfo halfCardInfo, ByteString byteString) {
        String str = messages.type;
        String str2 = messages.title;
        String str3 = messages.description;
        String str4 = messages.icon;
        long j2 = messages.priority;
        Map<String, String> map = messages.meta;
        messages.getClass();
        return new Messages(str, str2, str3, str4, j2, map, lotteCardInfo, list, halfCardInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Messages)) {
            return false;
        }
        Messages messages = (Messages) obj;
        return Intrinsics.e(unknownFields(), messages.unknownFields()) && Intrinsics.e(this.type, messages.type) && Intrinsics.e(this.title, messages.title) && Intrinsics.e(this.description, messages.description) && Intrinsics.e(this.icon, messages.icon) && this.priority == messages.priority && Intrinsics.e(this.meta, messages.meta) && Intrinsics.e(this.lottie_info, messages.lottie_info) && Intrinsics.e(this.buttons, messages.buttons) && Intrinsics.e(this.half_card_info, messages.half_card_info);
    }

    @NotNull
    public final List<Button> getButtons() {
        return this.buttons;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final HalfCardInfo getHalf_card_info() {
        return this.half_card_info;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final LotteCardInfo getLottie_info() {
        return this.lottie_info;
    }

    @NotNull
    public final Map<String, String> getMeta() {
        return this.meta;
    }

    public final long getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.activity.a.d(this.meta, androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.title), 37, this.description), 37, this.icon), 37, this.priority), 37);
        LotteCardInfo lotteCardInfo = this.lottie_info;
        int iD2 = androidx.camera.camera2.internal.l.d((iD + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37, 37, this.buttons);
        HalfCardInfo halfCardInfo = this.half_card_info;
        int iHashCode = iD2 + (halfCardInfo != null ? halfCardInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.o(this.priority, "priority=", arrayList);
        if (!this.meta.isEmpty()) {
            x0.A("meta=", this.meta, arrayList);
        }
        LotteCardInfo lotteCardInfo = this.lottie_info;
        if (lotteCardInfo != null) {
            arrayList.add("lottie_info=" + lotteCardInfo);
        }
        if (!this.buttons.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("buttons=", arrayList, this.buttons);
        }
        HalfCardInfo halfCardInfo = this.half_card_info;
        if (halfCardInfo != null) {
            arrayList.add("half_card_info=" + halfCardInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "Messages{", "}", null, 56);
    }

    public Messages() {
        this(null, null, null, null, 0L, null, null, null, null, null, 1023, null);
    }

    public Messages(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j2, @NotNull Map<String, String> map, LotteCardInfo lotteCardInfo, @NotNull List<Button> list, HalfCardInfo halfCardInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.title = str2;
        this.description = str3;
        this.icon = str4;
        this.priority = j2;
        this.lottie_info = lotteCardInfo;
        this.half_card_info = halfCardInfo;
        this.meta = Internal.immutableCopyOf("meta", map);
        this.buttons = Internal.immutableCopyOf("buttons", list);
    }
}
