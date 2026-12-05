package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.DineoutNativeScreenXP;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final String COLLECTION_PAGE_XP_KEY = "collections";

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String HOME_PAGE_XP_KEY = "home";

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String str = (String) obj;
        str.getClass();
        if (str.equals("home")) {
            return DineoutNativeScreenXP.HOME;
        }
        return str.equals(COLLECTION_PAGE_XP_KEY) ? DineoutNativeScreenXP.COLLECTION : DineoutNativeScreenXP.INVALID;
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
