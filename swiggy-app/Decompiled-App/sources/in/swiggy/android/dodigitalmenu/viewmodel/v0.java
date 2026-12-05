package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends in.swiggy.android.mvvm.aarch.a {

    @NotNull
    public static final u0 Companion = new u0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f46504d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f46505e = new MutableLiveData();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f46506f = new MutableLiveData(Boolean.FALSE);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s f46507g;

    public v0() {
        R3();
    }

    public final void R3() {
        this.f46505e.postValue(new in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b(this.f46504d, new n(this, 2)));
        this.f46506f.postValue(Boolean.valueOf(this.f46504d.length() > 0));
    }
}
