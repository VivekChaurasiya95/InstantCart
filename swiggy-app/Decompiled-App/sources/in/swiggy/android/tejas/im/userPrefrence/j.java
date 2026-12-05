package in.swiggy.android.tejas.im.userPrefrence;

import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    @NotNull
    private static final String ENTITY_TYPE_CAMPAIGN = "ENTITY_TYPE_CAMPAIGN";

    @NotNull
    private static final String ENTITY_TYPE_REEL = "ENTITY_TYPE_REEL";

    @NotNull
    private static final String ENTITY_TYPE_USER_LIST = "ENTITY_TYPE_USER_LIST";

    @NotNull
    public static final j INSTANCE = new j();

    private j() {
    }

    public static l a(b bVar, double d2, double d3) {
        bVar.getClass();
        return new l(z.c(new UserWishlistEntity(ENTITY_TYPE_USER_LIST, new UserListEntity(ListName.WISHLIST.getValue(), z.c(new n(bVar.b(), bVar.c(), null, null, null, null)), bVar.d() ? Action.ACTION_ADD : Action.ACTION_REMOVE, null, 8, null))), new d(new c(d2, d3)));
    }
}
