package in.swiggy.android.tejas.feature.home.transformers.config.video;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.Videos;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.g;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c videoIdTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar, b bVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.ctaTransformer = cVar;
        this.videoIdTransformer = bVar;
        this.frequencyCappingTransformer = cVar2;
        this.analyticsTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Videos videos = (Videos) obj;
        videos.getClass();
        String str = (String) this.videoIdTransformer.transform(videos.getUrl());
        if (str == null) {
            return null;
        }
        String id = videos.getId();
        String entity_type = videos.getEntity_type();
        int max_count = videos.getMax_count();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = videos.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        Map<String, String> meta_info = videos.getMeta_info();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = videos.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping frequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar2.transform(frequency_capping);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.analyticsTransformer;
        Analytics analytics = videos.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new g(id, str, entity_type, max_count, cta2, meta_info, frequencyCapping, (AnalyticsData) cVar3.transform(analytics));
    }
}
