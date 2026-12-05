package in.swiggy.android.tejas.feature.menu.pockethero.transformer;

import com.swiggy.presentation.food.v2.PocketHeroMenuTextV2;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuText;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PocketHeroMenuTextV2 pocketHeroMenuTextV2 = (PocketHeroMenuTextV2) obj;
        pocketHeroMenuTextV2.getClass();
        if (pocketHeroMenuTextV2.equals(new PocketHeroMenuTextV2(null, null, null, 7, null))) {
            return null;
        }
        return new PocketHeroMenuText(pocketHeroMenuTextV2.getText(), pocketHeroMenuTextV2.getImage_id());
    }
}
