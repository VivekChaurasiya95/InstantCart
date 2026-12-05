package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/ActionButton;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/presentation/dinersone/v1/ActionButton$Style;", ComposeSessionReplayConstants.CSS.STYLE, "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "actions", "icon_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/ActionButton$Style;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/ActionButton$Style;", "getStyle", "()Lcom/swiggy/presentation/dinersone/v1/ActionButton$Style;", "getIcon_url", "Ljava/util/List;", "getActions", "()Ljava/util/List;", "Style", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionButton extends Message {

    @NotNull
    public static final ProtoAdapter<ActionButton> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ActionButton.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.ActionButton", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Cta> actions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ActionButton$Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public ActionButton(String str, Style style, List list, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static ActionButton a(ActionButton actionButton, Style style, List list, ByteString byteString) {
        String str = actionButton.title;
        String str2 = actionButton.icon_url;
        actionButton.getClass();
        return new ActionButton(str, style, list, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActionButton)) {
            return false;
        }
        ActionButton actionButton = (ActionButton) obj;
        return Intrinsics.e(unknownFields(), actionButton.unknownFields()) && Intrinsics.e(this.title, actionButton.title) && Intrinsics.e(this.style, actionButton.style) && Intrinsics.e(this.actions, actionButton.actions) && Intrinsics.e(this.icon_url, actionButton.icon_url);
    }

    @NotNull
    public final List<Cta> getActions() {
        return this.actions;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
        Style style = this.style;
        int iHashCode = this.icon_url.hashCode() + androidx.camera.camera2.internal.l.d((iB + (style != null ? style.hashCode() : 0)) * 37, 37, this.actions);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        if (!this.actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("actions=", arrayList, this.actions);
        }
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ActionButton{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/ActionButton$Style;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "", "background_colour", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Ljava/lang/String;", "getBackground_colour", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Style extends Message {

        @NotNull
        public static final ProtoAdapter<Style> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Style.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.ActionButton.Style", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String background_colour;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Layout.CornerRadius corner_radius;

        public /* synthetic */ Style(Layout.CornerRadius cornerRadius, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : cornerRadius, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Style a(Style style, Layout.CornerRadius cornerRadius, ByteString byteString) {
            String str = style.background_colour;
            style.getClass();
            return new Style(cornerRadius, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Style)) {
                return false;
            }
            Style style = (Style) obj;
            return Intrinsics.e(unknownFields(), style.unknownFields()) && Intrinsics.e(this.corner_radius, style.corner_radius) && Intrinsics.e(this.background_colour, style.background_colour);
        }

        @NotNull
        public final String getBackground_colour() {
            return this.background_colour;
        }

        public final Layout.CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Layout.CornerRadius cornerRadius = this.corner_radius;
            int iHashCode2 = this.background_colour.hashCode() + ((iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37);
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
            Layout.CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            com.google.android.gms.internal.ads.a.v("background_colour=", Internal.sanitize(this.background_colour), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Style{", "}", null, 56);
        }

        public Style() {
            this(null, null, null, 7, null);
        }

        public Style(Layout.CornerRadius cornerRadius, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.corner_radius = cornerRadius;
            this.background_colour = str;
        }
    }

    public ActionButton() {
        this(null, null, null, null, null, 31, null);
    }

    public ActionButton(@NotNull String str, Style style, @NotNull List<Cta> list, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.style = style;
        this.icon_url = str2;
        this.actions = Internal.immutableCopyOf("actions", list);
    }
}
