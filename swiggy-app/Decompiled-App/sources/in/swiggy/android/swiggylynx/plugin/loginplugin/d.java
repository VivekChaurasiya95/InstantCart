package in.swiggy.android.swiggylynx.plugin.loginplugin;

import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.dependencyconfig.g;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.disposables.a f65410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f65411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.headers.b f65412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LambdaSubscriber f65413f;

    public d(AppCompatActivity appCompatActivity, g gVar, io.reactivex.disposables.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.swiggylynx.headers.b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.b = appCompatActivity;
        this.f65410c = aVar;
        this.f65411d = aVar2;
        this.f65412e = bVar;
    }

    public void D() {
        this.b.finish();
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d, com.swiggy.lynx.plugin.a
    public final void c() {
        LambdaSubscriber lambdaSubscriber = this.f65413f;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b);
    }
}
