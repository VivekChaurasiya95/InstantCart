package in.swiggy.android.activityservices.impl;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableField;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.dagger.i;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.foodcart.h;
import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c implements in.swiggy.android.cartkit.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f29888a;
    public final in.swiggy.android.cartkit.interfaces.a b;

    public c(AppCompatActivity appCompatActivity, in.swiggy.android.cartkit.interfaces.a aVar) {
        i iVarU;
        aVar.getClass();
        this.f29888a = appCompatActivity;
        this.b = aVar;
        Context applicationContext = appCompatActivity != null ? appCompatActivity.getApplicationContext() : null;
        SwiggyApplication swiggyApplication = applicationContext instanceof SwiggyApplication ? (SwiggyApplication) applicationContext : null;
        if (swiggyApplication == null || (iVarU = swiggyApplication.u()) == null) {
            return;
        }
        w1 w1Var = (w1) iVarU;
        dagger.internal.b.a(w1Var.F3);
    }

    @Override // in.swiggy.android.cartkit.interfaces.b
    public final void s() {
        ObservableField observableField = ViewCartLynxActivity.x1;
        h.d(this.f29888a, "Menu", "Cart_Crouton_Menu", null, 24);
    }

    @Override // in.swiggy.android.cartkit.interfaces.b
    public final void v(EgregiousCartComms egregiousCartComms) {
        s();
    }
}
