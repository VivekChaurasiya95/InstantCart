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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperPlanValidityWidget;", "Lcom/squareup/wire/Message;", "", "", "super_status", "validity_message", "background_color", "text_color", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "alignment", "super_status_text_color", "super_status_background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSuper_status", "()Ljava/lang/String;", "getValidity_message", "getBackground_color", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/Label$Alignment;", "getSuper_status_text_color", "getSuper_status_background_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuperPlanValidityWidget extends Message {

    @NotNull
    public static final ProtoAdapter<SuperPlanValidityWidget> ADAPTER = new pn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SuperPlanValidityWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SuperPlanValidityWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label$Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final Label.Alignment alignment;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String super_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superStatusBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String super_status_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superStatusTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String super_status_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "validityMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String validity_message;

    public /* synthetic */ SuperPlanValidityWidget(String str, String str2, String str3, String str4, Label.Alignment alignment, String str5, String str6, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? Label.Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static SuperPlanValidityWidget a(SuperPlanValidityWidget superPlanValidityWidget, ByteString byteString) {
        String str = superPlanValidityWidget.super_status;
        String str2 = superPlanValidityWidget.validity_message;
        String str3 = superPlanValidityWidget.background_color;
        String str4 = superPlanValidityWidget.text_color;
        Label.Alignment alignment = superPlanValidityWidget.alignment;
        String str5 = superPlanValidityWidget.super_status_text_color;
        String str6 = superPlanValidityWidget.super_status_background_color;
        superPlanValidityWidget.getClass();
        return new SuperPlanValidityWidget(str, str2, str3, str4, alignment, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuperPlanValidityWidget)) {
            return false;
        }
        SuperPlanValidityWidget superPlanValidityWidget = (SuperPlanValidityWidget) obj;
        return Intrinsics.e(unknownFields(), superPlanValidityWidget.unknownFields()) && Intrinsics.e(this.super_status, superPlanValidityWidget.super_status) && Intrinsics.e(this.validity_message, superPlanValidityWidget.validity_message) && Intrinsics.e(this.background_color, superPlanValidityWidget.background_color) && Intrinsics.e(this.text_color, superPlanValidityWidget.text_color) && Intrinsics.e(this.alignment, superPlanValidityWidget.alignment) && Intrinsics.e(this.super_status_text_color, superPlanValidityWidget.super_status_text_color) && Intrinsics.e(this.super_status_background_color, superPlanValidityWidget.super_status_background_color);
    }

    @NotNull
    public final Label.Alignment getAlignment() {
        return this.alignment;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getSuper_status() {
        return this.super_status;
    }

    @NotNull
    public final String getSuper_status_background_color() {
        return this.super_status_background_color;
    }

    @NotNull
    public final String getSuper_status_text_color() {
        return this.super_status_text_color;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final String getValidity_message() {
        return this.validity_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.super_status_background_color.hashCode() + defpackage.w.b((this.alignment.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.super_status), 37, this.validity_message), 37, this.background_color), 37, this.text_color)) * 37, 37, this.super_status_text_color);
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
        com.google.android.gms.internal.ads.a.v("super_status=", Internal.sanitize(this.super_status), arrayList);
        com.google.android.gms.internal.ads.a.v("validity_message=", Internal.sanitize(this.validity_message), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        arrayList.add("alignment=" + this.alignment);
        com.google.android.gms.internal.ads.a.v("super_status_text_color=", Internal.sanitize(this.super_status_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("super_status_background_color=", Internal.sanitize(this.super_status_background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SuperPlanValidityWidget{", "}", null, 56);
    }

    public SuperPlanValidityWidget() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public SuperPlanValidityWidget(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Label.Alignment alignment, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.super_status = str;
        this.validity_message = str2;
        this.background_color = str3;
        this.text_color = str4;
        this.alignment = alignment;
        this.super_status_text_color = str5;
        this.super_status_background_color = str6;
    }
}
