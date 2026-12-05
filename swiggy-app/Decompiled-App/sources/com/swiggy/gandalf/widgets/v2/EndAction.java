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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EndAction;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;", "popup_info", "", "remove_widget", "screen_refresh", "Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;", "screen_refresh_config", "widget_refresh_config", "card_refresh_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;", "getPopup_info", "()Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget$PopupInfo;", "Ljava/lang/Boolean;", "getRemove_widget", "()Ljava/lang/Boolean;", "getScreen_refresh", "Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;", "getScreen_refresh_config", "()Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;", "getWidget_refresh_config", "getCard_refresh_config", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EndAction extends Message {

    @NotNull
    public static final ProtoAdapter<EndAction> ADAPTER = new e6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EndAction.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.EndAction", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_data.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefreshConfig#ADAPTER", jsonName = "cardRefreshConfig", oneofName = "end_action", schemaIndex = 6, tag = 7)
    private final RefreshConfig card_refresh_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", oneofName = "end_action", schemaIndex = 0, tag = 1)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeDropWidget$PopupInfo#ADAPTER", jsonName = "popupInfo", oneofName = "end_action", schemaIndex = 1, tag = 2)
    private final ThemeDropWidget.PopupInfo popup_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "removeWidget", oneofName = "end_action", schemaIndex = 2, tag = 3)
    private final Boolean remove_widget;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "screenRefresh", oneofName = "end_action", schemaIndex = 3, tag = 4)
    private final Boolean screen_refresh;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefreshConfig#ADAPTER", jsonName = "screenRefreshConfig", oneofName = "end_action", schemaIndex = 4, tag = 5)
    private final RefreshConfig screen_refresh_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefreshConfig#ADAPTER", jsonName = "widgetRefreshConfig", oneofName = "end_action", schemaIndex = 5, tag = 6)
    private final RefreshConfig widget_refresh_config;

    public /* synthetic */ EndAction(Cta cta, ThemeDropWidget.PopupInfo popupInfo, Boolean bool, Boolean bool2, RefreshConfig refreshConfig, RefreshConfig refreshConfig2, RefreshConfig refreshConfig3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? null : popupInfo, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : bool2, (i2 & 16) != 0 ? null : refreshConfig, (i2 & 32) != 0 ? null : refreshConfig2, (i2 & 64) != 0 ? null : refreshConfig3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static EndAction a(EndAction endAction, Cta cta, ThemeDropWidget.PopupInfo popupInfo, RefreshConfig refreshConfig, RefreshConfig refreshConfig2, RefreshConfig refreshConfig3, ByteString byteString) {
        Boolean bool = endAction.remove_widget;
        Boolean bool2 = endAction.screen_refresh;
        endAction.getClass();
        return new EndAction(cta, popupInfo, bool, bool2, refreshConfig, refreshConfig2, refreshConfig3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EndAction)) {
            return false;
        }
        EndAction endAction = (EndAction) obj;
        return Intrinsics.e(unknownFields(), endAction.unknownFields()) && Intrinsics.e(this.cta, endAction.cta) && Intrinsics.e(this.popup_info, endAction.popup_info) && Intrinsics.e(this.remove_widget, endAction.remove_widget) && Intrinsics.e(this.screen_refresh, endAction.screen_refresh) && Intrinsics.e(this.screen_refresh_config, endAction.screen_refresh_config) && Intrinsics.e(this.widget_refresh_config, endAction.widget_refresh_config) && Intrinsics.e(this.card_refresh_config, endAction.card_refresh_config);
    }

    public final RefreshConfig getCard_refresh_config() {
        return this.card_refresh_config;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final ThemeDropWidget.PopupInfo getPopup_info() {
        return this.popup_info;
    }

    public final Boolean getRemove_widget() {
        return this.remove_widget;
    }

    public final Boolean getScreen_refresh() {
        return this.screen_refresh;
    }

    public final RefreshConfig getScreen_refresh_config() {
        return this.screen_refresh_config;
    }

    public final RefreshConfig getWidget_refresh_config() {
        return this.widget_refresh_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Cta cta = this.cta;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        ThemeDropWidget.PopupInfo popupInfo = this.popup_info;
        int iHashCode3 = (iHashCode2 + (popupInfo != null ? popupInfo.hashCode() : 0)) * 37;
        Boolean bool = this.remove_widget;
        int iHashCode4 = (iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 37;
        Boolean bool2 = this.screen_refresh;
        int iHashCode5 = (iHashCode4 + (bool2 != null ? bool2.hashCode() : 0)) * 37;
        RefreshConfig refreshConfig = this.screen_refresh_config;
        int iHashCode6 = (iHashCode5 + (refreshConfig != null ? refreshConfig.hashCode() : 0)) * 37;
        RefreshConfig refreshConfig2 = this.widget_refresh_config;
        int iHashCode7 = (iHashCode6 + (refreshConfig2 != null ? refreshConfig2.hashCode() : 0)) * 37;
        RefreshConfig refreshConfig3 = this.card_refresh_config;
        int iHashCode8 = iHashCode7 + (refreshConfig3 != null ? refreshConfig3.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        ThemeDropWidget.PopupInfo popupInfo = this.popup_info;
        if (popupInfo != null) {
            arrayList.add("popup_info=" + popupInfo);
        }
        Boolean bool = this.remove_widget;
        if (bool != null) {
            arrayList.add("remove_widget=" + bool);
        }
        Boolean bool2 = this.screen_refresh;
        if (bool2 != null) {
            arrayList.add("screen_refresh=" + bool2);
        }
        RefreshConfig refreshConfig = this.screen_refresh_config;
        if (refreshConfig != null) {
            arrayList.add("screen_refresh_config=" + refreshConfig);
        }
        RefreshConfig refreshConfig2 = this.widget_refresh_config;
        if (refreshConfig2 != null) {
            arrayList.add("widget_refresh_config=" + refreshConfig2);
        }
        RefreshConfig refreshConfig3 = this.card_refresh_config;
        if (refreshConfig3 != null) {
            arrayList.add("card_refresh_config=" + refreshConfig3);
        }
        return CollectionsKt.b0(arrayList, ", ", "EndAction{", "}", null, 56);
    }

    public EndAction() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public EndAction(Cta cta, ThemeDropWidget.PopupInfo popupInfo, Boolean bool, Boolean bool2, RefreshConfig refreshConfig, RefreshConfig refreshConfig2, RefreshConfig refreshConfig3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta = cta;
        this.popup_info = popupInfo;
        this.remove_widget = bool;
        this.screen_refresh = bool2;
        this.screen_refresh_config = refreshConfig;
        this.widget_refresh_config = refreshConfig2;
        this.card_refresh_config = refreshConfig3;
        if (Internal.countNonNull(cta, popupInfo, bool, bool2, refreshConfig, refreshConfig2, refreshConfig3) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of cta, popup_info, remove_widget, screen_refresh, screen_refresh_config, widget_refresh_config, card_refresh_config may be non-null");
        throw null;
    }
}
