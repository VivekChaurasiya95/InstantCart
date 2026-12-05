package in.swiggy.android.mvvm.viewmodels.address;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f58032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f58033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f58034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f58035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f58036h;

    public c(in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.f58032d = aVar;
        this.f58035g = new MutableLiveData(Boolean.FALSE);
        this.f58036h = new ObservableField(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
    }

    public final in.swiggy.android.commons.utils.a R3() {
        return this.f58032d;
    }

    public final MutableLiveData S3() {
        return this.f58035g;
    }

    public final void T3(Function0 function0, Function0 function1) {
        function0.getClass();
        function1.getClass();
        this.f58033e = function0;
        this.f58034f = function1;
    }
}
