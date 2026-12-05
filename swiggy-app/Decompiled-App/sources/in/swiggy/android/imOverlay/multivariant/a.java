package in.swiggy.android.imOverlay.multivariant;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static void a(FragmentManager fragmentManager, String str, String str2) {
        fragmentManager.getClass();
        MultiVariantItemImageHalfCard multiVariantItemImageHalfCard = new MultiVariantItemImageHalfCard();
        Bundle bundle = new Bundle();
        bundle.putString("imageId", str);
        bundle.putString(EntityTileTextContainer.TITLE, str2);
        multiVariantItemImageHalfCard.setArguments(bundle);
        in.swiggy.android.dodineoutwidgets.di.a.M(multiVariantItemImageHalfCard, fragmentManager, "MultiVariantItemImageHalfCard", false);
    }
}
