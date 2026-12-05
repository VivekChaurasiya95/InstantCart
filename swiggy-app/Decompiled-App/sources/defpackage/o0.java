package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import com.bureau.base.Environment;
import com.bureau.devicefingerprint.datacollectors.f;
import com.bureau.devicefingerprint.datacollectors.h;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import dagger.internal.c;
import dagger.internal.e;
import javax.inject.a;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88792a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f88793c;

    public o0(l lVar, e eVar, c cVar) {
        this.f88792a = 1;
        this.b = eVar;
        this.f88793c = cVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f88792a;
        a aVar = this.f88793c;
        a aVar2 = this.b;
        switch (i2) {
            case 0:
                return new f((Context) aVar2.get(), (IOCoroutineDispatcher) aVar.get());
            case 1:
                Context context = (Context) aVar2.get();
                Environment environment = (Environment) aVar.get();
                context.getClass();
                environment.getClass();
                return new d2(context, environment);
            default:
                return new h((ContentResolver) aVar2.get(), (Context) aVar.get());
        }
    }

    public /* synthetic */ o0(e eVar, e eVar2, int i2) {
        this.f88792a = i2;
        this.b = eVar;
        this.f88793c = eVar2;
    }
}
