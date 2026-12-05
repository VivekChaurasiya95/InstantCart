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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u0004\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta;", "Lcom/squareup/wire/Message;", "", "", "is_menu_visitable", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;", "render_type", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;Lokio/ByteString;)V", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;", "getRender_type", "()Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;", "RenderType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridWidgetMeta extends Message {

    @NotNull
    public static final ProtoAdapter<GridWidgetMeta> ADAPTER = new o9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GridWidgetMeta.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GridWidgetMeta", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isMenuVisitable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_menu_visitable;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GridWidgetMeta$RenderType#ADAPTER", jsonName = "renderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final RenderType render_type;

    public /* synthetic */ GridWidgetMeta(boolean z, RenderType renderType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? RenderType.RENDER_TYPE_INVALID.INSTANCE : renderType, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static GridWidgetMeta a(GridWidgetMeta gridWidgetMeta, ByteString byteString) {
        boolean z = gridWidgetMeta.is_menu_visitable;
        RenderType renderType = gridWidgetMeta.render_type;
        gridWidgetMeta.getClass();
        return new GridWidgetMeta(z, renderType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GridWidgetMeta)) {
            return false;
        }
        GridWidgetMeta gridWidgetMeta = (GridWidgetMeta) obj;
        return Intrinsics.e(unknownFields(), gridWidgetMeta.unknownFields()) && this.is_menu_visitable == gridWidgetMeta.is_menu_visitable && Intrinsics.e(this.render_type, gridWidgetMeta.render_type);
    }

    @NotNull
    public final RenderType getRender_type() {
        return this.render_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.render_type.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_menu_visitable);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_menu_visitable, reason: from getter */
    public final boolean getIs_menu_visitable() {
        return this.is_menu_visitable;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_menu_visitable=", arrayList, this.is_menu_visitable);
        arrayList.add("render_type=" + this.render_type);
        return CollectionsKt.b0(arrayList, ", ", "GridWidgetMeta{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RENDER_TYPE_INVALID", "RENDER_TYPE_IMMERSIVE", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType$RENDER_TYPE_IMMERSIVE;", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType$RENDER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class RenderType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<RenderType> ADAPTER = new p9(kotlin.jvm.internal.q.a(RenderType.class), Syntax.PROTO_3, RENDER_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26737a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType$RENDER_TYPE_IMMERSIVE;", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RENDER_TYPE_IMMERSIVE extends RenderType {

            @NotNull
            public static final RENDER_TYPE_IMMERSIVE INSTANCE = new RENDER_TYPE_IMMERSIVE();

            private RENDER_TYPE_IMMERSIVE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RENDER_TYPE_IMMERSIVE);
            }

            public final int hashCode() {
                return -2031216803;
            }

            public final String toString() {
                return "RENDER_TYPE_IMMERSIVE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType$RENDER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RENDER_TYPE_INVALID extends RenderType {

            @NotNull
            public static final RENDER_TYPE_INVALID INSTANCE = new RENDER_TYPE_INVALID();

            private RENDER_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RENDER_TYPE_INVALID);
            }

            public final int hashCode() {
                return 620176153;
            }

            public final String toString() {
                return "RENDER_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/GridWidgetMeta$RenderType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends RenderType {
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

            @Override // com.swiggy.gandalf.widgets.v2.GridWidgetMeta.RenderType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26737a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private RenderType(int i2) {
            this.f26737a = i2;
        }

        @NotNull
        public static final RenderType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : RENDER_TYPE_IMMERSIVE.INSTANCE;
            }
            return RENDER_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26737a() {
            return this.f26737a;
        }

        public /* synthetic */ RenderType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public GridWidgetMeta() {
        this(false, null, null, 7, null);
    }

    public GridWidgetMeta(boolean z, @NotNull RenderType renderType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_menu_visitable = z;
        this.render_type = renderType;
    }
}
