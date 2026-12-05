package defpackage;

import android.content.Context;
import com.bureau.checkRoot.VerifyRoot;
import com.bureau.devicefingerprint.datacollectors.b;
import com.bureau.devicefingerprint.tools.NDKMappers;
import dagger.internal.e;
import javax.inject.a;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87219a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f87220c;

    public /* synthetic */ j0(e eVar, e eVar2, int i2) {
        this.f87219a = i2;
        this.b = eVar;
        this.f87220c = eVar2;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f87219a;
        e eVar = this.f87220c;
        a aVar = this.b;
        switch (i2) {
            case 0:
                return new h0((Context) aVar.get(), (s1) eVar.get());
            case 1:
                return new b((Context) aVar.get(), (VerifyRoot) eVar.get());
            default:
                return new e2((Context) aVar.get(), (NDKMappers) eVar.get());
        }
    }
}
