package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/ButtonInfo;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/presentation/food/v2/CTAType;", "cta_type", "button_text_color", "button_color", "Lcom/swiggy/presentation/food/v2/ButtonType;", "button_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/CTAType;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/ButtonType;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/CTAType;", "getCta_type", "()Lcom/swiggy/presentation/food/v2/CTAType;", "getButton_text_color", "getButton_color", "Lcom/swiggy/presentation/food/v2/ButtonType;", "getButton_type", "()Lcom/swiggy/presentation/food/v2/ButtonType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ButtonInfo extends Message {

    @NotNull
    public static final ProtoAdapter<ButtonInfo> ADAPTER = new f0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ButtonInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.ButtonInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offers_menu_progressbar_nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String button_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "buttonTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String button_text_color;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ButtonType#ADAPTER", jsonName = "buttonType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final ButtonType button_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CTAType#ADAPTER", jsonName = "ctaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final CTAType cta_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ ButtonInfo(String str, CTAType cTAType, String str2, String str3, ButtonType buttonType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CTAType.CTA_TYPE_INVALID.INSTANCE : cTAType, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ButtonType.BUTTON_TYPE_INVALID.INSTANCE : buttonType, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static ButtonInfo a(ButtonInfo buttonInfo, ByteString byteString) {
        String str = buttonInfo.text;
        CTAType cTAType = buttonInfo.cta_type;
        String str2 = buttonInfo.button_text_color;
        String str3 = buttonInfo.button_color;
        ButtonType buttonType = buttonInfo.button_type;
        buttonInfo.getClass();
        return new ButtonInfo(str, cTAType, str2, str3, buttonType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ButtonInfo)) {
            return false;
        }
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        return Intrinsics.e(unknownFields(), buttonInfo.unknownFields()) && Intrinsics.e(this.text, buttonInfo.text) && Intrinsics.e(this.cta_type, buttonInfo.cta_type) && Intrinsics.e(this.button_text_color, buttonInfo.button_text_color) && Intrinsics.e(this.button_color, buttonInfo.button_color) && Intrinsics.e(this.button_type, buttonInfo.button_type);
    }

    @NotNull
    public final String getButton_color() {
        return this.button_color;
    }

    @NotNull
    public final String getButton_text_color() {
        return this.button_text_color;
    }

    @NotNull
    public final ButtonType getButton_type() {
        return this.button_type;
    }

    @NotNull
    public final CTAType getCta_type() {
        return this.cta_type;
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
        int iHashCode = this.button_type.hashCode() + defpackage.w.b(defpackage.w.b((this.cta_type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text)) * 37, 37, this.button_text_color), 37, this.button_color);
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
        arrayList.add("cta_type=" + this.cta_type);
        com.google.android.gms.internal.ads.a.v("button_text_color=", Internal.sanitize(this.button_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("button_color=", Internal.sanitize(this.button_color), arrayList);
        arrayList.add("button_type=" + this.button_type);
        return CollectionsKt.b0(arrayList, ", ", "ButtonInfo{", "}", null, 56);
    }

    public ButtonInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ButtonInfo(@NotNull String str, @NotNull CTAType cTAType, @NotNull String str2, @NotNull String str3, @NotNull ButtonType buttonType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.cta_type = cTAType;
        this.button_text_color = str2;
        this.button_color = str3;
        this.button_type = buttonType;
    }
}
