package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0006\u0012\u0013\u0014\u0015\u0016\u0017B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$ItemStyle;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "LotteCardInfo", "LotteStyle", "LotteRepeatMode", "ItemStyle", "SlaDetails", "LotteBehaviour", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LotteInfoLayoutCard extends Message {

    @NotNull
    public static final ProtoAdapter<LotteInfoLayoutCard> ADAPTER = new od(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LotteInfoLayoutCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteInfoLayoutCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/lotte_info_layout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<LotteCardInfo> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ItemStyle style;

    public LotteInfoLayoutCard(List list, ItemStyle itemStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LotteInfoLayoutCard)) {
            return false;
        }
        LotteInfoLayoutCard lotteInfoLayoutCard = (LotteInfoLayoutCard) obj;
        return Intrinsics.e(unknownFields(), lotteInfoLayoutCard.unknownFields()) && Intrinsics.e(this.info, lotteInfoLayoutCard.info) && Intrinsics.e(this.style, lotteInfoLayoutCard.style);
    }

    @NotNull
    public final List<LotteCardInfo> getInfo() {
        return this.info;
    }

    public final ItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        ItemStyle itemStyle = this.style;
        int iHashCode = iD + (itemStyle != null ? itemStyle.hashCode() : 0);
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
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            arrayList.add("style=" + itemStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "LotteInfoLayoutCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LOTTE_BEHAVIOUR_INVALID", "LOTTE_BEHAVIOUR_PLAY_ON_CLICK", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour$LOTTE_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour$LOTTE_BEHAVIOUR_PLAY_ON_CLICK;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LotteBehaviour implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LotteBehaviour> ADAPTER = new qd(kotlin.jvm.internal.q.a(LotteBehaviour.class), Syntax.PROTO_3, LOTTE_BEHAVIOUR_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26761a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour$LOTTE_BEHAVIOUR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_BEHAVIOUR_INVALID extends LotteBehaviour {

            @NotNull
            public static final LOTTE_BEHAVIOUR_INVALID INSTANCE = new LOTTE_BEHAVIOUR_INVALID();

            private LOTTE_BEHAVIOUR_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_BEHAVIOUR_INVALID);
            }

            public final int hashCode() {
                return -498274484;
            }

            public final String toString() {
                return "LOTTE_BEHAVIOUR_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour$LOTTE_BEHAVIOUR_PLAY_ON_CLICK;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LOTTE_BEHAVIOUR_PLAY_ON_CLICK extends LotteBehaviour {

            @NotNull
            public static final LOTTE_BEHAVIOUR_PLAY_ON_CLICK INSTANCE = new LOTTE_BEHAVIOUR_PLAY_ON_CLICK();

            private LOTTE_BEHAVIOUR_PLAY_ON_CLICK() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LOTTE_BEHAVIOUR_PLAY_ON_CLICK);
            }

            public final int hashCode() {
                return -325917336;
            }

            public final String toString() {
                return "LOTTE_BEHAVIOUR_PLAY_ON_CLICK";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LotteBehaviour {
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

            @Override // com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard.LotteBehaviour, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26746a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LotteBehaviour(int i2) {
            this.f26761a = i2;
        }

        @NotNull
        public static final LotteBehaviour fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : LOTTE_BEHAVIOUR_PLAY_ON_CLICK.INSTANCE;
            }
            return LOTTE_BEHAVIOUR_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26746a() {
            return this.f26761a;
        }

        public /* synthetic */ LotteBehaviour(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LOTTE_REPEAT_MODE_INVALID", "LOTTE_REPEAT_MODE_REVERSE", "LOTTE_REPEAT_MODE_RESTART", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$LOTTE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$LOTTE_REPEAT_MODE_RESTART;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$LOTTE_REPEAT_MODE_REVERSE;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LotteRepeatMode implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LotteRepeatMode> ADAPTER = new td(kotlin.jvm.internal.q.a(LotteRepeatMode.class), Syntax.PROTO_3, LOTTE_REPEAT_MODE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26762a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$LOTTE_REPEAT_MODE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -1551424531;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$LOTTE_REPEAT_MODE_RESTART;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1881264133;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_RESTART";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$LOTTE_REPEAT_MODE_REVERSE;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1883604184;
            }

            public final String toString() {
                return "LOTTE_REPEAT_MODE_REVERSE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard.LotteRepeatMode, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26746a() {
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
            this.f26762a = i2;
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
        public int getF26746a() {
            return this.f26762a;
        }

        public /* synthetic */ LotteRepeatMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bK\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0084\u0001B\u008b\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0!\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020)\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\u0014\b\u0002\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030/\u0012\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u0002010!\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002060!\u0012\b\b\u0002\u00109\u001a\u000208\u0012\b\b\u0002\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010>\u001a\u0004\bA\u0010@R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010>\u001a\u0004\bE\u0010@R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010F\u001a\u0004\b\n\u0010GR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010H\u001a\u0004\bI\u0010JR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\bN\u0010@R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010>\u001a\u0004\bR\u0010@R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010F\u001a\u0004\b\u0015\u0010GR\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010>\u001a\u0004\bV\u0010@R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010Z\u001a\u0004\b[\u0010\\R\u001a\u0010\u001c\u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010`\u001a\u0004\ba\u0010bR\u001a\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010c\u001a\u0004\bd\u0010eR\u001a\u0010&\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010>\u001a\u0004\bf\u0010@R\u001a\u0010'\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010>\u001a\u0004\bg\u0010@R\u001a\u0010(\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010>\u001a\u0004\bh\u0010@R\u001a\u0010*\u001a\u00020)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010i\u001a\u0004\bj\u0010kR\u001c\u0010,\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010l\u001a\u0004\bm\u0010nR\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010o\u001a\u0004\bp\u0010qR\u001c\u00104\u001a\u0004\u0018\u0001038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010r\u001a\u0004\bs\u0010tR\u001c\u00105\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010B\u001a\u0004\bu\u0010DR\u001a\u00109\u001a\u0002088\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010v\u001a\u0004\bw\u0010xR&\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010y\u0012\u0004\b|\u0010}\u001a\u0004\bz\u0010{R \u0010%\u001a\b\u0012\u0004\u0012\u00020$0!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010y\u001a\u0004\b~\u0010{R(\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030/8\u0006X\u0087\u0004¢\u0006\u000e\n\u0004\b0\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u00102\u001a\b\u0012\u0004\u0012\u0002010!8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b2\u0010y\u001a\u0005\b\u0082\u0001\u0010{R!\u00107\u001a\b\u0012\u0004\u0012\u0002060!8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b7\u0010y\u001a\u0005\b\u0083\u0001\u0010{¨\u0006\u0085\u0001"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "lotte_url", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "entity_type", "", "is_frequency_capping_enabled", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "lotte_style", "thumbnail", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "entity_id", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "is_manual_ads", "lotte_fallback", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$SlaDetails;", "sla_details", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "external_marketing", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;", "lotte_behaviour", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "theme_type", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "ad_provider_type", "", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfo;", "dynamic_info", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info_v2", EntityTileTextContainer.TITLE, "sub_title", "title_icon", "", "auto_scroll_timer", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "overlay", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo$DarkMode;", "dark_mode", "", "meta_info", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_config", "Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "footer_overlay", "banner_cta", "Lcom/swiggy/gandalf/widgets/v2/RiveEventAction;", "rive_event_actions", "Lcom/swiggy/gandalf/widgets/v2/Position;", "position", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$SlaDetails;Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Lcom/swiggy/gandalf/widgets/v2/AdProviderType;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo$DarkMode;Ljava/util/Map;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Position;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getLotte_url", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getEntity_type", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getLotte_style", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getThumbnail", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getEntity_id", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getLotte_fallback", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$SlaDetails;", "getSla_details", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$SlaDetails;", "Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "getExternal_marketing", "()Lcom/swiggy/gandalf/widgets/v2/ExternalMarketing;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;", "getLotte_behaviour", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteBehaviour;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "getAd_provider_type", "()Lcom/swiggy/gandalf/widgets/v2/AdProviderType;", "getTitle", "getSub_title", "getTitle_icon", "I", "getAuto_scroll_timer", "()I", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "getOverlay", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoOverlay;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo$DarkMode;", "getDark_mode", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo$DarkMode;", "Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "getFooter_overlay", "()Lcom/swiggy/gandalf/widgets/v2/FooterOverlay;", "getBanner_cta", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "Ljava/util/List;", "getDynamic_info", "()Ljava/util/List;", "getDynamic_info$annotations", "()V", "getDynamic_info_v2", "Ljava/util/Map;", "getMeta_info", "()Ljava/util/Map;", "getGradient_config", "getRive_event_actions", "DarkMode", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LotteCardInfo extends Message {

        @NotNull
        public static final ProtoAdapter<LotteCardInfo> ADAPTER = new rd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LotteCardInfo.class), Syntax.PROTO_3);
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final ImageInfoLayoutCard.Accessibility accessibility;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta action;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdProviderType#ADAPTER", jsonName = "adProviderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
        @NotNull
        private final AdProviderType ad_provider_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoScrollTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
        private final int auto_scroll_timer;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "bannerCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
        private final Cta banner_cta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo$DarkMode#ADAPTER", jsonName = "darkMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
        private final DarkMode dark_mode;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfo#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
        @NotNull
        private final List<DynamicInfo> dynamic_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfoV2", label = WireField.Label.REPEATED, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
        @NotNull
        private final List<DynamicInfoV2> dynamic_info_v2;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String entity_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String entity_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExternalMarketing#ADAPTER", jsonName = "externalMarketing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
        private final ExternalMarketing external_marketing;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FooterOverlay#ADAPTER", jsonName = "footerOverlay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
        private final FooterOverlay footer_overlay;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final FrequencyCapping frequency_capping;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientConfig", label = WireField.Label.REPEATED, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
        @NotNull
        private final List<GradientStyle> gradient_config;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFrequencyCappingEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final boolean is_frequency_capping_enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isManualAds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        private final boolean is_manual_ads;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteBehaviour#ADAPTER", jsonName = "lotteBehaviour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
        @NotNull
        private final LotteBehaviour lotte_behaviour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lotteFallback", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        @NotNull
        private final String lotte_fallback;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteStyle#ADAPTER", jsonName = "lotteStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final LotteStyle lotte_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lotteUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String lotte_url;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metaInfo", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
        @NotNull
        private final Map<String, String> meta_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoOverlay#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
        private final MediaInfoOverlay overlay;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 31, tag = 32)
        @NotNull
        private final Position position;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RiveEventAction#ADAPTER", jsonName = "riveEventActions", label = WireField.Label.REPEATED, schemaIndex = 30, tag = 31)
        @NotNull
        private final List<RiveEventAction> rive_event_actions;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$SlaDetails#ADAPTER", jsonName = "slaDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
        private final SlaDetails sla_details;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
        @NotNull
        private final String sub_title;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
        @NotNull
        private final ThemeType theme_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final String thumbnail;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
        @NotNull
        private final String title_icon;

        public LotteCardInfo(String str, String str2, Cta cta, String str3, boolean z, Analytics analytics, LotteStyle lotteStyle, String str4, ImageInfoLayoutCard.Accessibility accessibility, String str5, FrequencyCapping frequencyCapping, boolean z2, String str6, SlaDetails slaDetails, ExternalMarketing externalMarketing, LotteBehaviour lotteBehaviour, ThemeType themeType, AdProviderType adProviderType, List list, List list2, String str7, String str8, String str9, int i2, MediaInfoOverlay mediaInfoOverlay, DarkMode darkMode, Map map, List list3, FooterOverlay footerOverlay, Cta cta2, List list4, Position position, ByteString byteString, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? null : cta, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? null : analytics, (i3 & 64) != 0 ? null : lotteStyle, (i3 & 128) != 0 ? "" : str4, (i3 & 256) != 0 ? null : accessibility, (i3 & 512) != 0 ? "" : str5, (i3 & 1024) != 0 ? null : frequencyCapping, (i3 & Barcode.FORMAT_PDF417) != 0 ? false : z2, (i3 & 4096) != 0 ? "" : str6, (i3 & 8192) != 0 ? null : slaDetails, (i3 & 16384) != 0 ? null : externalMarketing, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? LotteBehaviour.LOTTE_BEHAVIOUR_INVALID.INSTANCE : lotteBehaviour, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i3 & 131072) != 0 ? AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE : adProviderType, (i3 & 262144) != 0 ? EmptyList.f87280a : list, (i3 & 524288) != 0 ? EmptyList.f87280a : list2, (i3 & 1048576) != 0 ? "" : str7, (i3 & 2097152) != 0 ? "" : str8, (i3 & 4194304) == 0 ? str9 : "", (i3 & 8388608) != 0 ? 0 : i2, (i3 & 16777216) != 0 ? null : mediaInfoOverlay, (i3 & 33554432) != 0 ? null : darkMode, (i3 & 67108864) != 0 ? kotlin.collections.p0.c() : map, (i3 & 134217728) != 0 ? EmptyList.f87280a : list3, (i3 & 268435456) != 0 ? null : footerOverlay, (i3 & 536870912) != 0 ? null : cta2, (i3 & 1073741824) != 0 ? EmptyList.f87280a : list4, (i3 & Integer.MIN_VALUE) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i4 & 1) != 0 ? ByteString.f88811d : byteString);
        }

        public static LotteCardInfo a(LotteCardInfo lotteCardInfo, Cta cta, Analytics analytics, LotteStyle lotteStyle, ImageInfoLayoutCard.Accessibility accessibility, FrequencyCapping frequencyCapping, SlaDetails slaDetails, ExternalMarketing externalMarketing, List list, List list2, MediaInfoOverlay mediaInfoOverlay, DarkMode darkMode, List list3, FooterOverlay footerOverlay, Cta cta2, List list4, ByteString byteString) {
            String str = lotteCardInfo.id;
            String str2 = lotteCardInfo.lotte_url;
            String str3 = lotteCardInfo.entity_type;
            boolean z = lotteCardInfo.is_frequency_capping_enabled;
            String str4 = lotteCardInfo.thumbnail;
            String str5 = lotteCardInfo.entity_id;
            boolean z2 = lotteCardInfo.is_manual_ads;
            String str6 = lotteCardInfo.lotte_fallback;
            LotteBehaviour lotteBehaviour = lotteCardInfo.lotte_behaviour;
            ThemeType themeType = lotteCardInfo.theme_type;
            AdProviderType adProviderType = lotteCardInfo.ad_provider_type;
            String str7 = lotteCardInfo.title;
            String str8 = lotteCardInfo.sub_title;
            String str9 = lotteCardInfo.title_icon;
            int i2 = lotteCardInfo.auto_scroll_timer;
            Map<String, String> map = lotteCardInfo.meta_info;
            Position position = lotteCardInfo.position;
            lotteCardInfo.getClass();
            return new LotteCardInfo(str, str2, cta, str3, z, analytics, lotteStyle, str4, accessibility, str5, frequencyCapping, z2, str6, slaDetails, externalMarketing, lotteBehaviour, themeType, adProviderType, list, list2, str7, str8, str9, i2, mediaInfoOverlay, darkMode, map, list3, footerOverlay, cta2, list4, position, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getDynamic_info$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LotteCardInfo)) {
                return false;
            }
            LotteCardInfo lotteCardInfo = (LotteCardInfo) obj;
            return Intrinsics.e(unknownFields(), lotteCardInfo.unknownFields()) && Intrinsics.e(this.id, lotteCardInfo.id) && Intrinsics.e(this.lotte_url, lotteCardInfo.lotte_url) && Intrinsics.e(this.action, lotteCardInfo.action) && Intrinsics.e(this.entity_type, lotteCardInfo.entity_type) && this.is_frequency_capping_enabled == lotteCardInfo.is_frequency_capping_enabled && Intrinsics.e(this.analytics, lotteCardInfo.analytics) && Intrinsics.e(this.lotte_style, lotteCardInfo.lotte_style) && Intrinsics.e(this.thumbnail, lotteCardInfo.thumbnail) && Intrinsics.e(this.accessibility, lotteCardInfo.accessibility) && Intrinsics.e(this.entity_id, lotteCardInfo.entity_id) && Intrinsics.e(this.frequency_capping, lotteCardInfo.frequency_capping) && this.is_manual_ads == lotteCardInfo.is_manual_ads && Intrinsics.e(this.lotte_fallback, lotteCardInfo.lotte_fallback) && Intrinsics.e(this.sla_details, lotteCardInfo.sla_details) && Intrinsics.e(this.external_marketing, lotteCardInfo.external_marketing) && Intrinsics.e(this.lotte_behaviour, lotteCardInfo.lotte_behaviour) && Intrinsics.e(this.theme_type, lotteCardInfo.theme_type) && Intrinsics.e(this.ad_provider_type, lotteCardInfo.ad_provider_type) && Intrinsics.e(this.dynamic_info, lotteCardInfo.dynamic_info) && Intrinsics.e(this.dynamic_info_v2, lotteCardInfo.dynamic_info_v2) && Intrinsics.e(this.title, lotteCardInfo.title) && Intrinsics.e(this.sub_title, lotteCardInfo.sub_title) && Intrinsics.e(this.title_icon, lotteCardInfo.title_icon) && this.auto_scroll_timer == lotteCardInfo.auto_scroll_timer && Intrinsics.e(this.overlay, lotteCardInfo.overlay) && Intrinsics.e(this.dark_mode, lotteCardInfo.dark_mode) && Intrinsics.e(this.meta_info, lotteCardInfo.meta_info) && Intrinsics.e(this.gradient_config, lotteCardInfo.gradient_config) && Intrinsics.e(this.footer_overlay, lotteCardInfo.footer_overlay) && Intrinsics.e(this.banner_cta, lotteCardInfo.banner_cta) && Intrinsics.e(this.rive_event_actions, lotteCardInfo.rive_event_actions) && Intrinsics.e(this.position, lotteCardInfo.position);
        }

        public final ImageInfoLayoutCard.Accessibility getAccessibility() {
            return this.accessibility;
        }

        public final Cta getAction() {
            return this.action;
        }

        @NotNull
        public final AdProviderType getAd_provider_type() {
            return this.ad_provider_type;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final int getAuto_scroll_timer() {
            return this.auto_scroll_timer;
        }

        public final Cta getBanner_cta() {
            return this.banner_cta;
        }

        public final DarkMode getDark_mode() {
            return this.dark_mode;
        }

        @NotNull
        public final List<DynamicInfo> getDynamic_info() {
            return this.dynamic_info;
        }

        @NotNull
        public final List<DynamicInfoV2> getDynamic_info_v2() {
            return this.dynamic_info_v2;
        }

        @NotNull
        public final String getEntity_id() {
            return this.entity_id;
        }

        @NotNull
        public final String getEntity_type() {
            return this.entity_type;
        }

        public final ExternalMarketing getExternal_marketing() {
            return this.external_marketing;
        }

        public final FooterOverlay getFooter_overlay() {
            return this.footer_overlay;
        }

        public final FrequencyCapping getFrequency_capping() {
            return this.frequency_capping;
        }

        @NotNull
        public final List<GradientStyle> getGradient_config() {
            return this.gradient_config;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final LotteBehaviour getLotte_behaviour() {
            return this.lotte_behaviour;
        }

        @NotNull
        public final String getLotte_fallback() {
            return this.lotte_fallback;
        }

        public final LotteStyle getLotte_style() {
            return this.lotte_style;
        }

        @NotNull
        public final String getLotte_url() {
            return this.lotte_url;
        }

        @NotNull
        public final Map<String, String> getMeta_info() {
            return this.meta_info;
        }

        public final MediaInfoOverlay getOverlay() {
            return this.overlay;
        }

        @NotNull
        public final Position getPosition() {
            return this.position;
        }

        @NotNull
        public final List<RiveEventAction> getRive_event_actions() {
            return this.rive_event_actions;
        }

        public final SlaDetails getSla_details() {
            return this.sla_details;
        }

        @NotNull
        public final String getSub_title() {
            return this.sub_title;
        }

        @NotNull
        public final ThemeType getTheme_type() {
            return this.theme_type;
        }

        @NotNull
        public final String getThumbnail() {
            return this.thumbnail;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitle_icon() {
            return this.title_icon;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.lotte_url);
            Cta cta = this.action;
            int iC = defpackage.w.c(defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.entity_type), 37, this.is_frequency_capping_enabled);
            Analytics analytics = this.analytics;
            int iHashCode = (iC + (analytics != null ? analytics.hashCode() : 0)) * 37;
            LotteStyle lotteStyle = this.lotte_style;
            int iB2 = defpackage.w.b((iHashCode + (lotteStyle != null ? lotteStyle.hashCode() : 0)) * 37, 37, this.thumbnail);
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            int iB3 = defpackage.w.b((iB2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.entity_id);
            FrequencyCapping frequencyCapping = this.frequency_capping;
            int iB4 = defpackage.w.b(defpackage.w.c((iB3 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.is_manual_ads), 37, this.lotte_fallback);
            SlaDetails slaDetails = this.sla_details;
            int iHashCode2 = (iB4 + (slaDetails != null ? slaDetails.hashCode() : 0)) * 37;
            ExternalMarketing externalMarketing = this.external_marketing;
            int iB5 = androidx.camera.camera2.internal.l.b(this.auto_scroll_timer, defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((this.ad_provider_type.hashCode() + ((this.theme_type.hashCode() + ((this.lotte_behaviour.hashCode() + ((iHashCode2 + (externalMarketing != null ? externalMarketing.hashCode() : 0)) * 37)) * 37)) * 37)) * 37, 37, this.dynamic_info), 37, this.dynamic_info_v2), 37, this.title), 37, this.sub_title), 37, this.title_icon), 37);
            MediaInfoOverlay mediaInfoOverlay = this.overlay;
            int iHashCode3 = (iB5 + (mediaInfoOverlay != null ? mediaInfoOverlay.hashCode() : 0)) * 37;
            DarkMode darkMode = this.dark_mode;
            int iD = androidx.camera.camera2.internal.l.d(androidx.activity.a.d(this.meta_info, (iHashCode3 + (darkMode != null ? darkMode.hashCode() : 0)) * 37, 37), 37, this.gradient_config);
            FooterOverlay footerOverlay = this.footer_overlay;
            int iHashCode4 = (iD + (footerOverlay != null ? footerOverlay.hashCode() : 0)) * 37;
            Cta cta2 = this.banner_cta;
            int iHashCode5 = this.position.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode4 + (cta2 != null ? cta2.hashCode() : 0)) * 37, 37, this.rive_event_actions);
            this.hashCode = iHashCode5;
            return iHashCode5;
        }

        /* JADX INFO: renamed from: is_frequency_capping_enabled, reason: from getter */
        public final boolean getIs_frequency_capping_enabled() {
            return this.is_frequency_capping_enabled;
        }

        /* JADX INFO: renamed from: is_manual_ads, reason: from getter */
        public final boolean getIs_manual_ads() {
            return this.is_manual_ads;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("lotte_url=", Internal.sanitize(this.lotte_url), arrayList);
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
            com.appsflyer.internal.k.y("is_frequency_capping_enabled=", arrayList, this.is_frequency_capping_enabled);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            LotteStyle lotteStyle = this.lotte_style;
            if (lotteStyle != null) {
                arrayList.add("lotte_style=" + lotteStyle);
            }
            com.google.android.gms.internal.ads.a.v("thumbnail=", Internal.sanitize(this.thumbnail), arrayList);
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            if (accessibility != null) {
                h.y("accessibility=", accessibility, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
            FrequencyCapping frequencyCapping = this.frequency_capping;
            if (frequencyCapping != null) {
                com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
            }
            com.appsflyer.internal.k.y("is_manual_ads=", arrayList, this.is_manual_ads);
            com.google.android.gms.internal.ads.a.v("lotte_fallback=", Internal.sanitize(this.lotte_fallback), arrayList);
            SlaDetails slaDetails = this.sla_details;
            if (slaDetails != null) {
                arrayList.add("sla_details=" + slaDetails);
            }
            ExternalMarketing externalMarketing = this.external_marketing;
            if (externalMarketing != null) {
                arrayList.add("external_marketing=" + externalMarketing);
            }
            arrayList.add("lotte_behaviour=" + this.lotte_behaviour);
            arrayList.add("theme_type=" + this.theme_type);
            arrayList.add("ad_provider_type=" + this.ad_provider_type);
            if (!this.dynamic_info.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
            }
            if (!this.dynamic_info_v2.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("dynamic_info_v2=", arrayList, this.dynamic_info_v2);
            }
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
            com.google.android.gms.internal.ads.a.v("title_icon=", Internal.sanitize(this.title_icon), arrayList);
            com.appsflyer.internal.k.q(this.auto_scroll_timer, "auto_scroll_timer=", arrayList);
            MediaInfoOverlay mediaInfoOverlay = this.overlay;
            if (mediaInfoOverlay != null) {
                arrayList.add("overlay=" + mediaInfoOverlay);
            }
            DarkMode darkMode = this.dark_mode;
            if (darkMode != null) {
                arrayList.add("dark_mode=" + darkMode);
            }
            if (!this.meta_info.isEmpty()) {
                com.swiggy.assure.v1.x0.A("meta_info=", this.meta_info, arrayList);
            }
            if (!this.gradient_config.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("gradient_config=", arrayList, this.gradient_config);
            }
            FooterOverlay footerOverlay = this.footer_overlay;
            if (footerOverlay != null) {
                arrayList.add("footer_overlay=" + footerOverlay);
            }
            Cta cta2 = this.banner_cta;
            if (cta2 != null) {
                com.appsflyer.internal.k.u("banner_cta=", cta2, arrayList);
            }
            if (!this.rive_event_actions.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("rive_event_actions=", arrayList, this.rive_event_actions);
            }
            arrayList.add("position=" + this.position);
            return CollectionsKt.b0(arrayList, ", ", "LotteCardInfo{", "}", null, 56);
        }

        public LotteCardInfo() {
            this(null, null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, -1, 1, null);
        }

        public LotteCardInfo(@NotNull String str, @NotNull String str2, Cta cta, @NotNull String str3, boolean z, Analytics analytics, LotteStyle lotteStyle, @NotNull String str4, ImageInfoLayoutCard.Accessibility accessibility, @NotNull String str5, FrequencyCapping frequencyCapping, boolean z2, @NotNull String str6, SlaDetails slaDetails, ExternalMarketing externalMarketing, @NotNull LotteBehaviour lotteBehaviour, @NotNull ThemeType themeType, @NotNull AdProviderType adProviderType, @NotNull List<DynamicInfo> list, @NotNull List<DynamicInfoV2> list2, @NotNull String str7, @NotNull String str8, @NotNull String str9, int i2, MediaInfoOverlay mediaInfoOverlay, DarkMode darkMode, @NotNull Map<String, String> map, @NotNull List<GradientStyle> list3, FooterOverlay footerOverlay, Cta cta2, @NotNull List<RiveEventAction> list4, @NotNull Position position, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.lotte_url = str2;
            this.action = cta;
            this.entity_type = str3;
            this.is_frequency_capping_enabled = z;
            this.analytics = analytics;
            this.lotte_style = lotteStyle;
            this.thumbnail = str4;
            this.accessibility = accessibility;
            this.entity_id = str5;
            this.frequency_capping = frequencyCapping;
            this.is_manual_ads = z2;
            this.lotte_fallback = str6;
            this.sla_details = slaDetails;
            this.external_marketing = externalMarketing;
            this.lotte_behaviour = lotteBehaviour;
            this.theme_type = themeType;
            this.ad_provider_type = adProviderType;
            this.title = str7;
            this.sub_title = str8;
            this.title_icon = str9;
            this.auto_scroll_timer = i2;
            this.overlay = mediaInfoOverlay;
            this.dark_mode = darkMode;
            this.footer_overlay = footerOverlay;
            this.banner_cta = cta2;
            this.position = position;
            this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list);
            this.dynamic_info_v2 = Internal.immutableCopyOf("dynamic_info_v2", list2);
            this.meta_info = Internal.immutableCopyOf("meta_info", map);
            this.gradient_config = Internal.immutableCopyOf("gradient_config", list3);
            this.rive_event_actions = Internal.immutableCopyOf("rive_event_actions", list4);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo$DarkMode;", "Lcom/squareup/wire/Message;", "", "", "lotte_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLotte_url", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class DarkMode extends Message {

            @NotNull
            public static final ProtoAdapter<DarkMode> ADAPTER = new sd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DarkMode.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteInfoLayoutCard.LotteCardInfo.DarkMode", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/lotte_info_layout_card.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lotteUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String lotte_url;

            public /* synthetic */ DarkMode(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
            }

            public static DarkMode a(DarkMode darkMode, ByteString byteString) {
                String str = darkMode.lotte_url;
                darkMode.getClass();
                return new DarkMode(str, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof DarkMode)) {
                    return false;
                }
                DarkMode darkMode = (DarkMode) obj;
                return Intrinsics.e(unknownFields(), darkMode.unknownFields()) && Intrinsics.e(this.lotte_url, darkMode.lotte_url);
            }

            @NotNull
            public final String getLotte_url() {
                return this.lotte_url;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.lotte_url.hashCode() + (unknownFields().hashCode() * 37);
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
                com.google.android.gms.internal.ads.a.v("lotte_url=", Internal.sanitize(this.lotte_url), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "DarkMode{", "}", null, 56);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public DarkMode() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            public DarkMode(@NotNull String str, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.lotte_url = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$SlaDetails;", "Lcom/squareup/wire/Message;", "", "", "sla_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSla_text", "()Ljava/lang/String;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SlaDetails extends Message {

        @NotNull
        public static final ProtoAdapter<SlaDetails> ADAPTER = new vd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlaDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteInfoLayoutCard.SlaDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/lotte_info_layout_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String sla_text;

        public /* synthetic */ SlaDetails(String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public static SlaDetails a(SlaDetails slaDetails, ByteString byteString) {
            String str = slaDetails.sla_text;
            slaDetails.getClass();
            return new SlaDetails(str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SlaDetails)) {
                return false;
            }
            SlaDetails slaDetails = (SlaDetails) obj;
            return Intrinsics.e(unknownFields(), slaDetails.unknownFields()) && Intrinsics.e(this.sla_text, slaDetails.sla_text);
        }

        @NotNull
        public final String getSla_text() {
            return this.sla_text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.sla_text.hashCode() + (unknownFields().hashCode() * 37);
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
            com.google.android.gms.internal.ads.a.v("sla_text=", Internal.sanitize(this.sla_text), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "SlaDetails{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public SlaDetails() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public SlaDetails(@NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.sla_text = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$ItemStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ItemStyle> ADAPTER = new pd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteInfoLayoutCard.ItemStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/lotte_info_layout_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension width;

        public /* synthetic */ ItemStyle(Dimension dimension, Dimension dimension2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemStyle)) {
                return false;
            }
            ItemStyle itemStyle = (ItemStyle) obj;
            return Intrinsics.e(unknownFields(), itemStyle.unknownFields()) && Intrinsics.e(this.width, itemStyle.width) && Intrinsics.e(this.height, itemStyle.height);
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Dimension dimension = this.width;
            int iHashCode2 = (iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37;
            Dimension dimension2 = this.height;
            int iHashCode3 = iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0);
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
            Dimension dimension = this.width;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
            }
            Dimension dimension2 = this.height;
            if (dimension2 != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ItemStyle{", "}", null, 56);
        }

        public ItemStyle() {
            this(null, null, null, 7, null);
        }

        public ItemStyle(Dimension dimension, Dimension dimension2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.width = dimension;
            this.height = dimension2;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "Lcom/squareup/wire/Message;", "", "", "repeat_count", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "repeat_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;Lokio/ByteString;)V", "J", "getRepeat_count", "()J", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "getRepeat_mode", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteRepeatMode;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LotteStyle extends Message {

        @NotNull
        public static final ProtoAdapter<LotteStyle> ADAPTER = new ud(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LotteStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteInfoLayoutCard.LotteStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/lotte_info_layout_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "repeatCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final long repeat_count;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteRepeatMode#ADAPTER", jsonName = "repeatMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final LotteRepeatMode repeat_mode;

        public /* synthetic */ LotteStyle(long j2, LotteRepeatMode lotteRepeatMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? LotteRepeatMode.LOTTE_REPEAT_MODE_INVALID.INSTANCE : lotteRepeatMode, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static LotteStyle a(LotteStyle lotteStyle, ByteString byteString) {
            long j2 = lotteStyle.repeat_count;
            LotteRepeatMode lotteRepeatMode = lotteStyle.repeat_mode;
            lotteStyle.getClass();
            return new LotteStyle(j2, lotteRepeatMode, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LotteStyle)) {
                return false;
            }
            LotteStyle lotteStyle = (LotteStyle) obj;
            return Intrinsics.e(unknownFields(), lotteStyle.unknownFields()) && this.repeat_count == lotteStyle.repeat_count && Intrinsics.e(this.repeat_mode, lotteStyle.repeat_mode);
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
            return CollectionsKt.b0(arrayList, ", ", "LotteStyle{", "}", null, 56);
        }

        public LotteStyle() {
            this(0L, null, null, 7, null);
        }

        public LotteStyle(long j2, @NotNull LotteRepeatMode lotteRepeatMode, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.repeat_count = j2;
            this.repeat_mode = lotteRepeatMode;
        }
    }

    public LotteInfoLayoutCard(@NotNull List<LotteCardInfo> list, ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = itemStyle;
        this.info = Internal.immutableCopyOf("info", list);
    }

    public LotteInfoLayoutCard() {
        this(null, null, null, 7, null);
    }
}
