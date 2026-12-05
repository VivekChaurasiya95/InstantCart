package in.swiggy.android.tejas.feature.tracking.remindNudge.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.HalfCardSectionInfo;
import com.swiggy.gandalf.widgets.v2.SubHeaderInfo;
import com.swiggy.gandalf.widgets.v2.TrackPageHalfCardInfo;
import in.swiggy.android.tejas.feature.tracking.remindNudge.model.RemindNudgeCta;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c remindNudgeCtaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c sectionInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c subHeaderTransformer;

    public a(d dVar, b bVar, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.remindNudgeCtaTransformer = dVar;
        this.sectionInfoTransformer = bVar;
        this.subHeaderTransformer = cVar;
        this.frequencyCappingTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TrackPageHalfCardInfo trackPageHalfCardInfo = (TrackPageHalfCardInfo) obj;
        trackPageHalfCardInfo.getClass();
        if (Intrinsics.e(trackPageHalfCardInfo, new TrackPageHalfCardInfo(null, null, null, 0L, null, null, 63, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.sectionInfoTransformer;
        HalfCardSectionInfo header_info = trackPageHalfCardInfo.getHeader_info();
        if (header_info == null) {
            header_info = new HalfCardSectionInfo(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo halfCardSectionInfo = (in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo) cVar.transform(header_info);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.subHeaderTransformer;
        SubHeaderInfo sub_header_info = trackPageHalfCardInfo.getSub_header_info();
        if (sub_header_info == null) {
            sub_header_info = new SubHeaderInfo(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo subHeaderInfo = (in.swiggy.android.tejas.feature.tracking.remindNudge.model.SubHeaderInfo) cVar2.transform(sub_header_info);
        if (halfCardSectionInfo == null || subHeaderInfo == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.remindNudgeCtaTransformer;
        Cta button_cta = trackPageHalfCardInfo.getButton_cta();
        if (button_cta == null) {
            button_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        RemindNudgeCta remindNudgeCta = (RemindNudgeCta) cVar3.transform(button_cta);
        Long lValueOf = Long.valueOf(trackPageHalfCardInfo.getDelay_timer());
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.frequencyCappingTransformer;
        FrequencyCappingInfo frequency_capping_info = trackPageHalfCardInfo.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.feature.tracking.remindNudge.model.b(halfCardSectionInfo, subHeaderInfo, remindNudgeCta, lValueOf, (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar4.transform(frequency_capping_info));
    }
}
