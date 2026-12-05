package in.swiggy.android.tejas.commons.reminderWidgetV2.transformer;

import dagger.internal.e;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class ReminderNudgeWidgetListWithStyleEntityTransformer_Factory implements e {
    private final e reminderWidgetV2TransformerProvider;
    private final e widgetV2StyleTransformerProvider;

    private ReminderNudgeWidgetListWithStyleEntityTransformer_Factory(e eVar, e eVar2) {
        this.reminderWidgetV2TransformerProvider = eVar;
        this.widgetV2StyleTransformerProvider = eVar2;
    }

    public static ReminderNudgeWidgetListWithStyleEntityTransformer_Factory create(e eVar, e eVar2) {
        return new ReminderNudgeWidgetListWithStyleEntityTransformer_Factory(eVar, eVar2);
    }

    public static ReminderNudgeWidgetListWithStyleEntityTransformer newInstance(c cVar, WidgetV2StyleTransformer widgetV2StyleTransformer) {
        return new ReminderNudgeWidgetListWithStyleEntityTransformer(cVar, widgetV2StyleTransformer);
    }

    @Override // javax.inject.a
    public ReminderNudgeWidgetListWithStyleEntityTransformer get() {
        return newInstance((c) this.reminderWidgetV2TransformerProvider.get(), (WidgetV2StyleTransformer) this.widgetV2StyleTransformerProvider.get());
    }
}
