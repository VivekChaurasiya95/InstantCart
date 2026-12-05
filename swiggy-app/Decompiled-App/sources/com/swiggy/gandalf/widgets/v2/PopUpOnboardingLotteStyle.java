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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle;", "Lcom/squareup/wire/Message;", "", "", "repeat_count", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "repeat_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;Lokio/ByteString;)V", "J", "getRepeat_count", "()J", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "getRepeat_mode", "()Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "LotteRepeatMode", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PopUpOnboardingLotteStyle extends Message {

    @NotNull
    public static final ProtoAdapter<PopUpOnboardingLotteStyle> ADAPTER = new ai(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopUpOnboardingLotteStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PopUpOnboardingLotteStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "repeatCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long repeat_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpOnboardingLotteStyle$LotteRepeatMode#ADAPTER", jsonName = "repeatMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final LotteRepeatMode repeat_mode;

    public /* synthetic */ PopUpOnboardingLotteStyle(long j2, LotteRepeatMode lotteRepeatMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE : lotteRepeatMode, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static PopUpOnboardingLotteStyle a(PopUpOnboardingLotteStyle popUpOnboardingLotteStyle, ByteString byteString) {
        long j2 = popUpOnboardingLotteStyle.repeat_count;
        LotteRepeatMode lotteRepeatMode = popUpOnboardingLotteStyle.repeat_mode;
        popUpOnboardingLotteStyle.getClass();
        return new PopUpOnboardingLotteStyle(j2, lotteRepeatMode, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PopUpOnboardingLotteStyle)) {
            return false;
        }
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyle = (PopUpOnboardingLotteStyle) obj;
        return Intrinsics.e(unknownFields(), popUpOnboardingLotteStyle.unknownFields()) && this.repeat_count == popUpOnboardingLotteStyle.repeat_count && Intrinsics.e(this.repeat_mode, popUpOnboardingLotteStyle.repeat_mode);
    }

    public final long getRepeat_count() {
        return this.repeat_count;
    }

    @NotNull
    public final LotteRepeatMode getRepeat_mode() {
        return this.repeat_mode;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.repeat_mode.hashCode() + androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.repeat_count);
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
        com.google.android.gms.internal.ads.a.o(this.repeat_count, "repeat_count=", arrayList);
        arrayList.add("repeat_mode=" + this.repeat_mode);
        return CollectionsKt.b0(arrayList, ", ", "PopUpOnboardingLotteStyle{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LOTTE_REPEAT_MODE_INVALID", "LOTTE_REPEAT_MODE_REVERSE", "LOTTE_REPEAT_MODE_RESTART", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$LOTTE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$LOTTE_REPEAT_MODE_RESTART;", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$LOTTE_REPEAT_MODE_REVERSE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LotteRepeatMode implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LotteRepeatMode> ADAPTER = new bi(kotlin.jvm.internal.q.a(LotteRepeatMode.class), Syntax.PROTO_3, LOTTE_REPEAT_MODE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26776a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$LOTTE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_REPEAT_MODE_INVALID extends LotteRepeatMode {

            @NotNull
            public static final LOTTE_REPEAT_MODE_INVALID INSTANCE = new LOTTE_REPEAT_MODE_INVALID();

            private LOTTE_REPEAT_MODE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_REPEAT_MODE_INVALID);
            }

            public final int hashCode() {
                return -437286631;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$LOTTE_REPEAT_MODE_RESTART;", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_REPEAT_MODE_RESTART extends LotteRepeatMode {

            @NotNull
            public static final LOTTE_REPEAT_MODE_RESTART INSTANCE = new LOTTE_REPEAT_MODE_RESTART();

            private LOTTE_REPEAT_MODE_RESTART() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_REPEAT_MODE_RESTART);
            }

            public final int hashCode() {
                return -1299565263;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_RESTART";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$LOTTE_REPEAT_MODE_REVERSE;", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_REPEAT_MODE_REVERSE extends LotteRepeatMode {

            @NotNull
            public static final LOTTE_REPEAT_MODE_REVERSE INSTANCE = new LOTTE_REPEAT_MODE_REVERSE();

            private LOTTE_REPEAT_MODE_REVERSE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_REPEAT_MODE_REVERSE);
            }

            public final int hashCode() {
                return -1297225212;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_REVERSE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PopUpOnboardingLotteStyle$LotteRepeatMode;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LotteRepeatMode {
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

            @Override // com.swiggy.gandalf.widgets.v2.PopUpOnboardingLotteStyle.LotteRepeatMode, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26776a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LotteRepeatMode(int i2) {
            this.f26776a = i2;
        }

        @NotNull
        public static final LotteRepeatMode fromValue(int i2) {
            if (i2 == 0) {
                return LOTTE_REPEAT_MODE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : LOTTE_REPEAT_MODE_RESTART.INSTANCE;
            }
            return LOTTE_REPEAT_MODE_REVERSE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26776a() {
            return this.f26776a;
        }

        public /* synthetic */ LotteRepeatMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public PopUpOnboardingLotteStyle() {
        this(0L, null, null, 7, null);
    }

    public PopUpOnboardingLotteStyle(long j2, @NotNull LotteRepeatMode lotteRepeatMode, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.repeat_count = j2;
        this.repeat_mode = lotteRepeatMode;
    }
}
