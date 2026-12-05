package androidx.compose.foundation.text;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4576a;
    public final /* synthetic */ long b;

    public /* synthetic */ c(long j2, int i2) {
        this.f4576a = i2;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2 = this.f4576a;
        int i3 = 2;
        long j2 = this.b;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        switch (i2) {
            case 0:
                androidx.compose.ui.draw.d dVar = (androidx.compose.ui.draw.d) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f6924a.h() >> 32)) / 2.0f;
                return dVar.b(new androidx.compose.foundation.gestures.q1(fIntBitsToFloat, k.a.t(dVar, fIntBitsToFloat), new androidx.compose.ui.graphics.q(j2, 5), i3));
            case 1:
                ((androidx.compose.ui.semantics.b0) obj).a(androidx.compose.foundation.text.selection.b0.f5127a, new androidx.compose.foundation.text.selection.a0(Handle.Cursor, this.b, SelectionHandleAnchor.Middle, true));
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                androidx.compose.ui.graphics.drawscope.h hVar = new androidx.compose.ui.graphics.drawscope.h(dVar2.v0(2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{dVar2.v0(4.0f), dVar2.v0(4.0f)}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)), 14);
                float fV0 = dVar2.v0(8.0f);
                androidx.compose.ui.graphics.drawscope.d.T(dVar2, this.b, 0L, 0L, (((long) Float.floatToRawIntBits(fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0)) & 4294967295L), hVar, 230);
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.c(j2);
                w0Var.C(j2);
                return Unit.f87273a;
            case 4:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                dVar3.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar3.h() >> 32)))) << 32), (496 & 8) != 0 ? 0.0f : dVar3.l0() * 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar4.getClass();
                dVar4.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar4.h() >> 32)))) << 32), (496 & 8) != 0 ? 0.0f : dVar4.l0() * 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar5.getClass();
                float fV1 = dVar5.v0(0.5f);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar5.h() & 4294967295L)) - (fV1 / 2.0f);
                dVar5.w(this.b, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar5.h() >> 32)))) << 32), (496 & 8) != 0 ? 0.0f : fV1, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 7:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("SELECT data FROM TempStorage WHERE id =  ?");
                try {
                    cVarU1.b(1, j2);
                    String strR0 = null;
                    if (cVarU1.s1() && !cVarU1.isNull(0)) {
                        strR0 = cVarU1.R0(0);
                        break;
                    }
                    return strR0;
                } finally {
                    cVarU1.close();
                }
            case 8:
                androidx.compose.ui.graphics.drawscope.d dVar6 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar6.getClass();
                if (Float.intBitsToFloat((int) (dVar6.h() & 4294967295L)) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    dVar6.w(this.b, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar6.h() & 4294967295L)) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar6.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar6.h() & 4294967295L)) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : Float.intBitsToFloat((int) (dVar6.h() & 4294967295L)), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{dVar6.v0(2.0f), dVar6.v0(2.0f)}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                }
                return Unit.f87273a;
            case 9:
                androidx.compose.ui.graphics.drawscope.d dVar7 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar7.getClass();
                androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                lVarA.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA.h(Float.intBitsToFloat((int) (dVar7.h() >> 32)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA.h(Float.intBitsToFloat((int) (dVar7.h() >> 32)) / 2.0f, Float.intBitsToFloat((int) (dVar7.h() & 4294967295L)));
                lVarA.e();
                androidx.compose.ui.graphics.drawscope.d.j0(dVar7, lVarA, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 10:
                ((androidx.compose.ui.unit.d) obj).getClass();
                return new androidx.compose.ui.unit.k(j2);
            case 11:
                androidx.compose.ui.graphics.drawscope.d dVar8 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar8.getClass();
                dVar8.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar8.h() >> 32)))) << 32), (496 & 8) != 0 ? 0.0f : dVar8.l0() * 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.graphics.drawscope.d dVar9 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar9.getClass();
                dVar9.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar9.h() >> 32)))) << 32), (496 & 8) != 0 ? 0.0f : 3.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{7.0f, 7.0f}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                return Unit.f87273a;
            case 13:
                androidx.compose.ui.graphics.drawscope.d dVar10 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar10.getClass();
                androidx.compose.ui.graphics.y yVarK = dVar10.x0().k();
                androidx.compose.ui.graphics.j jVarB = com.facebook.appevents.c.b();
                Paint paint = jVarB.f7118a;
                paint.setAntiAlias(true);
                paint.setColor(0);
                paint.setShadowLayer(dVar10.v0(8.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -dVar10.v0(4.0f), androidx.compose.ui.graphics.i0.o(j2));
                yVarK.s(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar10.h() >> 32)), Float.intBitsToFloat((int) (dVar10.h() & 4294967295L)), dVar10.v0(12.0f), dVar10.v0(12.0f), jVarB);
                return Unit.f87273a;
            case 14:
                androidx.compose.ui.graphics.drawscope.d dVar11 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar11.getClass();
                Canvas canvasA = androidx.compose.ui.graphics.d.a(dVar11.x0().k());
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar11.h() >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (dVar11.h() & 4294967295L));
                float fV2 = dVar11.v0(2.14748365E9f);
                float fV3 = dVar11.v0(2.14748365E9f);
                Paint paint2 = new Paint();
                paint2.setColor(androidx.compose.ui.graphics.i0.o(j2));
                paint2.setAntiAlias(true);
                canvasA.drawRoundRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat3, fIntBitsToFloat4, fV2, fV3, paint2);
                return Unit.f87273a;
            case 15:
                androidx.compose.ui.draw.d dVar12 = (androidx.compose.ui.draw.d) obj;
                dVar12.getClass();
                androidx.compose.ui.graphics.l lVarA2 = androidx.compose.ui.graphics.p.a();
                lVarA2.i(Float.intBitsToFloat((int) (dVar12.f6924a.h() >> 32)) / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA2.h(Float.intBitsToFloat((int) (dVar12.f6924a.h() >> 32)), Float.intBitsToFloat((int) (dVar12.f6924a.h() & 4294967295L)));
                lVarA2.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar12.f6924a.h() & 4294967295L)));
                lVarA2.e();
                return dVar12.a(new in.swiggy.android.food.pathways.c(lVarA2, j2, 0));
            case 16:
                androidx.compose.ui.graphics.drawscope.d dVar13 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar13.getClass();
                float fV4 = dVar13.v0(1.0f);
                androidx.compose.ui.graphics.drawscope.d.j(dVar13, this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar13.h() & 4294967295L)) - fV4)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar13.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fV4)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 120);
                return Unit.f87273a;
            case 17:
                androidx.compose.ui.graphics.drawscope.d dVar14 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar14.getClass();
                androidx.compose.ui.graphics.l lVarA3 = androidx.compose.ui.graphics.p.a();
                lVarA3.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar14.h() & 4294967295L)));
                lVarA3.h(Float.intBitsToFloat((int) (dVar14.h() >> 32)) * 0.454f, Float.intBitsToFloat((int) (dVar14.h() & 4294967295L)) * 0.028f);
                lVarA3.h(Float.intBitsToFloat((int) (dVar14.h() >> 32)) * 0.546f, Float.intBitsToFloat((int) (dVar14.h() & 4294967295L)) * 0.028f);
                lVarA3.h(Float.intBitsToFloat((int) (dVar14.h() >> 32)), Float.intBitsToFloat((int) (dVar14.h() & 4294967295L)));
                lVarA3.e();
                androidx.compose.ui.graphics.drawscope.d.j0(dVar14, lVarA3, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 18:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("SELECT * FROM screenshot_queue WHERE state != ? OR updatedAtMs < ? ORDER BY createdAtMs ASC LIMIT ?");
                try {
                    cVarU2.y(1, "UPLOADING");
                    cVarU2.b(2, j2);
                    cVarU2.b(3, 20L);
                    int iS = com.facebook.appevents.internal.e.s(cVarU2, "id");
                    int iS2 = com.facebook.appevents.internal.e.s(cVarU2, "filePath");
                    int iS3 = com.facebook.appevents.internal.e.s(cVarU2, "fileSizeBytes");
                    int iS4 = com.facebook.appevents.internal.e.s(cVarU2, "mimeType");
                    int iS5 = com.facebook.appevents.internal.e.s(cVarU2, "state");
                    int iS6 = com.facebook.appevents.internal.e.s(cVarU2, "attemptCount");
                    int iS7 = com.facebook.appevents.internal.e.s(cVarU2, "createdAtMs");
                    int iS8 = com.facebook.appevents.internal.e.s(cVarU2, "updatedAtMs");
                    int iS9 = com.facebook.appevents.internal.e.s(cVarU2, "expiresAtMs");
                    int iS10 = com.facebook.appevents.internal.e.s(cVarU2, "sessionId");
                    int iS11 = com.facebook.appevents.internal.e.s(cVarU2, "metadataJson");
                    ArrayList arrayList = new ArrayList();
                    while (cVarU2.s1()) {
                        arrayList.add(new in.swiggy.android.screenshotcapture.internal.store.db.d(cVarU2.R0(iS), cVarU2.R0(iS2), cVarU2.getLong(iS3), cVarU2.R0(iS4), cVarU2.R0(iS5), (int) cVarU2.getLong(iS6), cVarU2.getLong(iS7), cVarU2.getLong(iS8), cVarU2.getLong(iS9), cVarU2.R0(iS10), cVarU2.R0(iS11)));
                    }
                    cVarU2.close();
                    return arrayList;
                } catch (Throwable th) {
                    cVarU2.close();
                    throw th;
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.compose.ui.graphics.drawscope.d dVar15 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar15.getClass();
                float fV5 = dVar15.v0(0.5f);
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (dVar15.h() & 4294967295L)) - (fV5 / 2.0f);
                dVar15.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar15.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), (496 & 8) != 0 ? 0.0f : fV5, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
            case 20:
                androidx.compose.ui.graphics.drawscope.d dVar16 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar16.getClass();
                float fV6 = dVar16.v0(1.0f);
                float fV7 = dVar16.v0(3.0f);
                for (float f3 = 0.0f; f3 + fV6 <= Float.intBitsToFloat((int) (dVar16.h() >> 32)); f3 += fV6 + fV7) {
                    androidx.compose.ui.graphics.drawscope.d.j(dVar16, this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << 32), (((long) Float.floatToRawIntBits(fV6)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar16.h() & 4294967295L)))) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 120);
                }
                return Unit.f87273a;
            case 21:
                androidx.compose.ui.graphics.drawscope.d dVar17 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar17.getClass();
                androidx.compose.ui.graphics.l lVarA4 = androidx.compose.ui.graphics.p.a();
                lVarA4.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (dVar17.h() & 4294967295L)));
                lVarA4.h(Float.intBitsToFloat((int) (dVar17.h() >> 32)) / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA4.h(Float.intBitsToFloat((int) (dVar17.h() >> 32)), Float.intBitsToFloat((int) (dVar17.h() & 4294967295L)));
                lVarA4.e();
                androidx.compose.ui.graphics.drawscope.d.j0(dVar17, lVarA4, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 22:
                androidx.compose.ui.graphics.drawscope.d dVar18 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar18.getClass();
                androidx.compose.ui.graphics.drawscope.d.I(dVar18, this.b, androidx.compose.ui.geometry.e.c(dVar18.h()) / 2.0f, 0L, null, 124);
                return Unit.f87273a;
            case 23:
                androidx.compose.ui.graphics.drawscope.d dVar19 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar19.getClass();
                float fC = androidx.compose.ui.geometry.e.c(dVar19.h()) * 0.18f;
                float fIntBitsToFloat6 = Float.intBitsToFloat((int) (dVar19.h() >> 32)) / 2.0f;
                float f4 = fC / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (dVar19.h() & 4294967295L)) / 2.0f) - f4)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar19.h() >> 32)))) << 32);
                long j3 = this.b;
                androidx.compose.ui.graphics.drawscope.d.j(dVar19, j3, jFloatToRawIntBits, jFloatToRawIntBits2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 120);
                androidx.compose.ui.graphics.drawscope.d.j(dVar19, j3, (((long) Float.floatToRawIntBits(fIntBitsToFloat6 - f4)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar19.h() & 4294967295L)))) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 120);
                return Unit.f87273a;
            case 24:
                androidx.compose.ui.graphics.drawscope.d dVar20 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar20.getClass();
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar20.h() & 4294967295L)) / 2.0f)) & 4294967295L);
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar20.h() & 4294967295L)) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar20.h() >> 32)))) << 32);
                float fIntBitsToFloat7 = Float.intBitsToFloat((int) (dVar20.h() & 4294967295L));
                dVar20.w(this.b, jFloatToRawIntBits3, jFloatToRawIntBits4, (496 & 8) != 0 ? 0.0f : fIntBitsToFloat7 >= 1.0f ? fIntBitsToFloat7 : 1.0f, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{dVar20.v0(8.0f), dVar20.v0(4.0f)}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                return Unit.f87273a;
            case 25:
                androidx.compose.ui.graphics.drawscope.d dVar21 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar21.getClass();
                dVar21.w(this.b, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar21.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar21.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar21.h() & 4294967295L)) / 2.0f)) & 4294967295L), (496 & 8) != 0 ? 0.0f : Float.intBitsToFloat((int) (dVar21.h() & 4294967295L)), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{dVar21.v0(4.0f), dVar21.v0(4.0f)}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                return Unit.f87273a;
            case 26:
                androidx.compose.ui.graphics.drawscope.d dVar22 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar22.getClass();
                dVar22.w(androidx.compose.ui.graphics.a0.c(0.5f, j2, 14), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar22.h() & 4294967295L)) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar22.h() & 4294967295L)) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar22.h() >> 32)))) << 32), (496 & 8) != 0 ? 0.0f : Float.intBitsToFloat((int) (dVar22.h() & 4294967295L)), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : new androidx.compose.ui.graphics.m(new DashPathEffect(new float[]{6.0f, 6.0f}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                androidx.compose.ui.graphics.drawscope.d dVar23 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar23.getClass();
                float fV8 = dVar23.v0(1.0f);
                float f5 = fV8 / 2.0f;
                float fIntBitsToFloat8 = Float.intBitsToFloat((int) (dVar23.h() >> 32)) - fV8;
                if (fIntBitsToFloat8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fIntBitsToFloat8 = 0.0f;
                }
                float fIntBitsToFloat9 = Float.intBitsToFloat((int) (dVar23.h() & 4294967295L)) - fV8;
                if (fIntBitsToFloat9 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fIntBitsToFloat9 = 0.0f;
                }
                long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fIntBitsToFloat8)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat9)) & 4294967295L);
                float fV9 = dVar23.v0(37.0f) - f5;
                if (fV9 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = fV9;
                }
                float fMin = Math.min(f2, Math.min(Float.intBitsToFloat((int) (jFloatToRawIntBits5 >> 32)) / 2.0f, Float.intBitsToFloat((int) (jFloatToRawIntBits5 & 4294967295L)) / 2.0f));
                androidx.compose.ui.graphics.drawscope.d.T(dVar23, this.b, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), jFloatToRawIntBits5, (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMin)) & 4294967295L), null, 240);
                return Unit.f87273a;
            case 28:
                androidx.compose.ui.graphics.drawscope.d dVar24 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar24.getClass();
                float fV10 = dVar24.v0(1.0f);
                float f6 = fV10 / 2.0f;
                float fIntBitsToFloat10 = Float.intBitsToFloat((int) (dVar24.h() >> 32)) - fV10;
                if (fIntBitsToFloat10 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fIntBitsToFloat10 = 0.0f;
                }
                float fIntBitsToFloat11 = Float.intBitsToFloat((int) (dVar24.h() & 4294967295L)) - fV10;
                if (fIntBitsToFloat11 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fIntBitsToFloat11 = 0.0f;
                }
                long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(fIntBitsToFloat10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat11)) & 4294967295L);
                float fV11 = dVar24.v0(37.0f) - f6;
                if (fV11 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = fV11;
                }
                float fMin2 = Math.min(f2, Math.min(Float.intBitsToFloat((int) (jFloatToRawIntBits6 >> 32)) / 2.0f, Float.intBitsToFloat((int) (jFloatToRawIntBits6 & 4294967295L)) / 2.0f));
                androidx.compose.ui.graphics.drawscope.d.T(dVar24, this.b, (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), jFloatToRawIntBits6, (((long) Float.floatToRawIntBits(fMin2)) << 32) | (((long) Float.floatToRawIntBits(fMin2)) & 4294967295L), null, 240);
                return Unit.f87273a;
            default:
                androidx.compose.ui.graphics.drawscope.d dVar25 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar25.getClass();
                float fIntBitsToFloat12 = Float.intBitsToFloat((int) (dVar25.h() >> 32)) / 2.0f;
                float fIntBitsToFloat13 = Float.intBitsToFloat((int) (dVar25.h() >> 32)) / 5.0f;
                long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(fIntBitsToFloat12)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat13)) & 4294967295L);
                long jFloatToRawIntBits8 = (((long) Float.floatToRawIntBits(fIntBitsToFloat12)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar25.h() & 4294967295L)) - fIntBitsToFloat13)) & 4294967295L);
                float fV12 = dVar25.v0(1.0f);
                long j4 = this.b;
                dVar25.w(j4, jFloatToRawIntBits7, jFloatToRawIntBits8, (496 & 8) != 0 ? 0.0f : fV12, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                dVar25.w(j4, (((long) Float.floatToRawIntBits(fIntBitsToFloat13)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat12)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar25.h() >> 32)) - fIntBitsToFloat13)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat12)) & 4294967295L), (496 & 8) != 0 ? 0.0f : dVar25.v0(1.0f), (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
                return Unit.f87273a;
        }
    }
}
