package in.swiggy.android.compose.screen.host;

import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class nh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f35316a = kotlin.collections.x.U(new String[]{"food", "irctc_food_screen"});

    public static final boolean a(String str) {
        String lowerCase;
        Set set = f35316a;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        return CollectionsKt.N(set, lowerCase);
    }

    public static final boolean b(SearchRoute searchRoute) {
        searchRoute.getClass();
        return a(searchRoute.b);
    }
}
