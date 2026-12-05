package in.swiggy.android.feature.offers.newsortfilter;

import android.app.Application;
import androidx.work.impl.model.j;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.ratingpage.RatingActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f49635e;

    public a(RatingActivity ratingActivity) {
        super(ratingActivity);
        this.f49635e = ratingActivity;
        Application application = ratingActivity.getApplication();
        application.getClass();
        ((w1) ((SwiggyApplication) application).u()).X(this);
    }

    public a(FilterBottomSheetDiscoveryFragment filterBottomSheetDiscoveryFragment) {
        super(filterBottomSheetDiscoveryFragment);
        this.f49635e = filterBottomSheetDiscoveryFragment;
    }
}
