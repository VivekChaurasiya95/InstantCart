package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2Entity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reminderWidgetV2Transformer;

    public g(h hVar) {
        this.reminderWidgetV2Transformer = hVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ReminderNudgeWidget reminderNudgeWidget = (ReminderNudgeWidget) obj;
        reminderNudgeWidget.getClass();
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.f fVar = (in.swiggy.android.tejas.commons.reminderWidgetV2.models.f) this.reminderWidgetV2Transformer.transform(reminderNudgeWidget);
        if (fVar != null) {
            return new ReminderWidgetV2Entity(fVar, reminderNudgeWidget.getWidget_id());
        }
        return null;
    }
}
