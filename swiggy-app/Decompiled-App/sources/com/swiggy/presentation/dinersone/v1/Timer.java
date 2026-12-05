package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0004\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Timer;", "Lcom/squareup/wire/Message;", "", "", "is_timer_enabled", "", "end_timestamp", "", "format", "Lcom/swiggy/presentation/dinersone/v1/Timer$Content;", "default", "expired", "Lokio/ByteString;", "unknownFields", "<init>", "(ZJLjava/lang/String;Lcom/swiggy/presentation/dinersone/v1/Timer$Content;Lcom/swiggy/presentation/dinersone/v1/Timer$Content;Lokio/ByteString;)V", "Z", "()Z", "J", "getEnd_timestamp", "()J", "Ljava/lang/String;", "getFormat", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/Timer$Content;", "getDefault", "()Lcom/swiggy/presentation/dinersone/v1/Timer$Content;", "getExpired", "Content", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Timer extends Message {

    @NotNull
    public static final ProtoAdapter<Timer> ADAPTER = new b4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Timer.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Timer", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Timer$Content#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Content default;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "endTimestamp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long end_timestamp;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Timer$Content#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Content expired;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String format;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTimerEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_timer_enabled;

    public /* synthetic */ Timer(boolean z, long j2, String str, Content content, Content content2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : content, (i2 & 16) != 0 ? null : content2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static Timer a(Timer timer, Content content, Content content2, ByteString byteString) {
        boolean z = timer.is_timer_enabled;
        long j2 = timer.end_timestamp;
        String str = timer.format;
        timer.getClass();
        return new Timer(z, j2, str, content, content2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Timer)) {
            return false;
        }
        Timer timer = (Timer) obj;
        return Intrinsics.e(unknownFields(), timer.unknownFields()) && this.is_timer_enabled == timer.is_timer_enabled && this.end_timestamp == timer.end_timestamp && Intrinsics.e(this.format, timer.format) && Intrinsics.e(this.default, timer.default) && Intrinsics.e(this.expired, timer.expired);
    }

    public final Content getDefault() {
        return this.default;
    }

    public final long getEnd_timestamp() {
        return this.end_timestamp;
    }

    public final Content getExpired() {
        return this.expired;
    }

    @NotNull
    public final String getFormat() {
        return this.format;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_timer_enabled), 37, this.end_timestamp), 37, this.format);
        Content content = this.default;
        int iHashCode = (iB + (content != null ? content.hashCode() : 0)) * 37;
        Content content2 = this.expired;
        int iHashCode2 = iHashCode + (content2 != null ? content2.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_timer_enabled, reason: from getter */
    public final boolean getIs_timer_enabled() {
        return this.is_timer_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_timer_enabled=", arrayList, this.is_timer_enabled);
        com.google.android.gms.internal.ads.a.o(this.end_timestamp, "end_timestamp=", arrayList);
        com.google.android.gms.internal.ads.a.v("format=", Internal.sanitize(this.format), arrayList);
        Content content = this.default;
        if (content != null) {
            arrayList.add("default=" + content);
        }
        Content content2 = this.expired;
        if (content2 != null) {
            arrayList.add("expired=" + content2);
        }
        return CollectionsKt.b0(arrayList, ", ", "Timer{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Timer$Content;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "logo", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getLogo", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Content extends Message {

        @NotNull
        public static final ProtoAdapter<Content> ADAPTER = new c4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Content.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Timer.Content", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 4)
        @NotNull
        private final String logo;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo text;

        public /* synthetic */ Content(TextInfo textInfo, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Content a(Content content, TextInfo textInfo, ByteString byteString) {
            String str = content.logo;
            content.getClass();
            return new Content(textInfo, str, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            return Intrinsics.e(unknownFields(), content.unknownFields()) && Intrinsics.e(this.text, content.text) && Intrinsics.e(this.logo, content.logo);
        }

        @NotNull
        public final String getLogo() {
            return this.logo;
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
            int iHashCode2 = this.logo.hashCode() + ((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37);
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
                com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Content{", "}", null, 56);
        }

        public Content() {
            this(null, null, null, 7, null);
        }

        public Content(TextInfo textInfo, @NotNull String str, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = textInfo;
            this.logo = str;
        }
    }

    public Timer() {
        this(false, 0L, null, null, null, null, 63, null);
    }

    public Timer(boolean z, long j2, @NotNull String str, Content content, Content content2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_timer_enabled = z;
        this.end_timestamp = j2;
        this.format = str;
        this.default = content;
        this.expired = content2;
    }
}
