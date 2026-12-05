package in.swiggy.android.tejas.feature.home.transformers.config.crouton;

import com.swiggy.gandalf.widgets.v2.Crouton;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.model.pageconfig.e;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Crouton crouton = (Crouton) obj;
        crouton.getClass();
        return new e(crouton.getTitle(), crouton.getText(), crouton.getImage_id(), p0.s(crouton.getMeta_info()));
    }
}
