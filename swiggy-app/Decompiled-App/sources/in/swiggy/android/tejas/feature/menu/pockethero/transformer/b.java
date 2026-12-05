package in.swiggy.android.tejas.feature.menu.pockethero.transformer;

import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.presentation.food.v2.PocketHeroMenuHeaderPopUp;
import com.swiggy.presentation.food.v2.PocketHeroMenuTextV2;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pocketHeroMenuTextTransformer;

    public b(c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar2.getClass();
        this.pocketHeroMenuTextTransformer = cVar;
        this.frequencyCappingTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = (PocketHeroMenuHeaderPopUp) obj;
        pocketHeroMenuHeaderPopUp.getClass();
        if (pocketHeroMenuHeaderPopUp.equals(new PocketHeroMenuHeaderPopUp(null, null, false, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        String banner_image_id = pocketHeroMenuHeaderPopUp.getBanner_image_id();
        List<PocketHeroMenuTextV2> offers = pocketHeroMenuHeaderPopUp.getOffers();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = offers.iterator();
        while (it.hasNext()) {
            PocketHeroMenuText pocketHeroMenuText = (PocketHeroMenuText) this.pocketHeroMenuTextTransformer.transform((PocketHeroMenuTextV2) it.next());
            if (pocketHeroMenuText != null) {
                arrayList.add(pocketHeroMenuText);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(pocketHeroMenuHeaderPopUp.getAuto_show());
        String bottom_text = pocketHeroMenuHeaderPopUp.getBottom_text();
        String cta_text = pocketHeroMenuHeaderPopUp.getCta_text();
        String entity_id = pocketHeroMenuHeaderPopUp.getEntity_id();
        String entity_type = pocketHeroMenuHeaderPopUp.getEntity_type();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = pocketHeroMenuHeaderPopUp.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp(banner_image_id, arrayList, boolValueOf, bottom_text, cta_text, entity_id, entity_type, (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar.transform(frequency_capping));
    }
}
