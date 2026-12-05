package in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta;

import com.swiggy.gandalf.widgets.v2.EventTriggerCtaConfig;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final b eventTriggerCtaConfigTransformer;

    public a(b bVar) {
        this.eventTriggerCtaConfigTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        EventTriggerCtaConfig eventTriggerCtaConfig = (EventTriggerCtaConfig) obj;
        eventTriggerCtaConfig.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.a(this.eventTriggerCtaConfigTransformer.transform(eventTriggerCtaConfig));
    }
}
