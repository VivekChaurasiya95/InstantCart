package in.swiggy.android.tejas.feature.listing.collection.transformers;

import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.presentation.food.v2.ExpansionCta;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c labelTransformer;

    public e(in.swiggy.android.tejas.feature.listing.label.transformer.d dVar) {
        this.labelTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ExpansionCta expansionCta = (ExpansionCta) obj;
        expansionCta.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.labelTransformer;
        Label label = expansionCta.getLabel();
        if (label == null) {
            label = new Label(null, null, 0, null, null, 0, null, 0, 0, null, null, null, null, null, 0, null, null, null, null, false, null, null, false, null, null, false, null, false, null, 536870911, null);
        }
        LabelEntity labelEntity = (LabelEntity) cVar.transform(label);
        Label label2 = expansionCta.getLabel();
        String text = label2 != null ? label2.getText() : null;
        if (text == null || StringsKt.T(text) || labelEntity == null) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.listing.collection.model.d(new in.swiggy.android.tejas.feature.listing.collection.model.c(expansionCta.getMax_restaurants_to_be_displayed(), labelEntity));
    }
}
