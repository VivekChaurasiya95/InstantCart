package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B¥\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b(\u0010\u001dR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b,\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b0\u0010\u001dR\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b1\u0010\u001dR\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/squareup/wire/Message;", "", "", "link", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "type", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta;", "meta_info", "subtext", "disabled_text", "Lcom/squareup/wire/AnyMessage;", "additional_info", "strikethrough_text", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "tooltip", "dls_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "creative_id", "variant", "", "show_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta;Ljava/lang/String;Ljava/lang/String;Lcom/squareup/wire/AnyMessage;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getLink", "()Ljava/lang/String;", "getText", "getType", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta;", "getMeta_info", "()Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta;", "getSubtext", "getDisabled_text", "Lcom/squareup/wire/AnyMessage;", "getAdditional_info", "()Lcom/squareup/wire/AnyMessage;", "getStrikethrough_text", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "getTooltip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "getDls_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getCreative_id", "getVariant", "Z", "getShow_text", "()Z", "CtaMeta", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Cta extends Message {

    @NotNull
    public static final ProtoAdapter<Cta> ADAPTER = new g5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Cta.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Cta", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final AnyMessage additional_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "disabledText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String disabled_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dlsType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String dls_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String link;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta$CtaMeta#ADAPTER", jsonName = "metaInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CtaMeta meta_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean show_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strikethroughText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String strikethrough_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String subtext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final TooltipInfo tooltip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String variant;

    public /* synthetic */ Cta(String str, String str2, String str3, CtaMeta ctaMeta, String str4, String str5, AnyMessage anyMessage, String str6, TooltipInfo tooltipInfo, String str7, Analytics analytics, String str8, String str9, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : ctaMeta, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? null : anyMessage, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? null : tooltipInfo, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) == 0 ? analytics : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str8, (i2 & 4096) == 0 ? str9 : "", (i2 & 8192) != 0 ? false : z, (i2 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static Cta a(Cta cta, CtaMeta ctaMeta, AnyMessage anyMessage, TooltipInfo tooltipInfo, Analytics analytics, ByteString byteString) {
        String str = cta.link;
        String str2 = cta.text;
        String str3 = cta.type;
        String str4 = cta.subtext;
        String str5 = cta.disabled_text;
        String str6 = cta.strikethrough_text;
        String str7 = cta.dls_type;
        String str8 = cta.creative_id;
        String str9 = cta.variant;
        boolean z = cta.show_text;
        cta.getClass();
        return new Cta(str, str2, str3, ctaMeta, str4, str5, anyMessage, str6, tooltipInfo, str7, analytics, str8, str9, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Cta)) {
            return false;
        }
        Cta cta = (Cta) obj;
        return Intrinsics.e(unknownFields(), cta.unknownFields()) && Intrinsics.e(this.link, cta.link) && Intrinsics.e(this.text, cta.text) && Intrinsics.e(this.type, cta.type) && Intrinsics.e(this.meta_info, cta.meta_info) && Intrinsics.e(this.subtext, cta.subtext) && Intrinsics.e(this.disabled_text, cta.disabled_text) && Intrinsics.e(this.additional_info, cta.additional_info) && Intrinsics.e(this.strikethrough_text, cta.strikethrough_text) && Intrinsics.e(this.tooltip, cta.tooltip) && Intrinsics.e(this.dls_type, cta.dls_type) && Intrinsics.e(this.analytics, cta.analytics) && Intrinsics.e(this.creative_id, cta.creative_id) && Intrinsics.e(this.variant, cta.variant) && this.show_text == cta.show_text;
    }

    public final AnyMessage getAdditional_info() {
        return this.additional_info;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final String getDisabled_text() {
        return this.disabled_text;
    }

    @NotNull
    public final String getDls_type() {
        return this.dls_type;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    public final CtaMeta getMeta_info() {
        return this.meta_info;
    }

    public final boolean getShow_text() {
        return this.show_text;
    }

    @NotNull
    public final String getStrikethrough_text() {
        return this.strikethrough_text;
    }

    @NotNull
    public final String getSubtext() {
        return this.subtext;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final TooltipInfo getTooltip() {
        return this.tooltip;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getVariant() {
        return this.variant;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.link), 37, this.text), 37, this.type);
        CtaMeta ctaMeta = this.meta_info;
        int iB2 = defpackage.w.b(defpackage.w.b((iB + (ctaMeta != null ? ctaMeta.hashCode() : 0)) * 37, 37, this.subtext), 37, this.disabled_text);
        AnyMessage anyMessage = this.additional_info;
        int iB3 = defpackage.w.b((iB2 + (anyMessage != null ? anyMessage.hashCode() : 0)) * 37, 37, this.strikethrough_text);
        TooltipInfo tooltipInfo = this.tooltip;
        int iB4 = defpackage.w.b((iB3 + (tooltipInfo != null ? tooltipInfo.hashCode() : 0)) * 37, 37, this.dls_type);
        Analytics analytics = this.analytics;
        int iHashCode = Boolean.hashCode(this.show_text) + defpackage.w.b(defpackage.w.b((iB4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.creative_id), 37, this.variant);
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
        com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        CtaMeta ctaMeta = this.meta_info;
        if (ctaMeta != null) {
            arrayList.add("meta_info=" + ctaMeta);
        }
        com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
        com.google.android.gms.internal.ads.a.v("disabled_text=", Internal.sanitize(this.disabled_text), arrayList);
        AnyMessage anyMessage = this.additional_info;
        if (anyMessage != null) {
            arrayList.add("additional_info=" + anyMessage);
        }
        com.google.android.gms.internal.ads.a.v("strikethrough_text=", Internal.sanitize(this.strikethrough_text), arrayList);
        TooltipInfo tooltipInfo = this.tooltip;
        if (tooltipInfo != null) {
            arrayList.add("tooltip=" + tooltipInfo);
        }
        com.google.android.gms.internal.ads.a.v("dls_type=", Internal.sanitize(this.dls_type), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        com.google.android.gms.internal.ads.a.v("variant=", Internal.sanitize(this.variant), arrayList);
        com.appsflyer.internal.k.y("show_text=", arrayList, this.show_text);
        return CollectionsKt.b0(arrayList, ", ", "Cta{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b>\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001lBÙ\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\b\b\u0002\u0010-\u001a\u00020,\u0012\b\b\u0002\u0010.\u001a\u00020\u0007\u0012\b\b\u0002\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b6\u00105R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b7\u00105R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00108\u001a\u0004\b\b\u00109R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b:\u00109R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b;\u00105R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b<\u00105R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b@\u00105R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00103\u001a\u0004\bG\u00105R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00103\u001a\u0004\bH\u00105R\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00103\u001a\u0004\bI\u00105R\u001a\u0010\u0016\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00108\u001a\u0004\bJ\u00109R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00103\u001a\u0004\bK\u00105R\u001a\u0010\u001a\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00108\u001a\u0004\bL\u00109R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00103\u001a\u0004\bM\u00105R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010N\u001a\u0004\bO\u0010PR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010Q\u001a\u0004\bR\u0010SR\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010T\u001a\u0004\bU\u0010VR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010$\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010W\u001a\u0004\bZ\u0010YR\u001c\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010[\u001a\u0004\b\\\u0010]R\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010^\u001a\u0004\b_\u0010`R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010-\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010d\u001a\u0004\be\u0010fR\u001a\u0010.\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u00108\u001a\u0004\bg\u00109R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010h\u001a\u0004\bi\u0010jR \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010h\u001a\u0004\bk\u0010j¨\u0006m"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta;", "Lcom/squareup/wire/Message;", "", "", "cta_bg_color", "cta_text_color", "cta_sub_text_color", "", "is_floating", "underlined", "cta_bg_image", "cta_image", "", "loader_timer", "lottie_url", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "", "aspect_ratio", "share_text", "share_asset_url", "share_asset_type", "close_current_screen", "share_image", "", "leading_creative_ids", "full_width", "border_color", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "linear_gradient", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "cta_text_font_name", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lcom/swiggy/gandalf/widgets/v2/StrokeStyle;", "stroke_style", "Lcom/swiggy/gandalf/widgets/v2/CtaIconStyle;", "icon_style", "request_context", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;", "cta_presentation", "show_line_below_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Padding;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/gandalf/widgets/v2/StrokeStyle;Lcom/swiggy/gandalf/widgets/v2/CtaIconStyle;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;ZLokio/ByteString;)V", "Ljava/lang/String;", "getCta_bg_color", "()Ljava/lang/String;", "getCta_text_color", "getCta_sub_text_color", "Z", "()Z", "getUnderlined", "getCta_bg_image", "getCta_image", "J", "getLoader_timer", "()J", "getLottie_url", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "F", "getAspect_ratio", "()F", "getShare_text", "getShare_asset_url", "getShare_asset_type", "getClose_current_screen", "getShare_image", "getFull_width", "getBorder_color", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getLinear_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getCta_text_font_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Lcom/swiggy/gandalf/widgets/v2/StrokeStyle;", "getStroke_style", "()Lcom/swiggy/gandalf/widgets/v2/StrokeStyle;", "Lcom/swiggy/gandalf/widgets/v2/CtaIconStyle;", "getIcon_style", "()Lcom/swiggy/gandalf/widgets/v2/CtaIconStyle;", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;", "getCta_presentation", "()Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;", "getShow_line_below_cta", "Ljava/util/List;", "getLeading_creative_ids", "()Ljava/util/List;", "getRequest_context", "CtaPresentation", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CtaMeta extends Message {

        @NotNull
        public static final ProtoAdapter<CtaMeta> ADAPTER = new h5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CtaMeta.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Cta.CtaMeta", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final float aspect_ratio;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
        @NotNull
        private final String border_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
        private final BorderStyle border_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "closeCurrentScreen", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
        private final boolean close_current_screen;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
        private final CornerRadius corner_radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String cta_bg_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaBgImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String cta_bg_image;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String cta_image;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta$CtaMeta$CtaPresentation#ADAPTER", jsonName = "ctaPresentation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
        @NotNull
        private final CtaPresentation cta_presentation;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaSubTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 4)
        @NotNull
        private final String cta_sub_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String cta_text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "ctaTextFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
        @NotNull
        private final FontName cta_text_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "fullWidth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
        private final boolean full_width;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CtaIconStyle#ADAPTER", jsonName = "iconStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
        private final CtaIconStyle icon_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFloating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 3)
        private final boolean is_floating;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leadingCreativeIds", label = WireField.Label.REPEATED, schemaIndex = 16, tag = 17)
        @NotNull
        private final List<String> leading_creative_ids;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "linearGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
        private final LinearGradient linear_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "loaderTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final long loader_timer;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String lottie_url;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        private final Padding padding;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "requestContext", label = WireField.Label.REPEATED, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
        @NotNull
        private final List<String> request_context;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shareAssetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
        @NotNull
        private final String share_asset_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shareAssetUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        @NotNull
        private final String share_asset_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shareImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
        @NotNull
        private final String share_image;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shareText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final String share_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showLineBelowCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
        private final boolean show_line_below_cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StrokeStyle#ADAPTER", jsonName = "strokeStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
        private final StrokeStyle stroke_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final boolean underlined;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
        private final Dimension width;

        public CtaMeta(String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, long j2, String str6, Padding padding, float f2, String str7, String str8, String str9, boolean z3, String str10, List list, boolean z4, String str11, LinearGradient linearGradient, CornerRadius cornerRadius, FontName fontName, Dimension dimension, Dimension dimension2, BorderStyle borderStyle, StrokeStyle strokeStyle, CtaIconStyle ctaIconStyle, List list2, CtaPresentation ctaPresentation, boolean z5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? 0L : j2, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? null : padding, (i2 & 1024) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str7, (i2 & 4096) != 0 ? "" : str8, (i2 & 8192) != 0 ? "" : str9, (i2 & 16384) != 0 ? false : z3, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str10, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? EmptyList.f87280a : list, (i2 & 131072) != 0 ? false : z4, (i2 & 262144) == 0 ? str11 : "", (i2 & 524288) != 0 ? null : linearGradient, (i2 & 1048576) != 0 ? null : cornerRadius, (i2 & 2097152) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 4194304) != 0 ? null : dimension, (i2 & 8388608) != 0 ? null : dimension2, (i2 & 16777216) != 0 ? null : borderStyle, (i2 & 33554432) != 0 ? null : strokeStyle, (i2 & 67108864) != 0 ? null : ctaIconStyle, (i2 & 134217728) != 0 ? EmptyList.f87280a : list2, (i2 & 268435456) != 0 ? CtaPresentation.CTA_PRESENTATION_INVALID.INSTANCE : ctaPresentation, (i2 & 536870912) != 0 ? false : z5, (i2 & 1073741824) != 0 ? ByteString.f88811d : byteString);
        }

        public static CtaMeta a(CtaMeta ctaMeta, Padding padding, LinearGradient linearGradient, CornerRadius cornerRadius, Dimension dimension, Dimension dimension2, BorderStyle borderStyle, StrokeStyle strokeStyle, CtaIconStyle ctaIconStyle, ByteString byteString) {
            String str = ctaMeta.cta_bg_color;
            String str2 = ctaMeta.cta_text_color;
            String str3 = ctaMeta.cta_sub_text_color;
            boolean z = ctaMeta.is_floating;
            boolean z2 = ctaMeta.underlined;
            String str4 = ctaMeta.cta_bg_image;
            String str5 = ctaMeta.cta_image;
            long j2 = ctaMeta.loader_timer;
            String str6 = ctaMeta.lottie_url;
            float f2 = ctaMeta.aspect_ratio;
            String str7 = ctaMeta.share_text;
            String str8 = ctaMeta.share_asset_url;
            String str9 = ctaMeta.share_asset_type;
            boolean z3 = ctaMeta.close_current_screen;
            String str10 = ctaMeta.share_image;
            List<String> list = ctaMeta.leading_creative_ids;
            boolean z4 = ctaMeta.full_width;
            String str11 = ctaMeta.border_color;
            FontName fontName = ctaMeta.cta_text_font_name;
            List<String> list2 = ctaMeta.request_context;
            CtaPresentation ctaPresentation = ctaMeta.cta_presentation;
            boolean z5 = ctaMeta.show_line_below_cta;
            ctaMeta.getClass();
            return new CtaMeta(str, str2, str3, z, z2, str4, str5, j2, str6, padding, f2, str7, str8, str9, z3, str10, list, z4, str11, linearGradient, cornerRadius, fontName, dimension, dimension2, borderStyle, strokeStyle, ctaIconStyle, list2, ctaPresentation, z5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CtaMeta)) {
                return false;
            }
            CtaMeta ctaMeta = (CtaMeta) obj;
            return Intrinsics.e(unknownFields(), ctaMeta.unknownFields()) && Intrinsics.e(this.cta_bg_color, ctaMeta.cta_bg_color) && Intrinsics.e(this.cta_text_color, ctaMeta.cta_text_color) && Intrinsics.e(this.cta_sub_text_color, ctaMeta.cta_sub_text_color) && this.is_floating == ctaMeta.is_floating && this.underlined == ctaMeta.underlined && Intrinsics.e(this.cta_bg_image, ctaMeta.cta_bg_image) && Intrinsics.e(this.cta_image, ctaMeta.cta_image) && this.loader_timer == ctaMeta.loader_timer && Intrinsics.e(this.lottie_url, ctaMeta.lottie_url) && Intrinsics.e(this.padding, ctaMeta.padding) && this.aspect_ratio == ctaMeta.aspect_ratio && Intrinsics.e(this.share_text, ctaMeta.share_text) && Intrinsics.e(this.share_asset_url, ctaMeta.share_asset_url) && Intrinsics.e(this.share_asset_type, ctaMeta.share_asset_type) && this.close_current_screen == ctaMeta.close_current_screen && Intrinsics.e(this.share_image, ctaMeta.share_image) && Intrinsics.e(this.leading_creative_ids, ctaMeta.leading_creative_ids) && this.full_width == ctaMeta.full_width && Intrinsics.e(this.border_color, ctaMeta.border_color) && Intrinsics.e(this.linear_gradient, ctaMeta.linear_gradient) && Intrinsics.e(this.corner_radius, ctaMeta.corner_radius) && Intrinsics.e(this.cta_text_font_name, ctaMeta.cta_text_font_name) && Intrinsics.e(this.height, ctaMeta.height) && Intrinsics.e(this.width, ctaMeta.width) && Intrinsics.e(this.border_style, ctaMeta.border_style) && Intrinsics.e(this.stroke_style, ctaMeta.stroke_style) && Intrinsics.e(this.icon_style, ctaMeta.icon_style) && Intrinsics.e(this.request_context, ctaMeta.request_context) && Intrinsics.e(this.cta_presentation, ctaMeta.cta_presentation) && this.show_line_below_cta == ctaMeta.show_line_below_cta;
        }

        public final float getAspect_ratio() {
            return this.aspect_ratio;
        }

        @NotNull
        public final String getBorder_color() {
            return this.border_color;
        }

        public final BorderStyle getBorder_style() {
            return this.border_style;
        }

        public final boolean getClose_current_screen() {
            return this.close_current_screen;
        }

        public final CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        @NotNull
        public final String getCta_bg_color() {
            return this.cta_bg_color;
        }

        @NotNull
        public final String getCta_bg_image() {
            return this.cta_bg_image;
        }

        @NotNull
        public final String getCta_image() {
            return this.cta_image;
        }

        @NotNull
        public final CtaPresentation getCta_presentation() {
            return this.cta_presentation;
        }

        @NotNull
        public final String getCta_sub_text_color() {
            return this.cta_sub_text_color;
        }

        @NotNull
        public final String getCta_text_color() {
            return this.cta_text_color;
        }

        @NotNull
        public final FontName getCta_text_font_name() {
            return this.cta_text_font_name;
        }

        public final boolean getFull_width() {
            return this.full_width;
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final CtaIconStyle getIcon_style() {
            return this.icon_style;
        }

        @NotNull
        public final List<String> getLeading_creative_ids() {
            return this.leading_creative_ids;
        }

        public final LinearGradient getLinear_gradient() {
            return this.linear_gradient;
        }

        public final long getLoader_timer() {
            return this.loader_timer;
        }

        @NotNull
        public final String getLottie_url() {
            return this.lottie_url;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        @NotNull
        public final List<String> getRequest_context() {
            return this.request_context;
        }

        @NotNull
        public final String getShare_asset_type() {
            return this.share_asset_type;
        }

        @NotNull
        public final String getShare_asset_url() {
            return this.share_asset_url;
        }

        @NotNull
        public final String getShare_image() {
            return this.share_image;
        }

        @NotNull
        public final String getShare_text() {
            return this.share_text;
        }

        public final boolean getShow_line_below_cta() {
            return this.show_line_below_cta;
        }

        public final StrokeStyle getStroke_style() {
            return this.stroke_style;
        }

        public final boolean getUnderlined() {
            return this.underlined;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.cta_bg_color), 37, this.cta_text_color), 37, this.cta_sub_text_color), 37, this.is_floating), 37, this.underlined), 37, this.cta_bg_image), 37, this.cta_image), 37, this.loader_timer), 37, this.lottie_url);
            Padding padding = this.padding;
            int iB2 = defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.appcompat.widget.a1.c(this.aspect_ratio, (iB + (padding != null ? padding.hashCode() : 0)) * 37, 37), 37, this.share_text), 37, this.share_asset_url), 37, this.share_asset_type), 37, this.close_current_screen), 37, this.share_image), 37, this.leading_creative_ids), 37, this.full_width), 37, this.border_color);
            LinearGradient linearGradient = this.linear_gradient;
            int iHashCode = (iB2 + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
            CornerRadius cornerRadius = this.corner_radius;
            int iA = com.swiggy.assure.v1.x0.a(this.cta_text_font_name, (iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37);
            Dimension dimension = this.height;
            int iHashCode2 = (iA + (dimension != null ? dimension.hashCode() : 0)) * 37;
            Dimension dimension2 = this.width;
            int iHashCode3 = (iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0)) * 37;
            BorderStyle borderStyle = this.border_style;
            int iHashCode4 = (iHashCode3 + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37;
            StrokeStyle strokeStyle = this.stroke_style;
            int iHashCode5 = (iHashCode4 + (strokeStyle != null ? strokeStyle.hashCode() : 0)) * 37;
            CtaIconStyle ctaIconStyle = this.icon_style;
            int iHashCode6 = Boolean.hashCode(this.show_line_below_cta) + ((this.cta_presentation.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode5 + (ctaIconStyle != null ? ctaIconStyle.hashCode() : 0)) * 37, 37, this.request_context)) * 37);
            this.hashCode = iHashCode6;
            return iHashCode6;
        }

        /* JADX INFO: renamed from: is_floating, reason: from getter */
        public final boolean getIs_floating() {
            return this.is_floating;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("cta_bg_color=", Internal.sanitize(this.cta_bg_color), arrayList);
            com.google.android.gms.internal.ads.a.v("cta_text_color=", Internal.sanitize(this.cta_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("cta_sub_text_color=", Internal.sanitize(this.cta_sub_text_color), arrayList);
            com.appsflyer.internal.k.y("is_floating=", arrayList, this.is_floating);
            com.appsflyer.internal.k.y("underlined=", arrayList, this.underlined);
            com.google.android.gms.internal.ads.a.v("cta_bg_image=", Internal.sanitize(this.cta_bg_image), arrayList);
            com.google.android.gms.internal.ads.a.v("cta_image=", Internal.sanitize(this.cta_image), arrayList);
            com.google.android.gms.internal.ads.a.o(this.loader_timer, "loader_timer=", arrayList);
            com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
            com.google.android.gms.internal.ads.a.v("share_text=", Internal.sanitize(this.share_text), arrayList);
            com.google.android.gms.internal.ads.a.v("share_asset_url=", Internal.sanitize(this.share_asset_url), arrayList);
            com.google.android.gms.internal.ads.a.v("share_asset_type=", Internal.sanitize(this.share_asset_type), arrayList);
            com.appsflyer.internal.k.y("close_current_screen=", arrayList, this.close_current_screen);
            com.google.android.gms.internal.ads.a.v("share_image=", Internal.sanitize(this.share_image), arrayList);
            if (!this.leading_creative_ids.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("leading_creative_ids=", Internal.sanitize(this.leading_creative_ids), arrayList);
            }
            com.appsflyer.internal.k.y("full_width=", arrayList, this.full_width);
            com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
            LinearGradient linearGradient = this.linear_gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("linear_gradient=", linearGradient, arrayList);
            }
            CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            com.google.android.gms.internal.ads.a.s("cta_text_font_name=", this.cta_text_font_name, arrayList);
            Dimension dimension = this.height;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension, arrayList);
            }
            Dimension dimension2 = this.width;
            if (dimension2 != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension2, arrayList);
            }
            BorderStyle borderStyle = this.border_style;
            if (borderStyle != null) {
                arrayList.add("border_style=" + borderStyle);
            }
            StrokeStyle strokeStyle = this.stroke_style;
            if (strokeStyle != null) {
                arrayList.add("stroke_style=" + strokeStyle);
            }
            CtaIconStyle ctaIconStyle = this.icon_style;
            if (ctaIconStyle != null) {
                arrayList.add("icon_style=" + ctaIconStyle);
            }
            if (!this.request_context.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("request_context=", Internal.sanitize(this.request_context), arrayList);
            }
            arrayList.add("cta_presentation=" + this.cta_presentation);
            com.appsflyer.internal.k.y("show_line_below_cta=", arrayList, this.show_line_below_cta);
            return CollectionsKt.b0(arrayList, ", ", "CtaMeta{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CTA_PRESENTATION_INVALID", "CTA_PRESENTATION_INLINE_TEXT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation$CTA_PRESENTATION_INLINE_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation$CTA_PRESENTATION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class CtaPresentation implements WireEnum {

            @NotNull
            public static final ProtoAdapter<CtaPresentation> ADAPTER = new i5(kotlin.jvm.internal.q.a(CtaPresentation.class), Syntax.PROTO_3, CTA_PRESENTATION_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26709a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation$CTA_PRESENTATION_INLINE_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class CTA_PRESENTATION_INLINE_TEXT extends CtaPresentation {

                @NotNull
                public static final CTA_PRESENTATION_INLINE_TEXT INSTANCE = new CTA_PRESENTATION_INLINE_TEXT();

                private CTA_PRESENTATION_INLINE_TEXT() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof CTA_PRESENTATION_INLINE_TEXT);
                }

                public final int hashCode() {
                    return -581639493;
                }

                public final String toString() {
                    return "CTA_PRESENTATION_INLINE_TEXT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation$CTA_PRESENTATION_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class CTA_PRESENTATION_INVALID extends CtaPresentation {

                @NotNull
                public static final CTA_PRESENTATION_INVALID INSTANCE = new CTA_PRESENTATION_INVALID();

                private CTA_PRESENTATION_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof CTA_PRESENTATION_INVALID);
                }

                public final int hashCode() {
                    return 1418976639;
                }

                public final String toString() {
                    return "CTA_PRESENTATION_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Cta$CtaMeta$CtaPresentation;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends CtaPresentation {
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

                @Override // com.swiggy.gandalf.widgets.v2.Cta.CtaMeta.CtaPresentation, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF27156a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private CtaPresentation(int i2) {
                this.f26709a = i2;
            }

            @NotNull
            public static final CtaPresentation fromValue(int i2) {
                if (i2 != 0) {
                    return i2 != 1 ? new Unrecognized(i2) : CTA_PRESENTATION_INLINE_TEXT.INSTANCE;
                }
                return CTA_PRESENTATION_INVALID.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF27156a() {
                return this.f26709a;
            }

            public /* synthetic */ CtaPresentation(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public CtaMeta() {
            this(null, null, null, false, false, null, null, 0L, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, false, null, Integer.MAX_VALUE, null);
        }

        public CtaMeta(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, boolean z2, @NotNull String str4, @NotNull String str5, long j2, @NotNull String str6, Padding padding, float f2, @NotNull String str7, @NotNull String str8, @NotNull String str9, boolean z3, @NotNull String str10, @NotNull List<String> list, boolean z4, @NotNull String str11, LinearGradient linearGradient, CornerRadius cornerRadius, @NotNull FontName fontName, Dimension dimension, Dimension dimension2, BorderStyle borderStyle, StrokeStyle strokeStyle, CtaIconStyle ctaIconStyle, @NotNull List<String> list2, @NotNull CtaPresentation ctaPresentation, boolean z5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.cta_bg_color = str;
            this.cta_text_color = str2;
            this.cta_sub_text_color = str3;
            this.is_floating = z;
            this.underlined = z2;
            this.cta_bg_image = str4;
            this.cta_image = str5;
            this.loader_timer = j2;
            this.lottie_url = str6;
            this.padding = padding;
            this.aspect_ratio = f2;
            this.share_text = str7;
            this.share_asset_url = str8;
            this.share_asset_type = str9;
            this.close_current_screen = z3;
            this.share_image = str10;
            this.full_width = z4;
            this.border_color = str11;
            this.linear_gradient = linearGradient;
            this.corner_radius = cornerRadius;
            this.cta_text_font_name = fontName;
            this.height = dimension;
            this.width = dimension2;
            this.border_style = borderStyle;
            this.stroke_style = strokeStyle;
            this.icon_style = ctaIconStyle;
            this.cta_presentation = ctaPresentation;
            this.show_line_below_cta = z5;
            this.leading_creative_ids = Internal.immutableCopyOf("leading_creative_ids", list);
            this.request_context = Internal.immutableCopyOf("request_context", list2);
        }
    }

    public Cta() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
    }

    public Cta(@NotNull String str, @NotNull String str2, @NotNull String str3, CtaMeta ctaMeta, @NotNull String str4, @NotNull String str5, AnyMessage anyMessage, @NotNull String str6, TooltipInfo tooltipInfo, @NotNull String str7, Analytics analytics, @NotNull String str8, @NotNull String str9, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.link = str;
        this.text = str2;
        this.type = str3;
        this.meta_info = ctaMeta;
        this.subtext = str4;
        this.disabled_text = str5;
        this.additional_info = anyMessage;
        this.strikethrough_text = str6;
        this.tooltip = tooltipInfo;
        this.dls_type = str7;
        this.analytics = analytics;
        this.creative_id = str8;
        this.variant = str9;
        this.show_text = z;
    }
}
