package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionableInfoPanel;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "widget_padding", "", "Lcom/swiggy/gandalf/widgets/v2/ActionableInfoItem;", "actions", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getWidget_padding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionableInfoPanel extends Message {

    @NotNull
    public static final ProtoAdapter<ActionableInfoPanel> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ActionableInfoPanel.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ActionableInfoPanel", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/actionable_info_panel.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ActionableInfoItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 5)
    @NotNull
    private final List<ActionableInfoItem> actions;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", jsonName = "widgetPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Padding widget_padding;

    public ActionableInfoPanel(String str, Padding padding, List list, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : padding, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : analytics, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ActionableInfoPanel a(ActionableInfoPanel actionableInfoPanel, Padding padding, List list, Analytics analytics, ByteString byteString) {
        String str = actionableInfoPanel.id;
        actionableInfoPanel.getClass();
        return new ActionableInfoPanel(str, padding, list, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActionableInfoPanel)) {
            return false;
        }
        ActionableInfoPanel actionableInfoPanel = (ActionableInfoPanel) obj;
        return Intrinsics.e(unknownFields(), actionableInfoPanel.unknownFields()) && Intrinsics.e(this.id, actionableInfoPanel.id) && Intrinsics.e(this.widget_padding, actionableInfoPanel.widget_padding) && Intrinsics.e(this.actions, actionableInfoPanel.actions) && Intrinsics.e(this.analytics, actionableInfoPanel.analytics);
    }

    @NotNull
    public final List<ActionableInfoItem> getActions() {
        return this.actions;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Padding getWidget_padding() {
        return this.widget_padding;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        Padding padding = this.widget_padding;
        int iD = androidx.camera.camera2.internal.l.d((iB + (padding != null ? padding.hashCode() : 0)) * 37, 37, this.actions);
        Analytics analytics = this.analytics;
        int iHashCode = iD + (analytics != null ? analytics.hashCode() : 0);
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
        Padding padding = this.widget_padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("widget_padding=", padding, arrayList);
        }
        if (!this.actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("actions=", arrayList, this.actions);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ActionableInfoPanel{", "}", null, 56);
    }

    public ActionableInfoPanel() {
        this(null, null, null, null, null, 31, null);
    }

    public ActionableInfoPanel(@NotNull String str, Padding padding, @NotNull List<ActionableInfoItem> list, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.widget_padding = padding;
        this.analytics = analytics;
        this.actions = Internal.immutableCopyOf("actions", list);
    }
}
