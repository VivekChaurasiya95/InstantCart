package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import com.swiggy.gandalf.widgets.v2.ContextTriggerWidget;
import com.swiggy.gandalf.widgets.v2.ContextTriggerWidgetGroup;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.ContextualTriggerGroupedEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.GroupedContextualTrigger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.b contextualTriggerTransformer;

    public f(in.swiggy.android.tejas.feature.home.transformers.b bVar) {
        this.contextualTriggerTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContextualTriggerGroupedEntity transform(ContextTriggerWidgetGroup contextTriggerWidgetGroup) {
        contextTriggerWidgetGroup.getClass();
        List<ContextTriggerWidget> context_trigger_widgets = contextTriggerWidgetGroup.getContext_trigger_widgets();
        ArrayList arrayList = new ArrayList(b0.q(context_trigger_widgets, 10));
        Iterator<T> it = context_trigger_widgets.iterator();
        while (it.hasNext()) {
            arrayList.add(this.contextualTriggerTransformer.transform((ContextTriggerWidget) it.next()));
        }
        return new ContextualTriggerGroupedEntity(new GroupedContextualTrigger(arrayList));
    }
}
