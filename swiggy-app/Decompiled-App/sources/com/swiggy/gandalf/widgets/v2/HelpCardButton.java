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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HelpCardButton;", "Lcom/squareup/wire/Message;", "", "", "button_text", "callout_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "button_text_color", "button_color", "", "enabled", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getButton_text", "()Ljava/lang/String;", "getCallout_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getButton_text_color", "getButton_color", "Z", "getEnabled", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HelpCardButton extends Message {

    @NotNull
    public static final ProtoAdapter<HelpCardButton> ADAPTER = new ka(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HelpCardButton.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HelpCardButton", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/help_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String button_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String button_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String button_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "calloutText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String callout_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean enabled;

    public /* synthetic */ HelpCardButton(String str, String str2, Cta cta, String str3, String str4, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static HelpCardButton a(HelpCardButton helpCardButton, Cta cta, ByteString byteString) {
        String str = helpCardButton.button_text;
        String str2 = helpCardButton.callout_text;
        String str3 = helpCardButton.button_text_color;
        String str4 = helpCardButton.button_color;
        boolean z = helpCardButton.enabled;
        helpCardButton.getClass();
        return new HelpCardButton(str, str2, cta, str3, str4, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HelpCardButton)) {
            return false;
        }
        HelpCardButton helpCardButton = (HelpCardButton) obj;
        return Intrinsics.e(unknownFields(), helpCardButton.unknownFields()) && Intrinsics.e(this.button_text, helpCardButton.button_text) && Intrinsics.e(this.callout_text, helpCardButton.callout_text) && Intrinsics.e(this.cta, helpCardButton.cta) && Intrinsics.e(this.button_text_color, helpCardButton.button_text_color) && Intrinsics.e(this.button_color, helpCardButton.button_color) && this.enabled == helpCardButton.enabled;
    }

    @NotNull
    public final String getButton_color() {
        return this.button_color;
    }

    @NotNull
    public final String getButton_text() {
        return this.button_text;
    }

    @NotNull
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    @NotNull
    public final String getCallout_text() {
        return this.callout_text;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.button_text), 37, this.callout_text);
        Cta cta = this.cta;
        int iHashCode = Boolean.hashCode(this.enabled) + defpackage.w.b(defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.button_text_color), 37, this.button_color);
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
        com.google.android.gms.internal.ads.a.v("button_text=", Internal.sanitize(this.button_text), arrayList);
        com.google.android.gms.internal.ads.a.v("callout_text=", Internal.sanitize(this.callout_text), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("button_text_color=", Internal.sanitize(this.button_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("button_color=", Internal.sanitize(this.button_color), arrayList);
        com.appsflyer.internal.k.y("enabled=", arrayList, this.enabled);
        return CollectionsKt.b0(arrayList, ", ", "HelpCardButton{", "}", null, 56);
    }

    public HelpCardButton() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    public HelpCardButton(@NotNull String str, @NotNull String str2, Cta cta, @NotNull String str3, @NotNull String str4, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.button_text = str;
        this.callout_text = str2;
        this.cta = cta;
        this.button_text_color = str3;
        this.button_color = str4;
        this.enabled = z;
    }
}
