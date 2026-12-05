package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.FontName;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "logo", "text_color", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_style", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "text_font", "Lcom/swiggy/presentation/dinersone/v1/Timer;", "timer", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/presentation/dinersone/v1/Timer;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getLogo", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getGradient_style", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getText_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lcom/swiggy/presentation/dinersone/v1/Timer;", "getTimer", "()Lcom/swiggy/presentation/dinersone/v1/Timer;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LogoCtx extends Message {

    @NotNull
    public static final ProtoAdapter<LogoCtx> ADAPTER = new t1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LogoCtx.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.LogoCtx", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final GradientStyle gradient_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String logo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "textFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final FontName text_font;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Timer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Timer timer;

    public /* synthetic */ LogoCtx(String str, String str2, String str3, GradientStyle gradientStyle, FontName fontName, Timer timer, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : gradientStyle, (i2 & 16) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 32) != 0 ? null : timer, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static LogoCtx a(LogoCtx logoCtx, GradientStyle gradientStyle, Timer timer, ByteString byteString) {
        String str = logoCtx.text;
        String str2 = logoCtx.logo;
        String str3 = logoCtx.text_color;
        FontName fontName = logoCtx.text_font;
        logoCtx.getClass();
        return new LogoCtx(str, str2, str3, gradientStyle, fontName, timer, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogoCtx)) {
            return false;
        }
        LogoCtx logoCtx = (LogoCtx) obj;
        return Intrinsics.e(unknownFields(), logoCtx.unknownFields()) && Intrinsics.e(this.text, logoCtx.text) && Intrinsics.e(this.logo, logoCtx.logo) && Intrinsics.e(this.text_color, logoCtx.text_color) && Intrinsics.e(this.gradient_style, logoCtx.gradient_style) && Intrinsics.e(this.text_font, logoCtx.text_font) && Intrinsics.e(this.timer, logoCtx.timer);
    }

    public final GradientStyle getGradient_style() {
        return this.gradient_style;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    @NotNull
    public final FontName getText_font() {
        return this.text_font;
    }

    public final Timer getTimer() {
        return this.timer;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.logo), 37, this.text_color);
        GradientStyle gradientStyle = this.gradient_style;
        int iA = com.swiggy.assure.v1.x0.a(this.text_font, (iB + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37, 37);
        Timer timer = this.timer;
        int iHashCode = iA + (timer != null ? timer.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        GradientStyle gradientStyle = this.gradient_style;
        if (gradientStyle != null) {
            arrayList.add("gradient_style=" + gradientStyle);
        }
        com.google.android.gms.internal.ads.a.s("text_font=", this.text_font, arrayList);
        Timer timer = this.timer;
        if (timer != null) {
            arrayList.add("timer=" + timer);
        }
        return CollectionsKt.b0(arrayList, ", ", "LogoCtx{", "}", null, 56);
    }

    public LogoCtx() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public LogoCtx(@NotNull String str, @NotNull String str2, @NotNull String str3, GradientStyle gradientStyle, @NotNull FontName fontName, Timer timer, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.logo = str2;
        this.text_color = str3;
        this.gradient_style = gradientStyle;
        this.text_font = fontName;
        this.timer = timer;
    }
}
