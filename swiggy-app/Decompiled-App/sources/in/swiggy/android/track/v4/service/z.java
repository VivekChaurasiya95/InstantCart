package in.swiggy.android.track.v4.service;

import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67306a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f67307c;

    public /* synthetic */ z(int i2, Object obj, Object obj2) {
        this.f67306a = i2;
        this.b = obj;
        this.f67307c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67306a;
        Object obj = this.f67307c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                d0 d0Var = (d0) obj2;
                com.google.android.play.core.splitinstall.l.X(d0Var.f67155g, (in.swiggy.android.analytics.newrelic.b) obj);
                TrackOrderFragmentV4 trackOrderFragmentV4 = d0Var.f67151c;
                trackOrderFragmentV4.getClass();
                FragmentActivity activity = trackOrderFragmentV4.getActivity();
                if (activity != null) {
                    in.swiggy.android.tejas.network.utils.i.r(activity);
                }
                break;
            case 1:
                SharedPreferences sharedPreferences = ((d0) obj2).f67155g;
                sharedPreferences.getClass();
                ((in.swiggy.android.analytics.newrelic.b) obj).a("im_custom_rating_skip_tapped", p0.e(new Pair("im_custom_rating_skip_tapped", Boolean.TRUE)));
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong("im_custom_rating_skip_ts", System.currentTimeMillis());
                editorEdit.putInt("im_inapp_review_trigger_count", 0);
                editorEdit.apply();
                break;
            default:
                in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) obj;
                if (((l) obj2).p()) {
                    hVar.R.f10142e.setVisibility(8);
                    hVar.B.f10142e.setVisibility(8);
                    hVar.K.setVisibility(0);
                }
                break;
        }
        return Unit.f87273a;
    }
}
