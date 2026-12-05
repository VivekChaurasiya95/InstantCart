package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBA\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestion;", "suggestions", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "", "lottie_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;", "getWidget_type", "()Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;", "Ljava/lang/String;", "getLottie_url", "()Ljava/lang/String;", "Ljava/util/List;", "getSuggestions", "()Ljava/util/List;", "WidgetType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineSuggestionContainer extends Message {

    @NotNull
    public static final ProtoAdapter<InlineSuggestionContainer> ADAPTER = new pb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineSuggestionContainer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InlineSuggestionContainer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String lottie_url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineSuggestion#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<InlineSuggestion> suggestions;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineSuggestionContainer$WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final WidgetType widget_type;

    public InlineSuggestionContainer(List list, Layout layout, WidgetType widgetType, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static InlineSuggestionContainer a(InlineSuggestionContainer inlineSuggestionContainer, List list, Layout layout, ByteString byteString) {
        WidgetType widgetType = inlineSuggestionContainer.widget_type;
        String str = inlineSuggestionContainer.lottie_url;
        inlineSuggestionContainer.getClass();
        return new InlineSuggestionContainer(list, layout, widgetType, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineSuggestionContainer)) {
            return false;
        }
        InlineSuggestionContainer inlineSuggestionContainer = (InlineSuggestionContainer) obj;
        return Intrinsics.e(unknownFields(), inlineSuggestionContainer.unknownFields()) && Intrinsics.e(this.suggestions, inlineSuggestionContainer.suggestions) && Intrinsics.e(this.layout, inlineSuggestionContainer.layout) && Intrinsics.e(this.widget_type, inlineSuggestionContainer.widget_type) && Intrinsics.e(this.lottie_url, inlineSuggestionContainer.lottie_url);
    }

    public final Layout getLayout() {
        return this.layout;
    }

    @NotNull
    public final String getLottie_url() {
        return this.lottie_url;
    }

    @NotNull
    public final List<InlineSuggestion> getSuggestions() {
        return this.suggestions;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.suggestions);
        Layout layout = this.layout;
        int iHashCode = this.lottie_url.hashCode() + ((this.widget_type.hashCode() + ((iD + (layout != null ? layout.hashCode() : 0)) * 37)) * 37);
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
        if (!this.suggestions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("suggestions=", arrayList, this.suggestions);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        arrayList.add("widget_type=" + this.widget_type);
        com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InlineSuggestionContainer{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "WIDGET_TYPE_INVALID", "WIDGET_TYPE_GRADIENT_SUGGESTIONS", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType$WIDGET_TYPE_GRADIENT_SUGGESTIONS;", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType$WIDGET_TYPE_INVALID;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class WidgetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<WidgetType> ADAPTER = new qb(kotlin.jvm.internal.q.a(WidgetType.class), Syntax.PROTO_3, WIDGET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26748a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends WidgetType {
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

            @Override // com.swiggy.gandalf.widgets.v2.InlineSuggestionContainer.WidgetType, com.squareup.wire.WireEnum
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType$WIDGET_TYPE_GRADIENT_SUGGESTIONS;", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_GRADIENT_SUGGESTIONS extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_GRADIENT_SUGGESTIONS INSTANCE = new WIDGET_TYPE_GRADIENT_SUGGESTIONS();

            private WIDGET_TYPE_GRADIENT_SUGGESTIONS() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_GRADIENT_SUGGESTIONS);
            }

            public final int hashCode() {
                return 741313101;
            }

            public final String toString() {
                return "WIDGET_TYPE_GRADIENT_SUGGESTIONS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/InlineSuggestionContainer$WidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_INVALID extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_INVALID INSTANCE = new WIDGET_TYPE_INVALID();

            private WIDGET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_INVALID);
            }

            public final int hashCode() {
                return 528657066;
            }

            public final String toString() {
                return "WIDGET_TYPE_INVALID";
            }
        }

        private WidgetType(int i2) {
            this.f26748a = i2;
        }

        @NotNull
        public static final WidgetType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : WIDGET_TYPE_GRADIENT_SUGGESTIONS.INSTANCE;
            }
            return WIDGET_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26747a() {
            return this.f26748a;
        }

        public /* synthetic */ WidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public InlineSuggestionContainer(@NotNull List<InlineSuggestion> list, Layout layout, @NotNull WidgetType widgetType, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.layout = layout;
        this.widget_type = widgetType;
        this.lottie_url = str;
        this.suggestions = Internal.immutableCopyOf("suggestions", list);
    }

    public InlineSuggestionContainer() {
        this(null, null, null, null, null, 31, null);
    }
}
