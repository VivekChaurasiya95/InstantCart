package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/IplMenuFloatyWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "anchor_icon", "background_color", "text_color", "Lcom/swiggy/gandalf/widgets/v2/PopupConfig;", "popup_config", "Lcom/swiggy/gandalf/widgets/v2/PollConfig;", "poll_config", "", "offer_end_timestamp", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "floaty_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PopupConfig;Lcom/swiggy/gandalf/widgets/v2/PollConfig;JLcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getAnchor_icon", "getBackground_color", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/PopupConfig;", "getPopup_config", "()Lcom/swiggy/gandalf/widgets/v2/PopupConfig;", "Lcom/swiggy/gandalf/widgets/v2/PollConfig;", "getPoll_config", "()Lcom/swiggy/gandalf/widgets/v2/PollConfig;", "J", "getOffer_end_timestamp", "()J", "Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "getFloaty_type", "()Lcom/swiggy/gandalf/widgets/v2/IplFloatyWidget$FloatyType;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IplMenuFloatyWidget extends Message {

    @NotNull
    public static final ProtoAdapter<IplMenuFloatyWidget> ADAPTER = new zb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IplMenuFloatyWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.IplMenuFloatyWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ipl_floaty_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "anchorIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String anchor_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IplFloatyWidget$FloatyType#ADAPTER", jsonName = "floatyType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final IplFloatyWidget.FloatyType floaty_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "offerEndTimestamp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final long offer_end_timestamp;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PollConfig#ADAPTER", jsonName = "pollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final PollConfig poll_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopupConfig#ADAPTER", jsonName = "popupConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final PopupConfig popup_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ IplMenuFloatyWidget(String str, String str2, String str3, String str4, PopupConfig popupConfig, PollConfig pollConfig, long j2, IplFloatyWidget.FloatyType floatyType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : popupConfig, (i2 & 32) != 0 ? null : pollConfig, (i2 & 64) != 0 ? 0L : j2, (i2 & 128) != 0 ? IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE : floatyType, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static IplMenuFloatyWidget a(IplMenuFloatyWidget iplMenuFloatyWidget, PopupConfig popupConfig, PollConfig pollConfig, ByteString byteString) {
        String str = iplMenuFloatyWidget.widget_id;
        String str2 = iplMenuFloatyWidget.anchor_icon;
        String str3 = iplMenuFloatyWidget.background_color;
        String str4 = iplMenuFloatyWidget.text_color;
        long j2 = iplMenuFloatyWidget.offer_end_timestamp;
        IplFloatyWidget.FloatyType floatyType = iplMenuFloatyWidget.floaty_type;
        iplMenuFloatyWidget.getClass();
        return new IplMenuFloatyWidget(str, str2, str3, str4, popupConfig, pollConfig, j2, floatyType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IplMenuFloatyWidget)) {
            return false;
        }
        IplMenuFloatyWidget iplMenuFloatyWidget = (IplMenuFloatyWidget) obj;
        return Intrinsics.e(unknownFields(), iplMenuFloatyWidget.unknownFields()) && Intrinsics.e(this.widget_id, iplMenuFloatyWidget.widget_id) && Intrinsics.e(this.anchor_icon, iplMenuFloatyWidget.anchor_icon) && Intrinsics.e(this.background_color, iplMenuFloatyWidget.background_color) && Intrinsics.e(this.text_color, iplMenuFloatyWidget.text_color) && Intrinsics.e(this.popup_config, iplMenuFloatyWidget.popup_config) && Intrinsics.e(this.poll_config, iplMenuFloatyWidget.poll_config) && this.offer_end_timestamp == iplMenuFloatyWidget.offer_end_timestamp && Intrinsics.e(this.floaty_type, iplMenuFloatyWidget.floaty_type);
    }

    @NotNull
    public final String getAnchor_icon() {
        return this.anchor_icon;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final IplFloatyWidget.FloatyType getFloaty_type() {
        return this.floaty_type;
    }

    public final long getOffer_end_timestamp() {
        return this.offer_end_timestamp;
    }

    public final PollConfig getPoll_config() {
        return this.poll_config;
    }

    public final PopupConfig getPopup_config() {
        return this.popup_config;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.anchor_icon), 37, this.background_color), 37, this.text_color);
        PopupConfig popupConfig = this.popup_config;
        int iHashCode = (iB + (popupConfig != null ? popupConfig.hashCode() : 0)) * 37;
        PollConfig pollConfig = this.poll_config;
        int iHashCode2 = this.floaty_type.hashCode() + androidx.camera.camera2.internal.l.c((iHashCode + (pollConfig != null ? pollConfig.hashCode() : 0)) * 37, 37, this.offer_end_timestamp);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("anchor_icon=", Internal.sanitize(this.anchor_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        PopupConfig popupConfig = this.popup_config;
        if (popupConfig != null) {
            arrayList.add("popup_config=" + popupConfig);
        }
        PollConfig pollConfig = this.poll_config;
        if (pollConfig != null) {
            arrayList.add("poll_config=" + pollConfig);
        }
        com.google.android.gms.internal.ads.a.o(this.offer_end_timestamp, "offer_end_timestamp=", arrayList);
        arrayList.add("floaty_type=" + this.floaty_type);
        return CollectionsKt.b0(arrayList, ", ", "IplMenuFloatyWidget{", "}", null, 56);
    }

    public IplMenuFloatyWidget() {
        this(null, null, null, null, null, null, 0L, null, null, 511, null);
    }

    public IplMenuFloatyWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, PopupConfig popupConfig, PollConfig pollConfig, long j2, @NotNull IplFloatyWidget.FloatyType floatyType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.anchor_icon = str2;
        this.background_color = str3;
        this.text_color = str4;
        this.popup_config = popupConfig;
        this.poll_config = pollConfig;
        this.offer_end_timestamp = j2;
        this.floaty_type = floatyType;
    }
}
