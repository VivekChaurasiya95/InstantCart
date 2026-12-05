package io.ktor.utils.io;

import java.io.IOException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f86391a;
    public final kotlinx.io.bytestring.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f86392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.io.k f86394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f86395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.io.b f86396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f86397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86398i;

    public i(m mVar, kotlinx.io.bytestring.a aVar, o oVar, long j2) {
        mVar.getClass();
        aVar.getClass();
        oVar.getClass();
        this.f86391a = mVar;
        this.b = aVar;
        this.f86392c = oVar;
        this.f86393d = j2;
        byte[] bArr = aVar.f88435a;
        if (bArr.length <= 0) {
            com.google.gson.internal.c.t("Empty match string not permitted for scanning");
            throw null;
        }
        this.f86394e = mVar.f();
        int[] iArr = new int[bArr.length];
        int length = bArr.length;
        int i2 = 0;
        for (int i3 = 1; i3 < length; i3++) {
            while (i2 > 0 && aVar.a(i3) != aVar.a(i2)) {
                i2 = iArr[i2 - 1];
            }
            if (aVar.a(i3) == aVar.a(i2)) {
                i2++;
            }
            iArr[i3] = i2;
        }
        this.f86395f = iArr;
        this.f86396g = new kotlinx.io.b();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1
            if (r0 == 0) goto L13
            r0 = r12
            io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1 r0 = (io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1) r0
            int r1 = r0.f86316c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f86316c = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1 r0 = new io.ktor.utils.io.ByteChannelScanner$advanceToNextPotentialMatch$1
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f86315a
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f86316c
            r3 = 3
            r4 = 2
            r5 = 1
            kotlinx.io.k r6 = r11.f86394e
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L37
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L30
            kotlin.l.b(r12)
            goto Lb0
        L30:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r11)
            r11 = 0
            return r11
        L37:
            kotlin.l.b(r12)
            goto L51
        L3b:
            kotlin.l.b(r12)
        L3e:
            boolean r12 = r6.g()
            if (r12 == 0) goto L5d
            r0.f86316c = r5
            io.ktor.utils.io.l r12 = io.ktor.utils.io.m.f86411a
            io.ktor.utils.io.m r12 = r11.f86391a
            java.lang.Object r12 = r12.g(r5, r0)
            if (r12 != r1) goto L51
            goto Laf
        L51:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L5a
            goto L5d
        L5a:
            kotlin.Unit r11 = kotlin.Unit.f87273a
            return r11
        L5d:
            kotlinx.io.bytestring.a r12 = r11.b
            r2 = 0
            byte r12 = r12.a(r2)
            r7 = 0
            r2 = 6
            long r7 = kotlinx.io.l.b(r6, r12, r7, r2)
            r9 = -1
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            io.ktor.utils.io.o r2 = r11.f86392c
            if (r12 != 0) goto L94
            r6.getClass()
            r12 = r6
            kotlinx.io.b r12 = (kotlinx.io.b) r12
            long r7 = r12.f88432c
            r11.b(r7)
            long r7 = r11.f86397h
            kotlinx.io.b r9 = r2.e()
            long r9 = r12.s(r9)
            long r9 = r9 + r7
            r11.f86397h = r9
            r0.f86316c = r4
            java.lang.Object r12 = io.ktor.utils.io.j.d(r2, r0)
            if (r12 != r1) goto L3e
            goto Laf
        L94:
            r11.b(r7)
            long r4 = r11.f86397h
            kotlinx.io.b r12 = r2.e()
            r12.getClass()
            long r6 = r6.A0(r12, r7)
            long r6 = r6 + r4
            r11.f86397h = r6
            r0.f86316c = r3
            java.lang.Object r11 = io.ktor.utils.io.j.d(r2, r0)
            if (r11 != r1) goto Lb0
        Laf:
            return r1
        Lb0:
            kotlin.Unit r11 = kotlin.Unit.f87273a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.i.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void b(long j2) throws IOException {
        long j3 = this.f86397h + j2;
        long j4 = this.f86393d;
        if (j3 <= j4) {
            return;
        }
        StringBuilder sbS = defpackage.w.s(j4, "Limit of ", " bytes exceeded while searching for \"");
        kotlinx.io.bytestring.a aVar = this.b;
        aVar.getClass();
        sbS.append(x.t(x.m(aVar.f88435a), "\n", "\\n", false));
        sbS.append('\"');
        throw new IOException(sbS.toString());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0083 A[ADDED_TO_REGION, EDGE_INSN: B:54:0x0083->B:37:0x0083 BREAK  A[LOOP:0: B:32:0x006f->B:36:0x0079], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003f -> B:27:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004b -> B:22:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.i.c(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069 A[PHI: r11 r12
  0x0069: PHI (r11v3 boolean) = (r11v7 boolean), (r11v9 boolean) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0069: PHI (r12v4 java.lang.Object) = (r12v14 java.lang.Object), (r12v1 java.lang.Object) binds: [B:24:0x0066, B:19:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[PHI: r11
  0x00b4: PHI (r11v2 boolean) = (r11v3 boolean), (r11v7 boolean) binds: [B:27:0x006f, B:22:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[PHI: r11
  0x00bf: PHI (r11v1 boolean) = (r11v2 boolean), (r11v10 boolean) binds: [B:38:0x00bc, B:18:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r5.a(r0) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        if (r12 == r1) goto L42;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c7 -> B:43:0x00ca). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(boolean z, ContinuationImpl continuationImpl) throws Throwable {
        ByteChannelScanner$findNext$1 byteChannelScanner$findNext$1;
        if (continuationImpl instanceof ByteChannelScanner$findNext$1) {
            byteChannelScanner$findNext$1 = (ByteChannelScanner$findNext$1) continuationImpl;
            int i2 = byteChannelScanner$findNext$1.f86321d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteChannelScanner$findNext$1.f86321d = i2 - Integer.MIN_VALUE;
            } else {
                byteChannelScanner$findNext$1 = new ByteChannelScanner$findNext$1(this, continuationImpl);
            }
        } else {
            byteChannelScanner$findNext$1 = new ByteChannelScanner$findNext$1(this, continuationImpl);
        }
        Object objC = byteChannelScanner$findNext$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteChannelScanner$findNext$1.f86321d;
        if (i3 == 0) {
            kotlin.l.b(objC);
            this.f86397h = 0L;
            if (this.f86394e.g()) {
                byteChannelScanner$findNext$1.f86319a = z;
                byteChannelScanner$findNext$1.f86321d = 1;
                l lVar = m.f86411a;
                objC = this.f86391a.g(1, byteChannelScanner$findNext$1);
                if (objC != obj) {
                    if (((Boolean) objC).booleanValue()) {
                        byteChannelScanner$findNext$1.f86319a = z;
                        byteChannelScanner$findNext$1.f86321d = 2;
                        if (a(byteChannelScanner$findNext$1) != obj) {
                            byteChannelScanner$findNext$1.f86319a = z;
                            byteChannelScanner$findNext$1.f86321d = 3;
                            objC = c(byteChannelScanner$findNext$1);
                        }
                    } else {
                        if (!z) {
                            kotlinx.io.bytestring.a aVar = this.b;
                            aVar.getClass();
                            in.swiggy.android.widget.dish.compose.factory.d.f(x.t(x.m(aVar.f88435a), "\n", "\\n", false), "Expected \"", "\" but encountered end of input");
                            return null;
                        }
                        long j2 = this.f86397h;
                        kotlinx.io.b bVar = this.f86396g;
                        o oVar = this.f86392c;
                        this.f86397h = bVar.s(oVar.e()) + j2;
                        byteChannelScanner$findNext$1.f86319a = z;
                        byteChannelScanner$findNext$1.f86321d = 4;
                    }
                }
            } else {
                byteChannelScanner$findNext$1.f86319a = z;
                byteChannelScanner$findNext$1.f86321d = 2;
                if (a(byteChannelScanner$findNext$1) != obj) {
                    byteChannelScanner$findNext$1.f86319a = z;
                    byteChannelScanner$findNext$1.f86321d = 3;
                    objC = c(byteChannelScanner$findNext$1);
                }
            }
            return obj;
        }
        if (i3 == 1) {
            z = byteChannelScanner$findNext$1.f86319a;
            kotlin.l.b(objC);
            if (((Boolean) objC).booleanValue()) {
                byteChannelScanner$findNext$1.f86319a = z;
                byteChannelScanner$findNext$1.f86321d = 2;
                if (a(byteChannelScanner$findNext$1) != obj) {
                    byteChannelScanner$findNext$1.f86319a = z;
                    byteChannelScanner$findNext$1.f86321d = 3;
                    objC = c(byteChannelScanner$findNext$1);
                }
            } else {
                if (!z) {
                    kotlinx.io.bytestring.a aVar2 = this.b;
                    aVar2.getClass();
                    in.swiggy.android.widget.dish.compose.factory.d.f(x.t(x.m(aVar2.f88435a), "\n", "\\n", false), "Expected \"", "\" but encountered end of input");
                    return null;
                }
                long j3 = this.f86397h;
                kotlinx.io.b bVar2 = this.f86396g;
                o oVar2 = this.f86392c;
                this.f86397h = bVar2.s(oVar2.e()) + j3;
                byteChannelScanner$findNext$1.f86319a = z;
                byteChannelScanner$findNext$1.f86321d = 4;
            }
            return obj;
        }
        if (i3 == 2) {
            z = byteChannelScanner$findNext$1.f86319a;
            kotlin.l.b(objC);
            byteChannelScanner$findNext$1.f86319a = z;
            byteChannelScanner$findNext$1.f86321d = 3;
            objC = c(byteChannelScanner$findNext$1);
        } else {
            if (i3 == 3) {
                z = byteChannelScanner$findNext$1.f86319a;
                kotlin.l.b(objC);
                if (((Boolean) objC).booleanValue()) {
                    return new Long(this.f86397h);
                }
                if (this.f86394e.g()) {
                    byteChannelScanner$findNext$1.f86319a = z;
                    byteChannelScanner$findNext$1.f86321d = 1;
                    l lVar2 = m.f86411a;
                    objC = this.f86391a.g(1, byteChannelScanner$findNext$1);
                    if (objC != obj) {
                        if (((Boolean) objC).booleanValue()) {
                            byteChannelScanner$findNext$1.f86319a = z;
                            byteChannelScanner$findNext$1.f86321d = 2;
                            if (a(byteChannelScanner$findNext$1) != obj) {
                                byteChannelScanner$findNext$1.f86319a = z;
                                byteChannelScanner$findNext$1.f86321d = 3;
                                objC = c(byteChannelScanner$findNext$1);
                            }
                        } else {
                            if (!z) {
                                kotlinx.io.bytestring.a aVar3 = this.b;
                                aVar3.getClass();
                                in.swiggy.android.widget.dish.compose.factory.d.f(x.t(x.m(aVar3.f88435a), "\n", "\\n", false), "Expected \"", "\" but encountered end of input");
                                return null;
                            }
                            long j4 = this.f86397h;
                            kotlinx.io.b bVar3 = this.f86396g;
                            o oVar3 = this.f86392c;
                            this.f86397h = bVar3.s(oVar3.e()) + j4;
                            byteChannelScanner$findNext$1.f86319a = z;
                            byteChannelScanner$findNext$1.f86321d = 4;
                        }
                    }
                } else {
                    byteChannelScanner$findNext$1.f86319a = z;
                    byteChannelScanner$findNext$1.f86321d = 2;
                    if (a(byteChannelScanner$findNext$1) != obj) {
                        byteChannelScanner$findNext$1.f86319a = z;
                        byteChannelScanner$findNext$1.f86321d = 3;
                        objC = c(byteChannelScanner$findNext$1);
                    }
                }
                return obj;
            }
            if (i3 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objC);
        }
        return new Long(this.f86397h);
    }
}
