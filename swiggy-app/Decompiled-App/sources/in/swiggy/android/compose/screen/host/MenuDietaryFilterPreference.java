package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/compose/screen/host/MenuDietaryFilterPreference;", "", "", "restaurantContextFilterType", "<init>", "(Ljava/lang/String;II)V", "I", "getRestaurantContextFilterType", "()I", "Companion", "in/swiggy/android/compose/screen/host/qb", "NONE", MenuItem.VEG, "NON_VEG", "compose-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum MenuDietaryFilterPreference {
    NONE(-1),
    VEG(0),
    NON_VEG(1);

    private final int restaurantContextFilterType;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final qb Companion = new qb();

    MenuDietaryFilterPreference(int i2) {
        this.restaurantContextFilterType = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getRestaurantContextFilterType() {
        return this.restaurantContextFilterType;
    }
}
