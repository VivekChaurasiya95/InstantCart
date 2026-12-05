package in.swiggy.android.permission.gps;

import android.content.Context;
import androidx.activity.result.contract.k;
import dagger.android.support.DaggerAppCompatActivity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DaggerAppCompatActivity f62163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.activity.result.b f62164d;

    public a(DaggerAppCompatActivity daggerAppCompatActivity, Function1 function1) {
        super(function1);
        this.f62163c = daggerAppCompatActivity;
        androidx.activity.result.b bVarRegisterForActivityResult = daggerAppCompatActivity.registerForActivityResult(new k(3), new androidx.activity.compose.d(function1, 4));
        bVarRegisterForActivityResult.getClass();
        this.f62164d = bVarRegisterForActivityResult;
    }

    @Override // in.swiggy.android.permission.gps.b
    public final Context a() {
        return this.f62163c;
    }

    @Override // in.swiggy.android.permission.gps.b
    public final androidx.activity.result.b b() {
        return this.f62164d;
    }
}
