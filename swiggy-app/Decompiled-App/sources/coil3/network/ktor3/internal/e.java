package coil3.network.ktor3.internal;

import com.facebook.internal.x;
import io.ktor.utils.io.m;
import io.ktor.utils.io.n;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import okio.e0;
import okio.f;
import okio.i0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(m mVar, f fVar, ContinuationImpl continuationImpl) {
        Utils_jvmCommonKt$writeTo$1 utils_jvmCommonKt$writeTo$1;
        if (continuationImpl instanceof Utils_jvmCommonKt$writeTo$1) {
            utils_jvmCommonKt$writeTo$1 = (Utils_jvmCommonKt$writeTo$1) continuationImpl;
            int i2 = utils_jvmCommonKt$writeTo$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                utils_jvmCommonKt$writeTo$1.b = i2 - Integer.MIN_VALUE;
            } else {
                utils_jvmCommonKt$writeTo$1 = new Utils_jvmCommonKt$writeTo$1(continuationImpl);
            }
        } else {
            utils_jvmCommonKt$writeTo$1 = new Utils_jvmCommonKt$writeTo$1(continuationImpl);
        }
        Object obj = utils_jvmCommonKt$writeTo$1.f13751a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = utils_jvmCommonKt$writeTo$1.b;
        if (i3 == 0) {
            l.b(obj);
            utils_jvmCommonKt$writeTo$1.b = 1;
            if (n.b(mVar, fVar, Long.MAX_VALUE, utils_jvmCommonKt$writeTo$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Throwable] */
    public static final Object b(m mVar, o oVar, e0 e0Var, ContinuationImpl continuationImpl) {
        Utils_jvmCommonKt$writeTo$2 utils_jvmCommonKt$writeTo$2;
        ?? th;
        i0 i0Var;
        Throwable th2;
        RandomAccessFile randomAccessFile;
        if (continuationImpl instanceof Utils_jvmCommonKt$writeTo$2) {
            utils_jvmCommonKt$writeTo$2 = (Utils_jvmCommonKt$writeTo$2) continuationImpl;
            int i2 = utils_jvmCommonKt$writeTo$2.f13754d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                utils_jvmCommonKt$writeTo$2.f13754d = i2 - Integer.MIN_VALUE;
            } else {
                utils_jvmCommonKt$writeTo$2 = new Utils_jvmCommonKt$writeTo$2(continuationImpl);
            }
        } else {
            utils_jvmCommonKt$writeTo$2 = new Utils_jvmCommonKt$writeTo$2(continuationImpl);
        }
        Object objB = utils_jvmCommonKt$writeTo$2.f13753c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = utils_jvmCommonKt$writeTo$2.f13754d;
        Long th3 = null;
        if (i3 == 0) {
            l.b(objB);
            if (oVar == o.SYSTEM) {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(e0Var.toFile(), "rw");
                try {
                    FileChannel channel = randomAccessFile2.getChannel();
                    utils_jvmCommonKt$writeTo$2.f13752a = randomAccessFile2;
                    utils_jvmCommonKt$writeTo$2.f13754d = 1;
                    objB = n.b(mVar, channel, Long.MAX_VALUE, utils_jvmCommonKt$writeTo$2);
                    if (objB != coroutineSingletons) {
                        randomAccessFile = randomAccessFile2;
                        ((Number) objB).longValue();
                        com.facebook.appevents.c.j(randomAccessFile, null);
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    randomAccessFile = randomAccessFile2;
                    throw th2;
                }
            } else {
                i0 i0VarR = x.r(oVar.sink(e0Var, false));
                try {
                    utils_jvmCommonKt$writeTo$2.f13752a = null;
                    utils_jvmCommonKt$writeTo$2.b = i0VarR;
                    utils_jvmCommonKt$writeTo$2.f13754d = 2;
                    objB = n.b(mVar, i0VarR, Long.MAX_VALUE, utils_jvmCommonKt$writeTo$2);
                    if (objB != coroutineSingletons) {
                        i0Var = i0VarR;
                        Long l2 = new Long(((Number) objB).longValue());
                        if (i0Var != null) {
                            i0Var.close();
                        }
                        th = th3;
                        th3 = l2;
                        if (th == 0) {
                            throw th;
                        }
                        th3.getClass();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i0Var = i0VarR;
                    if (i0Var != null) {
                        i0Var.close();
                    }
                }
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            randomAccessFile = utils_jvmCommonKt$writeTo$2.f13752a;
            try {
                l.b(objB);
                ((Number) objB).longValue();
                com.facebook.appevents.c.j(randomAccessFile, null);
            } catch (Throwable th6) {
                th2 = th6;
                try {
                    throw th2;
                } catch (Throwable th7) {
                    com.facebook.appevents.c.j(randomAccessFile, th2);
                    throw th7;
                }
            }
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i0Var = utils_jvmCommonKt$writeTo$2.b;
            try {
                l.b(objB);
                Long l3 = new Long(((Number) objB).longValue());
                if (i0Var != null) {
                    try {
                        i0Var.close();
                    } catch (Throwable th8) {
                        th3 = th8;
                    }
                }
                th = th3;
                th3 = l3;
            } catch (Throwable th9) {
                th = th9;
                if (i0Var != null) {
                    try {
                        i0Var.close();
                    } catch (Throwable th10) {
                        kotlin.e.a(th, th10);
                    }
                }
            }
            if (th == 0) {
                throw th;
            }
            th3.getClass();
        }
        return Unit.f87273a;
    }
}
