package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/Tooltip;", "tooltip", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;Lcom/swiggy/gandalf/widgets/v2/Tooltip;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "getView_type", "()Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/Tooltip;", "getTooltip", "()Lcom/swiggy/gandalf/widgets/v2/Tooltip;", "ViewType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FixedFacetConfig extends Message {

    @NotNull
    public static final ProtoAdapter<FixedFacetConfig> ADAPTER = new m7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FixedFacetConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FixedFacetConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tooltip#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final C0211Tooltip tooltip;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FixedFacetConfig$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ViewType view_type;

    public /* synthetic */ FixedFacetConfig(ViewType viewType, C0211Tooltip c0211Tooltip, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 2) != 0 ? null : c0211Tooltip, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static FixedFacetConfig a(FixedFacetConfig fixedFacetConfig, C0211Tooltip c0211Tooltip, ByteString byteString) {
        ViewType viewType = fixedFacetConfig.view_type;
        fixedFacetConfig.getClass();
        return new FixedFacetConfig(viewType, c0211Tooltip, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FixedFacetConfig)) {
            return false;
        }
        FixedFacetConfig fixedFacetConfig = (FixedFacetConfig) obj;
        return Intrinsics.e(unknownFields(), fixedFacetConfig.unknownFields()) && Intrinsics.e(this.view_type, fixedFacetConfig.view_type) && Intrinsics.e(this.tooltip, fixedFacetConfig.tooltip);
    }

    public final C0211Tooltip getTooltip() {
        return this.tooltip;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.view_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        C0211Tooltip c0211Tooltip = this.tooltip;
        int iHashCode2 = iHashCode + (c0211Tooltip != null ? c0211Tooltip.hashCode() : 0);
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
        arrayList.add("view_type=" + this.view_type);
        C0211Tooltip c0211Tooltip = this.tooltip;
        if (c0211Tooltip != null) {
            arrayList.add("tooltip=" + c0211Tooltip);
        }
        return CollectionsKt.b0(arrayList, ", ", "FixedFacetConfig{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_CIRCLE", "VIEW_TYPE_RECTANGLE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$VIEW_TYPE_CIRCLE;", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$VIEW_TYPE_RECTANGLE;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new n7(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26726a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ViewType {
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

            @Override // com.swiggy.gandalf.widgets.v2.FixedFacetConfig.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26726a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$VIEW_TYPE_CIRCLE;", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_CIRCLE extends ViewType {

            @NotNull
            public static final VIEW_TYPE_CIRCLE INSTANCE = new VIEW_TYPE_CIRCLE();

            private VIEW_TYPE_CIRCLE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_CIRCLE);
            }

            public final int hashCode() {
                return -410385692;
            }

            public final String toString() {
                return "VIEW_TYPE_CIRCLE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

            private VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1339780675;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType$VIEW_TYPE_RECTANGLE;", "Lcom/swiggy/gandalf/widgets/v2/FixedFacetConfig$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_RECTANGLE extends ViewType {

            @NotNull
            public static final VIEW_TYPE_RECTANGLE INSTANCE = new VIEW_TYPE_RECTANGLE();

            private VIEW_TYPE_RECTANGLE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_RECTANGLE);
            }

            public final int hashCode() {
                return -1997323589;
            }

            public final String toString() {
                return "VIEW_TYPE_RECTANGLE";
            }
        }

        private ViewType(int i2) {
            this.f26726a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            if (i2 == 0) {
                return VIEW_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : VIEW_TYPE_RECTANGLE.INSTANCE;
            }
            return VIEW_TYPE_CIRCLE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26726a() {
            return this.f26726a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public FixedFacetConfig() {
        this(null, null, null, 7, null);
    }

    public FixedFacetConfig(@NotNull ViewType viewType, C0211Tooltip c0211Tooltip, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_type = viewType;
        this.tooltip = c0211Tooltip;
    }
}
