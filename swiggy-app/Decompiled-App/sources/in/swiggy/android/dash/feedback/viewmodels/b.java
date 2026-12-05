package in.swiggy.android.dash.feedback.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.validation.d;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dash.c;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackItem;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FeedbackItem f40804a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f40805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f40806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f40807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f40808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f40809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f40810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f40811i;

    public b(FeedbackItem feedbackItem, Integer num, com.google.android.gms.dynamic.d dVar) {
        feedbackItem.getClass();
        dVar.getClass();
        this.f40804a = feedbackItem;
        this.b = feedbackItem.getTypeId();
        this.f40805c = feedbackItem.getType();
        this.f40806d = feedbackItem.getTitle();
        this.f40807e = new ObservableInt(-1);
        this.f40808f = new ObservableField("");
        this.f40809g = new ObservableArrayList();
        d dVar2 = new d();
        this.f40810h = dVar2;
        this.f40811i = new m(1, dVar, this);
        dVar2.c(new in.swiggy.android.commons.validation.b(feedbackItem.getEmptyActionTitle(), 1));
    }
}
