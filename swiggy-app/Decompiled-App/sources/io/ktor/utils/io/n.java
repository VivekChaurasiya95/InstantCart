package io.ktor.utils.io;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n {
    public static final void a(m mVar) {
        mVar.getClass();
        mVar.b(new IOException("Channel was cancelled"));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00e6 -> B:46:0x00ec). Please report as a decompilation issue!!! */
    public static final Object b(m mVar, WritableByteChannel writableByteChannel, long j2, ContinuationImpl continuationImpl) throws Throwable {
        ByteReadChannelOperations_jvmKt$copyTo$1 byteReadChannelOperations_jvmKt$copyTo$1;
        Function1 wVar;
        long j3;
        Ref$LongRef ref$LongRef;
        Throwable thC;
        m mVar2;
        Function1 function1;
        long j4;
        Function1 function2;
        m mVar3;
        if (continuationImpl instanceof ByteReadChannelOperations_jvmKt$copyTo$1) {
            byteReadChannelOperations_jvmKt$copyTo$1 = (ByteReadChannelOperations_jvmKt$copyTo$1) continuationImpl;
            int i2 = byteReadChannelOperations_jvmKt$copyTo$1.f86370h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteReadChannelOperations_jvmKt$copyTo$1.f86370h = i2 - Integer.MIN_VALUE;
            } else {
                byteReadChannelOperations_jvmKt$copyTo$1 = new ByteReadChannelOperations_jvmKt$copyTo$1(continuationImpl);
            }
        } else {
            byteReadChannelOperations_jvmKt$copyTo$1 = new ByteReadChannelOperations_jvmKt$copyTo$1(continuationImpl);
        }
        ByteReadChannelOperations_jvmKt$copyTo$1 byteReadChannelOperations_jvmKt$copyTo$2 = byteReadChannelOperations_jvmKt$copyTo$1;
        Object obj = byteReadChannelOperations_jvmKt$copyTo$2.f86369g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteReadChannelOperations_jvmKt$copyTo$2.f86370h;
        if (i3 != 0) {
            if (i3 == 1) {
                long j5 = byteReadChannelOperations_jvmKt$copyTo$2.f86368f;
                Function1 function3 = byteReadChannelOperations_jvmKt$copyTo$2.f86367e;
                m mVar4 = byteReadChannelOperations_jvmKt$copyTo$2.f86366d;
                Function1 function4 = byteReadChannelOperations_jvmKt$copyTo$2.f86365c;
                Ref$LongRef ref$LongRef2 = byteReadChannelOperations_jvmKt$copyTo$2.b;
                m mVar5 = byteReadChannelOperations_jvmKt$copyTo$2.f86364a;
                kotlin.l.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    StringBuilder sb = new StringBuilder("Not enough bytes available: required 0 but ");
                    mVar4.getClass();
                    kotlinx.io.b bVarF = mVar4.f();
                    bVarF.getClass();
                    com.google.gson.internal.c.v(androidx.camera.camera2.internal.l.r(sb, (int) bVarF.f88432c, " available"));
                    return null;
                }
                in.swiggy.android.widget.griddishfirst.view.di.a.P(mVar4.f(), function3);
                j3 = j5;
                wVar = function4;
                ref$LongRef = ref$LongRef2;
                mVar = mVar5;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4 = byteReadChannelOperations_jvmKt$copyTo$2.f86368f;
                function2 = byteReadChannelOperations_jvmKt$copyTo$2.f86367e;
                mVar3 = byteReadChannelOperations_jvmKt$copyTo$2.f86366d;
                function1 = byteReadChannelOperations_jvmKt$copyTo$2.f86365c;
                ref$LongRef = byteReadChannelOperations_jvmKt$copyTo$2.b;
                mVar2 = byteReadChannelOperations_jvmKt$copyTo$2.f86364a;
                kotlin.l.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                in.swiggy.android.widget.griddishfirst.view.di.a.P(mVar3.f(), function2);
            }
            j3 = j4;
            wVar = function1;
            mVar = mVar2;
        } else {
            kotlin.l.b(obj);
            if (j2 < 0) {
                kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "Limit shouldn't be negative: "));
                return null;
            }
            if ((writableByteChannel instanceof SelectableChannel) && !((SelectableChannel) writableByteChannel).isBlocking()) {
                com.google.gson.internal.c.t("Non-blocking channels are not supported");
                return null;
            }
            if (mVar.h()) {
                Throwable thC2 = mVar.c();
                if (thC2 == null) {
                    return new Long(0L);
                }
                throw thC2;
            }
            Ref$LongRef ref$LongRef3 = new Ref$LongRef();
            wVar = new com.swiggy.android.dw.renderer.compose.view.w(j2, ref$LongRef3, writableByteChannel, 7);
            j3 = j2;
            ref$LongRef = ref$LongRef3;
        }
        if (ref$LongRef.f87428a < j3 || mVar.h()) {
            thC = mVar.c();
            if (thC == null) {
                return new Long(ref$LongRef.f87428a);
            }
            throw thC;
        }
        byteReadChannelOperations_jvmKt$copyTo$2.f86364a = mVar;
        byteReadChannelOperations_jvmKt$copyTo$2.b = ref$LongRef;
        byteReadChannelOperations_jvmKt$copyTo$2.f86365c = wVar;
        byteReadChannelOperations_jvmKt$copyTo$2.f86366d = mVar;
        byteReadChannelOperations_jvmKt$copyTo$2.f86367e = wVar;
        byteReadChannelOperations_jvmKt$copyTo$2.f86368f = j3;
        byteReadChannelOperations_jvmKt$copyTo$2.f86370h = 2;
        Object objG = mVar.g(1, byteReadChannelOperations_jvmKt$copyTo$2);
        if (objG == coroutineSingletons) {
            return coroutineSingletons;
        }
        mVar2 = mVar;
        function1 = wVar;
        j4 = j3;
        function2 = function1;
        obj = objG;
        mVar3 = mVar2;
        if (((Boolean) obj).booleanValue()) {
            in.swiggy.android.widget.griddishfirst.view.di.a.P(mVar3.f(), function2);
        }
        j3 = j4;
        wVar = function1;
        mVar = mVar2;
        if (ref$LongRef.f87428a < j3) {
        }
        thC = mVar.c();
        if (thC == null) {
            return new Long(ref$LongRef.f87428a);
        }
        throw thC;
    }

    public static Object c(o oVar, in.swiggy.android.widget.grid.dish.first.compose.factory.j jVar, kotlin.coroutines.d dVar) {
        kotlinx.io.b bVarE = oVar.e();
        bVarE.c();
        kotlinx.io.i iVarU = bVarE.u(1);
        byte[] bArr = iVarU.f88446a;
        int i2 = iVarU.f88447c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, bArr.length - i2);
        byteBufferWrap.getClass();
        jVar.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i2;
        if (iPosition == 1) {
            iVarU.f88447c += iPosition;
            bVarE.f88432c += (long) iPosition;
        } else {
            if (iPosition < 0 || iPosition > iVarU.a()) {
                StringBuilder sbR = defpackage.w.r(iPosition, "Invalid number of bytes written: ", ". Should be in 0..");
                sbR.append(iVarU.a());
                throw new IllegalStateException(sbR.toString().toString());
            }
            if (iPosition != 0) {
                iVarU.f88447c += iPosition;
                bVarE.f88432c += (long) iPosition;
            } else if (iVarU.b() == 0) {
                bVarE.q();
            }
        }
        Object objA = oVar.a((ContinuationImpl) dVar);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }
}
