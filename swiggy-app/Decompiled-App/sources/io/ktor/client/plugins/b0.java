package io.ktor.client.plugins;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85995a;
    public final io.ktor.client.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.ktor.client.call.a f85997d;

    public b0(int i2, io.ktor.client.a aVar) {
        aVar.getClass();
        this.f85995a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.i0
    public final Object a(io.ktor.client.request.c cVar, ContinuationImpl continuationImpl) {
        HttpSend$DefaultSender$execute$1 httpSend$DefaultSender$execute$1;
        if (continuationImpl instanceof HttpSend$DefaultSender$execute$1) {
            httpSend$DefaultSender$execute$1 = (HttpSend$DefaultSender$execute$1) continuationImpl;
            int i2 = httpSend$DefaultSender$execute$1.f85951c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpSend$DefaultSender$execute$1.f85951c = i2 - Integer.MIN_VALUE;
            } else {
                httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuationImpl);
            }
        } else {
            httpSend$DefaultSender$execute$1 = new HttpSend$DefaultSender$execute$1(this, continuationImpl);
        }
        Object objA = httpSend$DefaultSender$execute$1.f85950a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpSend$DefaultSender$execute$1.f85951c;
        if (i3 == 0) {
            kotlin.l.b(objA);
            io.ktor.client.call.a aVar = this.f85997d;
            if (aVar != null) {
                kotlinx.coroutines.n.h(aVar, null);
            }
            int i4 = this.f85996c;
            int i5 = this.f85995a;
            if (i4 >= i5) {
                throw new SendCountExceedException(androidx.camera.camera2.internal.l.j(i5, "Max send count ", " exceeded. Consider increasing the property maxSendCount if more is required."));
            }
            this.f85996c = i4 + 1;
            io.ktor.client.request.e eVar = this.b.f85795f;
            Object obj = cVar.f86050d;
            httpSend$DefaultSender$execute$1.f85951c = 1;
            objA = eVar.a(cVar, obj, httpSend$DefaultSender$execute$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objA);
        }
        io.ktor.client.call.a aVar2 = objA instanceof io.ktor.client.call.a ? (io.ktor.client.call.a) objA : null;
        if (aVar2 != null) {
            this.f85997d = aVar2;
            return aVar2;
        }
        com.google.gson.internal.c.j(objA, "Failed to execute send pipeline. Expected [HttpClientCall], but received ");
        return null;
    }
}
