package io.ktor.http.cio;

import io.ktor.utils.io.m;
import io.ktor.utils.io.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", f = "Multipart.kt", l = {231, 234, 237, 238, 241, 248, 252, 259, 271, 272, 279, 279, 282, 284}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/n;", "Lin/swiggy/android/menu/header/s;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/n;)V"}, k = 3, mv = {2, 3, 0})
final class MultipartKt$parseMultipart$1 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f86139a;
    public kotlinx.io.bytestring.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f86140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f86141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f86142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f86143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f86144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f86145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f86147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m f86148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ kotlinx.io.bytestring.a f86149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Long f86150m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartKt$parseMultipart$1(m mVar, kotlinx.io.bytestring.a aVar, Long l2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f86148k = mVar;
        this.f86149l = aVar;
        this.f86150m = l2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MultipartKt$parseMultipart$1 multipartKt$parseMultipart$1 = new MultipartKt$parseMultipart$1(this.f86148k, this.f86149l, this.f86150m, dVar);
        multipartKt$parseMultipart$1.f86147j = obj;
        return multipartKt$parseMultipart$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultipartKt$parseMultipart$1) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0157 A[PHI: r0 r1 r2 r3 r5
  0x0157: PHI (r0v20 kotlinx.coroutines.channels.n) = 
  (r0v1 kotlinx.coroutines.channels.n)
  (r0v1 kotlinx.coroutines.channels.n)
  (r0v1 kotlinx.coroutines.channels.n)
  (r0v17 kotlinx.coroutines.channels.n)
  (r0v22 kotlinx.coroutines.channels.n)
 binds: [B:38:0x0138, B:40:0x0153, B:27:0x00cf, B:56:0x01ad, B:81:0x024c] A[DONT_GENERATE, DONT_INLINE]
  0x0157: PHI (r1v26 kotlinx.io.bytestring.a) = 
  (r1v6 kotlinx.io.bytestring.a)
  (r1v6 kotlinx.io.bytestring.a)
  (r1v8 kotlinx.io.bytestring.a)
  (r1v22 kotlinx.io.bytestring.a)
  (r1v27 kotlinx.io.bytestring.a)
 binds: [B:38:0x0138, B:40:0x0153, B:27:0x00cf, B:56:0x01ad, B:81:0x024c] A[DONT_GENERATE, DONT_INLINE]
  0x0157: PHI (r2v10 kotlinx.io.bytestring.a) = 
  (r2v0 kotlinx.io.bytestring.a)
  (r2v0 kotlinx.io.bytestring.a)
  (r2v0 kotlinx.io.bytestring.a)
  (r2v7 kotlinx.io.bytestring.a)
  (r2v12 kotlinx.io.bytestring.a)
 binds: [B:38:0x0138, B:40:0x0153, B:27:0x00cf, B:56:0x01ad, B:81:0x024c] A[DONT_GENERATE, DONT_INLINE]
  0x0157: PHI (r3v24 long) = (r3v2 long), (r3v2 long), (r3v4 long), (r3v21 long), (r3v26 long) binds: [B:38:0x0138, B:40:0x0153, B:27:0x00cf, B:56:0x01ad, B:81:0x024c] A[DONT_GENERATE, DONT_INLINE]
  0x0157: PHI (r5v26 io.ktor.utils.io.t) = 
  (r5v1 io.ktor.utils.io.t)
  (r5v1 io.ktor.utils.io.t)
  (r5v3 io.ktor.utils.io.t)
  (r5v22 io.ktor.utils.io.t)
  (r5v27 io.ktor.utils.io.t)
 binds: [B:38:0x0138, B:40:0x0153, B:27:0x00cf, B:56:0x01ad, B:81:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x015d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0177 A[PHI: r0 r1 r2 r3 r5 r12
  0x0177: PHI (r0v19 kotlinx.coroutines.channels.n) = (r0v1 kotlinx.coroutines.channels.n), (r0v20 kotlinx.coroutines.channels.n) binds: [B:26:0x00c2, B:45:0x0173] A[DONT_GENERATE, DONT_INLINE]
  0x0177: PHI (r1v25 kotlinx.io.bytestring.a) = (r1v9 kotlinx.io.bytestring.a), (r1v26 kotlinx.io.bytestring.a) binds: [B:26:0x00c2, B:45:0x0173] A[DONT_GENERATE, DONT_INLINE]
  0x0177: PHI (r2v9 kotlinx.io.bytestring.a) = (r2v0 kotlinx.io.bytestring.a), (r2v10 kotlinx.io.bytestring.a) binds: [B:26:0x00c2, B:45:0x0173] A[DONT_GENERATE, DONT_INLINE]
  0x0177: PHI (r3v23 long) = (r3v5 long), (r3v24 long) binds: [B:26:0x00c2, B:45:0x0173] A[DONT_GENERATE, DONT_INLINE]
  0x0177: PHI (r5v25 io.ktor.utils.io.t) = (r5v4 io.ktor.utils.io.t), (r5v26 io.ktor.utils.io.t) binds: [B:26:0x00c2, B:45:0x0173] A[DONT_GENERATE, DONT_INLINE]
  0x0177: PHI (r12v36 java.lang.Object) = (r12v15 java.lang.Object), (r12v43 java.lang.Object) binds: [B:26:0x00c2, B:45:0x0173] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x017f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0194 A[PHI: r0 r1 r2 r3 r5
  0x0194: PHI (r0v18 kotlinx.coroutines.channels.n) = (r0v1 kotlinx.coroutines.channels.n), (r0v19 kotlinx.coroutines.channels.n) binds: [B:25:0x00b7, B:50:0x0190] A[DONT_GENERATE, DONT_INLINE]
  0x0194: PHI (r1v24 kotlinx.io.bytestring.a) = (r1v10 kotlinx.io.bytestring.a), (r1v25 kotlinx.io.bytestring.a) binds: [B:25:0x00b7, B:50:0x0190] A[DONT_GENERATE, DONT_INLINE]
  0x0194: PHI (r2v8 kotlinx.io.bytestring.a) = (r2v0 kotlinx.io.bytestring.a), (r2v9 kotlinx.io.bytestring.a) binds: [B:25:0x00b7, B:50:0x0190] A[DONT_GENERATE, DONT_INLINE]
  0x0194: PHI (r3v22 long) = (r3v6 long), (r3v23 long) binds: [B:25:0x00b7, B:50:0x0190] A[DONT_GENERATE, DONT_INLINE]
  0x0194: PHI (r5v24 io.ktor.utils.io.t) = (r5v5 io.ktor.utils.io.t), (r5v25 io.ktor.utils.io.t) binds: [B:25:0x00b7, B:50:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a7 A[PHI: r0 r1 r2 r3 r5 r12
  0x01a7: PHI (r0v17 kotlinx.coroutines.channels.n) = (r0v1 kotlinx.coroutines.channels.n), (r0v18 kotlinx.coroutines.channels.n) binds: [B:24:0x00aa, B:53:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r1v22 kotlinx.io.bytestring.a) = (r1v11 kotlinx.io.bytestring.a), (r1v24 kotlinx.io.bytestring.a) binds: [B:24:0x00aa, B:53:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r2v7 kotlinx.io.bytestring.a) = (r2v0 kotlinx.io.bytestring.a), (r2v8 kotlinx.io.bytestring.a) binds: [B:24:0x00aa, B:53:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r3v21 long) = (r3v7 long), (r3v22 long) binds: [B:24:0x00aa, B:53:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r5v22 io.ktor.utils.io.t) = (r5v6 io.ktor.utils.io.t), (r5v24 io.ktor.utils.io.t) binds: [B:24:0x00aa, B:53:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a7: PHI (r12v29 java.lang.Object) = (r12v16 java.lang.Object), (r12v35 java.lang.Object) binds: [B:24:0x00aa, B:53:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01ad -> B:42:0x0157). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0233 -> B:134:0x0235). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt$parseMultipart$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
