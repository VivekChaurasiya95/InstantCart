package in.swiggy.android.accounts.toing;

import com.google.android.play.core.review.ReviewException;
import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f29692a;

    public a(in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.f29692a = aVar;
    }

    public static void a(String str, Exception exc) {
        ReviewException reviewException = exc instanceof ReviewException ? (ReviewException) exc : null;
        w.e("ToingFoodRatingAppRatingLauncher", str + " failed with review error code: " + (reviewException != null ? Integer.valueOf(reviewException.f20577a.f20591a) : null));
    }
}
