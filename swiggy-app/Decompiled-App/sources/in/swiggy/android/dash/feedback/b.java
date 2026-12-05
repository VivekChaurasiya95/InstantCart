package in.swiggy.android.dash.feedback;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.gms.dynamic.d;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackItem;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f40795a;
    public final FeedbackLaunchItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f40796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableArrayList f40797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f40798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f40799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f40800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f40801h;

    public b(a aVar, FeedbackLaunchItem feedbackLaunchItem, Integer num, k kVar) {
        List listA;
        aVar.getClass();
        kVar.getClass();
        this.f40795a = aVar;
        this.b = feedbackLaunchItem;
        this.f40796c = kVar;
        this.f40797d = new ObservableArrayList();
        this.f40798e = new ObservableField();
        this.f40799f = new ObservableField();
        this.f40800g = new ObservableBoolean(true);
        this.f40801h = new d(this, 19);
        if (feedbackLaunchItem == null || (listA = feedbackLaunchItem.getFeedbackItems()) == null) {
            return;
        }
        int i2 = 0;
        for (Object obj : listA) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            FeedbackItem feedbackItem = (FeedbackItem) obj;
            Integer num2 = i2 == 0 ? num : null;
            in.swiggy.android.dash.feedback.viewmodels.b bVar = new in.swiggy.android.dash.feedback.viewmodels.b(feedbackItem, num2, this.f40801h);
            this.f40797d.add(bVar);
            m mVar = bVar.f40811i;
            ObservableInt observableInt = bVar.f40807e;
            observableInt.z(mVar);
            observableInt.f(num2 != null ? num2.intValue() : 0);
            i2 = i3;
        }
    }
}
