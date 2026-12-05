package com.bureau.base;

import androidx.concurrent.futures.q;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f15668a;

    public c(q qVar) {
        this.f15668a = qVar;
    }

    public static u1 a(c cVar, Function2 function2) {
        cVar.getClass();
        return n.w(cVar.f15668a, null, null, new BureauCoroutineDispatcher$launch$1(function2, null), 3);
    }
}
