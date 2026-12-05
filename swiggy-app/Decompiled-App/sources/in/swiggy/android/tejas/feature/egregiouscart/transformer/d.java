package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import com.swiggy.presentation.food.v2.EgregiousCartComms;
import com.swiggy.presentation.food.v2.EgregiousCartResponse;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c egregiousCartResponseTransformer;

    public d(e eVar) {
        this.egregiousCartResponseTransformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        EgregiousCartResponse egregiousCartResponse = (EgregiousCartResponse) obj;
        egregiousCartResponse.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.egregiousCartResponseTransformer;
        EgregiousCartComms comms = egregiousCartResponse.getComms();
        if (comms == null) {
            comms = new EgregiousCartComms(null, null, null, null, 0, null, null, null, 255, null);
        }
        in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms egregiousCartComms = (in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms) cVar.transform(comms);
        if (egregiousCartComms != null) {
            return new in.swiggy.android.tejas.feature.egregiouscart.model.b(egregiousCartComms);
        }
        return null;
    }
}
