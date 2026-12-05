package io.ktor.http.cio;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.HeadersData$headersStarts$1", f = "HttpHeadersMap.kt", l = {264}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/n;", "", "", "<anonymous>", "(Lkotlin/sequences/n;)V"}, k = 3, mv = {2, 3, 0})
final class HeadersData$headersStarts$1 extends RestrictedSuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f86128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f86129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f86131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f86132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f86133h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadersData$headersStarts$1(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f86133h = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HeadersData$headersStarts$1 headersData$headersStarts$1 = new HeadersData$headersStarts$1(this.f86133h, dVar);
        headersData$headersStarts$1.f86132g = obj;
        return headersData$headersStarts$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HeadersData$headersStarts$1) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0033 -> B:12:0x003c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0044 -> B:21:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005e -> B:20:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f86132g
            kotlin.sequences.n r0 = (kotlin.sequences.n) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r10.f86131f
            io.ktor.http.cio.b r3 = r10.f86133h
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L23
            if (r2 != r5) goto L1c
            int r2 = r10.f86130e
            int r6 = r10.f86129d
            int[] r7 = r10.f86128c
            java.util.Iterator r8 = r10.b
            kotlin.l.b(r11)
            goto L5f
        L1c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r10)
            r10 = 0
            return r10
        L23:
            kotlin.l.b(r11)
            java.util.ArrayList r11 = r3.f86165a
            java.util.Iterator r11 = r11.iterator()
            r2 = r4
        L2d:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L67
            java.lang.Object r6 = r11.next()
            int[] r6 = (int[]) r6
            r7 = r6
            r6 = r2
            r2 = r4
        L3c:
            int r8 = r7.length
            if (r2 >= r8) goto L65
            int r8 = r3.a(r6)
            r9 = -1
            if (r8 == r9) goto L60
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r6)
            r10.f86132g = r0
            r10.b = r11
            r10.f86128c = r7
            r10.f86129d = r6
            r10.f86130e = r2
            r10.f86131f = r5
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = r0.a(r8, r10)
            if (r8 != r1) goto L5e
            return r1
        L5e:
            r8 = r11
        L5f:
            r11 = r8
        L60:
            int r2 = r2 + 6
            int r6 = r6 + 6
            goto L3c
        L65:
            r2 = r6
            goto L2d
        L67:
            kotlin.Unit r10 = kotlin.Unit.f87273a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HeadersData$headersStarts$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
