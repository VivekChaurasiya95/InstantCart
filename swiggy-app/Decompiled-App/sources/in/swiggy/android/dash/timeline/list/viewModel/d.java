package in.swiggy.android.dash.timeline.list.viewModel;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableFloat f41120a;
    public final ObservableFloat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableFloat f41121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f41122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f41123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SpannableString f41124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f41125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SpannableString f41126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f41127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SpannableString f41128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f41129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f41130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f41131m;

    public d(TextSpan textSpan, TextSpan textSpan2, TextSpan textSpan3, String str, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, boolean z, boolean z2) {
        cVar.getClass();
        kVar.getClass();
        dVar.getClass();
        ObservableFloat observableFloat = new ObservableFloat();
        this.f41120a = observableFloat;
        ObservableFloat observableFloat2 = new ObservableFloat();
        this.b = observableFloat2;
        ObservableFloat observableFloat3 = new ObservableFloat();
        this.f41121c = observableFloat3;
        ObservableField observableField = new ObservableField("");
        this.f41122d = observableField;
        ObservableInt observableInt = new ObservableInt(8);
        this.f41123e = observableInt;
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f41130l = observableBoolean;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.f41131m = observableBoolean2;
        if (z) {
            observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_12dp));
        } else if (!z) {
            observableFloat.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_2dp));
        }
        if (z2) {
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_12dp));
        } else if (!z2) {
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_2dp));
        }
        if (textSpan != null) {
            this.f41125g = textSpan.getStriked();
            this.f41124f = com.payu.crashlogger.e.x(textSpan, -16777216, dVar);
        }
        if (textSpan3 == null) {
            observableBoolean.f(false);
            if (textSpan2 != null) {
                this.f41129k = textSpan2.getStriked();
                this.f41128j = com.payu.crashlogger.e.x(textSpan2, -16777216, dVar);
                observableBoolean2.f(true);
                observableFloat3.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            }
        } else {
            this.f41129k = textSpan3.getStriked();
            this.f41128j = com.payu.crashlogger.e.x(textSpan3, -16777216, dVar);
            observableBoolean2.f(true);
            observableFloat3.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            if (textSpan2 != null) {
                this.f41127i = textSpan2.getStriked();
                this.f41126h = com.payu.crashlogger.e.x(textSpan2, -16777216, dVar);
                observableBoolean.f(true);
            }
        }
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        if (str == null || str.length() == 0) {
            observableField.f("");
            observableInt.f(8);
        } else {
            observableField.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN, str, null, 56));
            observableInt.f(0);
        }
    }
}
