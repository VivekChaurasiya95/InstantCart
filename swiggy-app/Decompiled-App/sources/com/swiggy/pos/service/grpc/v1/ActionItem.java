package com.swiggy.pos.service.grpc.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b#\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ActionItem;", "Lcom/squareup/wire/Message;", "", "", "icon", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "cta_image_id", "cta_link", "", "show_loader", "", "loader_current_value", "loader_max_value", "analytics_context", "Lcom/swiggy/gandalf/widgets/v2/HalfCardInfo;", "half_card_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/HalfCardInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "getText", "getSub_text", "getCta_image_id", "getCta_link", "Z", "getShow_loader", "()Z", "I", "getLoader_current_value", "()I", "getLoader_max_value", "getAnalytics_context", "Lcom/swiggy/gandalf/widgets/v2/HalfCardInfo;", "getHalf_card_info", "()Lcom/swiggy/gandalf/widgets/v2/HalfCardInfo;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionItem extends Message {

    @NotNull
    public static final ProtoAdapter<ActionItem> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ActionItem.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.ActionItem", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "analyticsContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String analytics_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String cta_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaLink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String cta_link;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HalfCardInfo#ADAPTER", jsonName = "halfCardInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final com.swiggy.gandalf.widgets.v2.HalfCardInfo half_card_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "loaderCurrentValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int loader_current_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "loaderMaxValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int loader_max_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showLoader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean show_loader;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    public /* synthetic */ ActionItem(String str, String str2, String str3, String str4, String str5, boolean z, int i2, int i3, String str6, com.swiggy.gandalf.widgets.v2.HalfCardInfo halfCardInfo, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? "" : str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? "" : str5, (i4 & 32) != 0 ? false : z, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? "" : str6, (i4 & 512) != 0 ? null : halfCardInfo, (i4 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static ActionItem a(ActionItem actionItem, com.swiggy.gandalf.widgets.v2.HalfCardInfo halfCardInfo, ByteString byteString) {
        String str = actionItem.icon;
        String str2 = actionItem.text;
        String str3 = actionItem.sub_text;
        String str4 = actionItem.cta_image_id;
        String str5 = actionItem.cta_link;
        boolean z = actionItem.show_loader;
        int i2 = actionItem.loader_current_value;
        int i3 = actionItem.loader_max_value;
        String str6 = actionItem.analytics_context;
        actionItem.getClass();
        return new ActionItem(str, str2, str3, str4, str5, z, i2, i3, str6, halfCardInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActionItem)) {
            return false;
        }
        ActionItem actionItem = (ActionItem) obj;
        return Intrinsics.e(unknownFields(), actionItem.unknownFields()) && Intrinsics.e(this.icon, actionItem.icon) && Intrinsics.e(this.text, actionItem.text) && Intrinsics.e(this.sub_text, actionItem.sub_text) && Intrinsics.e(this.cta_image_id, actionItem.cta_image_id) && Intrinsics.e(this.cta_link, actionItem.cta_link) && this.show_loader == actionItem.show_loader && this.loader_current_value == actionItem.loader_current_value && this.loader_max_value == actionItem.loader_max_value && Intrinsics.e(this.analytics_context, actionItem.analytics_context) && Intrinsics.e(this.half_card_info, actionItem.half_card_info);
    }

    @NotNull
    public final String getAnalytics_context() {
        return this.analytics_context;
    }

    @NotNull
    public final String getCta_image_id() {
        return this.cta_image_id;
    }

    @NotNull
    public final String getCta_link() {
        return this.cta_link;
    }

    public final com.swiggy.gandalf.widgets.v2.HalfCardInfo getHalf_card_info() {
        return this.half_card_info;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getLoader_current_value() {
        return this.loader_current_value;
    }

    public final int getLoader_max_value() {
        return this.loader_max_value;
    }

    public final boolean getShow_loader() {
        return this.show_loader;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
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
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.loader_max_value, androidx.camera.camera2.internal.l.b(this.loader_current_value, defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon), 37, this.text), 37, this.sub_text), 37, this.cta_image_id), 37, this.cta_link), 37, this.show_loader), 37), 37), 37, this.analytics_context);
        com.swiggy.gandalf.widgets.v2.HalfCardInfo halfCardInfo = this.half_card_info;
        int iHashCode = iB + (halfCardInfo != null ? halfCardInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("cta_image_id=", Internal.sanitize(this.cta_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("cta_link=", Internal.sanitize(this.cta_link), arrayList);
        com.appsflyer.internal.k.y("show_loader=", arrayList, this.show_loader);
        com.appsflyer.internal.k.q(this.loader_current_value, "loader_current_value=", arrayList);
        com.appsflyer.internal.k.q(this.loader_max_value, "loader_max_value=", arrayList);
        com.google.android.gms.internal.ads.a.v("analytics_context=", Internal.sanitize(this.analytics_context), arrayList);
        com.swiggy.gandalf.widgets.v2.HalfCardInfo halfCardInfo = this.half_card_info;
        if (halfCardInfo != null) {
            arrayList.add("half_card_info=" + halfCardInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "ActionItem{", "}", null, 56);
    }

    public ActionItem() {
        this(null, null, null, null, null, false, 0, 0, null, null, null, 2047, null);
    }

    public ActionItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z, int i2, int i3, @NotNull String str6, com.swiggy.gandalf.widgets.v2.HalfCardInfo halfCardInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = str;
        this.text = str2;
        this.sub_text = str3;
        this.cta_image_id = str4;
        this.cta_link = str5;
        this.show_loader = z;
        this.loader_current_value = i2;
        this.loader_max_value = i3;
        this.analytics_context = str6;
        this.half_card_info = halfCardInfo;
    }
}
