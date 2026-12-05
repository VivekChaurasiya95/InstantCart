package com.mixpanel.android.sessionreplay.tracking;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final c b = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f23802a = new ArrayList();

    public final void a(com.mixpanel.android.sessionreplay.models.f fVar) {
        for (b bVar : this.f23802a) {
            bVar.getClass();
            ExecutorService executorService = bVar.f23801c;
            if (executorService == null) {
                Intrinsics.l("eventSerialQueue");
                throw null;
            }
            executorService.execute(new androidx.work.impl.utils.c(27, fVar, bVar));
        }
    }
}
