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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "super_button_type", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "state", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonLoaderType;", "loader_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "icon_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;Lcom/swiggy/gandalf/widgets/v2/SuperButtonLoaderType;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "getSuper_button_type", "()Lcom/swiggy/gandalf/widgets/v2/SuperButtonType;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "getState", "()Lcom/swiggy/gandalf/widgets/v2/SuperButtonState;", "Lcom/swiggy/gandalf/widgets/v2/SuperButtonLoaderType;", "getLoader_type", "()Lcom/swiggy/gandalf/widgets/v2/SuperButtonLoaderType;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/lang/String;", "getIcon_id", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuperButton extends Message {

    @NotNull
    public static final ProtoAdapter<SuperButton> ADAPTER = new ln(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SuperButton.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SuperButton", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_button.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String icon_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButtonLoaderType#ADAPTER", jsonName = "loaderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final SuperButtonLoaderType loader_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButtonState#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final SuperButtonState state;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SuperButtonType#ADAPTER", jsonName = "superButtonType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final SuperButtonType super_button_type;

    public /* synthetic */ SuperButton(Cta cta, SuperButtonType superButtonType, SuperButtonState superButtonState, SuperButtonLoaderType superButtonLoaderType, Analytics analytics, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? SuperButtonType.SUPER_BUTTON_TYPE_INVALID.INSTANCE : superButtonType, (i2 & 4) != 0 ? SuperButtonState.SUPER_BUTTON_STATE_INVALID.INSTANCE : superButtonState, (i2 & 8) != 0 ? SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INVALID.INSTANCE : superButtonLoaderType, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? "" : str, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static SuperButton a(SuperButton superButton, Cta cta, Analytics analytics, ByteString byteString) {
        SuperButtonType superButtonType = superButton.super_button_type;
        SuperButtonState superButtonState = superButton.state;
        SuperButtonLoaderType superButtonLoaderType = superButton.loader_type;
        String str = superButton.icon_id;
        superButton.getClass();
        return new SuperButton(cta, superButtonType, superButtonState, superButtonLoaderType, analytics, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuperButton)) {
            return false;
        }
        SuperButton superButton = (SuperButton) obj;
        return Intrinsics.e(unknownFields(), superButton.unknownFields()) && Intrinsics.e(this.cta, superButton.cta) && Intrinsics.e(this.super_button_type, superButton.super_button_type) && Intrinsics.e(this.state, superButton.state) && Intrinsics.e(this.loader_type, superButton.loader_type) && Intrinsics.e(this.analytics, superButton.analytics) && Intrinsics.e(this.icon_id, superButton.icon_id);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getIcon_id() {
        return this.icon_id;
    }

    @NotNull
    public final SuperButtonLoaderType getLoader_type() {
        return this.loader_type;
    }

    @NotNull
    public final SuperButtonState getState() {
        return this.state;
    }

    @NotNull
    public final SuperButtonType getSuper_button_type() {
        return this.super_button_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Cta cta = this.cta;
        int iHashCode2 = (this.loader_type.hashCode() + ((this.state.hashCode() + ((this.super_button_type.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37)) * 37)) * 37)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = this.icon_id.hashCode() + ((iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37);
        this.hashCode = iHashCode3;
        return iHashCode3;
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
        arrayList.add("super_button_type=" + this.super_button_type);
        arrayList.add("state=" + this.state);
        arrayList.add("loader_type=" + this.loader_type);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SuperButton{", "}", null, 56);
    }

    public SuperButton() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public SuperButton(Cta cta, @NotNull SuperButtonType superButtonType, @NotNull SuperButtonState superButtonState, @NotNull SuperButtonLoaderType superButtonLoaderType, Analytics analytics, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta = cta;
        this.super_button_type = superButtonType;
        this.state = superButtonState;
        this.loader_type = superButtonLoaderType;
        this.analytics = analytics;
        this.icon_id = str;
    }
}
