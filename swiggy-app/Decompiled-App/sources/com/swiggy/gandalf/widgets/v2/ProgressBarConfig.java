package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressBarConfig;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "progress_bar_color", "progress_bar_bg_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getProgress_bar_color", "getProgress_bar_bg_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProgressBarConfig extends Message {

    @NotNull
    public static final ProtoAdapter<ProgressBarConfig> ADAPTER = new cj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ProgressBarConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ProgressBarConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_data.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "progressBarBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String progress_bar_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "progressBarColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String progress_bar_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    public /* synthetic */ ProgressBarConfig(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ProgressBarConfig a(ProgressBarConfig progressBarConfig, ByteString byteString) {
        String str = progressBarConfig.text;
        String str2 = progressBarConfig.text_color;
        String str3 = progressBarConfig.progress_bar_color;
        String str4 = progressBarConfig.progress_bar_bg_color;
        progressBarConfig.getClass();
        return new ProgressBarConfig(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProgressBarConfig)) {
            return false;
        }
        ProgressBarConfig progressBarConfig = (ProgressBarConfig) obj;
        return Intrinsics.e(unknownFields(), progressBarConfig.unknownFields()) && Intrinsics.e(this.text, progressBarConfig.text) && Intrinsics.e(this.text_color, progressBarConfig.text_color) && Intrinsics.e(this.progress_bar_color, progressBarConfig.progress_bar_color) && Intrinsics.e(this.progress_bar_bg_color, progressBarConfig.progress_bar_bg_color);
    }

    @NotNull
    public final String getProgress_bar_bg_color() {
        return this.progress_bar_bg_color;
    }

    @NotNull
    public final String getProgress_bar_color() {
        return this.progress_bar_color;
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
        int iHashCode = this.progress_bar_bg_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37, this.progress_bar_color);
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
        com.google.android.gms.internal.ads.a.v("progress_bar_color=", Internal.sanitize(this.progress_bar_color), arrayList);
        com.google.android.gms.internal.ads.a.v("progress_bar_bg_color=", Internal.sanitize(this.progress_bar_bg_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ProgressBarConfig{", "}", null, 56);
    }

    public ProgressBarConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public ProgressBarConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.text_color = str2;
        this.progress_bar_color = str3;
        this.progress_bar_bg_color = str4;
    }
}
