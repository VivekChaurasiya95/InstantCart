package androidx.appcompat.app;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class k implements androidx.savedstate.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f269a;

    public k(AppCompatActivity appCompatActivity) {
        this.f269a = appCompatActivity;
    }

    @Override // androidx.savedstate.e
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        this.f269a.getDelegate().getClass();
        return bundle;
    }
}
