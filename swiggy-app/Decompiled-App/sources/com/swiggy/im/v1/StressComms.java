package com.swiggy.im.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/im/v1/StressComms;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "icon_id", "", "auto_close_time_in_seconds", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "background_gradient_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/GradientStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getIcon_id", "I", "getAuto_close_time_in_seconds", "()I", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getBackground_gradient_style", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StressComms extends Message {

    @NotNull
    public static final ProtoAdapter<StressComms> ADAPTER = new g5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StressComms.class), "type.googleapis.com/swiggy.im.v1.StressComms", Syntax.PROTO_3, null, "swiggy/im/v1/stress_comms.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoCloseTimeInSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int auto_close_time_in_seconds;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "backgroundGradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final GradientStyle background_gradient_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    public /* synthetic */ StressComms(String str, String str2, String str3, int i2, GradientStyle gradientStyle, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : gradientStyle, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static StressComms a(StressComms stressComms, GradientStyle gradientStyle, ByteString byteString) {
        String str = stressComms.text;
        String str2 = stressComms.text_color;
        String str3 = stressComms.icon_id;
        int i2 = stressComms.auto_close_time_in_seconds;
        stressComms.getClass();
        return new StressComms(str, str2, str3, i2, gradientStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StressComms)) {
            return false;
        }
        StressComms stressComms = (StressComms) obj;
        return Intrinsics.e(unknownFields(), stressComms.unknownFields()) && Intrinsics.e(this.text, stressComms.text) && Intrinsics.e(this.text_color, stressComms.text_color) && Intrinsics.e(this.icon_id, stressComms.icon_id) && this.auto_close_time_in_seconds == stressComms.auto_close_time_in_seconds && Intrinsics.e(this.background_gradient_style, stressComms.background_gradient_style);
    }

    public final int getAuto_close_time_in_seconds() {
        return this.auto_close_time_in_seconds;
    }

    public final GradientStyle getBackground_gradient_style() {
        return this.background_gradient_style;
    }

    @NotNull
    public final String getIcon_id() {
        return this.icon_id;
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
        int iB = androidx.camera.camera2.internal.l.b(this.auto_close_time_in_seconds, defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37, this.icon_id), 37);
        GradientStyle gradientStyle = this.background_gradient_style;
        int iHashCode = iB + (gradientStyle != null ? gradientStyle.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
        com.appsflyer.internal.k.q(this.auto_close_time_in_seconds, "auto_close_time_in_seconds=", arrayList);
        GradientStyle gradientStyle = this.background_gradient_style;
        if (gradientStyle != null) {
            arrayList.add("background_gradient_style=" + gradientStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "StressComms{", "}", null, 56);
    }

    public StressComms() {
        this(null, null, null, 0, null, null, 63, null);
    }

    public StressComms(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, GradientStyle gradientStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.text_color = str2;
        this.icon_id = str3;
        this.auto_close_time_in_seconds = i2;
        this.background_gradient_style = gradientStyle;
    }
}
