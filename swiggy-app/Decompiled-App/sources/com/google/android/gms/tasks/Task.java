package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.internal.appset.zzq;
import com.google.android.gms.internal.location.zzbi;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class Task<TResult> {
    public void a(Executor executor, d dVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    public Task<TResult> addOnCompleteListener(@NonNull OnCompleteListener<TResult> onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public void b(Executor executor, OnCompleteListener onCompleteListener) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    public abstract q c(Activity activity, in.swiggy.android.perfkit.perfprofiling.network.a aVar);

    public abstract q d(e eVar);

    public abstract q e(Executor executor, e eVar);

    public abstract q f(AppCompatActivity appCompatActivity, in.swiggy.android.searchpagecommons.l lVar);

    public abstract q g(f fVar);

    public abstract q h(Executor executor, f fVar);

    public Task i(Executor executor, c cVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public void j(zzbi zzbiVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    public Task k(zzq zzqVar) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public Task l(Executor executor, c cVar) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    public abstract Exception m();

    public abstract Object n();

    public abstract Object o();

    public abstract boolean p();

    public abstract boolean q();

    public abstract boolean r();

    public Task s(h hVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    public Task t(Executor executor, h hVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
