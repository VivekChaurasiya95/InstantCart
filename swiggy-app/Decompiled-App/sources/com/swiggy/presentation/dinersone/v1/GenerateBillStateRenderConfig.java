package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfigDescription;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton;", "floating_progress_button", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "navigation", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfigDescription;Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfigDescription;", "getDescription", "()Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfigDescription;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton;", "getFloating_progress_button", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getNavigation", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerateBillStateRenderConfig extends Message {

    @NotNull
    public static final ProtoAdapter<GenerateBillStateRenderConfig> ADAPTER = new l1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GenerateBillStateRenderConfig.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.GenerateBillStateRenderConfig", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.GenerateBillStateRenderConfigDescription#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final GenerateBillStateRenderConfigDescription description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton#ADAPTER", jsonName = "floatingProgressButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final FloatingProgressButton floating_progress_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta navigation;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title;

    public /* synthetic */ GenerateBillStateRenderConfig(TextInfo textInfo, GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription, FloatingProgressButton floatingProgressButton, Cta cta, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : generateBillStateRenderConfigDescription, (i2 & 4) != 0 ? null : floatingProgressButton, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenerateBillStateRenderConfig)) {
            return false;
        }
        GenerateBillStateRenderConfig generateBillStateRenderConfig = (GenerateBillStateRenderConfig) obj;
        return Intrinsics.e(unknownFields(), generateBillStateRenderConfig.unknownFields()) && Intrinsics.e(this.title, generateBillStateRenderConfig.title) && Intrinsics.e(this.description, generateBillStateRenderConfig.description) && Intrinsics.e(this.floating_progress_button, generateBillStateRenderConfig.floating_progress_button) && Intrinsics.e(this.navigation, generateBillStateRenderConfig.navigation) && Intrinsics.e(this.analytics, generateBillStateRenderConfig.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final GenerateBillStateRenderConfigDescription getDescription() {
        return this.description;
    }

    public final FloatingProgressButton getFloating_progress_button() {
        return this.floating_progress_button;
    }

    public final Cta getNavigation() {
        return this.navigation;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.title;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription = this.description;
        int iHashCode3 = (iHashCode2 + (generateBillStateRenderConfigDescription != null ? generateBillStateRenderConfigDescription.hashCode() : 0)) * 37;
        FloatingProgressButton floatingProgressButton = this.floating_progress_button;
        int iHashCode4 = (iHashCode3 + (floatingProgressButton != null ? floatingProgressButton.hashCode() : 0)) * 37;
        Cta cta = this.navigation;
        int iHashCode5 = (iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode6 = iHashCode5 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
        }
        GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription = this.description;
        if (generateBillStateRenderConfigDescription != null) {
            arrayList.add("description=" + generateBillStateRenderConfigDescription);
        }
        FloatingProgressButton floatingProgressButton = this.floating_progress_button;
        if (floatingProgressButton != null) {
            arrayList.add("floating_progress_button=" + floatingProgressButton);
        }
        Cta cta = this.navigation;
        if (cta != null) {
            com.appsflyer.internal.k.u("navigation=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "GenerateBillStateRenderConfig{", "}", null, 56);
    }

    public GenerateBillStateRenderConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public GenerateBillStateRenderConfig(TextInfo textInfo, GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription, FloatingProgressButton floatingProgressButton, Cta cta, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textInfo;
        this.description = generateBillStateRenderConfigDescription;
        this.floating_progress_button = floatingProgressButton;
        this.navigation = cta;
        this.analytics = analytics;
    }
}
