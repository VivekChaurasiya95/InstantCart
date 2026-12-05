package com.swiggy.android.dw.renderer.compose.view;

import android.content.Context;
import com.airbnb.lottie.d0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f25606a = new c();

    public static Object a(Context context, String str, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        d0 d0VarK = com.airbnb.lottie.n.k(context, str);
        d0VarK.b(new com.airbnb.lottie.compose.v(mVar, 2));
        d0VarK.a(new com.airbnb.lottie.compose.v(mVar, 3));
        mVar.v(b.f25605a);
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }
}
