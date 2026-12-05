package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/Comms;", "Lcom/squareup/wire/Message;", "", "", "asset_id", "Lcom/swiggy/gandalf/widgets/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Style;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getAsset_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getWidget_id", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Comms extends Message {

    @NotNull
    public static final ProtoAdapter<Comms> ADAPTER = new f1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Comms.class), "type.googleapis.com/swiggy.presentation.food.v2.Comms", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String asset_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final com.swiggy.gandalf.widgets.v2.Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String widget_id;

    public /* synthetic */ Comms(String str, com.swiggy.gandalf.widgets.v2.Style style, Cta cta, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Comms a(Comms comms, com.swiggy.gandalf.widgets.v2.Style style, Cta cta, ByteString byteString) {
        String str = comms.asset_id;
        String str2 = comms.widget_id;
        comms.getClass();
        return new Comms(str, style, cta, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Comms)) {
            return false;
        }
        Comms comms = (Comms) obj;
        return Intrinsics.e(unknownFields(), comms.unknownFields()) && Intrinsics.e(this.asset_id, comms.asset_id) && Intrinsics.e(this.style, comms.style) && Intrinsics.e(this.action, comms.action) && Intrinsics.e(this.widget_id, comms.widget_id);
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final String getAsset_id() {
        return this.asset_id;
    }

    public final com.swiggy.gandalf.widgets.v2.Style getStyle() {
        return this.style;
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
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.asset_id);
        com.swiggy.gandalf.widgets.v2.Style style = this.style;
        int iHashCode = (iB + (style != null ? style.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iHashCode2 = this.widget_id.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
        com.swiggy.gandalf.widgets.v2.Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Comms{", "}", null, 56);
    }

    public Comms() {
        this(null, null, null, null, null, 31, null);
    }

    public Comms(@NotNull String str, com.swiggy.gandalf.widgets.v2.Style style, Cta cta, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.asset_id = str;
        this.style = style;
        this.action = cta;
        this.widget_id = str2;
    }
}
