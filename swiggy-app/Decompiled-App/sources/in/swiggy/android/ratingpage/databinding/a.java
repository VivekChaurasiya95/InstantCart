package in.swiggy.android.ratingpage.databinding;

import android.content.SharedPreferences;
import in.swiggy.android.ratingpage.RatingActivity;
import in.swiggy.android.tejas.network.utils.i;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62428a;
    public in.swiggy.android.ratingpage.viewmodels.a b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f62428a) {
            case 0:
                in.swiggy.android.ratingpage.viewmodels.a aVar = this.b;
                aVar.b4().d(aVar.b4().t("app-rating-nudge-screen", "play-store-click", "-", 9999));
                SharedPreferences sharedPreferences = aVar.E;
                sharedPreferences.getClass();
                sharedPreferences.edit().putLong("in_app_review_last_taken", System.currentTimeMillis()).apply();
                RatingActivity ratingActivity = (RatingActivity) aVar.D.f49635e;
                ratingActivity.getClass();
                i.r(ratingActivity);
                break;
            default:
                in.swiggy.android.ratingpage.viewmodels.a aVar2 = this.b;
                aVar2.b4().d(aVar2.b4().t("app-rating-nudge-screen", "skip-click", "-", 9999));
                RatingActivity ratingActivity2 = (RatingActivity) aVar2.D.f49635e;
                ratingActivity2.getClass();
                ratingActivity2.finish();
                break;
        }
        return null;
    }
}
