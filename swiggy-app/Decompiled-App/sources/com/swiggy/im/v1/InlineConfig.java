package com.swiggy.im.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/im/v1/InlineConfig;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/im/v1/StepperConfig;", "stepper", "Lcom/swiggy/im/v1/ToggleConfig;", "toggle", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/StepperConfig;Lcom/swiggy/im/v1/ToggleConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "Lcom/swiggy/im/v1/StepperConfig;", "getStepper", "()Lcom/swiggy/im/v1/StepperConfig;", "Lcom/swiggy/im/v1/ToggleConfig;", "getToggle", "()Lcom/swiggy/im/v1/ToggleConfig;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineConfig extends Message {

    @NotNull
    public static final ProtoAdapter<InlineConfig> ADAPTER = new e1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineConfig.class), "type.googleapis.com/swiggy.im.v1.InlineConfig", Syntax.PROTO_3, null, "swiggy/im/v1/print_preview_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.im.v1.StepperConfig#ADAPTER", oneofName = "button_config", schemaIndex = 3, tag = 4)
    private final StepperConfig stepper;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.im.v1.ToggleConfig#ADAPTER", oneofName = "button_config", schemaIndex = 4, tag = 5)
    private final ToggleConfig toggle;

    public /* synthetic */ InlineConfig(String str, String str2, String str3, StepperConfig stepperConfig, ToggleConfig toggleConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : stepperConfig, (i2 & 16) != 0 ? null : toggleConfig, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static InlineConfig a(InlineConfig inlineConfig, StepperConfig stepperConfig, ToggleConfig toggleConfig, ByteString byteString) {
        String str = inlineConfig.id;
        String str2 = inlineConfig.title;
        String str3 = inlineConfig.description;
        inlineConfig.getClass();
        return new InlineConfig(str, str2, str3, stepperConfig, toggleConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineConfig)) {
            return false;
        }
        InlineConfig inlineConfig = (InlineConfig) obj;
        return Intrinsics.e(unknownFields(), inlineConfig.unknownFields()) && Intrinsics.e(this.id, inlineConfig.id) && Intrinsics.e(this.title, inlineConfig.title) && Intrinsics.e(this.description, inlineConfig.description) && Intrinsics.e(this.stepper, inlineConfig.stepper) && Intrinsics.e(this.toggle, inlineConfig.toggle);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final StepperConfig getStepper() {
        return this.stepper;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final ToggleConfig getToggle() {
        return this.toggle;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title), 37, this.description);
        StepperConfig stepperConfig = this.stepper;
        int iHashCode = (iB + (stepperConfig != null ? stepperConfig.hashCode() : 0)) * 37;
        ToggleConfig toggleConfig = this.toggle;
        int iHashCode2 = iHashCode + (toggleConfig != null ? toggleConfig.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        StepperConfig stepperConfig = this.stepper;
        if (stepperConfig != null) {
            arrayList.add("stepper=" + stepperConfig);
        }
        ToggleConfig toggleConfig = this.toggle;
        if (toggleConfig != null) {
            arrayList.add("toggle=" + toggleConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "InlineConfig{", "}", null, 56);
    }

    public InlineConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public InlineConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, StepperConfig stepperConfig, ToggleConfig toggleConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.description = str3;
        this.stepper = stepperConfig;
        this.toggle = toggleConfig;
        if (Internal.countNonNull(stepperConfig, toggleConfig) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of stepper, toggle may be non-null");
        throw null;
    }
}
