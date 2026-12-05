package in.swiggy.android.restaurantlistingpage.navigator;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import in.swiggy.android.restaurantlistingpage.RestaurantListingFragment;
import in.swiggy.android.restaurantlistingpage.b;
import in.swiggy.android.restaurantlistingpage.g;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dagger.a f62864a;

    public final RestaurantListingFragment a(AppCompatActivity appCompatActivity, Serializable serializable, HashMap map, RequestContextMetadata requestContextMetadata, int i2, int i3) {
        appCompatActivity.getClass();
        serializable.getClass();
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("RestaurantListingFragme");
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
            return null;
        }
        dagger.a aVar = this.f62864a;
        if (aVar == null) {
            Intrinsics.l("restaurantListingDataRepository");
            throw null;
        }
        g gVar = (g) aVar.get();
        gVar.getClass();
        gVar.f62862a = serializable;
        RestaurantListingFragment restaurantListingFragment = new RestaurantListingFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("arg_search_result_data", map);
        bundle.putSerializable("ARG_CONTEXTMETADATA", requestContextMetadata);
        bundle.putInt("ARG_POSITION", i2);
        restaurantListingFragment.setArguments(bundle);
        q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
        int i4 = b.slide_left;
        int i5 = b.slide_right;
        q1VarBeginTransaction.k(i4, i5, i4, i5);
        q1VarBeginTransaction.g(i3, restaurantListingFragment, "RestaurantListingFragme", 1);
        q1VarBeginTransaction.d("RestaurantListingFragme");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        return restaurantListingFragment;
    }
}
