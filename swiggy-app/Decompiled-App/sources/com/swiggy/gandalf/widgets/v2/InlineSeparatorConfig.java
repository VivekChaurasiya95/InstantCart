package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "type", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$InlineSeparatorConfigStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$InlineSeparatorConfigStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$InlineSeparatorConfigStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$InlineSeparatorConfigStyle;", "SeparatorType", "InlineSeparatorConfigStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineSeparatorConfig extends Message {

    @NotNull
    public static final ProtoAdapter<InlineSeparatorConfig> ADAPTER = new lb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineSeparatorConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InlineSeparatorConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/inline_separator_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig$InlineSeparatorConfigStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 5)
    private final InlineSeparatorConfigStyle style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", oneofName = in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SEPARATOR, schemaIndex = 1, tag = 2)
    private final TextInfo text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig$SeparatorType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final SeparatorType type;

    public /* synthetic */ InlineSeparatorConfig(SeparatorType separatorType, TextInfo textInfo, InlineSeparatorConfigStyle inlineSeparatorConfigStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? SeparatorType.SEPARATOR_TYPE_INVALID.INSTANCE : separatorType, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? null : inlineSeparatorConfigStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static InlineSeparatorConfig a(InlineSeparatorConfig inlineSeparatorConfig, TextInfo textInfo, InlineSeparatorConfigStyle inlineSeparatorConfigStyle, ByteString byteString) {
        SeparatorType separatorType = inlineSeparatorConfig.type;
        inlineSeparatorConfig.getClass();
        return new InlineSeparatorConfig(separatorType, textInfo, inlineSeparatorConfigStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineSeparatorConfig)) {
            return false;
        }
        InlineSeparatorConfig inlineSeparatorConfig = (InlineSeparatorConfig) obj;
        return Intrinsics.e(unknownFields(), inlineSeparatorConfig.unknownFields()) && Intrinsics.e(this.type, inlineSeparatorConfig.type) && Intrinsics.e(this.text, inlineSeparatorConfig.text) && Intrinsics.e(this.style, inlineSeparatorConfig.style);
    }

    public final InlineSeparatorConfigStyle getStyle() {
        return this.style;
    }

    public final TextInfo getText() {
        return this.text;
    }

    @NotNull
    public final SeparatorType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        TextInfo textInfo = this.text;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        InlineSeparatorConfigStyle inlineSeparatorConfigStyle = this.style;
        int iHashCode3 = iHashCode2 + (inlineSeparatorConfigStyle != null ? inlineSeparatorConfigStyle.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("type=" + this.type);
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            h.z("text=", textInfo, arrayList);
        }
        InlineSeparatorConfigStyle inlineSeparatorConfigStyle = this.style;
        if (inlineSeparatorConfigStyle != null) {
            arrayList.add("style=" + inlineSeparatorConfigStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "InlineSeparatorConfig{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SEPARATOR_TYPE_INVALID", "SEPARATOR_TYPE_SPACER", "SEPARATOR_TYPE_TEXT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$SEPARATOR_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$SEPARATOR_TYPE_SPACER;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$SEPARATOR_TYPE_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class SeparatorType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<SeparatorType> ADAPTER = new nb(kotlin.jvm.internal.q.a(SeparatorType.class), Syntax.PROTO_3, SEPARATOR_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26747a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$SEPARATOR_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SEPARATOR_TYPE_INVALID extends SeparatorType {

            @NotNull
            public static final SEPARATOR_TYPE_INVALID INSTANCE = new SEPARATOR_TYPE_INVALID();

            private SEPARATOR_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SEPARATOR_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1509656574;
            }

            public final String toString() {
                return "SEPARATOR_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$SEPARATOR_TYPE_SPACER;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SEPARATOR_TYPE_SPACER extends SeparatorType {

            @NotNull
            public static final SEPARATOR_TYPE_SPACER INSTANCE = new SEPARATOR_TYPE_SPACER();

            private SEPARATOR_TYPE_SPACER() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SEPARATOR_TYPE_SPACER);
            }

            public final int hashCode() {
                return 1444591909;
            }

            public final String toString() {
                return "SEPARATOR_TYPE_SPACER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$SEPARATOR_TYPE_TEXT;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SEPARATOR_TYPE_TEXT extends SeparatorType {

            @NotNull
            public static final SEPARATOR_TYPE_TEXT INSTANCE = new SEPARATOR_TYPE_TEXT();

            private SEPARATOR_TYPE_TEXT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SEPARATOR_TYPE_TEXT);
            }

            public final int hashCode() {
                return 1132248166;
            }

            public final String toString() {
                return "SEPARATOR_TYPE_TEXT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$SeparatorType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends SeparatorType {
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

            @Override // com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig.SeparatorType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26747a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private SeparatorType(int i2) {
            this.f26747a = i2;
        }

        @NotNull
        public static final SeparatorType fromValue(int i2) {
            if (i2 == 0) {
                return SEPARATOR_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : SEPARATOR_TYPE_TEXT.INSTANCE;
            }
            return SEPARATOR_TYPE_SPACER.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26747a() {
            return this.f26747a;
        }

        public /* synthetic */ SeparatorType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSeparatorConfig$InlineSeparatorConfigStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Padding;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class InlineSeparatorConfigStyle extends Message {

        @NotNull
        public static final ProtoAdapter<InlineSeparatorConfigStyle> ADAPTER = new mb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineSeparatorConfigStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InlineSeparatorConfig.InlineSeparatorConfigStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/inline_separator_config.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Padding padding;

        public /* synthetic */ InlineSeparatorConfigStyle(Padding padding, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : padding, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof InlineSeparatorConfigStyle)) {
                return false;
            }
            InlineSeparatorConfigStyle inlineSeparatorConfigStyle = (InlineSeparatorConfigStyle) obj;
            return Intrinsics.e(unknownFields(), inlineSeparatorConfigStyle.unknownFields()) && Intrinsics.e(this.padding, inlineSeparatorConfigStyle.padding);
        }

        public final Padding getPadding() {
            return this.padding;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Padding padding = this.padding;
            int iHashCode2 = iHashCode + (padding != null ? padding.hashCode() : 0);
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
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "InlineSeparatorConfigStyle{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InlineSeparatorConfigStyle() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public InlineSeparatorConfigStyle(Padding padding, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.padding = padding;
        }
    }

    public InlineSeparatorConfig() {
        this(null, null, null, null, 15, null);
    }

    public InlineSeparatorConfig(@NotNull SeparatorType separatorType, TextInfo textInfo, InlineSeparatorConfigStyle inlineSeparatorConfigStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = separatorType;
        this.text = textInfo;
        this.style = inlineSeparatorConfigStyle;
    }
}
