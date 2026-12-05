package com.swiggy.pos.service.grpc.v1;

import com.google.firebase.messaging.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import j$.time.Duration;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\"\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b&\u0010\u001e¨\u0006'"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ETA;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "eta_text", "j$/time/Duration", "Lcom/squareup/wire/Duration;", "eta_duration", "", "show_eta", "", "progress_percentage", "Lcom/swiggy/pos/service/grpc/v1/Label;", Constants.ScionAnalytics.PARAM_LABEL, "show_eta_progress_bar", "show_eta_on_crouton", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj$/time/Duration;ZJLcom/swiggy/pos/service/grpc/v1/Label;ZZLokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getEta_text", "Lj$/time/Duration;", "getEta_duration", "()Lj$/time/Duration;", "Z", "getShow_eta", "()Z", "J", "getProgress_percentage", "()J", "Lcom/swiggy/pos/service/grpc/v1/Label;", "getLabel", "()Lcom/swiggy/pos/service/grpc/v1/Label;", "getShow_eta_progress_bar", "getShow_eta_on_crouton", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ETA extends Message {

    @NotNull
    public static final ProtoAdapter<ETA> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ETA.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.ETA", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DURATION", jsonName = "etaDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Duration eta_duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "etaText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String eta_text;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Label#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Label label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "progressPercentage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final long progress_percentage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showEta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_eta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showEtaOnCrouton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean show_eta_on_crouton;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showEtaProgressBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean show_eta_progress_bar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public /* synthetic */ ETA(String str, String str2, Duration duration, boolean z, long j2, Label label, boolean z2, boolean z3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : duration, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? 0L : j2, (i2 & 32) != 0 ? null : label, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? false : z3, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static ETA a(ETA eta, Duration duration, Label label, ByteString byteString) {
        String str = eta.title;
        String str2 = eta.eta_text;
        boolean z = eta.show_eta;
        long j2 = eta.progress_percentage;
        boolean z2 = eta.show_eta_progress_bar;
        boolean z3 = eta.show_eta_on_crouton;
        eta.getClass();
        return new ETA(str, str2, duration, z, j2, label, z2, z3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ETA)) {
            return false;
        }
        ETA eta = (ETA) obj;
        return Intrinsics.e(unknownFields(), eta.unknownFields()) && Intrinsics.e(this.title, eta.title) && Intrinsics.e(this.eta_text, eta.eta_text) && Intrinsics.e(this.eta_duration, eta.eta_duration) && this.show_eta == eta.show_eta && this.progress_percentage == eta.progress_percentage && Intrinsics.e(this.label, eta.label) && this.show_eta_progress_bar == eta.show_eta_progress_bar && this.show_eta_on_crouton == eta.show_eta_on_crouton;
    }

    public final Duration getEta_duration() {
        return this.eta_duration;
    }

    @NotNull
    public final String getEta_text() {
        return this.eta_text;
    }

    public final Label getLabel() {
        return this.label;
    }

    public final long getProgress_percentage() {
        return this.progress_percentage;
    }

    public final boolean getShow_eta() {
        return this.show_eta;
    }

    public final boolean getShow_eta_on_crouton() {
        return this.show_eta_on_crouton;
    }

    public final boolean getShow_eta_progress_bar() {
        return this.show_eta_progress_bar;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.eta_text);
        Duration duration = this.eta_duration;
        int iC = androidx.camera.camera2.internal.l.c(defpackage.w.c((iB + (duration != null ? duration.hashCode() : 0)) * 37, 37, this.show_eta), 37, this.progress_percentage);
        Label label = this.label;
        int iHashCode = Boolean.hashCode(this.show_eta_on_crouton) + defpackage.w.c((iC + (label != null ? label.hashCode() : 0)) * 37, 37, this.show_eta_progress_bar);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("eta_text=", Internal.sanitize(this.eta_text), arrayList);
        Duration duration = this.eta_duration;
        if (duration != null) {
            arrayList.add("eta_duration=" + duration);
        }
        com.appsflyer.internal.k.y("show_eta=", arrayList, this.show_eta);
        com.google.android.gms.internal.ads.a.o(this.progress_percentage, "progress_percentage=", arrayList);
        Label label = this.label;
        if (label != null) {
            arrayList.add("label=" + label);
        }
        com.appsflyer.internal.k.y("show_eta_progress_bar=", arrayList, this.show_eta_progress_bar);
        com.appsflyer.internal.k.y("show_eta_on_crouton=", arrayList, this.show_eta_on_crouton);
        return CollectionsKt.b0(arrayList, ", ", "ETA{", "}", null, 56);
    }

    public ETA() {
        this(null, null, null, false, 0L, null, false, false, null, 511, null);
    }

    public ETA(@NotNull String str, @NotNull String str2, Duration duration, boolean z, long j2, Label label, boolean z2, boolean z3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.eta_text = str2;
        this.eta_duration = duration;
        this.show_eta = z;
        this.progress_percentage = j2;
        this.label = label;
        this.show_eta_progress_bar = z2;
        this.show_eta_on_crouton = z3;
    }
}
