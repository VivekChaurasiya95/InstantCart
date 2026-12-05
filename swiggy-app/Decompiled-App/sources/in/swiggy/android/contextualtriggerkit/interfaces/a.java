package in.swiggy.android.contextualtriggerkit.interfaces;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.matchhours.viewmodel.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    ObservableField a();

    ObservableBoolean b();

    Function0 c();

    void d();

    void f();

    MutableLiveData g();

    ObservableField h();

    void i();

    void init();

    void j(ContextualTrigger contextualTrigger);

    Function1 k();

    void l();

    Function0 m();

    ObservableField n();

    default void e(b bVar) {
    }
}
