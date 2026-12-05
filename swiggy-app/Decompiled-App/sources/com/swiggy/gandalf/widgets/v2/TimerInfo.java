package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TimerInfo;", "Lcom/squareup/wire/Message;", "", "", "end_time", "Lcom/swiggy/gandalf/widgets/v2/EndAction;", "end_action", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/EndAction;Lokio/ByteString;)V", "Ljava/lang/String;", "getEnd_time", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/EndAction;", "getEnd_action", "()Lcom/swiggy/gandalf/widgets/v2/EndAction;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimerInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TimerInfo> ADAPTER = new qp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TimerInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TimerInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_data.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EndAction#ADAPTER", jsonName = "endAction", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final EndAction end_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "endTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String end_time;

    public /* synthetic */ TimerInfo(String str, EndAction endAction, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : endAction, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimerInfo a(TimerInfo timerInfo, EndAction endAction, ByteString byteString) {
        String str = timerInfo.end_time;
        timerInfo.getClass();
        return new TimerInfo(str, endAction, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimerInfo)) {
            return false;
        }
        TimerInfo timerInfo = (TimerInfo) obj;
        return Intrinsics.e(unknownFields(), timerInfo.unknownFields()) && Intrinsics.e(this.end_time, timerInfo.end_time) && Intrinsics.e(this.end_action, timerInfo.end_action);
    }

    public final EndAction getEnd_action() {
        return this.end_action;
    }

    @NotNull
    public final String getEnd_time() {
        return this.end_time;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.end_time);
        EndAction endAction = this.end_action;
        int iHashCode = iB + (endAction != null ? endAction.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("end_time=", Internal.sanitize(this.end_time), arrayList);
        EndAction endAction = this.end_action;
        if (endAction != null) {
            arrayList.add("end_action=" + endAction);
        }
        return CollectionsKt.b0(arrayList, ", ", "TimerInfo{", "}", null, 56);
    }

    public TimerInfo() {
        this(null, null, null, 7, null);
    }

    public TimerInfo(@NotNull String str, EndAction endAction, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.end_time = str;
        this.end_action = endAction;
    }
}
