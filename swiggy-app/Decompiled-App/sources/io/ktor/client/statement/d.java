package io.ktor.client.statement;

import in.swiggy.android.nux.loginlimit.h;
import io.ktor.utils.io.m;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.io.k;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(io.ktor.client.call.e eVar, ContinuationImpl continuationImpl) {
        HttpResponseKt$bodyAsChannel$1 httpResponseKt$bodyAsChannel$1;
        a0 a0VarC;
        if (continuationImpl instanceof HttpResponseKt$bodyAsChannel$1) {
            httpResponseKt$bodyAsChannel$1 = (HttpResponseKt$bodyAsChannel$1) continuationImpl;
            int i2 = httpResponseKt$bodyAsChannel$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpResponseKt$bodyAsChannel$1.b = i2 - Integer.MIN_VALUE;
            } else {
                httpResponseKt$bodyAsChannel$1 = new HttpResponseKt$bodyAsChannel$1(continuationImpl);
            }
        } else {
            httpResponseKt$bodyAsChannel$1 = new HttpResponseKt$bodyAsChannel$1(continuationImpl);
        }
        Object objA = httpResponseKt$bodyAsChannel$1.f86070a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpResponseKt$bodyAsChannel$1.b;
        if (i3 == 0) {
            l.b(objA);
            io.ktor.client.call.a aVarJ2 = eVar.J2();
            f fVarA = q.a(m.class);
            try {
                a0VarC = q.c(m.class);
            } catch (Throwable unused) {
                a0VarC = null;
            }
            io.ktor.util.reflect.a aVar = new io.ktor.util.reflect.a(fVarA, a0VarC);
            httpResponseKt$bodyAsChannel$1.b = 1;
            objA = aVarJ2.a(aVar, httpResponseKt$bodyAsChannel$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
        }
        if (objA != null) {
            return (m) objA;
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(io.ktor.client.call.e eVar, Charset charset, ContinuationImpl continuationImpl) {
        HttpResponseKt$bodyAsText$1 httpResponseKt$bodyAsText$1;
        a0 a0VarC;
        CharsetDecoder charsetDecoder;
        if (continuationImpl instanceof HttpResponseKt$bodyAsText$1) {
            httpResponseKt$bodyAsText$1 = (HttpResponseKt$bodyAsText$1) continuationImpl;
            int i2 = httpResponseKt$bodyAsText$1.f86072c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpResponseKt$bodyAsText$1.f86072c = i2 - Integer.MIN_VALUE;
            } else {
                httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuationImpl);
            }
        } else {
            httpResponseKt$bodyAsText$1 = new HttpResponseKt$bodyAsText$1(continuationImpl);
        }
        Object objA = httpResponseKt$bodyAsText$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpResponseKt$bodyAsText$1.f86072c;
        if (i3 == 0) {
            l.b(objA);
            Charset charsetQ = in.swiggy.android.listingkit.e.q(eVar);
            if (charsetQ != null) {
                charset = charsetQ;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            io.ktor.client.call.a aVarJ2 = eVar.J2();
            f fVarA = q.a(k.class);
            try {
                a0VarC = q.c(k.class);
            } catch (Throwable unused) {
                a0VarC = null;
            }
            io.ktor.util.reflect.a aVar = new io.ktor.util.reflect.a(fVarA, a0VarC);
            httpResponseKt$bodyAsText$1.f86071a = charsetDecoderNewDecoder;
            httpResponseKt$bodyAsText$1.f86072c = 1;
            objA = aVarJ2.a(aVar, httpResponseKt$bodyAsText$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charsetDecoder = httpResponseKt$bodyAsText$1.f86071a;
            l.b(objA);
        }
        if (objA != null) {
            charsetDecoder.getClass();
            return h.s(charsetDecoder, (k) objA);
        }
        com.google.gson.internal.c.s("null cannot be cast to non-null type kotlinx.io.Source");
        return null;
    }
}
