package in.swiggy.android.ratingpage;

import android.content.SharedPreferences;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.constants.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/ratingpage/RatingActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "in/swiggy/android/menu/header/s", "ratingpage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int D = 0;
    public in.swiggy.android.ratingpage.viewmodels.a A;
    public in.swiggy.android.feature.offers.newsortfilter.a B;
    public SharedPreferences C;

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.B == null) {
                this.B = new in.swiggy.android.feature.offers.newsortfilter.a(this);
            }
            in.swiggy.android.feature.offers.newsortfilter.a aVar = this.B;
            aVar.getClass();
            SharedPreferences sharedPreferences = this.C;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            this.A = new in.swiggy.android.ratingpage.viewmodels.a(aVar, sharedPreferences);
        }
        in.swiggy.android.ratingpage.viewmodels.a aVar2 = this.A;
        aVar2.getClass();
        return aVar2;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return b.activity_playstore_swiggy;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.RIGHT_IN_RIGHT_OUT;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return h.a("RatingActivity");
    }
}
