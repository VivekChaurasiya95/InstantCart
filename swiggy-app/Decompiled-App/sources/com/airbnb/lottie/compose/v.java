package com.airbnb.lottie.compose;

import com.airbnb.lottie.z;
import kotlin.Result;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14272a;
    public final /* synthetic */ kotlinx.coroutines.m b;

    public /* synthetic */ v(kotlinx.coroutines.m mVar, int i2) {
        this.f14272a = i2;
        this.b = mVar;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f14272a;
        kotlinx.coroutines.m mVar = this.b;
        switch (i2) {
            case 0:
                if (!mVar.y()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(obj);
                }
                break;
            case 1:
                Throwable th = (Throwable) obj;
                if (!mVar.y()) {
                    kotlin.k kVar2 = Result.b;
                    th.getClass();
                    mVar.resumeWith(new Result.Failure(th));
                }
                break;
            case 2:
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                if (mVar.x()) {
                    kotlin.k kVar3 = Result.b;
                    mVar.resumeWith(jVar);
                }
                break;
            case 3:
                Throwable th2 = (Throwable) obj;
                if (mVar.x()) {
                    kotlin.k kVar4 = Result.b;
                    th2.getClass();
                    mVar.resumeWith(new Result.Failure(th2));
                }
                break;
            case 4:
                if (mVar.x()) {
                    kotlin.k kVar5 = Result.b;
                    mVar.resumeWith(Boolean.TRUE);
                }
                break;
            case 5:
                if (mVar.x()) {
                    kotlin.k kVar6 = Result.b;
                    mVar.resumeWith(Boolean.FALSE);
                }
                break;
            case 6:
                com.airbnb.lottie.j jVar2 = (com.airbnb.lottie.j) obj;
                if (mVar.x()) {
                    kotlin.k kVar7 = Result.b;
                    mVar.resumeWith(jVar2);
                }
                break;
            default:
                if (mVar.x()) {
                    kotlin.k kVar8 = Result.b;
                    mVar.resumeWith(null);
                }
                break;
        }
    }
}
