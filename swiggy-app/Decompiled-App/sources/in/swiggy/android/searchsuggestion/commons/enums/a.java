package in.swiggy.android.searchsuggestion.commons.enums;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static boolean a(String str) {
        ASViewSimilarRxVariants aSViewSimilarRxVariants;
        ASViewSimilarRxVariants[] aSViewSimilarRxVariantsArrValues = ASViewSimilarRxVariants.values();
        int length = aSViewSimilarRxVariantsArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                aSViewSimilarRxVariants = null;
                break;
            }
            aSViewSimilarRxVariants = aSViewSimilarRxVariantsArrValues[i2];
            if (Intrinsics.e(aSViewSimilarRxVariants.getVariantName(), str)) {
                break;
            }
            i2++;
        }
        if (aSViewSimilarRxVariants == null) {
            aSViewSimilarRxVariants = ASViewSimilarRxVariants.DEFAULT;
        }
        return aSViewSimilarRxVariants == ASViewSimilarRxVariants.DEFAULT;
    }
}
