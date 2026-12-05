package in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI;

import android.content.SharedPreferences;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility.e;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.List;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f65470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.payment.utility.inappupi.a f65471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.disposables.a f65472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LambdaSubscriber f65473f;

    public d(SharedPreferences sharedPreferences, e eVar, in.swiggy.android.payment.utility.inappupi.a aVar, io.reactivex.disposables.a aVar2) {
        aVar2.getClass();
        this.b = sharedPreferences;
        this.f65470c = eVar;
        this.f65471d = aVar;
        this.f65472e = aVar2;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void c() {
        this.f65470c.A();
        LambdaSubscriber lambdaSubscriber = this.f65473f;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return this.f65470c.f().onBackPressed();
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b, a.f65465c, a.f65466d, a.f65467e, a.f65469g, a.f65468f);
    }
}
