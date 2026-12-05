package in.swiggy.android.activityservices.impl;

import android.app.Application;
import androidx.work.impl.model.j;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.MultiChatActivity;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends j {
    public d(MultiChatActivity multiChatActivity) {
        super(multiChatActivity);
        Application application = multiChatActivity.getApplication();
        application.getClass();
        ((w1) ((SwiggyApplication) ((CommonAppApplication) application)).u()).X(this);
    }

    public d(FiltersActivityV3 filtersActivityV3) {
        super(filtersActivityV3);
    }
}
