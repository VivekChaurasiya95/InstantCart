package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\"\u0010\u001bR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000e\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b-\u0010\u001bR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Action;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "behaviour", "sub_text", EntityTileTextContainer.TITLE, "cloudinary_image_id", "", "scroll_threshold", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "type", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILcom/swiggy/gandalf/widgets/v2/ActionType;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "getBehaviour", "()Lcom/swiggy/gandalf/widgets/v2/CtaBehaviour;", "getSub_text", "getTitle", "getCloudinary_image_id", "I", "getScroll_threshold", "()I", "getHeight", "getWidth", "Lcom/swiggy/gandalf/widgets/v2/ActionType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/ActionType;", "getWidget_id", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Action extends Message {

    @NotNull
    public static final ProtoAdapter<Action> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Action.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Action", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/action.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CtaBehaviour#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final CtaBehaviour behaviour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "cloudinaryImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String cloudinary_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int height;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "scrollThreshold", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int scroll_threshold;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final ContainerStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ActionType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final ActionType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final int width;

    public /* synthetic */ Action(String str, Cta cta, CtaBehaviour ctaBehaviour, String str2, String str3, String str4, int i2, int i3, int i4, ActionType actionType, String str5, ContainerStyle containerStyle, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? null : cta, (i5 & 4) != 0 ? CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE : ctaBehaviour, (i5 & 8) != 0 ? "" : str2, (i5 & 16) != 0 ? "" : str3, (i5 & 32) != 0 ? "" : str4, (i5 & 64) != 0 ? 0 : i2, (i5 & 128) != 0 ? 0 : i3, (i5 & 256) == 0 ? i4 : 0, (i5 & 512) != 0 ? ActionType.ACTION_TYPE_INVALID.INSTANCE : actionType, (i5 & 1024) == 0 ? str5 : "", (i5 & Barcode.FORMAT_PDF417) == 0 ? containerStyle : null, (i5 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static Action a(Action action, Cta cta, ContainerStyle containerStyle, ByteString byteString) {
        String str = action.text;
        CtaBehaviour ctaBehaviour = action.behaviour;
        String str2 = action.sub_text;
        String str3 = action.title;
        String str4 = action.cloudinary_image_id;
        int i2 = action.scroll_threshold;
        int i3 = action.height;
        int i4 = action.width;
        ActionType actionType = action.type;
        String str5 = action.widget_id;
        action.getClass();
        return new Action(str, cta, ctaBehaviour, str2, str3, str4, i2, i3, i4, actionType, str5, containerStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Action)) {
            return false;
        }
        Action action = (Action) obj;
        return Intrinsics.e(unknownFields(), action.unknownFields()) && Intrinsics.e(this.text, action.text) && Intrinsics.e(this.cta, action.cta) && Intrinsics.e(this.behaviour, action.behaviour) && Intrinsics.e(this.sub_text, action.sub_text) && Intrinsics.e(this.title, action.title) && Intrinsics.e(this.cloudinary_image_id, action.cloudinary_image_id) && this.scroll_threshold == action.scroll_threshold && this.height == action.height && this.width == action.width && Intrinsics.e(this.type, action.type) && Intrinsics.e(this.widget_id, action.widget_id) && Intrinsics.e(this.style, action.style);
    }

    @NotNull
    public final CtaBehaviour getBehaviour() {
        return this.behaviour;
    }

    @NotNull
    public final String getCloudinary_image_id() {
        return this.cloudinary_image_id;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getScroll_threshold() {
        return this.scroll_threshold;
    }

    public final ContainerStyle getStyle() {
        return this.style;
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
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ActionType getType() {
        return this.type;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
        Cta cta = this.cta;
        int iB2 = defpackage.w.b((this.type.hashCode() + androidx.camera.camera2.internal.l.b(this.width, androidx.camera.camera2.internal.l.b(this.height, androidx.camera.camera2.internal.l.b(this.scroll_threshold, defpackage.w.b(defpackage.w.b(defpackage.w.b((this.behaviour.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37)) * 37, 37, this.sub_text), 37, this.title), 37, this.cloudinary_image_id), 37), 37), 37)) * 37, 37, this.widget_id);
        ContainerStyle containerStyle = this.style;
        int iHashCode = iB2 + (containerStyle != null ? containerStyle.hashCode() : 0);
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
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        arrayList.add("behaviour=" + this.behaviour);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("cloudinary_image_id=", Internal.sanitize(this.cloudinary_image_id), arrayList);
        com.appsflyer.internal.k.q(this.scroll_threshold, "scroll_threshold=", arrayList);
        com.appsflyer.internal.k.q(this.height, "height=", arrayList);
        com.appsflyer.internal.k.q(this.width, "width=", arrayList);
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ContainerStyle containerStyle = this.style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("style=", containerStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Action{", "}", null, 56);
    }

    public Action() {
        this(null, null, null, null, null, null, 0, 0, 0, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public Action(@NotNull String str, Cta cta, @NotNull CtaBehaviour ctaBehaviour, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, int i3, int i4, @NotNull ActionType actionType, @NotNull String str5, ContainerStyle containerStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.cta = cta;
        this.behaviour = ctaBehaviour;
        this.sub_text = str2;
        this.title = str3;
        this.cloudinary_image_id = str4;
        this.scroll_threshold = i2;
        this.height = i3;
        this.width = i4;
        this.type = actionType;
        this.widget_id = str5;
        this.style = containerStyle;
    }
}
