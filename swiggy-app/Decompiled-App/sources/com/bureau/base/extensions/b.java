package com.bureau.base.extensions;

import androidx.datastore.preferences.core.e;
import in.swiggy.android.mndutils.m;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15681a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15682c;

    public /* synthetic */ b(g gVar, Object obj, int i2) {
        this.f15681a = i2;
        this.b = gVar;
        this.f15682c = obj;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, d dVar) throws Throwable {
        int i2 = this.f15681a;
        int i3 = 0;
        Object obj = this.f15682c;
        g gVar = this.b;
        switch (i2) {
            case 0:
                Object objCollect = ((n) gVar).collect(new a(i3, hVar, (e) obj), dVar);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
            case 1:
                Object objCollect2 = ((n) gVar).collect(new a(12, hVar, (m) obj), dVar);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : Unit.f87273a;
            case 2:
                Object objCollect3 = ((q0) gVar).collect(new in.swiggy.android.feature.collection.titleBar.controller.a(hVar, (in.swiggy.android.feature.collection.titleBar.controller.b) obj, 0), dVar);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : Unit.f87273a;
            case 3:
                Object objCollect4 = gVar.collect(new a(16, hVar, (String) obj), dVar);
                return objCollect4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect4 : Unit.f87273a;
            case 4:
                Object objCollect5 = gVar.collect(new a(18, hVar, (in.swiggy.android.mxn.grid.viewmodels.a) obj), dVar);
                return objCollect5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect5 : Unit.f87273a;
            case 5:
                Object objCollect6 = ((d0) gVar).f87958a.collect(new a(19, hVar, (in.swiggy.android.mxn.instamart.shoppingList.search.c) obj), dVar);
                return objCollect6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect6 : Unit.f87273a;
            default:
                Object objCollect7 = gVar.collect(new a(26, hVar, (in.swiggy.android.track.v4.viewmodels.immersiveads.a) obj), dVar);
                return objCollect7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect7 : Unit.f87273a;
        }
    }
}
