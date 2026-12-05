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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TrackPageHalfCardInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/HalfCardSectionInfo;", "header_info", "Lcom/swiggy/gandalf/widgets/v2/SubHeaderInfo;", "sub_header_info", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "button_cta", "", "delay_timer", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/HalfCardSectionInfo;Lcom/swiggy/gandalf/widgets/v2/SubHeaderInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;JLcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/HalfCardSectionInfo;", "getHeader_info", "()Lcom/swiggy/gandalf/widgets/v2/HalfCardSectionInfo;", "Lcom/swiggy/gandalf/widgets/v2/SubHeaderInfo;", "getSub_header_info", "()Lcom/swiggy/gandalf/widgets/v2/SubHeaderInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getButton_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "J", "getDelay_timer", "()J", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackPageHalfCardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TrackPageHalfCardInfo> ADAPTER = new bq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackPageHalfCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TrackPageHalfCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/track_page_half_card_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "buttonCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta button_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "delayTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long delay_timer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HalfCardSectionInfo#ADAPTER", jsonName = "headerInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final HalfCardSectionInfo header_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SubHeaderInfo#ADAPTER", jsonName = "subHeaderInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final SubHeaderInfo sub_header_info;

    public /* synthetic */ TrackPageHalfCardInfo(HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, Cta cta, long j2, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : halfCardSectionInfo, (i2 & 2) != 0 ? null : subHeaderInfo, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? 0L : j2, (i2 & 16) != 0 ? null : frequencyCappingInfo, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static TrackPageHalfCardInfo a(TrackPageHalfCardInfo trackPageHalfCardInfo, HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, Cta cta, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString) {
        long j2 = trackPageHalfCardInfo.delay_timer;
        trackPageHalfCardInfo.getClass();
        return new TrackPageHalfCardInfo(halfCardSectionInfo, subHeaderInfo, cta, j2, frequencyCappingInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrackPageHalfCardInfo)) {
            return false;
        }
        TrackPageHalfCardInfo trackPageHalfCardInfo = (TrackPageHalfCardInfo) obj;
        return Intrinsics.e(unknownFields(), trackPageHalfCardInfo.unknownFields()) && Intrinsics.e(this.header_info, trackPageHalfCardInfo.header_info) && Intrinsics.e(this.sub_header_info, trackPageHalfCardInfo.sub_header_info) && Intrinsics.e(this.button_cta, trackPageHalfCardInfo.button_cta) && this.delay_timer == trackPageHalfCardInfo.delay_timer && Intrinsics.e(this.frequency_capping_info, trackPageHalfCardInfo.frequency_capping_info);
    }

    public final Cta getButton_cta() {
        return this.button_cta;
    }

    public final long getDelay_timer() {
        return this.delay_timer;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final HalfCardSectionInfo getHeader_info() {
        return this.header_info;
    }

    public final SubHeaderInfo getSub_header_info() {
        return this.sub_header_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        HalfCardSectionInfo halfCardSectionInfo = this.header_info;
        int iHashCode2 = (iHashCode + (halfCardSectionInfo != null ? halfCardSectionInfo.hashCode() : 0)) * 37;
        SubHeaderInfo subHeaderInfo = this.sub_header_info;
        int iHashCode3 = (iHashCode2 + (subHeaderInfo != null ? subHeaderInfo.hashCode() : 0)) * 37;
        Cta cta = this.button_cta;
        int iC = androidx.camera.camera2.internal.l.c((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.delay_timer);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode4 = iC + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        HalfCardSectionInfo halfCardSectionInfo = this.header_info;
        if (halfCardSectionInfo != null) {
            arrayList.add("header_info=" + halfCardSectionInfo);
        }
        SubHeaderInfo subHeaderInfo = this.sub_header_info;
        if (subHeaderInfo != null) {
            arrayList.add("sub_header_info=" + subHeaderInfo);
        }
        Cta cta = this.button_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("button_cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.o(this.delay_timer, "delay_timer=", arrayList);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "TrackPageHalfCardInfo{", "}", null, 56);
    }

    public TrackPageHalfCardInfo() {
        this(null, null, null, 0L, null, null, 63, null);
    }

    public TrackPageHalfCardInfo(HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, Cta cta, long j2, FrequencyCappingInfo frequencyCappingInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_info = halfCardSectionInfo;
        this.sub_header_info = subHeaderInfo;
        this.button_cta = cta;
        this.delay_timer = j2;
        this.frequency_capping_info = frequencyCappingInfo;
    }
}
