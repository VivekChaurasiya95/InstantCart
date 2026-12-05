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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextConfig;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "text_size", "text_color", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "view_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ViewConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "F", "getText_size", "()F", "getText_color", "Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "getView_config", "()Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextConfig extends Message {

    @NotNull
    public static final ProtoAdapter<TextConfig> ADAPTER = new xo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "textSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float text_size;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ViewConfig#ADAPTER", jsonName = "viewConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ViewConfig view_config;

    public /* synthetic */ TextConfig(String str, float f2, String str2, ViewConfig viewConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : viewConfig, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextConfig a(TextConfig textConfig, ViewConfig viewConfig, ByteString byteString) {
        String str = textConfig.text;
        float f2 = textConfig.text_size;
        String str2 = textConfig.text_color;
        textConfig.getClass();
        return new TextConfig(str, f2, str2, viewConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextConfig)) {
            return false;
        }
        TextConfig textConfig = (TextConfig) obj;
        return Intrinsics.e(unknownFields(), textConfig.unknownFields()) && Intrinsics.e(this.text, textConfig.text) && this.text_size == textConfig.text_size && Intrinsics.e(this.text_color, textConfig.text_color) && Intrinsics.e(this.view_config, textConfig.view_config);
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final float getText_size() {
        return this.text_size;
    }

    public final ViewConfig getView_config() {
        return this.view_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.appcompat.widget.a1.c(this.text_size, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37), 37, this.text_color);
        ViewConfig viewConfig = this.view_config;
        int iHashCode = iB + (viewConfig != null ? viewConfig.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.p("text_size=", this.text_size, arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        ViewConfig viewConfig = this.view_config;
        if (viewConfig != null) {
            arrayList.add("view_config=" + viewConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "TextConfig{", "}", null, 56);
    }

    public TextConfig() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, 31, null);
    }

    public TextConfig(@NotNull String str, float f2, @NotNull String str2, ViewConfig viewConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.text_size = f2;
        this.text_color = str2;
        this.view_config = viewConfig;
    }
}
