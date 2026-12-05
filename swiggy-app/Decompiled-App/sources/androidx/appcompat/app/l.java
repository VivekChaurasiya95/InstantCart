package androidx.appcompat.app;

import androidx.activity.ComponentActivity;

/* JADX INFO: loaded from: classes.dex */
public final class l implements androidx.activity.contextaware.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f271a;

    public l(AppCompatActivity appCompatActivity) {
        this.f271a = appCompatActivity;
    }

    @Override // androidx.activity.contextaware.b
    public final void a(ComponentActivity componentActivity) {
        AppCompatActivity appCompatActivity = this.f271a;
        t delegate = appCompatActivity.getDelegate();
        delegate.a();
        appCompatActivity.getSavedStateRegistry().a("androidx:appcompat");
        delegate.d();
    }
}
