package com.swiggy.presentation.dinersone.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AutoHide;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.Position;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,Bm\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b+\u0010!¨\u0006-"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Nudge;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/Content;", FirebaseAnalytics.Param.CONTENT, "Lcom/swiggy/gandalf/widgets/v2/Position;", "position", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "id", "Lcom/swiggy/presentation/dinersone/v1/Nudge$NudgeFrequency;", "frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/AutoHide;", "auto_hide", "secondary_cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/Content;Lcom/swiggy/gandalf/widgets/v2/Position;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/Nudge$NudgeFrequency;Lcom/swiggy/gandalf/widgets/v2/AutoHide;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/Content;", "getContent", "()Lcom/swiggy/presentation/dinersone/v1/Content;", "Lcom/swiggy/gandalf/widgets/v2/Position;", "getPosition", "()Lcom/swiggy/gandalf/widgets/v2/Position;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/Nudge$NudgeFrequency;", "getFrequency_capping", "()Lcom/swiggy/presentation/dinersone/v1/Nudge$NudgeFrequency;", "Lcom/swiggy/gandalf/widgets/v2/AutoHide;", "getAuto_hide", "()Lcom/swiggy/gandalf/widgets/v2/AutoHide;", "getSecondary_cta", "NudgeFrequency", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Nudge extends Message {

    @NotNull
    public static final ProtoAdapter<Nudge> ADAPTER = new v1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Nudge.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Nudge", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AutoHide#ADAPTER", jsonName = "autoHide", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final AutoHide auto_hide;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Content#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Content content;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Nudge$NudgeFrequency#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final NudgeFrequency frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Position#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final Position position;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta secondary_cta;

    public /* synthetic */ Nudge(Content content, Position position, Analytics analytics, Cta cta, String str, NudgeFrequency nudgeFrequency, AutoHide autoHide, Cta cta2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : content, (i2 & 2) != 0 ? Position.POSITION_INVALID.INSTANCE : position, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? null : nudgeFrequency, (i2 & 64) != 0 ? null : autoHide, (i2 & 128) != 0 ? null : cta2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static Nudge a(Nudge nudge, Content content, Analytics analytics, Cta cta, NudgeFrequency nudgeFrequency, AutoHide autoHide, Cta cta2, ByteString byteString) {
        Position position = nudge.position;
        String str = nudge.id;
        nudge.getClass();
        return new Nudge(content, position, analytics, cta, str, nudgeFrequency, autoHide, cta2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Nudge)) {
            return false;
        }
        Nudge nudge = (Nudge) obj;
        return Intrinsics.e(unknownFields(), nudge.unknownFields()) && Intrinsics.e(this.content, nudge.content) && Intrinsics.e(this.position, nudge.position) && Intrinsics.e(this.analytics, nudge.analytics) && Intrinsics.e(this.cta, nudge.cta) && Intrinsics.e(this.id, nudge.id) && Intrinsics.e(this.frequency_capping, nudge.frequency_capping) && Intrinsics.e(this.auto_hide, nudge.auto_hide) && Intrinsics.e(this.secondary_cta, nudge.secondary_cta);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AutoHide getAuto_hide() {
        return this.auto_hide;
    }

    public final Content getContent() {
        return this.content;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final NudgeFrequency getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Position getPosition() {
        return this.position;
    }

    public final Cta getSecondary_cta() {
        return this.secondary_cta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Content content = this.content;
        int iHashCode2 = (this.position.hashCode() + ((iHashCode + (content != null ? content.hashCode() : 0)) * 37)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iB = defpackage.w.b((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.id);
        NudgeFrequency nudgeFrequency = this.frequency_capping;
        int iHashCode4 = (iB + (nudgeFrequency != null ? nudgeFrequency.hashCode() : 0)) * 37;
        AutoHide autoHide = this.auto_hide;
        int iHashCode5 = (iHashCode4 + (autoHide != null ? autoHide.hashCode() : 0)) * 37;
        Cta cta2 = this.secondary_cta;
        int iHashCode6 = iHashCode5 + (cta2 != null ? cta2.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Content content = this.content;
        if (content != null) {
            arrayList.add("content=" + content);
        }
        arrayList.add("position=" + this.position);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        NudgeFrequency nudgeFrequency = this.frequency_capping;
        if (nudgeFrequency != null) {
            arrayList.add("frequency_capping=" + nudgeFrequency);
        }
        AutoHide autoHide = this.auto_hide;
        if (autoHide != null) {
            arrayList.add("auto_hide=" + autoHide);
        }
        Cta cta2 = this.secondary_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("secondary_cta=", cta2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Nudge{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Nudge$NudgeFrequency;", "Lcom/squareup/wire/Message;", "", "", "entity_id", "entity_type", "", "max_count", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "capping_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Lokio/ByteString;)V", "Ljava/lang/String;", "getEntity_id", "()Ljava/lang/String;", "getEntity_type", "I", "getMax_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getCapping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class NudgeFrequency extends Message {

        @NotNull
        public static final ProtoAdapter<NudgeFrequency> ADAPTER = new w1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NudgeFrequency.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Nudge.NudgeFrequency", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/nudge.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "cappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final FrequencyCapping capping_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String entity_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String entity_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "maxCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int max_count;

        public /* synthetic */ NudgeFrequency(String str, String str2, int i2, FrequencyCapping frequencyCapping, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : frequencyCapping, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static NudgeFrequency a(NudgeFrequency nudgeFrequency, FrequencyCapping frequencyCapping, ByteString byteString) {
            String str = nudgeFrequency.entity_id;
            String str2 = nudgeFrequency.entity_type;
            int i2 = nudgeFrequency.max_count;
            nudgeFrequency.getClass();
            return new NudgeFrequency(str, str2, i2, frequencyCapping, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NudgeFrequency)) {
                return false;
            }
            NudgeFrequency nudgeFrequency = (NudgeFrequency) obj;
            return Intrinsics.e(unknownFields(), nudgeFrequency.unknownFields()) && Intrinsics.e(this.entity_id, nudgeFrequency.entity_id) && Intrinsics.e(this.entity_type, nudgeFrequency.entity_type) && this.max_count == nudgeFrequency.max_count && Intrinsics.e(this.capping_info, nudgeFrequency.capping_info);
        }

        public final FrequencyCapping getCapping_info() {
            return this.capping_info;
        }

        @NotNull
        public final String getEntity_id() {
            return this.entity_id;
        }

        @NotNull
        public final String getEntity_type() {
            return this.entity_type;
        }

        public final int getMax_count() {
            return this.max_count;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = androidx.camera.camera2.internal.l.b(this.max_count, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.entity_id), 37, this.entity_type), 37);
            FrequencyCapping frequencyCapping = this.capping_info;
            int iHashCode = iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
            com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
            com.appsflyer.internal.k.q(this.max_count, "max_count=", arrayList);
            FrequencyCapping frequencyCapping = this.capping_info;
            if (frequencyCapping != null) {
                com.appsflyer.internal.k.v("capping_info=", frequencyCapping, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "NudgeFrequency{", "}", null, 56);
        }

        public NudgeFrequency() {
            this(null, null, 0, null, null, 31, null);
        }

        public NudgeFrequency(@NotNull String str, @NotNull String str2, int i2, FrequencyCapping frequencyCapping, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.entity_id = str;
            this.entity_type = str2;
            this.max_count = i2;
            this.capping_info = frequencyCapping;
        }
    }

    public Nudge() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public Nudge(Content content, @NotNull Position position, Analytics analytics, Cta cta, @NotNull String str, NudgeFrequency nudgeFrequency, AutoHide autoHide, Cta cta2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = content;
        this.position = position;
        this.analytics = analytics;
        this.cta = cta;
        this.id = str;
        this.frequency_capping = nudgeFrequency;
        this.auto_hide = autoHide;
        this.secondary_cta = cta2;
    }
}
