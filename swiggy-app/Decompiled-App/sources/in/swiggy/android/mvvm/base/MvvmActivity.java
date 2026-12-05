package in.swiggy.android.mvvm.base;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.h;
import androidx.databinding.z;
import com.google.android.play.core.appupdate.b;
import com.google.gson.internal.c;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.base.e;
import in.swiggy.android.mvvm.services.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class MvvmActivity extends DaggerAppCompatActivity implements m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public z f57525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z f57526l;

    public abstract a C0();

    public abstract int D0();

    public abstract LayoutInflater E0();

    @Override // in.swiggy.android.mvvm.services.m
    public final void I0() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final AppCompatActivity a0() {
        return this;
    }

    @Override // in.swiggy.android.mvvm.services.h
    /* JADX INFO: renamed from: getContext */
    public final Context getF30397e() {
        return this;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final View i0() {
        return this.f57525k.f10142e;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f57525k = h.e(this, e.activity_base);
        int iD0 = D0();
        LayoutInflater layoutInflaterE0 = E0();
        z zVar = ((MvvmSwiggyBaseActivity) this).f57525k;
        this.f57526l = h.d(layoutInflaterE0, iD0, zVar instanceof in.swiggy.android.base.databinding.a ? ((in.swiggy.android.base.databinding.a) zVar).w : null, true, null);
        if (b.f22621d == null) {
            c.s("Default Binder should not be null");
            return;
        }
        z zVar2 = this.f57525k;
        a aVarC0 = C0();
        zVar2.getClass();
        zVar2.N(225, aVarC0);
        if (b.f22621d == null) {
            c.s("Default Binder should not be null");
            return;
        }
        z zVar3 = this.f57526l;
        a aVarC1 = C0();
        zVar3.getClass();
        zVar3.N(225, aVarC1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        if (b.f22621d == null) {
            c.s("Default Binder should not be null");
            return;
        }
        z zVar = this.f57526l;
        zVar.getClass();
        zVar.N(225, null);
        if (b.f22621d == null) {
            c.s("Default Binder should not be null");
            return;
        }
        z zVar2 = this.f57525k;
        zVar2.getClass();
        zVar2.N(225, null);
        super.onDestroy();
    }
}
