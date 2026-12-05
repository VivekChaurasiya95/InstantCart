package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b \u0010\u001aR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b)\u0010\u001aR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b-\u0010,¨\u0006."}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ActionableInfoItem;", "Lcom/squareup/wire/Message;", "", "", "start_image_id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "cta_image_id", "", "show_loader", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "text_color", "end_image_id", "end_image_text", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "stylized_text", "stylized_sub_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lokio/ByteString;)V", "Ljava/lang/String;", "getStart_image_id", "()Ljava/lang/String;", "getText", "getSub_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta_image_id", "Z", "getShow_loader", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getText_color", "getEnd_image_id", "getEnd_image_text", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getStylized_text", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getStylized_sub_text", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionableInfoItem extends Message {

    @NotNull
    public static final ProtoAdapter<ActionableInfoItem> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ActionableInfoItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ActionableInfoItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/actionable_info_panel.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String cta_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String end_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endImageText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String end_image_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showLoader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean show_loader;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "startImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String start_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", jsonName = "stylizedSubText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final StylizedText stylized_sub_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", jsonName = "stylizedText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final StylizedText stylized_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String text_color;

    public /* synthetic */ ActionableInfoItem(String str, String str2, String str3, Cta cta, String str4, boolean z, Analytics analytics, String str5, String str6, String str7, StylizedText stylizedText, StylizedText stylizedText2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) == 0 ? str7 : "", (i2 & 1024) != 0 ? null : stylizedText, (i2 & Barcode.FORMAT_PDF417) == 0 ? stylizedText2 : null, (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static ActionableInfoItem a(ActionableInfoItem actionableInfoItem, Cta cta, Analytics analytics, StylizedText stylizedText, StylizedText stylizedText2, ByteString byteString) {
        String str = actionableInfoItem.start_image_id;
        String str2 = actionableInfoItem.text;
        String str3 = actionableInfoItem.sub_text;
        String str4 = actionableInfoItem.cta_image_id;
        boolean z = actionableInfoItem.show_loader;
        String str5 = actionableInfoItem.text_color;
        String str6 = actionableInfoItem.end_image_id;
        String str7 = actionableInfoItem.end_image_text;
        actionableInfoItem.getClass();
        return new ActionableInfoItem(str, str2, str3, cta, str4, z, analytics, str5, str6, str7, stylizedText, stylizedText2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActionableInfoItem)) {
            return false;
        }
        ActionableInfoItem actionableInfoItem = (ActionableInfoItem) obj;
        return Intrinsics.e(unknownFields(), actionableInfoItem.unknownFields()) && Intrinsics.e(this.start_image_id, actionableInfoItem.start_image_id) && Intrinsics.e(this.text, actionableInfoItem.text) && Intrinsics.e(this.sub_text, actionableInfoItem.sub_text) && Intrinsics.e(this.cta, actionableInfoItem.cta) && Intrinsics.e(this.cta_image_id, actionableInfoItem.cta_image_id) && this.show_loader == actionableInfoItem.show_loader && Intrinsics.e(this.analytics, actionableInfoItem.analytics) && Intrinsics.e(this.text_color, actionableInfoItem.text_color) && Intrinsics.e(this.end_image_id, actionableInfoItem.end_image_id) && Intrinsics.e(this.end_image_text, actionableInfoItem.end_image_text) && Intrinsics.e(this.stylized_text, actionableInfoItem.stylized_text) && Intrinsics.e(this.stylized_sub_text, actionableInfoItem.stylized_sub_text);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getCta_image_id() {
        return this.cta_image_id;
    }

    @NotNull
    public final String getEnd_image_id() {
        return this.end_image_id;
    }

    @NotNull
    public final String getEnd_image_text() {
        return this.end_image_text;
    }

    public final boolean getShow_loader() {
        return this.show_loader;
    }

    @NotNull
    public final String getStart_image_id() {
        return this.start_image_id;
    }

    public final StylizedText getStylized_sub_text() {
        return this.stylized_sub_text;
    }

    public final StylizedText getStylized_text() {
        return this.stylized_text;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.start_image_id), 37, this.text), 37, this.sub_text);
        Cta cta = this.cta;
        int iC = defpackage.w.c(defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.cta_image_id), 37, this.show_loader);
        Analytics analytics = this.analytics;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iC + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.text_color), 37, this.end_image_id), 37, this.end_image_text);
        StylizedText stylizedText = this.stylized_text;
        int iHashCode = (iB2 + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.stylized_sub_text;
        int iHashCode2 = iHashCode + (stylizedText2 != null ? stylizedText2.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("start_image_id=", Internal.sanitize(this.start_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("cta_image_id=", Internal.sanitize(this.cta_image_id), arrayList);
        com.appsflyer.internal.k.y("show_loader=", arrayList, this.show_loader);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("end_image_id=", Internal.sanitize(this.end_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("end_image_text=", Internal.sanitize(this.end_image_text), arrayList);
        StylizedText stylizedText = this.stylized_text;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("stylized_text=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.stylized_sub_text;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("stylized_sub_text=", stylizedText2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ActionableInfoItem{", "}", null, 56);
    }

    public ActionableInfoItem() {
        this(null, null, null, null, null, false, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public ActionableInfoItem(@NotNull String str, @NotNull String str2, @NotNull String str3, Cta cta, @NotNull String str4, boolean z, Analytics analytics, @NotNull String str5, @NotNull String str6, @NotNull String str7, StylizedText stylizedText, StylizedText stylizedText2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.start_image_id = str;
        this.text = str2;
        this.sub_text = str3;
        this.cta = cta;
        this.cta_image_id = str4;
        this.show_loader = z;
        this.analytics = analytics;
        this.text_color = str5;
        this.end_image_id = str6;
        this.end_image_text = str7;
        this.stylized_text = stylizedText;
        this.stylized_sub_text = stylizedText2;
    }
}
