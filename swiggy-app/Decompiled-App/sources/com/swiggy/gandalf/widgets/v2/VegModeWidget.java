package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001a\u001bBE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "veg_mode_type", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo;", "popup_info", "toggle_off_deeplink", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getTitle", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "getVeg_mode_type", "()Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo;", "getPopup_info", "()Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo;", "getToggle_off_deeplink", "VegModeType", "PopupInfo", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VegModeWidget extends Message {

    @NotNull
    public static final ProtoAdapter<VegModeWidget> ADAPTER = new lq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VegModeWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.VegModeWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/veg_mode_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegModeWidget$PopupInfo#ADAPTER", jsonName = "popupInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final PopupInfo popup_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "toggleOffDeeplink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String toggle_off_deeplink;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegModeWidget$VegModeType#ADAPTER", jsonName = "vegModeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final VegModeType veg_mode_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ VegModeWidget(String str, String str2, VegModeType vegModeType, PopupInfo popupInfo, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE : vegModeType, (i2 & 8) != 0 ? null : popupInfo, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static VegModeWidget a(VegModeWidget vegModeWidget, PopupInfo popupInfo, ByteString byteString) {
        String str = vegModeWidget.widget_id;
        String str2 = vegModeWidget.title;
        VegModeType vegModeType = vegModeWidget.veg_mode_type;
        String str3 = vegModeWidget.toggle_off_deeplink;
        vegModeWidget.getClass();
        return new VegModeWidget(str, str2, vegModeType, popupInfo, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VegModeWidget)) {
            return false;
        }
        VegModeWidget vegModeWidget = (VegModeWidget) obj;
        return Intrinsics.e(unknownFields(), vegModeWidget.unknownFields()) && Intrinsics.e(this.widget_id, vegModeWidget.widget_id) && Intrinsics.e(this.title, vegModeWidget.title) && Intrinsics.e(this.veg_mode_type, vegModeWidget.veg_mode_type) && Intrinsics.e(this.popup_info, vegModeWidget.popup_info) && Intrinsics.e(this.toggle_off_deeplink, vegModeWidget.toggle_off_deeplink);
    }

    public final PopupInfo getPopup_info() {
        return this.popup_info;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getToggle_off_deeplink() {
        return this.toggle_off_deeplink;
    }

    @NotNull
    public final VegModeType getVeg_mode_type() {
        return this.veg_mode_type;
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
        int iHashCode = (this.veg_mode_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.title)) * 37;
        PopupInfo popupInfo = this.popup_info;
        int iHashCode2 = this.toggle_off_deeplink.hashCode() + ((iHashCode + (popupInfo != null ? popupInfo.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        arrayList.add("veg_mode_type=" + this.veg_mode_type);
        PopupInfo popupInfo = this.popup_info;
        if (popupInfo != null) {
            arrayList.add("popup_info=" + popupInfo);
        }
        com.google.android.gms.internal.ads.a.v("toggle_off_deeplink=", Internal.sanitize(this.toggle_off_deeplink), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "VegModeWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VEG_MODE_TYPE_INVALID", "VEG_MODE_TYPE_NONE", "VEG_MODE_TYPE_VEG_ITEM", "VEG_MODE_TYPE_PURE_VEG", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_NONE;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_PURE_VEG;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_VEG_ITEM;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class VegModeType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<VegModeType> ADAPTER = new pq(kotlin.jvm.internal.q.a(VegModeType.class), Syntax.PROTO_3, VEG_MODE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26814a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static VegModeType a(int i2) {
                if (i2 == 0) {
                    return VEG_MODE_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return VEG_MODE_TYPE_NONE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : VEG_MODE_TYPE_PURE_VEG.INSTANCE;
                }
                return VEG_MODE_TYPE_VEG_ITEM.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends VegModeType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.VegModeWidget.VegModeType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26796a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VEG_MODE_TYPE_INVALID extends VegModeType {

            @NotNull
            public static final VEG_MODE_TYPE_INVALID INSTANCE = new VEG_MODE_TYPE_INVALID();

            private VEG_MODE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VEG_MODE_TYPE_INVALID);
            }

            public final int hashCode() {
                return 403526780;
            }

            public final String toString() {
                return "VEG_MODE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_NONE;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VEG_MODE_TYPE_NONE extends VegModeType {

            @NotNull
            public static final VEG_MODE_TYPE_NONE INSTANCE = new VEG_MODE_TYPE_NONE();

            private VEG_MODE_TYPE_NONE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VEG_MODE_TYPE_NONE);
            }

            public final int hashCode() {
                return 855235251;
            }

            public final String toString() {
                return "VEG_MODE_TYPE_NONE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_PURE_VEG;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VEG_MODE_TYPE_PURE_VEG extends VegModeType {

            @NotNull
            public static final VEG_MODE_TYPE_PURE_VEG INSTANCE = new VEG_MODE_TYPE_PURE_VEG();

            private VEG_MODE_TYPE_PURE_VEG() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VEG_MODE_TYPE_PURE_VEG);
            }

            public final int hashCode() {
                return 746513324;
            }

            public final String toString() {
                return "VEG_MODE_TYPE_PURE_VEG";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType$VEG_MODE_TYPE_VEG_ITEM;", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$VegModeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VEG_MODE_TYPE_VEG_ITEM extends VegModeType {

            @NotNull
            public static final VEG_MODE_TYPE_VEG_ITEM INSTANCE = new VEG_MODE_TYPE_VEG_ITEM();

            private VEG_MODE_TYPE_VEG_ITEM() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VEG_MODE_TYPE_VEG_ITEM);
            }

            public final int hashCode() {
                return 1006717301;
            }

            public final String toString() {
                return "VEG_MODE_TYPE_VEG_ITEM";
            }
        }

        private VegModeType(int i2) {
            this.f26814a = i2;
        }

        @NotNull
        public static final VegModeType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26796a() {
            return this.f26814a;
        }

        public /* synthetic */ VegModeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001e\u001fB[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001c¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo$Options;", "options", "Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo$CheckboxOptions;", "checkbox_options", "subtitle", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getImage", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getSubtitle", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "getCheckbox_options", "Options", "CheckboxOptions", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class PopupInfo extends Message {

        @NotNull
        public static final ProtoAdapter<PopupInfo> ADAPTER = new nq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopupInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.VegModeWidget.PopupInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/veg_mode_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegModeWidget$PopupInfo$CheckboxOptions#ADAPTER", jsonName = "checkboxOptions", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
        @NotNull
        private final List<CheckboxOptions> checkbox_options;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegModeWidget$PopupInfo$Options#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
        @NotNull
        private final List<Options> options;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String subtitle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        public PopupInfo(String str, String str2, Cta cta, List list, List list2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static PopupInfo a(PopupInfo popupInfo, Cta cta, List list, List list2, ByteString byteString) {
            String str = popupInfo.title;
            String str2 = popupInfo.image;
            String str3 = popupInfo.subtitle;
            popupInfo.getClass();
            return new PopupInfo(str, str2, cta, list, list2, str3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PopupInfo)) {
                return false;
            }
            PopupInfo popupInfo = (PopupInfo) obj;
            return Intrinsics.e(unknownFields(), popupInfo.unknownFields()) && Intrinsics.e(this.title, popupInfo.title) && Intrinsics.e(this.image, popupInfo.image) && Intrinsics.e(this.cta, popupInfo.cta) && Intrinsics.e(this.options, popupInfo.options) && Intrinsics.e(this.checkbox_options, popupInfo.checkbox_options) && Intrinsics.e(this.subtitle, popupInfo.subtitle);
        }

        @NotNull
        public final List<CheckboxOptions> getCheckbox_options() {
            return this.checkbox_options;
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final String getImage() {
            return this.image;
        }

        @NotNull
        public final List<Options> getOptions() {
            return this.options;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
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
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.image);
            Cta cta = this.cta;
            int iHashCode = this.subtitle.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.options), 37, this.checkbox_options);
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
            com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            if (!this.options.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("options=", arrayList, this.options);
            }
            if (!this.checkbox_options.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("checkbox_options=", arrayList, this.checkbox_options);
            }
            com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "PopupInfo{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo$CheckboxOptions;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "field_", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getField_", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class CheckboxOptions extends Message {

            @NotNull
            public static final ProtoAdapter<CheckboxOptions> ADAPTER = new mq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CheckboxOptions.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.VegModeWidget.PopupInfo.CheckboxOptions", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/veg_mode_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "field", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String field_;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String text;

            public /* synthetic */ CheckboxOptions(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
            }

            public static CheckboxOptions a(CheckboxOptions checkboxOptions, ByteString byteString) {
                String str = checkboxOptions.text;
                String str2 = checkboxOptions.field_;
                checkboxOptions.getClass();
                return new CheckboxOptions(str, str2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof CheckboxOptions)) {
                    return false;
                }
                CheckboxOptions checkboxOptions = (CheckboxOptions) obj;
                return Intrinsics.e(unknownFields(), checkboxOptions.unknownFields()) && Intrinsics.e(this.text, checkboxOptions.text) && Intrinsics.e(this.field_, checkboxOptions.field_);
            }

            @NotNull
            public final String getField_() {
                return this.field_;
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
                int iHashCode = this.field_.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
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
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                com.google.android.gms.internal.ads.a.v("field_=", Internal.sanitize(this.field_), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "CheckboxOptions{", "}", null, 56);
            }

            public CheckboxOptions() {
                this(null, null, null, 7, null);
            }

            public CheckboxOptions(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.text = str;
                this.field_ = str2;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/VegModeWidget$PopupInfo$Options;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "action_deeplink", "transition_asset_id", "dark_theme_transition_asset_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getAction_deeplink", "getTransition_asset_id", "getDark_theme_transition_asset_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Options extends Message {

            @NotNull
            public static final ProtoAdapter<Options> ADAPTER = new oq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Options.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.VegModeWidget.PopupInfo.Options", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/veg_mode_widget.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "actionDeeplink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String action_deeplink;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "darkThemeTransitionAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String dark_theme_transition_asset_id;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String text;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "transitionAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String transition_asset_id;

            public /* synthetic */ Options(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
            }

            public static Options a(Options options, ByteString byteString) {
                String str = options.text;
                String str2 = options.action_deeplink;
                String str3 = options.transition_asset_id;
                String str4 = options.dark_theme_transition_asset_id;
                options.getClass();
                return new Options(str, str2, str3, str4, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Options)) {
                    return false;
                }
                Options options = (Options) obj;
                return Intrinsics.e(unknownFields(), options.unknownFields()) && Intrinsics.e(this.text, options.text) && Intrinsics.e(this.action_deeplink, options.action_deeplink) && Intrinsics.e(this.transition_asset_id, options.transition_asset_id) && Intrinsics.e(this.dark_theme_transition_asset_id, options.dark_theme_transition_asset_id);
            }

            @NotNull
            public final String getAction_deeplink() {
                return this.action_deeplink;
            }

            @NotNull
            public final String getDark_theme_transition_asset_id() {
                return this.dark_theme_transition_asset_id;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final String getTransition_asset_id() {
                return this.transition_asset_id;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.dark_theme_transition_asset_id.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.action_deeplink), 37, this.transition_asset_id);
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
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                com.google.android.gms.internal.ads.a.v("action_deeplink=", Internal.sanitize(this.action_deeplink), arrayList);
                com.google.android.gms.internal.ads.a.v("transition_asset_id=", Internal.sanitize(this.transition_asset_id), arrayList);
                com.google.android.gms.internal.ads.a.v("dark_theme_transition_asset_id=", Internal.sanitize(this.dark_theme_transition_asset_id), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "Options{", "}", null, 56);
            }

            public Options() {
                this(null, null, null, null, null, 31, null);
            }

            public Options(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.text = str;
                this.action_deeplink = str2;
                this.transition_asset_id = str3;
                this.dark_theme_transition_asset_id = str4;
            }
        }

        public PopupInfo() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public PopupInfo(@NotNull String str, @NotNull String str2, Cta cta, @NotNull List<Options> list, @NotNull List<CheckboxOptions> list2, @NotNull String str3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.image = str2;
            this.cta = cta;
            this.subtitle = str3;
            this.options = Internal.immutableCopyOf("options", list);
            this.checkbox_options = Internal.immutableCopyOf("checkbox_options", list2);
        }
    }

    public VegModeWidget() {
        this(null, null, null, null, null, null, 63, null);
    }

    public VegModeWidget(@NotNull String str, @NotNull String str2, @NotNull VegModeType vegModeType, PopupInfo popupInfo, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.title = str2;
        this.veg_mode_type = vegModeType;
        this.popup_info = popupInfo;
        this.toggle_off_deeplink = str3;
    }
}
