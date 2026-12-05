package in.swiggy.android.tejas.feature.tracking.remindNudge.model;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo$$serializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.v0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0002\u000f\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/a;", "", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/HalfCardSectionInfo;", "headerInfo", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/HalfCardSectionInfo;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/HalfCardSectionInfo;", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/SubHeaderInfo;", "subHeaderInfo", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/SubHeaderInfo;", "e", "()Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/SubHeaderInfo;", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/RemindNudgeCta;", "buttonCta", "Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/RemindNudgeCta;", "a", "()Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/RemindNudgeCta;", "", "delayTimer", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "frequencyCappingInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "c", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private final RemindNudgeCta buttonCta;
    private final Long delayTimer;
    private final FrequencyCappingInfo frequencyCappingInfo;
    private final HalfCardSectionInfo headerInfo;
    private final SubHeaderInfo subHeaderInfo;

    public /* synthetic */ a(int i2, HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, RemindNudgeCta remindNudgeCta, Long l2, FrequencyCappingInfo frequencyCappingInfo) {
        if ((i2 & 1) == 0) {
            this.headerInfo = null;
        } else {
            this.headerInfo = halfCardSectionInfo;
        }
        if ((i2 & 2) == 0) {
            this.subHeaderInfo = null;
        } else {
            this.subHeaderInfo = subHeaderInfo;
        }
        if ((i2 & 4) == 0) {
            this.buttonCta = null;
        } else {
            this.buttonCta = remindNudgeCta;
        }
        if ((i2 & 8) == 0) {
            this.delayTimer = null;
        } else {
            this.delayTimer = l2;
        }
        if ((i2 & 16) == 0) {
            this.frequencyCappingInfo = null;
        } else {
            this.frequencyCappingInfo = frequencyCappingInfo;
        }
    }

    public static final /* synthetic */ void f(a aVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || aVar.headerInfo != null) {
            bVar.i(serialDescriptor, 0, HalfCardSectionInfo.a.INSTANCE, aVar.headerInfo);
        }
        if (bVar.o(serialDescriptor) || aVar.subHeaderInfo != null) {
            bVar.i(serialDescriptor, 1, SubHeaderInfo.a.INSTANCE, aVar.subHeaderInfo);
        }
        if (bVar.o(serialDescriptor) || aVar.buttonCta != null) {
            bVar.i(serialDescriptor, 2, RemindNudgeCta.a.INSTANCE, aVar.buttonCta);
        }
        if (bVar.o(serialDescriptor) || aVar.delayTimer != null) {
            bVar.i(serialDescriptor, 3, v0.f88578a, aVar.delayTimer);
        }
        if (!bVar.o(serialDescriptor) && aVar.frequencyCappingInfo == null) {
            return;
        }
        bVar.i(serialDescriptor, 4, FrequencyCappingInfo$$serializer.INSTANCE, aVar.frequencyCappingInfo);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final RemindNudgeCta getButtonCta() {
        return this.buttonCta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getDelayTimer() {
        return this.delayTimer;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FrequencyCappingInfo getFrequencyCappingInfo() {
        return this.frequencyCappingInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final HalfCardSectionInfo getHeaderInfo() {
        return this.headerInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SubHeaderInfo getSubHeaderInfo() {
        return this.subHeaderInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.headerInfo, aVar.headerInfo) && Intrinsics.e(this.subHeaderInfo, aVar.subHeaderInfo) && Intrinsics.e(this.buttonCta, aVar.buttonCta) && Intrinsics.e(this.delayTimer, aVar.delayTimer) && Intrinsics.e(this.frequencyCappingInfo, aVar.frequencyCappingInfo);
    }

    public final int hashCode() {
        HalfCardSectionInfo halfCardSectionInfo = this.headerInfo;
        int iHashCode = (halfCardSectionInfo == null ? 0 : halfCardSectionInfo.hashCode()) * 31;
        SubHeaderInfo subHeaderInfo = this.subHeaderInfo;
        int iHashCode2 = (iHashCode + (subHeaderInfo == null ? 0 : subHeaderInfo.hashCode())) * 31;
        RemindNudgeCta remindNudgeCta = this.buttonCta;
        int iHashCode3 = (iHashCode2 + (remindNudgeCta == null ? 0 : remindNudgeCta.hashCode())) * 31;
        Long l2 = this.delayTimer;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        return iHashCode4 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
    }

    public final String toString() {
        return "TrackPageHalfCardInfoV1(headerInfo=" + this.headerInfo + ", subHeaderInfo=" + this.subHeaderInfo + ", buttonCta=" + this.buttonCta + ", delayTimer=" + this.delayTimer + ", frequencyCappingInfo=" + this.frequencyCappingInfo + ")";
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.tracking.remindNudge.model.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return C0126a.INSTANCE;
        }

        private Companion() {
        }
    }

    public a() {
        this.headerInfo = null;
        this.subHeaderInfo = null;
        this.buttonCta = null;
        this.delayTimer = null;
        this.frequencyCappingInfo = null;
    }
}
