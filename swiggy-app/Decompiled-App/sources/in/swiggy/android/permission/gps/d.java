package in.swiggy.android.permission.gps;

import android.content.Context;
import androidx.activity.result.contract.k;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f62167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.activity.result.b f62168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Fragment fragment, Function1 function1) {
        super(function1);
        fragment.getClass();
        this.f62167c = fragment;
        androidx.activity.result.b bVarRegisterForActivityResult = fragment.registerForActivityResult(new k(3), new c(function1, 0));
        bVarRegisterForActivityResult.getClass();
        this.f62168d = bVarRegisterForActivityResult;
    }

    @Override // in.swiggy.android.permission.gps.b
    public final Context a() {
        return this.f62167c.getContext();
    }

    @Override // in.swiggy.android.permission.gps.b
    public final androidx.activity.result.b b() {
        return this.f62168d;
    }
}
