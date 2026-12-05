package com.swiggy.pos.service.grpc.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.assure.v1.x0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0004\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/Button;", "Lcom/squareup/wire/Message;", "", "", "is_enabled", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "action", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "css_properties", "Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "type", "meta", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLcom/swiggy/pos/service/grpc/v1/ActionType;Ljava/lang/String;Ljava/util/Map;Lcom/swiggy/pos/service/grpc/v1/ButtonType;Ljava/util/Map;Ljava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "Lcom/swiggy/pos/service/grpc/v1/ActionType;", "getAction", "()Lcom/swiggy/pos/service/grpc/v1/ActionType;", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "getType", "()Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "getIcon", "Ljava/util/Map;", "getCss_properties", "()Ljava/util/Map;", "getMeta", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Button extends Message {

    @NotNull
    public static final ProtoAdapter<Button> ADAPTER = new j(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Button.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.ActionType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final ActionType action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cssProperties", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 3, tag = 4)
    @NotNull
    private final Map<String, String> css_properties;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 5, tag = 6)
    @NotNull
    private final Map<String, String> meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.ButtonType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final ButtonType type;

    public /* synthetic */ Button(boolean z, ActionType actionType, String str, Map map, ButtonType buttonType, Map map2, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? ActionType.ACTION_TYPE_INVALID.INSTANCE : actionType, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? kotlin.collections.p0.c() : map, (i2 & 16) != 0 ? ButtonType.BUTTON_TYPE_INVALID.INSTANCE : buttonType, (i2 & 32) != 0 ? kotlin.collections.p0.c() : map2, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static Button a(Button button, ByteString byteString) {
        boolean z = button.is_enabled;
        ActionType actionType = button.action;
        String str = button.text;
        Map<String, String> map = button.css_properties;
        ButtonType buttonType = button.type;
        Map<String, String> map2 = button.meta;
        String str2 = button.icon;
        button.getClass();
        return new Button(z, actionType, str, map, buttonType, map2, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Button)) {
            return false;
        }
        Button button = (Button) obj;
        return Intrinsics.e(unknownFields(), button.unknownFields()) && this.is_enabled == button.is_enabled && Intrinsics.e(this.action, button.action) && Intrinsics.e(this.text, button.text) && Intrinsics.e(this.css_properties, button.css_properties) && Intrinsics.e(this.type, button.type) && Intrinsics.e(this.meta, button.meta) && Intrinsics.e(this.icon, button.icon);
    }

    @NotNull
    public final ActionType getAction() {
        return this.action;
    }

    @NotNull
    public final Map<String, String> getCss_properties() {
        return this.css_properties;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final Map<String, String> getMeta() {
        return this.meta;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final ButtonType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.icon.hashCode() + androidx.activity.a.d(this.meta, (this.type.hashCode() + androidx.activity.a.d(this.css_properties, defpackage.w.b((this.action.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_enabled)) * 37, 37, this.text), 37)) * 37, 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final boolean getIs_enabled() {
        return this.is_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_enabled=", arrayList, this.is_enabled);
        arrayList.add("action=" + this.action);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        if (!this.css_properties.isEmpty()) {
            x0.A("css_properties=", this.css_properties, arrayList);
        }
        arrayList.add("type=" + this.type);
        if (!this.meta.isEmpty()) {
            x0.A("meta=", this.meta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Button{", "}", null, 56);
    }

    public Button() {
        this(false, null, null, null, null, null, null, null, 255, null);
    }

    public Button(boolean z, @NotNull ActionType actionType, @NotNull String str, @NotNull Map<String, String> map, @NotNull ButtonType buttonType, @NotNull Map<String, String> map2, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_enabled = z;
        this.action = actionType;
        this.text = str;
        this.type = buttonType;
        this.icon = str2;
        this.css_properties = Internal.immutableCopyOf("css_properties", map);
        this.meta = Internal.immutableCopyOf("meta", map2);
    }
}
