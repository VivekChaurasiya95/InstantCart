package androidx.room.coroutines;

import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11765a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f11766c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e[] f11769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.sync.f f11770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.collection.i f11771h;

    public h(int i2, Function0 function0) {
        this.f11765a = i2;
        this.b = function0;
        this.f11769f = new e[i2];
        this.f11770g = kotlinx.coroutines.sync.g.a(i2);
        androidx.collection.i iVar = new androidx.collection.i();
        if (i2 < 1) {
            com.google.gson.internal.c.t("capacity must be >= 1");
            throw null;
        }
        if (i2 > 1073741824) {
            com.google.gson.internal.c.t("capacity must be <= 2^30");
            throw null;
        }
        i2 = Integer.bitCount(i2) != 1 ? Integer.highestOneBit(i2 - 1) << 1 : i2;
        iVar.f2147d = i2 - 1;
        iVar.f2148e = new Object[i2];
        this.f11771h = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        Pool$acquire$1 pool$acquire$1;
        if (continuationImpl instanceof Pool$acquire$1) {
            pool$acquire$1 = (Pool$acquire$1) continuationImpl;
            int i2 = pool$acquire$1.f11713d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pool$acquire$1.f11713d = i2 - Integer.MIN_VALUE;
            } else {
                pool$acquire$1 = new Pool$acquire$1(this, continuationImpl);
            }
        } else {
            pool$acquire$1 = new Pool$acquire$1(this, continuationImpl);
        }
        Object obj = pool$acquire$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pool$acquire$1.f11713d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            pool$acquire$1.f11711a = this;
            pool$acquire$1.f11713d = 1;
            if (this.f11770g.b(pool$acquire$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = pool$acquire$1.f11711a;
            kotlin.l.b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f11766c;
            androidx.collection.i iVar = this.f11771h;
            reentrantLock.lock();
            try {
                if (this.f11768e) {
                    v.G(21, "Connection pool is closed");
                    throw null;
                }
                if (iVar.b == iVar.f2146c && this.f11767d < this.f11765a) {
                    e eVar = new e((androidx.sqlite.a) this.b.invoke());
                    e[] eVarArr = this.f11769f;
                    int i4 = this.f11767d;
                    this.f11767d = i4 + 1;
                    eVarArr[i4] = eVar;
                    iVar.a(eVar);
                }
                int i5 = iVar.b;
                if (i5 == iVar.f2146c) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                Object[] objArr = (Object[]) iVar.f2148e;
                Object obj2 = objArr[i5];
                objArr[i5] = null;
                iVar.b = (i5 + 1) & iVar.f2147d;
                e eVar2 = (e) obj2;
                reentrantLock.unlock();
                return eVar2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.f11770g.f();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: all -> 0x007b, TryCatch #2 {all -> 0x007b, blocks: (B:29:0x0073, B:31:0x0077, B:35:0x007f, B:39:0x0087), top: B:48:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f A[Catch: all -> 0x007b, TryCatch #2 {all -> 0x007b, blocks: (B:29:0x0073, B:31:0x0077, B:35:0x007f, B:39:0x0087), top: B:48:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0087 A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #2 {all -> 0x007b, blocks: (B:29:0x0073, B:31:0x0077, B:35:0x007f, B:39:0x0087), top: B:48:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005a -> B:24:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r9, androidx.compose.foundation.contextmenu.j r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof androidx.room.coroutines.Pool$acquireWithTimeout$1
            if (r0 == 0) goto L13
            r0 = r12
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = (androidx.room.coroutines.Pool$acquireWithTimeout$1) r0
            int r1 = r0.f11719g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11719g = r1
            goto L18
        L13:
            androidx.room.coroutines.Pool$acquireWithTimeout$1 r0 = new androidx.room.coroutines.Pool$acquireWithTimeout$1
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.f11717e
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f11719g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L38
            if (r2 != r3) goto L32
            long r8 = r0.f11716d
            kotlin.jvm.internal.Ref$ObjectRef r10 = r0.f11715c
            kotlin.jvm.functions.Function0 r11 = r0.b
            androidx.room.coroutines.h r2 = r0.f11714a
            kotlin.l.b(r12)     // Catch: java.lang.Throwable -> L30
            goto L5d
        L30:
            r12 = move-exception
            goto L6c
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r8)
            return r4
        L38:
            kotlin.l.b(r12)
        L3b:
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            androidx.room.coroutines.Pool$acquireWithTimeout$2 r2 = new androidx.room.coroutines.Pool$acquireWithTimeout$2     // Catch: java.lang.Throwable -> L6a
            r2.<init>(r12, r8, r4)     // Catch: java.lang.Throwable -> L6a
            r0.f11714a = r8     // Catch: java.lang.Throwable -> L6a
            r0.b = r11     // Catch: java.lang.Throwable -> L6a
            r0.f11715c = r12     // Catch: java.lang.Throwable -> L6a
            r0.f11716d = r9     // Catch: java.lang.Throwable -> L6a
            r0.f11719g = r3     // Catch: java.lang.Throwable -> L6a
            long r5 = kotlinx.coroutines.n.B(r9)     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r2 = kotlinx.coroutines.f0.g(r5, r2, r0)     // Catch: java.lang.Throwable -> L6a
            if (r2 != r1) goto L5a
            return r1
        L5a:
            r2 = r8
            r8 = r9
            r10 = r12
        L5d:
            r12 = r11
            r11 = r10
            r9 = r8
            r8 = r2
            r2 = r0
            r0 = r4
            goto L73
        L64:
            r7 = r2
            r2 = r8
            r8 = r9
            r10 = r12
            r12 = r7
            goto L6c
        L6a:
            r2 = move-exception
            goto L64
        L6c:
            r7 = r11
            r11 = r10
            r9 = r8
            r8 = r2
            r2 = r0
            r0 = r12
            r12 = r7
        L73:
            boolean r5 = r0 instanceof kotlinx.coroutines.TimeoutCancellationException     // Catch: java.lang.Throwable -> L7b
            if (r5 == 0) goto L7d
            r12.invoke()     // Catch: java.lang.Throwable -> L7b
            goto L84
        L7b:
            r9 = move-exception
            goto L88
        L7d:
            if (r0 != 0) goto L87
            java.lang.Object r11 = r11.f87429a     // Catch: java.lang.Throwable -> L7b
            if (r11 == 0) goto L84
            return r11
        L84:
            r11 = r12
            r0 = r2
            goto L3b
        L87:
            throw r0     // Catch: java.lang.Throwable -> L7b
        L88:
            java.lang.Object r10 = r11.f87429a
            androidx.room.coroutines.e r10 = (androidx.room.coroutines.e) r10
            if (r10 == 0) goto L91
            r8.e(r10)
        L91:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.h.b(long, androidx.compose.foundation.contextmenu.j, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f11766c;
        reentrantLock.lock();
        try {
            this.f11768e = true;
            for (e eVar : this.f11769f) {
                if (eVar != null) {
                    eVar.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(StringBuilder sb) {
        androidx.collection.i iVar = this.f11771h;
        ReentrantLock reentrantLock = this.f11766c;
        reentrantLock.lock();
        try {
            ListBuilder listBuilderB = z.b();
            int i2 = (iVar.f2146c - iVar.b) & iVar.f2147d;
            for (int i3 = 0; i3 < i2; i3++) {
                if (i3 >= 0) {
                    int i4 = iVar.f2146c;
                    int i5 = iVar.b;
                    int i6 = iVar.f2147d;
                    if (i3 < ((i4 - i5) & i6)) {
                        Object obj = ((Object[]) iVar.f2148e)[(i5 + i3) & i6];
                        obj.getClass();
                        listBuilderB.add(obj);
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            ListBuilder listBuilderA = z.a(listBuilderB);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.f11765a + ", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("permits=");
            kotlinx.coroutines.sync.f fVar = this.f11770g;
            fVar.getClass();
            sb2.append(Math.max(kotlinx.coroutines.sync.e.f88268g.get(fVar), 0));
            sb2.append(", ");
            sb.append(sb2.toString());
            sb.append("queue=(size=" + listBuilderA.size() + ")[" + CollectionsKt.b0(listBuilderA, null, null, null, null, 63) + "], ");
            sb.append(")");
            sb.append('\n');
            e[] eVarArr = this.f11769f;
            int length = eVarArr.length;
            int i7 = 0;
            for (int i8 = 0; i8 < length; i8++) {
                e eVar = eVarArr[i8];
                i7++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i7);
                sb3.append("] - ");
                sb3.append(eVar != null ? eVar.f11756a.toString() : null);
                sb.append(sb3.toString());
                sb.append('\n');
                if (eVar != null) {
                    eVar.k(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(e eVar) {
        eVar.getClass();
        ReentrantLock reentrantLock = this.f11766c;
        reentrantLock.lock();
        try {
            this.f11771h.a(eVar);
            reentrantLock.unlock();
            this.f11770g.f();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
