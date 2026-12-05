package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Button;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "link", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;", "cta_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getLink", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;", "getCta_type", "()Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;", "ButtonType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Button extends Message {

    @NotNull
    public static final ProtoAdapter<Button> ADAPTER = new z1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Button.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Button", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/button.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Button$ButtonType#ADAPTER", jsonName = "ctaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final ButtonType cta_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String link;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo text;

    public /* synthetic */ Button(TextInfo textInfo, String str, ButtonType buttonType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ButtonType.BUTTON_TYPE_INVALID.INSTANCE : buttonType, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Button a(Button button, TextInfo textInfo, ByteString byteString) {
        String str = button.link;
        ButtonType buttonType = button.cta_type;
        button.getClass();
        return new Button(textInfo, str, buttonType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Button)) {
            return false;
        }
        Button button = (Button) obj;
        return Intrinsics.e(unknownFields(), button.unknownFields()) && Intrinsics.e(this.text, button.text) && Intrinsics.e(this.link, button.link) && Intrinsics.e(this.cta_type, button.cta_type);
    }

    @NotNull
    public final ButtonType getCta_type() {
        return this.cta_type;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    public final TextInfo getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.text;
        int iHashCode2 = this.cta_type.hashCode() + defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.link);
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
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            h.z("text=", textInfo, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
        arrayList.add("cta_type=" + this.cta_type);
        return CollectionsKt.b0(arrayList, ", ", "Button{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BUTTON_TYPE_INVALID", "BUTTON_TYPE_POSITIVE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType$BUTTON_TYPE_POSITIVE;", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ButtonType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ButtonType> ADAPTER = new y1(kotlin.jvm.internal.q.a(ButtonType.class), Syntax.PROTO_3, BUTTON_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26691a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BUTTON_TYPE_INVALID extends ButtonType {

            @NotNull
            public static final BUTTON_TYPE_INVALID INSTANCE = new BUTTON_TYPE_INVALID();

            private BUTTON_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BUTTON_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1657102250;
            }

            public final String toString() {
                return "BUTTON_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType$BUTTON_TYPE_POSITIVE;", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class BUTTON_TYPE_POSITIVE extends ButtonType {

            @NotNull
            public static final BUTTON_TYPE_POSITIVE INSTANCE = new BUTTON_TYPE_POSITIVE();

            private BUTTON_TYPE_POSITIVE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof BUTTON_TYPE_POSITIVE);
            }

            public final int hashCode() {
                return 293451610;
            }

            public final String toString() {
                return "BUTTON_TYPE_POSITIVE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/Button$ButtonType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ButtonType {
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

            @Override // com.swiggy.gandalf.widgets.v2.Button.ButtonType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26691a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private ButtonType(int i2) {
            this.f26691a = i2;
        }

        @NotNull
        public static final ButtonType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : BUTTON_TYPE_POSITIVE.INSTANCE;
            }
            return BUTTON_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26691a() {
            return this.f26691a;
        }

        public /* synthetic */ ButtonType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public Button() {
        this(null, null, null, null, 15, null);
    }

    public Button(TextInfo textInfo, @NotNull String str, @NotNull ButtonType buttonType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textInfo;
        this.link = str;
        this.cta_type = buttonType;
    }
}
