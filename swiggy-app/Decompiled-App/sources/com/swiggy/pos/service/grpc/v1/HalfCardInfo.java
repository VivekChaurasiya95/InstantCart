package com.swiggy.pos.service.grpc.v1;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/HalfCardInfo;", "Lcom/squareup/wire/Message;", "", "", "icon", EntityTileTextContainer.TITLE, Constants.SessionReplay.OFFLINE_KEY_BODY, "Lcom/swiggy/pos/service/grpc/v1/Button;", "button", "", "Lcom/swiggy/pos/service/grpc/v1/ActionItem;", "action_items", "analytics_context", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/pos/service/grpc/v1/Button;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "getTitle", "getBody", "Lcom/swiggy/pos/service/grpc/v1/Button;", "getButton", "()Lcom/swiggy/pos/service/grpc/v1/Button;", "getAnalytics_context", "Ljava/util/List;", "getAction_items", "()Ljava/util/List;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HalfCardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<HalfCardInfo> ADAPTER = new t(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HalfCardInfo.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.HalfCardInfo", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.ActionItem#ADAPTER", jsonName = "actionItems", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<ActionItem> action_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "analyticsContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String analytics_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String body;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Button#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Button button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public HalfCardInfo(String str, String str2, String str3, Button button, List list, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : button, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static HalfCardInfo a(HalfCardInfo halfCardInfo, Button button, List list, ByteString byteString) {
        String str = halfCardInfo.icon;
        String str2 = halfCardInfo.title;
        String str3 = halfCardInfo.body;
        String str4 = halfCardInfo.analytics_context;
        halfCardInfo.getClass();
        return new HalfCardInfo(str, str2, str3, button, list, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HalfCardInfo)) {
            return false;
        }
        HalfCardInfo halfCardInfo = (HalfCardInfo) obj;
        return Intrinsics.e(unknownFields(), halfCardInfo.unknownFields()) && Intrinsics.e(this.icon, halfCardInfo.icon) && Intrinsics.e(this.title, halfCardInfo.title) && Intrinsics.e(this.body, halfCardInfo.body) && Intrinsics.e(this.button, halfCardInfo.button) && Intrinsics.e(this.action_items, halfCardInfo.action_items) && Intrinsics.e(this.analytics_context, halfCardInfo.analytics_context);
    }

    @NotNull
    public final List<ActionItem> getAction_items() {
        return this.action_items;
    }

    @NotNull
    public final String getAnalytics_context() {
        return this.analytics_context;
    }

    @NotNull
    public final String getBody() {
        return this.body;
    }

    public final Button getButton() {
        return this.button;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon), 37, this.title), 37, this.body);
        Button button = this.button;
        int iHashCode = this.analytics_context.hashCode() + androidx.camera.camera2.internal.l.d((iB + (button != null ? button.hashCode() : 0)) * 37, 37, this.action_items);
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
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("body=", Internal.sanitize(this.body), arrayList);
        Button button = this.button;
        if (button != null) {
            arrayList.add("button=" + button);
        }
        if (!this.action_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("action_items=", arrayList, this.action_items);
        }
        com.google.android.gms.internal.ads.a.v("analytics_context=", Internal.sanitize(this.analytics_context), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "HalfCardInfo{", "}", null, 56);
    }

    public HalfCardInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public HalfCardInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, Button button, @NotNull List<ActionItem> list, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = str;
        this.title = str2;
        this.body = str3;
        this.button = button;
        this.analytics_context = str4;
        this.action_items = Internal.immutableCopyOf("action_items", list);
    }
}
