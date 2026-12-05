package com.swiggy.android.dw.renderer.compose.view;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.vector.k0;
import androidx.compose.ui.input.pointer.i0;
import androidx.compose.ui.node.h0;
import in.swiggy.android.compose.search.core.a1;
import in.swiggy.android.compose.search.suggestion.c0;
import in.swiggy.android.composer.common.DottedDividerShape;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25667a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25669d;

    public /* synthetic */ w(long j2, Object obj, Object obj2, int i2) {
        this.f25667a = i2;
        this.b = j2;
        this.f25668c = obj;
        this.f25669d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x011f  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2;
        long jH;
        int i3 = this.f25667a;
        int i4 = 3;
        long jWrite = 0;
        long j2 = this.b;
        Object obj2 = this.f25669d;
        Object obj3 = this.f25668c;
        switch (i3) {
            case 0:
                androidx.compose.ui.input.pointer.v vVar = (androidx.compose.ui.input.pointer.v) obj3;
                Function1 function1 = (Function1) obj2;
                androidx.compose.ui.geometry.b bVar = (androidx.compose.ui.geometry.b) obj;
                if (j2 > 0) {
                    function1.invoke(Long.valueOf((long) (kotlin.ranges.r.c(Float.intBitsToFloat((int) (bVar.f6991a >> 32)) / ((int) (((i0) vVar).x >> 32)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f) * j2)));
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.compose.search.suggestion.u uVar = (in.swiggy.android.compose.search.suggestion.u) obj3;
                a1 a1Var = (a1) obj;
                if (uVar.o(j2, ((c0) obj2).f37565a)) {
                    uVar.f37612l.invoke(a1Var);
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.graphics.m mVar = (androidx.compose.ui.graphics.m) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                float fV0 = dVar.v0(1.0f);
                int i5 = in.swiggy.android.composer.common.i.f37709a[((DottedDividerShape) obj3).ordinal()];
                if (i5 == 1) {
                    i2 = 2;
                } else if (i5 == 2) {
                    i2 = 1;
                } else {
                    if (i5 != 3) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    i2 = 0;
                }
                dVar.w(this.b, jFloatToRawIntBits, jFloatToRawIntBits2, (496 & 8) != 0 ? 0.0f : fV0, (496 & 16) != 0 ? 0 : i2, (496 & 32) != 0 ? null : mVar);
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                float fV1 = dVar2.v0(1000.0f);
                androidx.compose.ui.graphics.drawscope.d.T(dVar2, this.b, (((long) Float.floatToRawIntBits(dVar2.v0(((androidx.compose.ui.unit.g) ((y2) obj3).getValue()).f8729a))) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(dVar2.v0(((androidx.compose.ui.unit.g) ((y2) obj2).getValue()).f8729a))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(fV1)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L), null, 240);
                return Unit.f87273a;
            case 4:
                d0 d0Var = (d0) obj3;
                y2 y2Var = (y2) obj2;
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.b bVar2 = h0Var.f7814a;
                if (((Number) y2Var.getValue()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return Unit.f87273a;
                }
                androidx.compose.foundation.lazy.u uVarI = d0Var.i();
                androidx.compose.foundation.lazy.z zVar = d0Var.f3759e;
                int i6 = uVarI.n;
                int i7 = uVarI.f4272m;
                int i8 = uVarI.f4271l;
                List list = uVarI.f4270k;
                if (i6 == 0 || list.isEmpty()) {
                    return Unit.f87273a;
                }
                androidx.compose.foundation.lazy.v vVar2 = (androidx.compose.foundation.lazy.v) CollectionsKt.U(list);
                androidx.compose.foundation.lazy.v vVar3 = (androidx.compose.foundation.lazy.v) CollectionsKt.c0(list);
                if (list.size() >= i6 && vVar2.o >= i8 && vVar3.o + vVar3.p <= i7) {
                    return Unit.f87273a;
                }
                float f2 = i7 - i8;
                if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return Unit.f87273a;
                }
                float fL0 = bVar2.l0() * 4.0f;
                float fL1 = bVar2.l0() * 32.0f;
                Iterator it = list.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    i9 += ((androidx.compose.foundation.lazy.v) it.next()).p;
                }
                float size = i9 / list.size();
                float f3 = i6 * size;
                float fC = kotlin.ranges.r.c((f2 / f3) * f2, fL1, f2);
                float f4 = f3 - f2;
                float fA = (f2 - fC) * (((zVar.a() * size) + zVar.b()) / (f4 >= 1.0f ? f4 : 1.0f));
                float fL2 = bVar2.l0() * 2.0f;
                long jC = androidx.compose.ui.graphics.a0.c(((Number) y2Var.getValue()).floatValue() * androidx.compose.ui.graphics.a0.e(j2), j2, 14);
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (bVar2.h() >> 32)) - fL0) - fL2)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fL0)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L);
                float f5 = fL0 / 2.0f;
                androidx.compose.ui.graphics.drawscope.d.T(h0Var, jC, jFloatToRawIntBits3, jFloatToRawIntBits4, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), null, 240);
                return Unit.f87273a;
            case 5:
                k0 k0Var = (k0) obj2;
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                long jK = androidx.compose.ui.graphics.i0.k(((Number) ((y2) obj3).getValue()).floatValue(), j2, androidx.compose.ui.graphics.a0.f7009e);
                long jI = k0Var.i();
                if (jI != 9205357640488583168L) {
                    int i10 = (int) (jI >> 32);
                    if (Float.intBitsToFloat(i10) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        int i11 = (int) (jI & 4294967295L);
                        if (Float.intBitsToFloat(i11) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            float fMin = Math.min(Float.intBitsToFloat((int) (dVar3.h() >> 32)) / Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (dVar3.h() & 4294967295L)) / Float.intBitsToFloat(i11));
                            jH = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11) * fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i10) * fMin)) << 32);
                        } else {
                            jH = dVar3.h();
                        }
                    } else {
                        jH = dVar3.h();
                    }
                } else {
                    jH = dVar3.h();
                }
                long j3 = jH;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (dVar3.h() >> 32)) - Float.intBitsToFloat((int) (j3 >> 32))) / 2.0f;
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (dVar3.h() & 4294967295L)) - Float.intBitsToFloat((int) (j3 & 4294967295L))) / 2.0f;
                ((androidx.appcompat.app.v) dVar3.x0().b).B(fIntBitsToFloat, fIntBitsToFloat2);
                try {
                    androidx.compose.ui.graphics.painter.c.h(k0Var, dVar3, j3, new androidx.compose.ui.graphics.q(jK, 5), 2);
                    return Unit.f87273a;
                } finally {
                    ((androidx.appcompat.app.v) dVar3.x0().b).B(-fIntBitsToFloat, -fIntBitsToFloat2);
                }
            case 6:
                ArrayList arrayList = (ArrayList) obj2;
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1((String) obj3);
                try {
                    cVarU1.y(1, "UPLOADING");
                    cVarU1.b(2, j2);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        cVarU1.y(i4, (String) it2.next());
                        i4++;
                    }
                    cVarU1.s1();
                    return Unit.f87273a;
                } finally {
                    cVarU1.close();
                }
            default:
                Ref$LongRef ref$LongRef = (Ref$LongRef) obj3;
                WritableByteChannel writableByteChannel = (WritableByteChannel) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                byteBuffer.getClass();
                long j4 = j2 - ref$LongRef.f87428a;
                if (j4 < byteBuffer.remaining()) {
                    int iLimit = byteBuffer.limit();
                    byteBuffer.limit(byteBuffer.position() + ((int) j4));
                    while (byteBuffer.hasRemaining()) {
                        writableByteChannel.write(byteBuffer);
                    }
                    byteBuffer.limit(iLimit);
                    ref$LongRef.f87428a += j4;
                } else {
                    while (byteBuffer.hasRemaining()) {
                        jWrite += (long) writableByteChannel.write(byteBuffer);
                    }
                    ref$LongRef.f87428a += jWrite;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ w(Object obj, long j2, Object obj2, int i2) {
        this.f25667a = i2;
        this.f25668c = obj;
        this.b = j2;
        this.f25669d = obj2;
    }
}
