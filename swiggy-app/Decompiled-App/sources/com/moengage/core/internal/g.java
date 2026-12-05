package com.moengage.core.internal;

import android.content.Context;
import com.moengage.core.internal.model.t;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24110a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f24111c;

    public /* synthetic */ g(Context context, t tVar, int i2) {
        this.f24110a = i2;
        this.b = context;
        this.f24111c = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24110a;
        t tVar = this.f24111c;
        Context context = this.b;
        switch (i2) {
            case 0:
                return new com.moengage.core.internal.logger.k(context, tVar);
            case 1:
                context.getClass();
                context.getApplicationContext();
                tVar.getClass();
                return new com.moengage.core.internal.user.registration.a();
            case 2:
                context.getClass();
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                return new com.moengage.pushbase.internal.repository.d(new androidx.appcompat.view.f(context, tVar), tVar);
            default:
                return new com.moengage.sdk.debugger.internal.repository.a(new in.swiggy.android.mndutils.m(context, tVar));
        }
    }
}
