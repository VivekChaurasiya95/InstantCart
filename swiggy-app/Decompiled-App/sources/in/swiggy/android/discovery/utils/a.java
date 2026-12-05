package in.swiggy.android.discovery.utils;

import android.app.Activity;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.newrelic.b f43050a;
    public final /* synthetic */ com.google.android.play.core.review.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f43051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a f43052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f43053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f43054f;

    public /* synthetic */ a(in.swiggy.android.analytics.newrelic.b bVar, com.google.android.play.core.review.b bVar2, Activity activity, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, boolean z) {
        this.f43050a = bVar;
        this.b = bVar2;
        this.f43051c = activity;
        this.f43052d = aVar;
        this.f43053e = sharedPreferences;
        this.f43054f = z;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        task.getClass();
        HashMap mapE = p0.e(new Pair("app_rating_success_attr", Boolean.valueOf(task.r())));
        in.swiggy.android.analytics.newrelic.b bVar = this.f43050a;
        bVar.a("app_rating_success_event", mapE);
        if (!task.r()) {
            String strValueOf = String.valueOf(task.m());
            HashMap map = new HashMap();
            map.put("in_app_review_error", strValueOf);
            bVar.a("in_app_review_error_event", map);
            return;
        }
        Activity activity = this.f43051c;
        activity.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f43052d;
        aVar.getClass();
        SharedPreferences sharedPreferences = this.f43053e;
        sharedPreferences.getClass();
        ReviewInfo reviewInfo = (ReviewInfo) task.n();
        if (reviewInfo != null) {
            com.google.android.gms.tasks.q qVarA = this.b.a(activity, reviewInfo);
            qVarA.getClass();
            qVarA.g(new in.swiggy.android.dash.timeline.list.viewModel.component.n(new in.swiggy.android.dinersone.ui.scenes.a(aVar, 9), 5));
            qVarA.addOnCompleteListener(new com.google.android.exoplayer2.trackselection.d(sharedPreferences, this.f43054f));
        }
    }
}
