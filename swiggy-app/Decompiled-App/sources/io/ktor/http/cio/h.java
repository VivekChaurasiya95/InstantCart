package io.ktor.http.cio;

import androidx.compose.material.f1;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import io.ktor.utils.io.i;
import io.ktor.utils.io.j;
import io.ktor.utils.io.m;
import io.ktor.utils.io.o;
import io.ktor.utils.io.t;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Set;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.l;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.io.bytestring.a f86172a = new kotlinx.io.bytestring.a(in.swiggy.android.widget.instamart.grid.di.a.B("\r\n", Charsets.UTF_8), 0);
    public static final kotlinx.io.bytestring.a b = new kotlinx.io.bytestring.a(new byte[]{45, 45});

    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01a5, code lost:
    
        if (r5.a(r6) == r7) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kotlinx.io.bytestring.a aVar, t tVar, io.ktor.utils.io.h hVar, c cVar, long j2, ContinuationImpl continuationImpl) throws Throwable {
        MultipartKt$parsePartBodyImpl$1 multipartKt$parsePartBodyImpl$1;
        int i2;
        long j3;
        Long l2;
        t tVar2;
        kotlinx.io.bytestring.a aVar2;
        Object objB;
        long j4;
        long j5;
        o oVar;
        long j6;
        long jLongValue;
        long jLongValue2;
        long j7;
        o oVar2 = hVar;
        long j8 = j2;
        if (continuationImpl instanceof MultipartKt$parsePartBodyImpl$1) {
            multipartKt$parsePartBodyImpl$1 = (MultipartKt$parsePartBodyImpl$1) continuationImpl;
            int i3 = multipartKt$parsePartBodyImpl$1.f86159g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                multipartKt$parsePartBodyImpl$1.f86159g = i3 - Integer.MIN_VALUE;
            } else {
                multipartKt$parsePartBodyImpl$1 = new MultipartKt$parsePartBodyImpl$1(continuationImpl);
            }
        } else {
            multipartKt$parsePartBodyImpl$1 = new MultipartKt$parsePartBodyImpl$1(continuationImpl);
        }
        MultipartKt$parsePartBodyImpl$1 multipartKt$parsePartBodyImpl$2 = multipartKt$parsePartBodyImpl$1;
        Object objD = multipartKt$parsePartBodyImpl$2.f86158f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = multipartKt$parsePartBodyImpl$2.f86159g;
        int i5 = 3;
        if (i4 != 0) {
            if (i4 == 1) {
                j4 = multipartKt$parsePartBodyImpl$2.f86156d;
                oVar2 = multipartKt$parsePartBodyImpl$2.f86155c;
                l.b(objD);
                oVar = oVar2;
                j6 = j4;
                jLongValue = ((Number) objD).longValue();
                multipartKt$parsePartBodyImpl$2.f86154a = null;
                multipartKt$parsePartBodyImpl$2.b = null;
                multipartKt$parsePartBodyImpl$2.f86155c = null;
                multipartKt$parsePartBodyImpl$2.f86156d = j6;
                multipartKt$parsePartBodyImpl$2.f86157e = jLongValue;
                multipartKt$parsePartBodyImpl$2.f86159g = 4;
            } else {
                if (i4 == 2) {
                    long j9 = multipartKt$parsePartBodyImpl$2.f86156d;
                    oVar2 = multipartKt$parsePartBodyImpl$2.f86155c;
                    t tVar3 = multipartKt$parsePartBodyImpl$2.b;
                    kotlinx.io.bytestring.a aVar3 = multipartKt$parsePartBodyImpl$2.f86154a;
                    l.b(objD);
                    i2 = 3;
                    objB = objD;
                    tVar2 = tVar3;
                    aVar2 = aVar3;
                    j8 = j9;
                    jLongValue2 = ((Number) objB).longValue();
                    multipartKt$parsePartBodyImpl$2.f86154a = null;
                    multipartKt$parsePartBodyImpl$2.b = null;
                    multipartKt$parsePartBodyImpl$2.f86155c = oVar2;
                    multipartKt$parsePartBodyImpl$2.f86156d = j8;
                    multipartKt$parsePartBodyImpl$2.f86157e = jLongValue2;
                    multipartKt$parsePartBodyImpl$2.f86159g = i2;
                    objD = d(tVar2, aVar2, multipartKt$parsePartBodyImpl$2);
                    if (objD != coroutineSingletons) {
                        oVar = oVar2;
                        j6 = j8;
                        j7 = jLongValue2;
                        jLongValue = ((Number) objD).longValue() + j7;
                        multipartKt$parsePartBodyImpl$2.f86154a = null;
                        multipartKt$parsePartBodyImpl$2.b = null;
                        multipartKt$parsePartBodyImpl$2.f86155c = null;
                        multipartKt$parsePartBodyImpl$2.f86156d = j6;
                        multipartKt$parsePartBodyImpl$2.f86157e = jLongValue;
                        multipartKt$parsePartBodyImpl$2.f86159g = 4;
                    }
                    return coroutineSingletons;
                }
                if (i4 == 3) {
                    j7 = multipartKt$parsePartBodyImpl$2.f86157e;
                    j6 = multipartKt$parsePartBodyImpl$2.f86156d;
                    oVar = multipartKt$parsePartBodyImpl$2.f86155c;
                    l.b(objD);
                    jLongValue = ((Number) objD).longValue() + j7;
                    multipartKt$parsePartBodyImpl$2.f86154a = null;
                    multipartKt$parsePartBodyImpl$2.b = null;
                    multipartKt$parsePartBodyImpl$2.f86155c = null;
                    multipartKt$parsePartBodyImpl$2.f86156d = j6;
                    multipartKt$parsePartBodyImpl$2.f86157e = jLongValue;
                    multipartKt$parsePartBodyImpl$2.f86159g = 4;
                } else {
                    if (i4 != 4) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jLongValue = multipartKt$parsePartBodyImpl$2.f86157e;
                    l.b(objD);
                }
            }
            return new Long(jLongValue);
        }
        l.b(objD);
        io.ktor.http.cio.internals.b bVarA = cVar.a(Constants.Network.CONTENT_LENGTH_HEADER);
        if (bVarA != null) {
            int i6 = io.ktor.http.cio.internals.f.f86185a;
            int length = bVarA.length();
            j3 = 0;
            if (length > 19) {
                throw new NumberFormatException("Invalid number " + ((Object) bVarA) + ": too large for Long type");
            }
            int i7 = 0;
            if (length == 19) {
                int length2 = bVarA.length();
                j5 = 0;
                while (i7 < length2) {
                    int i8 = i5;
                    long jCharAt = ((long) bVarA.charAt(i7)) - 48;
                    if (jCharAt < 0 || jCharAt > 9) {
                        io.ktor.http.cio.internals.f.b(bVarA, i7);
                        throw null;
                    }
                    j5 = (j5 << i8) + (j5 << 1) + jCharAt;
                    if (j5 < 0) {
                        throw new NumberFormatException("Invalid number " + ((Object) bVarA) + ": too large for Long type");
                    }
                    i7++;
                    i5 = i8;
                }
                i2 = i5;
            } else {
                i2 = 3;
                j5 = 0;
                while (i7 < length) {
                    long jCharAt2 = ((long) bVarA.charAt(i7)) - 48;
                    if (jCharAt2 < 0 || jCharAt2 > 9) {
                        io.ktor.http.cio.internals.f.b(bVarA, i7);
                        throw null;
                    }
                    j5 = (j5 << 3) + (j5 << 1) + jCharAt2;
                    i7++;
                }
            }
            l2 = new Long(j5);
        } else {
            i2 = 3;
            j3 = 0;
            l2 = null;
        }
        if (l2 == null) {
            multipartKt$parsePartBodyImpl$2.f86154a = null;
            multipartKt$parsePartBodyImpl$2.b = null;
            multipartKt$parsePartBodyImpl$2.f86155c = oVar2;
            multipartKt$parsePartBodyImpl$2.f86156d = j8;
            multipartKt$parsePartBodyImpl$2.f86159g = 1;
            objD = new i(tVar, aVar, oVar2, j8).d(true, multipartKt$parsePartBodyImpl$2);
            if (objD != coroutineSingletons) {
                j4 = j8;
                oVar = oVar2;
                j6 = j4;
                jLongValue = ((Number) objD).longValue();
                multipartKt$parsePartBodyImpl$2.f86154a = null;
                multipartKt$parsePartBodyImpl$2.b = null;
                multipartKt$parsePartBodyImpl$2.f86155c = null;
                multipartKt$parsePartBodyImpl$2.f86156d = j6;
                multipartKt$parsePartBodyImpl$2.f86157e = jLongValue;
                multipartKt$parsePartBodyImpl$2.f86159g = 4;
            }
        } else {
            tVar2 = tVar;
            long jLongValue3 = l2.longValue();
            if (j3 > jLongValue3 || jLongValue3 > j8) {
                kotlinx.io.a.B(w.i(j8, "; limit is defined using 'formFieldLimit' argument", w.s(l2.longValue(), "Multipart content length exceeds limit ", " > ")));
                return null;
            }
            long jLongValue4 = l2.longValue();
            aVar2 = aVar;
            multipartKt$parsePartBodyImpl$2.f86154a = aVar2;
            multipartKt$parsePartBodyImpl$2.b = tVar2;
            multipartKt$parsePartBodyImpl$2.f86155c = oVar2;
            multipartKt$parsePartBodyImpl$2.f86156d = j8;
            multipartKt$parsePartBodyImpl$2.f86159g = 2;
            objB = j.b(tVar2, oVar2, jLongValue4, multipartKt$parsePartBodyImpl$2);
            if (objB != coroutineSingletons) {
                jLongValue2 = ((Number) objB).longValue();
                multipartKt$parsePartBodyImpl$2.f86154a = null;
                multipartKt$parsePartBodyImpl$2.b = null;
                multipartKt$parsePartBodyImpl$2.f86155c = oVar2;
                multipartKt$parsePartBodyImpl$2.f86156d = j8;
                multipartKt$parsePartBodyImpl$2.f86157e = jLongValue2;
                multipartKt$parsePartBodyImpl$2.f86159g = i2;
                objD = d(tVar2, aVar2, multipartKt$parsePartBodyImpl$2);
                if (objD != coroutineSingletons) {
                    oVar = oVar2;
                    j6 = j8;
                    j7 = jLongValue2;
                    jLongValue = ((Number) objD).longValue() + j7;
                    multipartKt$parsePartBodyImpl$2.f86154a = null;
                    multipartKt$parsePartBodyImpl$2.b = null;
                    multipartKt$parsePartBodyImpl$2.f86155c = null;
                    multipartKt$parsePartBodyImpl$2.f86156d = j6;
                    multipartKt$parsePartBodyImpl$2.f86157e = jLongValue;
                    multipartKt$parsePartBodyImpl$2.f86159g = 4;
                }
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[LOOP:0: B:34:0x0075->B:35:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(t tVar, ContinuationImpl continuationImpl) throws Throwable {
        MultipartKt$parsePartHeadersImpl$1 multipartKt$parsePartHeadersImpl$1;
        Throwable th;
        io.ktor.http.cio.internals.c cVar;
        io.ktor.utils.io.pool.c cVar2;
        ArrayList arrayList;
        char[] cArr;
        int size;
        int i2;
        if (continuationImpl instanceof MultipartKt$parsePartHeadersImpl$1) {
            multipartKt$parsePartHeadersImpl$1 = (MultipartKt$parsePartHeadersImpl$1) continuationImpl;
            int i3 = multipartKt$parsePartHeadersImpl$1.f86161c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                multipartKt$parsePartHeadersImpl$1.f86161c = i3 - Integer.MIN_VALUE;
            } else {
                multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuationImpl);
            }
        } else {
            multipartKt$parsePartHeadersImpl$1 = new MultipartKt$parsePartHeadersImpl$1(continuationImpl);
        }
        Object obj = multipartKt$parsePartHeadersImpl$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = multipartKt$parsePartHeadersImpl$1.f86161c;
        if (i4 == 0) {
            l.b(obj);
            io.ktor.http.cio.internals.c cVar3 = new io.ktor.http.cio.internals.c();
            try {
                multipartKt$parsePartHeadersImpl$1.f86160a = cVar3;
                multipartKt$parsePartHeadersImpl$1.f86161c = 1;
                Set set = f.f86171a;
                f1 f1Var = new f1(7);
                f1Var.b = 0;
                f1Var.f5574c = 0;
                Object objC = f.c(tVar, cVar3, f1Var, multipartKt$parsePartHeadersImpl$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objC;
                cVar = cVar3;
            } catch (Throwable th2) {
                th = th2;
                cVar = cVar3;
                cVar2 = cVar.f86178a;
                arrayList = cVar.b;
                if (arrayList != null) {
                    cVar.f86179c = null;
                    size = arrayList.size();
                    for (i2 = 0; i2 < size; i2++) {
                        cVar2.k1(arrayList.get(i2));
                    }
                } else {
                    cArr = cVar.f86179c;
                    if (cArr != null) {
                        cVar2.k1(cArr);
                    }
                    cVar.f86179c = null;
                }
                cVar.f86181e = true;
                cVar.b = null;
                cVar.f86180d = null;
                cVar.f86183g = 0;
                cVar.f86182f = 0;
                throw th;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar = multipartKt$parsePartHeadersImpl$1.f86160a;
            try {
                l.b(obj);
            } catch (Throwable th3) {
                th = th3;
                cVar2 = cVar.f86178a;
                arrayList = cVar.b;
                if (arrayList != null) {
                    cVar.f86179c = null;
                    size = arrayList.size();
                    while (i2 < size) {
                        cVar2.k1(arrayList.get(i2));
                    }
                } else {
                    cArr = cVar.f86179c;
                    if (cArr != null) {
                        cVar2.k1(cArr);
                    }
                    cVar.f86179c = null;
                }
                cVar.f86181e = true;
                cVar.b = null;
                cVar.f86180d = null;
                cVar.f86183g = 0;
                cVar.f86182f = 0;
                throw th;
            }
        }
        c cVar4 = (c) obj;
        if (cVar4 != null) {
            return cVar4;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    public static final void c(Ref$IntRef ref$IntRef, byte[] bArr, byte b2) throws IOException {
        int i2 = ref$IntRef.f87427a;
        if (i2 >= bArr.length) {
            kotlinx.io.a.B("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            ref$IntRef.f87427a = i2 + 1;
            bArr[i2] = b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(m mVar, kotlinx.io.bytestring.a aVar, ContinuationImpl continuationImpl) {
        MultipartKt$skipIfFoundReadCount$1 multipartKt$skipIfFoundReadCount$1;
        if (continuationImpl instanceof MultipartKt$skipIfFoundReadCount$1) {
            multipartKt$skipIfFoundReadCount$1 = (MultipartKt$skipIfFoundReadCount$1) continuationImpl;
            int i2 = multipartKt$skipIfFoundReadCount$1.f86163c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                multipartKt$skipIfFoundReadCount$1.f86163c = i2 - Integer.MIN_VALUE;
            } else {
                multipartKt$skipIfFoundReadCount$1 = new MultipartKt$skipIfFoundReadCount$1(continuationImpl);
            }
        } else {
            multipartKt$skipIfFoundReadCount$1 = new MultipartKt$skipIfFoundReadCount$1(continuationImpl);
        }
        Object objL = multipartKt$skipIfFoundReadCount$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = multipartKt$skipIfFoundReadCount$1.f86163c;
        if (i3 == 0) {
            l.b(objL);
            multipartKt$skipIfFoundReadCount$1.f86162a = aVar;
            multipartKt$skipIfFoundReadCount$1.f86163c = 1;
            objL = j.l(mVar, aVar, multipartKt$skipIfFoundReadCount$1);
            if (objL == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar = multipartKt$skipIfFoundReadCount$1.f86162a;
            l.b(objL);
        }
        return new Long(((Boolean) objL).booleanValue() ? aVar.f88435a.length : 0L);
    }
}
