package in.swiggy.android.tejas.utils;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.user.a0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i {

    @NotNull
    private static final String DEEPLINK_TYPE = "DEEP_LINK";

    @NotNull
    private static final String NUDGE_TYPE = "NUDGE";

    public static final ArrayList a(a0 a0Var) {
        List ctas;
        String link;
        if (a0Var == null || (ctas = a0Var.getCtas()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : ctas) {
            CTA cta = (CTA) obj;
            if (Intrinsics.e(cta.getType(), DEEPLINK_TYPE) && (link = cta.getLink()) != null && !StringsKt.T(link)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
