package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableBoolean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f46392a;
    public final ObservableBoolean b = new ObservableBoolean(false);

    public d(Function1 function1) {
        this.f46392a = function1;
    }

    public final void a(boolean z) {
        ObservableBoolean observableBoolean = this.b;
        if (observableBoolean.b) {
            return;
        }
        observableBoolean.f(true);
        ((DoDigitalMenuViewModel$buildCuratedCategoryItems$items$1) this.f46392a).invoke(Boolean.valueOf(z));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
