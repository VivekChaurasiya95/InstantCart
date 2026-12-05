package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.h;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.moengage.firebase.a f15455f = new com.moengage.firebase.a(14);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.bumptech.glide.load.engine.cache.d f15456g = new com.bumptech.glide.load.engine.cache.d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15457a;
    public final ArrayList b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.impl.model.e f15460e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.firebase.a f15459d = f15455f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.cache.d f15458c = f15456g;

    public a(Context context, ArrayList arrayList, com.bumptech.glide.load.engine.bitmap_recycle.b bVar, com.bumptech.glide.load.engine.bitmap_recycle.h hVar) {
        this.f15457a = context.getApplicationContext();
        this.b = arrayList;
        this.f15460e = new androidx.work.impl.model.e(7, bVar, hVar);
    }

    public static int d(com.bumptech.glide.gifdecoder.c cVar, int i2, int i3) {
        int iMin = Math.min(cVar.a() / i3, cVar.d() / i2);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbU = w.u("Downsampling GIF, sampleSize: ", ", target dimens: [", iMax, i2, ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
            sbU.append(i3);
            sbU.append("], actual dimens: [");
            sbU.append(cVar.d());
            sbU.append(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR);
            sbU.append(cVar.a());
            sbU.append("]");
            LogInstrumentation.v("BufferGifDecoder", sbU.toString());
        }
        return iMax;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, g gVar) {
        return !((Boolean) gVar.c(f.b)).booleanValue() && m.D(this.b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, g gVar) {
        com.bumptech.glide.gifdecoder.d dVar;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        com.bumptech.glide.load.engine.cache.d dVar2 = this.f15458c;
        synchronized (dVar2) {
            try {
                com.bumptech.glide.gifdecoder.d dVar3 = (com.bumptech.glide.gifdecoder.d) dVar2.f15184a.poll();
                if (dVar3 == null) {
                    dVar3 = new com.bumptech.glide.gifdecoder.d();
                }
                dVar = dVar3;
                dVar.g(byteBuffer);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            com.bumptech.glide.load.resource.drawable.e eVarC = c(byteBuffer, i2, i3, dVar, gVar);
            com.bumptech.glide.load.engine.cache.d dVar4 = this.f15458c;
            synchronized (dVar4) {
                dVar.a();
                dVar4.f15184a.offer(dVar);
            }
            return eVarC;
        } catch (Throwable th2) {
            com.bumptech.glide.load.engine.cache.d dVar5 = this.f15458c;
            synchronized (dVar5) {
                dVar.a();
                dVar5.f15184a.offer(dVar);
                throw th2;
            }
        }
    }

    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:568)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public final com.bumptech.glide.load.resource.drawable.e c(ByteBuffer byteBuffer, int i2, int i3, com.bumptech.glide.gifdecoder.d dVar, g gVar) {
        StringBuilder sb;
        int i4 = com.bumptech.glide.util.h.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            com.bumptech.glide.gifdecoder.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = gVar.c(f.f15486a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(cVarC, i2, i3);
                com.moengage.firebase.a aVar = this.f15459d;
                androidx.work.impl.model.e eVar = this.f15460e;
                aVar.getClass();
                com.bumptech.glide.gifdecoder.e eVar2 = new com.bumptech.glide.gifdecoder.e(eVar, cVarC, byteBuffer, iD);
                eVar2.d(config);
                eVar2.a();
                Bitmap bitmapC = eVar2.c();
                if (bitmapC == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(com.bumptech.glide.util.h.a(jElapsedRealtimeNanos));
                        LogInstrumentation.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                com.bumptech.glide.load.resource.drawable.e eVar3 = new com.bumptech.glide.load.resource.drawable.e(new b(new androidx.vectordrawable.graphics.drawable.e(new e(com.bumptech.glide.c.a(this.f15457a), eVar2, i2, i3, bitmapC), 1)), 1);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    LogInstrumentation.v("BufferGifDecoder", "Decoded GIF from stream in " + com.bumptech.glide.util.h.a(jElapsedRealtimeNanos));
                }
                return eVar3;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(com.bumptech.glide.util.h.a(jElapsedRealtimeNanos));
                LogInstrumentation.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                throw th;
            }
            LogInstrumentation.v("BufferGifDecoder", "Decoded GIF from stream in " + com.bumptech.glide.util.h.a(jElapsedRealtimeNanos));
            throw th;
        }
    }
}
