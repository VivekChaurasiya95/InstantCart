package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.InstamartScreenXP;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final String CATEGORIES_XP_KEY = "categories";

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String HANDPICKED_XP_KEY = "handpicked";

    @NotNull
    public static final String HOME_PAGE_XP_KEY = "home";

    @NotNull
    public static final String OFFERS_XP_KEY = "offers";

    @NotNull
    public static final String REORDER_XP_KEY = "reorder";

    @NotNull
    public static final String SEARCH_XP_KEY = "search";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static InstamartScreenXP a(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1019793001:
                if (str.equals("offers")) {
                    return InstamartScreenXP.Offers;
                }
                break;
            case -906336856:
                if (str.equals("search")) {
                    return InstamartScreenXP.Search;
                }
                break;
            case 3208415:
                if (str.equals("home")) {
                    return InstamartScreenXP.HOME;
                }
                break;
            case 1093755131:
                if (str.equals(REORDER_XP_KEY)) {
                    return InstamartScreenXP.Reorder;
                }
                break;
            case 1296516636:
                if (str.equals(CATEGORIES_XP_KEY)) {
                    return InstamartScreenXP.Categories;
                }
                break;
            case 2106161583:
                if (str.equals(HANDPICKED_XP_KEY)) {
                    return InstamartScreenXP.Handpicked;
                }
                break;
        }
        return InstamartScreenXP.INVALID;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((String) obj);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
