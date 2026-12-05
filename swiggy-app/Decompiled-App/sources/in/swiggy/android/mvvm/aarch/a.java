package in.swiggy.android.mvvm.aarch;

import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.n;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewModel implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f57508a;
    public final MutableLiveData b = new MutableLiveData();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f57509c = new MutableLiveData();

    public final void J3(n nVar, Function1 function1) {
        nVar.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new CoreViewModel$addOnPropertyChangedVmUtil$$inlined$uiScope$1(null, function1, nVar), 2);
    }

    public void K3(int i2, int i3, Intent intent) {
    }

    public void L3() {
    }

    public void M3() {
    }

    public void N3() {
    }

    public void O3() {
    }

    public void P3() {
    }

    public void Q3() {
    }

    public void init() {
    }

    public void onDestroy() {
    }
}
