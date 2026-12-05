package com.swiggy.lynx.plugin.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.swiggy.lynx.plugin.core.showheader.f f26950a;
    public final /* synthetic */ com.swiggy.lynx.webinterface.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f26951c;

    public b(com.swiggy.lynx.plugin.core.showheader.f fVar, com.swiggy.lynx.webinterface.c cVar, c cVar2) {
        this.f26950a = fVar;
        this.b = cVar;
        this.f26951c = cVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.swiggy.lynx.plugin.core.showheader.f fVar = this.f26950a;
        boolean z = fVar.b;
        final com.swiggy.lynx.webinterface.c cVar = this.b;
        if (!z) {
            com.swiggy.lynx.webinterface.b.b(cVar, false, null, null, null, 30);
            return;
        }
        String str = fVar.f26985a;
        final c cVar2 = this.f26951c;
        cVar.V(true, str, fVar, new Function0<Unit>() { // from class: com.swiggy.lynx.plugin.core.CoreRequestPlugin$processShowHeader$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                c cVar3 = cVar2;
                com.swiggy.lynx.webinterface.c cVar4 = cVar;
                if (!cVar3.d(cVar4)) {
                    cVar4.x();
                }
                return Unit.f87273a;
            }
        }, new Function0<Unit>(cVar2, cVar) { // from class: com.swiggy.lynx.plugin.core.CoreRequestPlugin$processShowHeader$1$2
            public final /* synthetic */ com.swiggy.lynx.webinterface.c b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.b = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.b.getClass();
                return Unit.f87273a;
            }
        });
    }
}
