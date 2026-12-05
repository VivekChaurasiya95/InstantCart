package com.moengage.analytics.internal;

import android.content.Context;
import androidx.compose.foundation.text.input.internal.n;
import androidx.compose.ui.node.c1;
import androidx.work.impl.model.o;
import androidx.work.impl.model.z;
import com.moengage.core.internal.model.t;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23855a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f23856c;

    public /* synthetic */ g(Context context, t tVar, int i2) {
        this.f23855a = i2;
        this.b = context;
        this.f23856c = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23855a;
        t tVar = this.f23856c;
        Context context = this.b;
        switch (i2) {
            case 0:
                return new h(context, tVar);
            case 1:
                context.getClass();
                tVar.getClass();
                com.moengage.campaigns.core.internal.repository.remote.a aVar = new com.moengage.campaigns.core.internal.repository.remote.a(tVar, p0.c(), 0);
                tVar.getClass();
                androidx.work.impl.model.c cVar = new androidx.work.impl.model.c();
                cVar.f12620a = aVar;
                cVar.b = tVar;
                return new com.moengage.campaigns.core.internal.repository.b(cVar, new z(context, com.moengage.core.internal.storage.h.b(context, tVar), tVar), tVar);
            case 2:
                tVar.getClass();
                com.moengage.campaigns.core.internal.repository.remote.a aVar2 = new com.moengage.campaigns.core.internal.repository.remote.a(tVar, p0.c(), 1);
                androidx.work.impl.model.c cVar2 = new androidx.work.impl.model.c();
                cVar2.f12620a = aVar2;
                cVar2.b = new com.moengage.core.internal.repository.e();
                return new com.moengage.core.internal.repository.c(cVar2, new c1(context, com.moengage.core.internal.storage.h.b(context, tVar), tVar), tVar);
            case 3:
                return new com.moengage.core.internal.debugger.crashtracker.c(context, tVar);
            case 4:
                return new com.moengage.core.internal.featureusage.c(context, tVar);
            case 5:
                com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.storage.h.f24596a;
                context.getClass();
                tVar.getClass();
                com.moengage.core.internal.storage.database.g gVar = new com.moengage.core.internal.storage.database.g(context, tVar);
                return new com.moengage.core.internal.model.database.a(com.moengage.core.internal.storage.h.c(context, tVar), gVar, new com.facebook.applinks.c(context, gVar, tVar));
            case 6:
                context.getClass();
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                return new com.moengage.firebase.internal.repository.a(new n(context, tVar));
            default:
                tVar.getClass();
                return new com.moengage.pushamp.internal.repository.a(new com.facebook.applinks.c(context, com.moengage.core.internal.storage.h.b(context, tVar), tVar), new o(tVar, new androidx.work.impl.model.e(tVar, p0.c())), tVar);
        }
    }

    public /* synthetic */ g(t tVar, Context context, int i2) {
        this.f23855a = i2;
        this.f23856c = tVar;
        this.b = context;
    }
}
