package in.swiggy.android.tejas.feature.locationbased;

import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final e factory;

    public g(e eVar) {
        this.factory = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        b bVarA;
        h hVar = (h) obj;
        hVar.getClass();
        HashMap map = new HashMap();
        in.swiggy.android.tejas.feature.locationbased.dash.b dashAvailabilityData = hVar.getDashAvailabilityData();
        if (dashAvailabilityData != null && (bVarA = this.factory.a(dashAvailabilityData)) != null) {
        }
        in.swiggy.android.tejas.feature.locationbased.cityinfo.a cityInfo = hVar.getCityInfo();
        if (cityInfo != null) {
        }
        return map;
    }
}
