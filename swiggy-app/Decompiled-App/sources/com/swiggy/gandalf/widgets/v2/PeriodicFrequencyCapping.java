package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCapping;", "Lcom/squareup/wire/Message;", "", "", "frequency", "duration_days", "Lokio/ByteString;", "unknownFields", "<init>", "(IILokio/ByteString;)V", "I", "getFrequency", "()I", "getDuration_days", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PeriodicFrequencyCapping extends Message {

    @NotNull
    public static final ProtoAdapter<PeriodicFrequencyCapping> ADAPTER = new qh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PeriodicFrequencyCapping.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PeriodicFrequencyCapping", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floaty_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "durationDays", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int duration_days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int frequency;

    public /* synthetic */ PeriodicFrequencyCapping(int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static PeriodicFrequencyCapping a(PeriodicFrequencyCapping periodicFrequencyCapping, ByteString byteString) {
        int i2 = periodicFrequencyCapping.frequency;
        int i3 = periodicFrequencyCapping.duration_days;
        periodicFrequencyCapping.getClass();
        return new PeriodicFrequencyCapping(i2, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PeriodicFrequencyCapping)) {
            return false;
        }
        PeriodicFrequencyCapping periodicFrequencyCapping = (PeriodicFrequencyCapping) obj;
        return Intrinsics.e(unknownFields(), periodicFrequencyCapping.unknownFields()) && this.frequency == periodicFrequencyCapping.frequency && this.duration_days == periodicFrequencyCapping.duration_days;
    }

    public final int getDuration_days() {
        return this.duration_days;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.duration_days) + androidx.camera.camera2.internal.l.b(this.frequency, unknownFields().hashCode() * 37, 37);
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
        com.appsflyer.internal.k.q(this.frequency, "frequency=", arrayList);
        com.appsflyer.internal.k.q(this.duration_days, "duration_days=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PeriodicFrequencyCapping{", "}", null, 56);
    }

    public PeriodicFrequencyCapping() {
        this(0, 0, null, 7, null);
    }

    public PeriodicFrequencyCapping(int i2, int i3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.frequency = i2;
        this.duration_days = i3;
    }
}
