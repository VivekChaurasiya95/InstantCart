package io.ktor.utils.io;

import io.ktor.utils.io.charsets.TooLongLineException;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f86399a = new s(null);

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(m mVar, in.swiggy.android.mndutils.m mVar2) {
        mVar.getClass();
        h hVar = (h) mVar2.b;
        p pVar = new p(mVar, 1);
        s sVar = (s) hVar._closedCause;
        Throwable thA = null;
        if (sVar != null) {
            Throwable th = sVar.f86420a;
            if (th != 0) {
                if (th instanceof kotlinx.coroutines.w) {
                    thA = ((kotlinx.coroutines.w) th).a();
                } else {
                    thA = th instanceof CancellationException ? kotlinx.coroutines.f.a(((CancellationException) th).getMessage(), sVar.f86420a) : new ClosedByteChannelException(th);
                }
            }
            pVar.invoke(thA);
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f86387h;
        while (!atomicReferenceFieldUpdater.compareAndSet(hVar, null, pVar)) {
            if (atomicReferenceFieldUpdater.get(hVar) != null) {
                defpackage.e.f("Only one invokeOnClose handler is supported per channel");
                return;
            }
        }
        s sVar2 = (s) hVar._closedCause;
        if (sVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = h.f86387h;
            while (!atomicReferenceFieldUpdater2.compareAndSet(hVar, pVar, null)) {
                if (atomicReferenceFieldUpdater2.get(hVar) != pVar) {
                    return;
                }
            }
            Throwable th2 = sVar2.f86420a;
            if (th2 != 0) {
                if (th2 instanceof kotlinx.coroutines.w) {
                    thA = ((kotlinx.coroutines.w) th2).a();
                } else {
                    thA = th2 instanceof CancellationException ? kotlinx.coroutines.f.a(((CancellationException) th2).getMessage(), sVar2.f86420a) : new ClosedByteChannelException(th2);
                }
            }
            pVar.invoke(thA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r1.g(r7, r13) == r2) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r0 == r2) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.o] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.o] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.o] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cb -> B:20:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(m mVar, o oVar, long j2, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperationsKt$copyTo$2 byteReadChannelOperationsKt$copyTo$2;
        m mVar2;
        long j3;
        long j4;
        ByteReadChannelOperationsKt$copyTo$2 byteReadChannelOperationsKt$copyTo$3;
        m mVar3;
        long j5;
        long j6;
        ?? r3;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$copyTo$2) {
            byteReadChannelOperationsKt$copyTo$2 = (ByteReadChannelOperationsKt$copyTo$2) continuationImpl;
            int i2 = byteReadChannelOperationsKt$copyTo$2.f86327g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$copyTo$2.f86327g = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$copyTo$2 = new ByteReadChannelOperationsKt$copyTo$2(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$copyTo$2 = new ByteReadChannelOperationsKt$copyTo$2(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$copyTo$2.f86326f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r4 = byteReadChannelOperationsKt$copyTo$2.f86327g;
        int i3 = 1;
        try {
            if (r4 == 0) {
                kotlin.l.b(obj);
                r4 = oVar;
                j4 = j2;
                j3 = j4;
                byteReadChannelOperationsKt$copyTo$3 = byteReadChannelOperationsKt$copyTo$2;
                mVar3 = mVar;
                if (mVar3.h()) {
                    byteReadChannelOperationsKt$copyTo$3.f86322a = null;
                    byteReadChannelOperationsKt$copyTo$3.b = null;
                    byteReadChannelOperationsKt$copyTo$3.f86324d = j3;
                    byteReadChannelOperationsKt$copyTo$3.f86325e = j4;
                    byteReadChannelOperationsKt$copyTo$3.f86327g = 3;
                    if (r4.a(byteReadChannelOperationsKt$copyTo$3) != coroutineSingletons) {
                        j5 = j4;
                        j6 = j3;
                    }
                } else {
                    byteReadChannelOperationsKt$copyTo$3.f86322a = null;
                    byteReadChannelOperationsKt$copyTo$3.b = null;
                    byteReadChannelOperationsKt$copyTo$3.f86324d = j3;
                    byteReadChannelOperationsKt$copyTo$3.f86325e = j4;
                    byteReadChannelOperationsKt$copyTo$3.f86327g = 3;
                    if (r4.a(byteReadChannelOperationsKt$copyTo$3) != coroutineSingletons) {
                        j5 = j4;
                        j6 = j3;
                    }
                }
                return coroutineSingletons;
            }
            if (r4 == 1) {
                j4 = byteReadChannelOperationsKt$copyTo$2.f86325e;
                j3 = byteReadChannelOperationsKt$copyTo$2.f86324d;
                o oVar2 = byteReadChannelOperationsKt$copyTo$2.b;
                mVar2 = byteReadChannelOperationsKt$copyTo$2.f86322a;
                kotlin.l.b(obj);
                r4 = oVar2;
                long jMin = Math.min(j4, in.swiggy.android.swiggylynx.utils.f.s(mVar2.f()));
                mVar2.f().e(r4.e(), jMin);
                j4 -= jMin;
                byteReadChannelOperationsKt$copyTo$2.f86322a = mVar2;
                byteReadChannelOperationsKt$copyTo$2.b = r4;
                byteReadChannelOperationsKt$copyTo$2.f86324d = j3;
                byteReadChannelOperationsKt$copyTo$2.f86325e = j4;
                byteReadChannelOperationsKt$copyTo$2.f86327g = 2;
                Object objA = r4.a(byteReadChannelOperationsKt$copyTo$2);
                r3 = r4;
            } else if (r4 == 2) {
                j4 = byteReadChannelOperationsKt$copyTo$2.f86325e;
                j3 = byteReadChannelOperationsKt$copyTo$2.f86324d;
                o oVar3 = byteReadChannelOperationsKt$copyTo$2.b;
                mVar2 = byteReadChannelOperationsKt$copyTo$2.f86322a;
                kotlin.l.b(obj);
                r3 = oVar3;
                try {
                    m mVar4 = mVar2;
                    byteReadChannelOperationsKt$copyTo$3 = byteReadChannelOperationsKt$copyTo$2;
                    mVar3 = mVar4;
                    i3 = 1;
                    r4 = r3;
                    if (mVar3.h() || j4 <= 0) {
                        byteReadChannelOperationsKt$copyTo$3.f86322a = null;
                        byteReadChannelOperationsKt$copyTo$3.b = null;
                        byteReadChannelOperationsKt$copyTo$3.f86324d = j3;
                        byteReadChannelOperationsKt$copyTo$3.f86325e = j4;
                        byteReadChannelOperationsKt$copyTo$3.f86327g = 3;
                        if (r4.a(byteReadChannelOperationsKt$copyTo$3) != coroutineSingletons) {
                            j5 = j4;
                            j6 = j3;
                        }
                    } else {
                        if (mVar3.f().g()) {
                            byteReadChannelOperationsKt$copyTo$3.f86322a = mVar3;
                            byteReadChannelOperationsKt$copyTo$3.b = r4;
                            byteReadChannelOperationsKt$copyTo$3.f86324d = j3;
                            byteReadChannelOperationsKt$copyTo$3.f86325e = j4;
                            byteReadChannelOperationsKt$copyTo$3.f86327g = i3;
                        }
                        ByteReadChannelOperationsKt$copyTo$2 byteReadChannelOperationsKt$copyTo$4 = byteReadChannelOperationsKt$copyTo$3;
                        mVar2 = mVar3;
                        byteReadChannelOperationsKt$copyTo$2 = byteReadChannelOperationsKt$copyTo$4;
                        r4 = r4;
                        long jMin2 = Math.min(j4, in.swiggy.android.swiggylynx.utils.f.s(mVar2.f()));
                        mVar2.f().e(r4.e(), jMin2);
                        j4 -= jMin2;
                        byteReadChannelOperationsKt$copyTo$2.f86322a = mVar2;
                        byteReadChannelOperationsKt$copyTo$2.b = r4;
                        byteReadChannelOperationsKt$copyTo$2.f86324d = j3;
                        byteReadChannelOperationsKt$copyTo$2.f86325e = j4;
                        byteReadChannelOperationsKt$copyTo$2.f86327g = 2;
                        Object objA2 = r4.a(byteReadChannelOperationsKt$copyTo$2);
                        r3 = r4;
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    th = th;
                    ByteReadChannelOperationsKt$copyTo$2 byteReadChannelOperationsKt$copyTo$5 = byteReadChannelOperationsKt$copyTo$3;
                    mVar2 = mVar3;
                    byteReadChannelOperationsKt$copyTo$2 = byteReadChannelOperationsKt$copyTo$5;
                    try {
                        mVar2.b(th);
                        r.a(r4, th);
                        throw th;
                    } catch (Throwable th2) {
                        byteReadChannelOperationsKt$copyTo$2.f86322a = null;
                        byteReadChannelOperationsKt$copyTo$2.b = null;
                        byteReadChannelOperationsKt$copyTo$2.f86323c = th2;
                        byteReadChannelOperationsKt$copyTo$2.f86324d = j3;
                        byteReadChannelOperationsKt$copyTo$2.f86325e = j4;
                        byteReadChannelOperationsKt$copyTo$2.f86327g = 4;
                        if (r4.a(byteReadChannelOperationsKt$copyTo$2) != coroutineSingletons) {
                            throw th2;
                        }
                    }
                }
            } else {
                if (r4 != 3) {
                    if (r4 != 4) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th3 = byteReadChannelOperationsKt$copyTo$2.f86323c;
                    kotlin.l.b(obj);
                    throw th3;
                }
                j5 = byteReadChannelOperationsKt$copyTo$2.f86325e;
                j6 = byteReadChannelOperationsKt$copyTo$2.f86324d;
                kotlin.l.b(obj);
            }
            return new Long(j6 - j5);
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004e -> B:26:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:25:0x0062). Please report as a decompilation issue!!! */
    public static final Object c(m mVar, long j2, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$discard$1 byteReadChannelOperationsKt$discard$1;
        long j3;
        m mVar2;
        long j4;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$discard$1) {
            byteReadChannelOperationsKt$discard$1 = (ByteReadChannelOperationsKt$discard$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$discard$1.f86331e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$discard$1.f86331e = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$discard$1 = new ByteReadChannelOperationsKt$discard$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$discard$1 = new ByteReadChannelOperationsKt$discard$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$discard$1.f86330d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperationsKt$discard$1.f86331e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            j3 = j2;
            if (j2 > 0 || mVar.h()) {
                return new Long(j3 - j2);
            }
            kotlinx.io.b bVarF = mVar.f();
            bVarF.getClass();
            if (((int) bVarF.f88432c) == 0) {
                byteReadChannelOperationsKt$discard$1.f86328a = mVar;
                byteReadChannelOperationsKt$discard$1.b = j3;
                byteReadChannelOperationsKt$discard$1.f86329c = j2;
                byteReadChannelOperationsKt$discard$1.f86331e = 1;
                if (mVar.g(1, byteReadChannelOperationsKt$discard$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mVar2 = mVar;
                j4 = j2;
            }
            long jMin = Math.min(j2, in.swiggy.android.swiggylynx.utils.f.s(mVar.f()));
            in.swiggy.android.swiggylynx.utils.f.l(mVar.f(), jMin);
            j2 -= jMin;
            if (j2 > 0) {
            }
            return new Long(j3 - j2);
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j4 = byteReadChannelOperationsKt$discard$1.f86329c;
        j3 = byteReadChannelOperationsKt$discard$1.b;
        mVar2 = byteReadChannelOperationsKt$discard$1.f86328a;
        kotlin.l.b(obj);
        long j5 = j4;
        mVar = mVar2;
        j2 = j5;
        long jMin2 = Math.min(j2, in.swiggy.android.swiggylynx.utils.f.s(mVar.f()));
        in.swiggy.android.swiggylynx.utils.f.l(mVar.f(), jMin2);
        j2 -= jMin2;
        if (j2 > 0) {
        }
        return new Long(j3 - j2);
    }

    public static final Object d(o oVar, ContinuationImpl continuationImpl) throws Throwable {
        oVar.getClass();
        Throwable thC = oVar.c();
        if (thC != null) {
            throw thC;
        }
        if (!oVar.i()) {
            kotlinx.io.b bVarE = oVar.e();
            bVarE.getClass();
            bVarE.c();
            if (((int) bVarE.f88432c) < 1048576) {
                return Unit.f87273a;
            }
        }
        Object objA = oVar.a(continuationImpl);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:112:0x031e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0325  */
    /* JADX WARN: Code duplicated, block: B:116:0x0334  */
    /* JADX WARN: Code duplicated, block: B:119:0x0347  */
    /* JADX WARN: Code duplicated, block: B:121:0x0354  */
    /* JADX WARN: Code duplicated, block: B:123:0x0358  */
    /* JADX WARN: Code duplicated, block: B:128:0x0378  */
    /* JADX WARN: Code duplicated, block: B:132:0x038c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0394  */
    /* JADX WARN: Code duplicated, block: B:136:0x039a  */
    /* JADX WARN: Code duplicated, block: B:138:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:140:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0131  */
    /* JADX WARN: Code duplicated, block: B:73:0x0231  */
    /* JADX WARN: Code duplicated, block: B:75:0x0239  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02d3  */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02b3, code lost:
    
        r10 = r3;
        r3 = r2;
        r2 = r10;
        r13 = r4;
     */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v26, types: [io.ktor.utils.io.m, java.lang.Appendable, kotlinx.io.k] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02a0 -> B:20:0x0084). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(m mVar, io.ktor.http.cio.internals.c cVar, long j2, boolean z, boolean z2, ContinuationImpl continuationImpl) throws IOException {
        ByteReadChannelOperationsKt$internalReadLineTo$1 byteReadChannelOperationsKt$internalReadLineTo$1;
        String str;
        kotlinx.io.k kVarF;
        Appendable appendable;
        long j3;
        boolean z3;
        boolean z4;
        boolean z5;
        Ref$LongRef ref$LongRef;
        ByteReadChannelOperationsKt$internalReadLineTo$1 byteReadChannelOperationsKt$internalReadLineTo$2;
        m mVar2;
        Appendable appendable2;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        boolean z6;
        m mVar3;
        CoroutineSingletons coroutineSingletons;
        long j10;
        long j11;
        Object obj;
        boolean z7;
        long j12;
        long j13;
        long j14;
        m mVar4;
        kotlinx.io.k kVar;
        long j15;
        m mVar5;
        boolean z8;
        Appendable appendable3;
        long jMin;
        long jB;
        kotlinx.io.k kVar2;
        boolean z9;
        long j16;
        String str2;
        ?? r1;
        boolean z10;
        boolean z11;
        Ref$LongRef ref$LongRef2;
        byte bA;
        m mVar6 = mVar;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$internalReadLineTo$1) {
            byteReadChannelOperationsKt$internalReadLineTo$1 = (ByteReadChannelOperationsKt$internalReadLineTo$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$internalReadLineTo$1.f86343m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$internalReadLineTo$1.f86343m = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$internalReadLineTo$1 = new ByteReadChannelOperationsKt$internalReadLineTo$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$internalReadLineTo$1 = new ByteReadChannelOperationsKt$internalReadLineTo$1(continuationImpl);
        }
        Object objG = byteReadChannelOperationsKt$internalReadLineTo$1.f86342l;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperationsKt$internalReadLineTo$1.f86343m;
        String str3 = " characters";
        long j17 = 1;
        if (i3 != 0) {
            if (i3 == 1) {
                str = "Unexpected end of stream after reading ";
                boolean z12 = byteReadChannelOperationsKt$internalReadLineTo$1.f86341k;
                boolean z13 = byteReadChannelOperationsKt$internalReadLineTo$1.f86340j;
                j3 = byteReadChannelOperationsKt$internalReadLineTo$1.f86335e;
                kVarF = byteReadChannelOperationsKt$internalReadLineTo$1.f86333c;
                Appendable appendable4 = byteReadChannelOperationsKt$internalReadLineTo$1.b;
                m mVar7 = byteReadChannelOperationsKt$internalReadLineTo$1.f86332a;
                kotlin.l.b(objG);
                z4 = z12;
                mVar6 = mVar7;
                z3 = z13;
                appendable = appendable4;
            } else {
                if (i3 == 2) {
                    long j18 = byteReadChannelOperationsKt$internalReadLineTo$1.f86339i;
                    long j19 = byteReadChannelOperationsKt$internalReadLineTo$1.f86338h;
                    long j20 = byteReadChannelOperationsKt$internalReadLineTo$1.f86337g;
                    long j21 = byteReadChannelOperationsKt$internalReadLineTo$1.f86336f;
                    boolean z14 = byteReadChannelOperationsKt$internalReadLineTo$1.f86341k;
                    z7 = byteReadChannelOperationsKt$internalReadLineTo$1.f86340j;
                    obj = objG;
                    long j22 = byteReadChannelOperationsKt$internalReadLineTo$1.f86335e;
                    ref$LongRef = byteReadChannelOperationsKt$internalReadLineTo$1.f86334d;
                    kotlinx.io.k kVar3 = byteReadChannelOperationsKt$internalReadLineTo$1.f86333c;
                    Appendable appendable5 = byteReadChannelOperationsKt$internalReadLineTo$1.b;
                    m mVar8 = byteReadChannelOperationsKt$internalReadLineTo$1.f86332a;
                    kotlin.l.b(obj);
                    j11 = j19;
                    str = "Unexpected end of stream after reading ";
                    j10 = j20;
                    z4 = z14;
                    j12 = j21;
                    j13 = j18;
                    appendable2 = appendable5;
                    byteReadChannelOperationsKt$internalReadLineTo$2 = byteReadChannelOperationsKt$internalReadLineTo$1;
                    coroutineSingletons = coroutineSingletons2;
                    j14 = j22;
                    mVar4 = mVar8;
                    kVar = kVar3;
                    if (((Boolean) obj).booleanValue()) {
                        return new Long(ref$LongRef.f87428a);
                    }
                    j5 = j14;
                    g(kVar, appendable2, ref$LongRef, 1L);
                    kVarF = kVar;
                    mVar3 = mVar4;
                    z6 = z7;
                    j8 = j12;
                    j9 = j10;
                    j6 = j11;
                    j7 = j13;
                    j4 = j5;
                    if (ref$LongRef.f87428a < j4) {
                        m mVar9 = mVar3;
                        coroutineSingletons2 = coroutineSingletons;
                        mVar2 = mVar9;
                        z5 = z6;
                    } else {
                        m mVar10 = mVar3;
                        coroutineSingletons2 = coroutineSingletons;
                        mVar2 = mVar10;
                        z5 = z6;
                    }
                    str = str;
                    j17 = 1;
                    if (ref$LongRef.f87428a < j4) {
                    }
                    m mVar11 = mVar2;
                    coroutineSingletons = coroutineSingletons2;
                    str = str;
                    boolean z15 = z5;
                    j15 = j4;
                    mVar5 = mVar11;
                    z8 = z15;
                    kVar2 = kVarF;
                    z9 = z4;
                    if (ref$LongRef.f87428a != 0) {
                    }
                    j16 = ref$LongRef.f87428a;
                    if (j16 > j15) {
                        StringBuilder sb = new StringBuilder("Consumed bytes exceed the limit: ");
                        sb.append(ref$LongRef.f87428a);
                        androidx.work.impl.model.p.g(androidx.compose.ui.unit.a.k(j15, " > ", ". It's an implementation bug, please report it.", sb));
                        return null;
                    }
                    if (j16 != j15) {
                        str2 = str;
                        if (!z9) {
                            return new Long(j16);
                        }
                        com.google.gson.internal.c.v(defpackage.w.h(j16, str2, str3));
                        return null;
                    }
                    if (j15 == Long.MAX_VALUE) {
                        throw new TooLongLineException("Max line length exceeded");
                    }
                    if (in.swiggy.android.swiggylynx.utils.f.s(kVar2) == 0) {
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = mVar5;
                        byteReadChannelOperationsKt$internalReadLineTo$2.b = null;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = kVar2;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j15;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z8;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z9;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 4;
                        l lVar = m.f86411a;
                        objG = mVar5.g(1, byteReadChannelOperationsKt$internalReadLineTo$2);
                        if (objG == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (((Boolean) objG).booleanValue()) {
                            com.google.gson.internal.c.v(defpackage.w.h(ref$LongRef.f87428a, str, str3));
                            return null;
                        }
                        z10 = z8;
                        r1 = 0;
                    } else {
                        r1 = 0;
                        z10 = z8;
                    }
                    z11 = z9;
                    ref$LongRef2 = ref$LongRef;
                    bA = kVar2.c().a(0L);
                    if (bA == 10) {
                        in.swiggy.android.swiggylynx.utils.f.l(kVar2, 1L);
                        return new Long(ref$LongRef2.f87428a);
                    }
                    if (bA == 13) {
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.b = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef2;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j15;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z10;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z11;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 5;
                        objG = f(kVar2, mVar5, z10, byteReadChannelOperationsKt$internalReadLineTo$2);
                        if (objG == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    throw new TooLongLineException(defpackage.w.h(j15, "Line exceeds limit of ", str3));
                }
                if (i3 == 3) {
                    boolean z16 = byteReadChannelOperationsKt$internalReadLineTo$1.f86341k;
                    z6 = byteReadChannelOperationsKt$internalReadLineTo$1.f86340j;
                    long j23 = byteReadChannelOperationsKt$internalReadLineTo$1.f86335e;
                    Ref$LongRef ref$LongRef3 = byteReadChannelOperationsKt$internalReadLineTo$1.f86334d;
                    kVarF = byteReadChannelOperationsKt$internalReadLineTo$1.f86333c;
                    Appendable appendable6 = byteReadChannelOperationsKt$internalReadLineTo$1.b;
                    m mVar12 = byteReadChannelOperationsKt$internalReadLineTo$1.f86332a;
                    kotlin.l.b(objG);
                    Object objG2 = objG;
                    str = "Unexpected end of stream after reading ";
                    ref$LongRef = ref$LongRef3;
                    appendable2 = appendable6;
                    byteReadChannelOperationsKt$internalReadLineTo$2 = byteReadChannelOperationsKt$internalReadLineTo$1;
                    coroutineSingletons = coroutineSingletons2;
                    z4 = z16;
                    j4 = j23;
                    z5 = z6;
                    if (((Boolean) objG2).booleanValue()) {
                        coroutineSingletons2 = coroutineSingletons;
                        mVar2 = mVar12;
                        str = str;
                        j17 = 1;
                        if (ref$LongRef.f87428a < j4 || mVar2.h()) {
                            m mVar13 = mVar2;
                            coroutineSingletons = coroutineSingletons2;
                            str = str;
                            boolean z17 = z5;
                            j15 = j4;
                            mVar5 = mVar13;
                            z8 = z17;
                        } else {
                            j12 = j4 - ref$LongRef.f87428a;
                            boolean z18 = z5;
                            long jB2 = kotlinx.io.l.b(kVarF, (byte) 10, j12, 2);
                            if (z18) {
                                if (jB2 == -1) {
                                    appendable3 = appendable2;
                                    jMin = Math.min(j12, kVarF.c().f88432c - j17);
                                } else {
                                    appendable3 = appendable2;
                                    if (jB2 == 0) {
                                        jMin = 0;
                                        jB = kotlinx.io.l.b(kVarF, (byte) 13, jMin, 2);
                                    } else {
                                        jMin = jB2 - j17;
                                    }
                                }
                                jB = kotlinx.io.l.b(kVarF, (byte) 13, jMin, 2);
                            } else {
                                appendable3 = appendable2;
                                str = str;
                                jB = -1;
                            }
                            if (jB >= 0) {
                                g(kVarF, appendable3, ref$LongRef, jB);
                                in.swiggy.android.swiggylynx.utils.f.l(kVarF, j17);
                                return new Long(ref$LongRef.f87428a);
                            }
                            long j24 = j17;
                            Appendable appendable7 = appendable3;
                            if (jB2 == 0) {
                                in.swiggy.android.swiggylynx.utils.f.l(kVarF, j24);
                                return new Long(ref$LongRef.f87428a);
                            }
                            if (jB2 > 0) {
                                long j25 = kVarF.c().a(jB2 - j24) == 13 ? j24 : 0L;
                                g(kVarF, appendable7, ref$LongRef, jB2 - j25);
                                in.swiggy.android.swiggylynx.utils.f.l(kVarF, j25 + j24);
                                return new Long(ref$LongRef.f87428a);
                            }
                            long j26 = jB;
                            long jMin2 = Math.min(j12, kVarF.c().f88432c);
                            long j27 = jMin2 - j24;
                            CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
                            if (kVarF.c().a(j27) == 13) {
                                g(kVarF, appendable7, ref$LongRef, j27);
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = mVar2;
                                byteReadChannelOperationsKt$internalReadLineTo$2.b = appendable7;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = kVarF;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j4;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z18;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z4;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86336f = j12;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86337g = jB2;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86338h = j26;
                                long j28 = j4;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86339i = jMin2;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 2;
                                Object objF = f(kVarF, mVar2, z18, byteReadChannelOperationsKt$internalReadLineTo$2);
                                m mVar14 = mVar2;
                                coroutineSingletons = coroutineSingletons3;
                                if (objF == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                j11 = j26;
                                j10 = jB2;
                                j13 = jMin2;
                                z7 = z18;
                                obj = objF;
                                kVar = kVarF;
                                mVar4 = mVar14;
                                appendable2 = appendable7;
                                j14 = j28;
                                if (((Boolean) obj).booleanValue()) {
                                    return new Long(ref$LongRef.f87428a);
                                }
                                j5 = j14;
                                g(kVar, appendable2, ref$LongRef, 1L);
                                kVarF = kVar;
                                mVar3 = mVar4;
                                z6 = z7;
                                j8 = j12;
                                j9 = j10;
                                j6 = j11;
                                j7 = j13;
                            } else {
                                j5 = j4;
                                m mVar15 = mVar2;
                                coroutineSingletons = coroutineSingletons3;
                                g(kVarF, appendable7, ref$LongRef, jMin2);
                                j8 = j12;
                                j9 = jB2;
                                j7 = jMin2;
                                appendable2 = appendable7;
                                j6 = j26;
                                z6 = z18;
                                mVar3 = mVar15;
                            }
                            j4 = j5;
                            if (ref$LongRef.f87428a < j4 || in.swiggy.android.swiggylynx.utils.f.s(kVarF) != 0) {
                                m mVar16 = mVar3;
                                coroutineSingletons2 = coroutineSingletons;
                                mVar2 = mVar16;
                                z5 = z6;
                            } else {
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = mVar3;
                                byteReadChannelOperationsKt$internalReadLineTo$2.b = appendable2;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = kVarF;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j4;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z6;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z4;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86336f = j8;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86337g = j9;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86338h = j6;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86339i = j7;
                                byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 3;
                                l lVar2 = m.f86411a;
                                objG2 = mVar3.g(1, byteReadChannelOperationsKt$internalReadLineTo$2);
                                if (objG2 == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                mVar12 = mVar3;
                                z5 = z6;
                                if (((Boolean) objG2).booleanValue()) {
                                    j15 = j4;
                                    z8 = z5;
                                    mVar5 = mVar12;
                                } else {
                                    coroutineSingletons2 = coroutineSingletons;
                                    mVar2 = mVar12;
                                }
                            }
                            str = str;
                            j17 = 1;
                            if (ref$LongRef.f87428a < j4) {
                            }
                            m mVar17 = mVar2;
                            coroutineSingletons = coroutineSingletons2;
                            str = str;
                            boolean z19 = z5;
                            j15 = j4;
                            mVar5 = mVar17;
                            z8 = z19;
                        }
                    } else {
                        j15 = j4;
                        z8 = z5;
                        mVar5 = mVar12;
                    }
                    kVar2 = kVarF;
                    z9 = z4;
                    if (ref$LongRef.f87428a != 0 && mVar5.h()) {
                        return new Long(-1L);
                    }
                    j16 = ref$LongRef.f87428a;
                    if (j16 > j15) {
                        StringBuilder sb2 = new StringBuilder("Consumed bytes exceed the limit: ");
                        sb2.append(ref$LongRef.f87428a);
                        androidx.work.impl.model.p.g(androidx.compose.ui.unit.a.k(j15, " > ", ". It's an implementation bug, please report it.", sb2));
                        return null;
                    }
                    if (j16 != j15) {
                        str2 = str;
                        if (!z9) {
                            return new Long(j16);
                        }
                        com.google.gson.internal.c.v(defpackage.w.h(j16, str2, str3));
                        return null;
                    }
                    if (j15 == Long.MAX_VALUE) {
                        throw new TooLongLineException("Max line length exceeded");
                    }
                    if (in.swiggy.android.swiggylynx.utils.f.s(kVar2) == 0) {
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = mVar5;
                        byteReadChannelOperationsKt$internalReadLineTo$2.b = null;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = kVar2;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j15;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z8;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z9;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 4;
                        l lVar3 = m.f86411a;
                        objG = mVar5.g(1, byteReadChannelOperationsKt$internalReadLineTo$2);
                        if (objG == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (((Boolean) objG).booleanValue()) {
                            com.google.gson.internal.c.v(defpackage.w.h(ref$LongRef.f87428a, str, str3));
                            return null;
                        }
                        z10 = z8;
                        r1 = 0;
                    } else {
                        r1 = 0;
                        z10 = z8;
                    }
                    z11 = z9;
                    ref$LongRef2 = ref$LongRef;
                    bA = kVar2.c().a(0L);
                    if (bA == 10) {
                        in.swiggy.android.swiggylynx.utils.f.l(kVar2, 1L);
                        return new Long(ref$LongRef2.f87428a);
                    }
                    if (bA == 13) {
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.b = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef2;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j15;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z10;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z11;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 5;
                        objG = f(kVar2, mVar5, z10, byteReadChannelOperationsKt$internalReadLineTo$2);
                        if (objG == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    throw new TooLongLineException(defpackage.w.h(j15, "Line exceeds limit of ", str3));
                }
                if (i3 == 4) {
                    z9 = byteReadChannelOperationsKt$internalReadLineTo$1.f86341k;
                    z8 = byteReadChannelOperationsKt$internalReadLineTo$1.f86340j;
                    j15 = byteReadChannelOperationsKt$internalReadLineTo$1.f86335e;
                    Ref$LongRef ref$LongRef4 = byteReadChannelOperationsKt$internalReadLineTo$1.f86334d;
                    kVar2 = byteReadChannelOperationsKt$internalReadLineTo$1.f86333c;
                    mVar5 = byteReadChannelOperationsKt$internalReadLineTo$1.f86332a;
                    kotlin.l.b(objG);
                    str = "Unexpected end of stream after reading ";
                    ref$LongRef = ref$LongRef4;
                    byteReadChannelOperationsKt$internalReadLineTo$2 = byteReadChannelOperationsKt$internalReadLineTo$1;
                    coroutineSingletons = coroutineSingletons2;
                    if (((Boolean) objG).booleanValue()) {
                        com.google.gson.internal.c.v(defpackage.w.h(ref$LongRef.f87428a, str, str3));
                        return null;
                    }
                    z10 = z8;
                    r1 = 0;
                    z11 = z9;
                    ref$LongRef2 = ref$LongRef;
                    bA = kVar2.c().a(0L);
                    if (bA == 10) {
                        in.swiggy.android.swiggylynx.utils.f.l(kVar2, 1L);
                        return new Long(ref$LongRef2.f87428a);
                    }
                    if (bA == 13) {
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.b = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = r1;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef2;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j15;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z10;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z11;
                        byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 5;
                        objG = f(kVar2, mVar5, z10, byteReadChannelOperationsKt$internalReadLineTo$2);
                        if (objG == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    throw new TooLongLineException(defpackage.w.h(j15, "Line exceeds limit of ", str3));
                }
                if (i3 != 5) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j29 = byteReadChannelOperationsKt$internalReadLineTo$1.f86335e;
                ref$LongRef2 = byteReadChannelOperationsKt$internalReadLineTo$1.f86334d;
                kotlin.l.b(objG);
                j15 = j29;
                str3 = str3;
            }
            if (((Boolean) objG).booleanValue()) {
                return new Long(ref$LongRef2.f87428a);
            }
            throw new TooLongLineException(defpackage.w.h(j15, "Line exceeds limit of ", str3));
        }
        str = "Unexpected end of stream after reading ";
        kotlin.l.b(objG);
        kVarF = mVar6.f();
        if (kVarF.g()) {
            byteReadChannelOperationsKt$internalReadLineTo$1.f86332a = mVar6;
            appendable = cVar;
            byteReadChannelOperationsKt$internalReadLineTo$1.b = appendable;
            byteReadChannelOperationsKt$internalReadLineTo$1.f86333c = kVarF;
            j3 = j2;
            byteReadChannelOperationsKt$internalReadLineTo$1.f86335e = j3;
            z3 = z;
            byteReadChannelOperationsKt$internalReadLineTo$1.f86340j = z3;
            z4 = z2;
            byteReadChannelOperationsKt$internalReadLineTo$1.f86341k = z4;
            byteReadChannelOperationsKt$internalReadLineTo$1.f86343m = 1;
            if (mVar6.g(1, byteReadChannelOperationsKt$internalReadLineTo$1) == coroutineSingletons2) {
                return coroutineSingletons2;
            }
        } else {
            appendable = cVar;
            j3 = j2;
            z3 = z;
            z4 = z2;
        }
        if (mVar6.h()) {
            return new Long(-1L);
        }
        z5 = z3;
        ref$LongRef = new Ref$LongRef();
        byteReadChannelOperationsKt$internalReadLineTo$2 = byteReadChannelOperationsKt$internalReadLineTo$1;
        mVar2 = mVar6;
        appendable2 = appendable;
        j4 = j3;
        if (ref$LongRef.f87428a < j4) {
        }
        m mVar18 = mVar2;
        coroutineSingletons = coroutineSingletons2;
        str = str;
        boolean z110 = z5;
        j15 = j4;
        mVar5 = mVar18;
        z8 = z110;
        kVar2 = kVarF;
        z9 = z4;
        if (ref$LongRef.f87428a != 0) {
        }
        j16 = ref$LongRef.f87428a;
        if (j16 > j15) {
            StringBuilder sb3 = new StringBuilder("Consumed bytes exceed the limit: ");
            sb3.append(ref$LongRef.f87428a);
            androidx.work.impl.model.p.g(androidx.compose.ui.unit.a.k(j15, " > ", ". It's an implementation bug, please report it.", sb3));
            return null;
        }
        if (j16 != j15) {
            str2 = str;
            if (!z9) {
                return new Long(j16);
            }
            com.google.gson.internal.c.v(defpackage.w.h(j16, str2, str3));
            return null;
        }
        if (j15 == Long.MAX_VALUE) {
            throw new TooLongLineException("Max line length exceeded");
        }
        if (in.swiggy.android.swiggylynx.utils.f.s(kVar2) == 0) {
            byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = mVar5;
            byteReadChannelOperationsKt$internalReadLineTo$2.b = null;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = kVar2;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j15;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z8;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z9;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 4;
            l lVar4 = m.f86411a;
            objG = mVar5.g(1, byteReadChannelOperationsKt$internalReadLineTo$2);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (((Boolean) objG).booleanValue()) {
                com.google.gson.internal.c.v(defpackage.w.h(ref$LongRef.f87428a, str, str3));
                return null;
            }
            z10 = z8;
            r1 = 0;
        } else {
            r1 = 0;
            z10 = z8;
        }
        z11 = z9;
        ref$LongRef2 = ref$LongRef;
        bA = kVar2.c().a(0L);
        if (bA == 10) {
            in.swiggy.android.swiggylynx.utils.f.l(kVar2, 1L);
            return new Long(ref$LongRef2.f87428a);
        }
        if (bA == 13) {
            byteReadChannelOperationsKt$internalReadLineTo$2.f86332a = r1;
            byteReadChannelOperationsKt$internalReadLineTo$2.b = r1;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86333c = r1;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86334d = ref$LongRef2;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86335e = j15;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86340j = z10;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86341k = z11;
            byteReadChannelOperationsKt$internalReadLineTo$2.f86343m = 5;
            objG = f(kVar2, mVar5, z10, byteReadChannelOperationsKt$internalReadLineTo$2);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (((Boolean) objG).booleanValue()) {
                return new Long(ref$LongRef2.f87428a);
            }
        }
        throw new TooLongLineException(defpackage.w.h(j15, "Line exceeds limit of ", str3));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[PHI: r10 r12
  0x0057: PHI (r10v4 kotlinx.io.k) = (r10v0 kotlinx.io.k), (r10v6 kotlinx.io.k) binds: [B:15:0x003f, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x0057: PHI (r12v2 boolean) = (r12v0 boolean), (r12v3 boolean) binds: [B:15:0x003f, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(kotlinx.io.k kVar, m mVar, boolean z, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1) {
            byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = (ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.f86346d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.f86346d = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = new ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1 = new ByteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1(continuationImpl);
        }
        Object objG = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.f86345c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.f86346d;
        if (i3 == 0) {
            kotlin.l.b(objG);
            if (in.swiggy.android.swiggylynx.utils.f.s(kVar) < 2) {
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.f86344a = kVar;
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.b = z;
                byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.f86346d = 1;
                objG = mVar.g(2, byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1);
                if (objG == obj) {
                    return obj;
                }
            } else if (kVar.c().a(1L) == 10) {
                in.swiggy.android.swiggylynx.utils.f.l(kVar, 2L);
                return Boolean.TRUE;
            }
            if (z) {
                return Boolean.FALSE;
            }
            in.swiggy.android.swiggylynx.utils.f.l(kVar, 1L);
            return Boolean.TRUE;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.b;
        kVar = byteReadChannelOperationsKt$internalReadLineTo$discardCrlfOrCr$1.f86344a;
        kotlin.l.b(objG);
        if (((Boolean) objG).booleanValue()) {
            if (kVar.c().a(1L) == 10) {
                in.swiggy.android.swiggylynx.utils.f.l(kVar, 2L);
                return Boolean.TRUE;
            }
        }
        if (z) {
            return Boolean.FALSE;
        }
        in.swiggy.android.swiggylynx.utils.f.l(kVar, 1L);
        return Boolean.TRUE;
    }

    public static final void g(kotlinx.io.k kVar, Appendable appendable, Ref$LongRef ref$LongRef, long j2) throws IOException {
        if (j2 > 0) {
            kVar.getClass();
            kVar.f(j2);
            String strM = androidx.transition.o.m(kVar.c(), j2);
            appendable.append(strM);
            ref$LongRef.f87428a += (long) strM.length();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Comparable h(m mVar, int i2, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$peek$1 byteReadChannelOperationsKt$peek$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$peek$1) {
            byteReadChannelOperationsKt$peek$1 = (ByteReadChannelOperationsKt$peek$1) continuationImpl;
            int i3 = byteReadChannelOperationsKt$peek$1.f86349d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$peek$1.f86349d = i3 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$peek$1 = new ByteReadChannelOperationsKt$peek$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$peek$1 = new ByteReadChannelOperationsKt$peek$1(continuationImpl);
        }
        Object objG = byteReadChannelOperationsKt$peek$1.f86348c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = byteReadChannelOperationsKt$peek$1.f86349d;
        if (i4 == 0) {
            kotlin.l.b(objG);
            if (!mVar.h()) {
                byteReadChannelOperationsKt$peek$1.f86347a = mVar;
                byteReadChannelOperationsKt$peek$1.b = i2;
                byteReadChannelOperationsKt$peek$1.f86349d = 1;
                objG = mVar.g(i2, byteReadChannelOperationsKt$peek$1);
                if (objG == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return null;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = byteReadChannelOperationsKt$peek$1.b;
        mVar = byteReadChannelOperationsKt$peek$1.f86347a;
        kotlin.l.b(objG);
        if (((Boolean) objG).booleanValue()) {
            kotlinx.io.b bVarF = mVar.f();
            bVarF.getClass();
            return new kotlinx.io.bytestring.a(kotlinx.io.l.c(new kotlinx.io.g(new kotlinx.io.e(bVarF)), i2));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(m mVar, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperationsKt$readBuffer$1 byteReadChannelOperationsKt$readBuffer$1;
        kotlinx.io.b bVar;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readBuffer$1) {
            byteReadChannelOperationsKt$readBuffer$1 = (ByteReadChannelOperationsKt$readBuffer$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readBuffer$1.f86352d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readBuffer$1.f86352d = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readBuffer$1 = new ByteReadChannelOperationsKt$readBuffer$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readBuffer$1 = new ByteReadChannelOperationsKt$readBuffer$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readBuffer$1.f86351c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperationsKt$readBuffer$1.f86352d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            bVar = new kotlinx.io.b();
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.io.b bVar2 = byteReadChannelOperationsKt$readBuffer$1.b;
            m mVar2 = byteReadChannelOperationsKt$readBuffer$1.f86350a;
            kotlin.l.b(obj);
            bVar = bVar2;
            mVar = mVar2;
        }
        while (!mVar.h()) {
            bVar.r(mVar.f());
            byteReadChannelOperationsKt$readBuffer$1.f86350a = mVar;
            byteReadChannelOperationsKt$readBuffer$1.b = bVar;
            byteReadChannelOperationsKt$readBuffer$1.f86352d = 1;
            if (mVar.g(1, byteReadChannelOperationsKt$readBuffer$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        Throwable thC = mVar.c();
        if (thC == null) {
            return bVar;
        }
        throw thC;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[PHI: r12 r13 r14
  0x0063: PHI (r12v7 io.ktor.utils.io.m) = (r12v12 io.ktor.utils.io.m), (r12v9 io.ktor.utils.io.m) binds: [B:18:0x004e, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r13v5 kotlinx.io.b) = (r13v4 kotlinx.io.b), (r13v6 kotlinx.io.b) binds: [B:18:0x004e, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r14v6 int) = (r14v5 int), (r14v7 int) binds: [B:18:0x004e, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004e -> B:24:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005f -> B:23:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(io.ktor.utils.io.t r12, int r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            boolean r0 = r14 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            if (r0 == 0) goto L13
            r0 = r14
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1) r0
            int r1 = r0.f86356e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f86356e = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f86355d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f86356e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            int r12 = r0.f86354c
            kotlinx.io.b r13 = r0.b
            io.ktor.utils.io.m r2 = r0.f86353a
            kotlin.l.b(r14)
            goto L61
        L2e:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r12)
            return r3
        L34:
            kotlin.l.b(r14)
            kotlinx.io.b r14 = new kotlinx.io.b
            r14.<init>()
            r11 = r14
            r14 = r13
            r13 = r11
        L3f:
            long r5 = r13.f88432c
            long r7 = (long) r14
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 >= 0) goto L93
            kotlinx.io.b r2 = r12.f()
            boolean r2 = r2.g()
            if (r2 == 0) goto L63
            r0.f86353a = r12
            r0.b = r13
            r0.f86354c = r14
            r0.f86356e = r4
            java.lang.Object r2 = r12.g(r4, r0)
            if (r2 != r1) goto L5f
            return r1
        L5f:
            r2 = r12
            r12 = r14
        L61:
            r14 = r12
            r12 = r2
        L63:
            boolean r2 = r12.h()
            if (r2 != 0) goto L93
            kotlinx.io.b r2 = r12.f()
            long r5 = in.swiggy.android.swiggylynx.utils.f.s(r2)
            long r7 = (long) r14
            long r9 = r13.f88432c
            long r9 = r7 - r9
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 <= 0) goto L85
            kotlinx.io.b r2 = r12.f()
            long r5 = r13.f88432c
            long r7 = r7 - r5
            r2.e(r13, r7)
            goto L3f
        L85:
            kotlinx.io.b r2 = r12.f()
            long r5 = r2.s(r13)
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r5)
            goto L3f
        L93:
            long r0 = r13.f88432c
            long r4 = (long) r14
            int r12 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r12 < 0) goto L9b
            return r13
        L9b:
            java.lang.String r12 = "Not enough data available, required "
            java.lang.String r0 = " bytes but only "
            java.lang.StringBuilder r12 = defpackage.w.r(r14, r12, r0)
            long r13 = r13.f88432c
            java.lang.String r0 = " available"
            java.lang.String r12 = defpackage.w.i(r13, r0, r12)
            com.google.gson.internal.c.v(r12)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.j.j(io.ktor.utils.io.t, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object k(m mVar, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperationsKt$readRemaining$1 byteReadChannelOperationsKt$readRemaining$1;
        kotlinx.io.b bVar;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$readRemaining$1) {
            byteReadChannelOperationsKt$readRemaining$1 = (ByteReadChannelOperationsKt$readRemaining$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$readRemaining$1.f86359d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$readRemaining$1.f86359d = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$readRemaining$1 = new ByteReadChannelOperationsKt$readRemaining$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$readRemaining$1 = new ByteReadChannelOperationsKt$readRemaining$1(continuationImpl);
        }
        Object obj = byteReadChannelOperationsKt$readRemaining$1.f86358c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperationsKt$readRemaining$1.f86359d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            bVar = new kotlinx.io.b();
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlinx.io.b bVar2 = byteReadChannelOperationsKt$readRemaining$1.b;
            m mVar2 = byteReadChannelOperationsKt$readRemaining$1.f86357a;
            kotlin.l.b(obj);
            bVar = bVar2;
            mVar = mVar2;
        }
        while (!mVar.h()) {
            bVar.r(mVar.f());
            byteReadChannelOperationsKt$readRemaining$1.f86357a = mVar;
            byteReadChannelOperationsKt$readRemaining$1.b = bVar;
            byteReadChannelOperationsKt$readRemaining$1.f86359d = 1;
            if (mVar.g(1, byteReadChannelOperationsKt$readRemaining$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        Throwable thC = mVar.c();
        if (thC != null) {
            throw thC;
        }
        bVar.c();
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (c(r6, r7, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object l(m mVar, kotlinx.io.bytestring.a aVar, ContinuationImpl continuationImpl) {
        ByteReadChannelOperationsKt$skipIfFound$1 byteReadChannelOperationsKt$skipIfFound$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$skipIfFound$1) {
            byteReadChannelOperationsKt$skipIfFound$1 = (ByteReadChannelOperationsKt$skipIfFound$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$skipIfFound$1.f86362d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$skipIfFound$1.f86362d = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$skipIfFound$1 = new ByteReadChannelOperationsKt$skipIfFound$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$skipIfFound$1 = new ByteReadChannelOperationsKt$skipIfFound$1(continuationImpl);
        }
        Object objH = byteReadChannelOperationsKt$skipIfFound$1.f86361c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperationsKt$skipIfFound$1.f86362d;
        if (i3 == 0) {
            kotlin.l.b(objH);
            int length = aVar.f88435a.length;
            byteReadChannelOperationsKt$skipIfFound$1.f86360a = mVar;
            byteReadChannelOperationsKt$skipIfFound$1.b = aVar;
            byteReadChannelOperationsKt$skipIfFound$1.f86362d = 1;
            objH = h(mVar, length, byteReadChannelOperationsKt$skipIfFound$1);
            if (objH != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            aVar = byteReadChannelOperationsKt$skipIfFound$1.b;
            mVar = byteReadChannelOperationsKt$skipIfFound$1.f86360a;
            kotlin.l.b(objH);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objH);
        }
        return Boolean.TRUE;
        if (!Intrinsics.e(objH, aVar)) {
            return Boolean.FALSE;
        }
        long length2 = aVar.f88435a.length;
        byteReadChannelOperationsKt$skipIfFound$1.f86360a = null;
        byteReadChannelOperationsKt$skipIfFound$1.b = null;
        byteReadChannelOperationsKt$skipIfFound$1.f86362d = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[], java.io.Serializable] */
    public static final Serializable m(m mVar, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperationsKt$toByteArray$1 byteReadChannelOperationsKt$toByteArray$1;
        if (continuationImpl instanceof ByteReadChannelOperationsKt$toByteArray$1) {
            byteReadChannelOperationsKt$toByteArray$1 = (ByteReadChannelOperationsKt$toByteArray$1) continuationImpl;
            int i2 = byteReadChannelOperationsKt$toByteArray$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperationsKt$toByteArray$1.b = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperationsKt$toByteArray$1 = new ByteReadChannelOperationsKt$toByteArray$1(continuationImpl);
            }
        } else {
            byteReadChannelOperationsKt$toByteArray$1 = new ByteReadChannelOperationsKt$toByteArray$1(continuationImpl);
        }
        Object objI = byteReadChannelOperationsKt$toByteArray$1.f86363a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperationsKt$toByteArray$1.b;
        if (i3 == 0) {
            kotlin.l.b(objI);
            byteReadChannelOperationsKt$toByteArray$1.b = 1;
            objI = i(mVar, byteReadChannelOperationsKt$toByteArray$1);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objI);
        }
        kotlinx.io.b bVar = (kotlinx.io.b) objI;
        return kotlinx.io.l.c(bVar, (int) bVar.f88432c);
    }
}
