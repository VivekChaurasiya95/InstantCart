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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0004\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig;", "Lcom/squareup/wire/Message;", "", "", "is_gyro_enabled", "", "", "stokes_gradient_config_list", "", "gyroscope_angle", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "gyro_scope_style", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/util/List;ILcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;Lokio/ByteString;)V", "Z", "()Z", "I", "getGyroscope_angle", "()I", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "getGyro_scope_style", "()Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "Ljava/util/List;", "getStokes_gradient_config_list", "()Ljava/util/List;", "GyroScopeStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GyroConfig extends Message {

    @NotNull
    public static final ProtoAdapter<GyroConfig> ADAPTER = new t9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GyroConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GyroConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/gyro_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GyroConfig$GyroScopeStyle#ADAPTER", jsonName = "gyroScopeStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final GyroScopeStyle gyro_scope_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "gyroscopeAngle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int gyroscope_angle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isGyroEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_gyro_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "stokesGradientConfigList", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> stokes_gradient_config_list;

    public GyroConfig(boolean z, List list, int i2, GyroScopeStyle gyroScopeStyle, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? EmptyList.f87280a : list, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? GyroScopeStyle.GYRO_SCOPE_STYLE_INVALID.INSTANCE : gyroScopeStyle, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static GyroConfig a(GyroConfig gyroConfig, ByteString byteString) {
        boolean z = gyroConfig.is_gyro_enabled;
        List<String> list = gyroConfig.stokes_gradient_config_list;
        int i2 = gyroConfig.gyroscope_angle;
        GyroScopeStyle gyroScopeStyle = gyroConfig.gyro_scope_style;
        gyroConfig.getClass();
        return new GyroConfig(z, list, i2, gyroScopeStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GyroConfig)) {
            return false;
        }
        GyroConfig gyroConfig = (GyroConfig) obj;
        return Intrinsics.e(unknownFields(), gyroConfig.unknownFields()) && this.is_gyro_enabled == gyroConfig.is_gyro_enabled && Intrinsics.e(this.stokes_gradient_config_list, gyroConfig.stokes_gradient_config_list) && this.gyroscope_angle == gyroConfig.gyroscope_angle && Intrinsics.e(this.gyro_scope_style, gyroConfig.gyro_scope_style);
    }

    @NotNull
    public final GyroScopeStyle getGyro_scope_style() {
        return this.gyro_scope_style;
    }

    public final int getGyroscope_angle() {
        return this.gyroscope_angle;
    }

    @NotNull
    public final List<String> getStokes_gradient_config_list() {
        return this.stokes_gradient_config_list;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.gyro_scope_style.hashCode() + androidx.camera.camera2.internal.l.b(this.gyroscope_angle, androidx.camera.camera2.internal.l.d(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_gyro_enabled), 37, this.stokes_gradient_config_list), 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_gyro_enabled, reason: from getter */
    public final boolean getIs_gyro_enabled() {
        return this.is_gyro_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_gyro_enabled=", arrayList, this.is_gyro_enabled);
        if (!this.stokes_gradient_config_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("stokes_gradient_config_list=", Internal.sanitize(this.stokes_gradient_config_list), arrayList);
        }
        com.appsflyer.internal.k.q(this.gyroscope_angle, "gyroscope_angle=", arrayList);
        arrayList.add("gyro_scope_style=" + this.gyro_scope_style);
        return CollectionsKt.b0(arrayList, ", ", "GyroConfig{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "GYRO_SCOPE_STYLE_INVALID", "GYRO_SCOPE_STYLE_HORIZONTAL", "GYRO_SCOPE_STYLE_VERTICAL", "GYRO_SCOPE_STYLE_BOTH", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_BOTH;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class GyroScopeStyle implements WireEnum {

        @NotNull
        public static final ProtoAdapter<GyroScopeStyle> ADAPTER = new u9(kotlin.jvm.internal.q.a(GyroScopeStyle.class), Syntax.PROTO_3, GYRO_SCOPE_STYLE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26738a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static GyroScopeStyle a(int i2) {
                if (i2 == 0) {
                    return GYRO_SCOPE_STYLE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return GYRO_SCOPE_STYLE_HORIZONTAL.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : GYRO_SCOPE_STYLE_BOTH.INSTANCE;
                }
                return GYRO_SCOPE_STYLE_VERTICAL.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_BOTH;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_BOTH extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_BOTH INSTANCE = new GYRO_SCOPE_STYLE_BOTH();

            private GYRO_SCOPE_STYLE_BOTH() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_BOTH);
            }

            public final int hashCode() {
                return -1106440254;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_BOTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_HORIZONTAL;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_HORIZONTAL extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_HORIZONTAL INSTANCE = new GYRO_SCOPE_STYLE_HORIZONTAL();

            private GYRO_SCOPE_STYLE_HORIZONTAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_HORIZONTAL);
            }

            public final int hashCode() {
                return -1859297371;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_INVALID extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_INVALID INSTANCE = new GYRO_SCOPE_STYLE_INVALID();

            private GYRO_SCOPE_STYLE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_INVALID);
            }

            public final int hashCode() {
                return -491934218;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$GYRO_SCOPE_STYLE_VERTICAL;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class GYRO_SCOPE_STYLE_VERTICAL extends GyroScopeStyle {

            @NotNull
            public static final GYRO_SCOPE_STYLE_VERTICAL INSTANCE = new GYRO_SCOPE_STYLE_VERTICAL();

            private GYRO_SCOPE_STYLE_VERTICAL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof GYRO_SCOPE_STYLE_VERTICAL);
            }

            public final int hashCode() {
                return -678024393;
            }

            public final String toString() {
                return "GYRO_SCOPE_STYLE_VERTICAL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/GyroConfig$GyroScopeStyle;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends GyroScopeStyle {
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

            @Override // com.swiggy.gandalf.widgets.v2.GyroConfig.GyroScopeStyle, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27084a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private GyroScopeStyle(int i2) {
            this.f26738a = i2;
        }

        @NotNull
        public static final GyroScopeStyle fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27084a() {
            return this.f26738a;
        }

        public /* synthetic */ GyroScopeStyle(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public GyroConfig(boolean z, @NotNull List<String> list, int i2, @NotNull GyroScopeStyle gyroScopeStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_gyro_enabled = z;
        this.gyroscope_angle = i2;
        this.gyro_scope_style = gyroScopeStyle;
        this.stokes_gradient_config_list = Internal.immutableCopyOf("stokes_gradient_config_list", list);
    }

    public GyroConfig() {
        this(false, null, 0, null, null, 31, null);
    }
}
