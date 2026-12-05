package in.swiggy.android.tejas.feature.menu.pockethero.transformer;

import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.presentation.food.v2.MenuHeaderLottie;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.frequencyCappingTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MenuHeaderLottie menuHeaderLottie = (MenuHeaderLottie) obj;
        menuHeaderLottie.getClass();
        if (menuHeaderLottie.equals(new MenuHeaderLottie(null, null, null, null, null, 31, null))) {
            return null;
        }
        String menu_header_lottie = menuHeaderLottie.getMenu_header_lottie();
        String entity_id = menuHeaderLottie.getEntity_id();
        String entity_type = menuHeaderLottie.getEntity_type();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = menuHeaderLottie.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.commons.feature.menu.pockethero.MenuHeaderLottie(menu_header_lottie, entity_id, entity_type, (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar.transform(frequency_capping));
    }
}
