package in.swiggy.android.compose.screen.host;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k7 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35156a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35157c;

    public /* synthetic */ k7(int i2, long j2, long j3) {
        this.f35156a = i2;
        this.b = j2;
        this.f35157c = j3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        long j2;
        int i2 = this.f35156a;
        long j3 = this.f35157c;
        long j4 = this.b;
        switch (i2) {
            case 0:
                long j5 = this.b;
                long j6 = this.f35157c;
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.work.impl.model.z zVarX0 = dVar.x0();
                long jY = zVarX0.y();
                zVarX0.k().save();
                try {
                    androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) zVarX0.b;
                    androidx.work.impl.model.z zVar = (androidx.work.impl.model.z) vVar.b;
                    vVar.x(Float.intBitsToFloat((int) (zVar.y() >> 32)) / 20.0f, Float.intBitsToFloat((int) (zVar.y() & 4294967295L)) / 20.0f, 0L);
                    androidx.compose.ui.graphics.drawscope.d.j0(dVar, l7.f35203a, j5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                    j2 = jY;
                    try {
                        androidx.compose.ui.graphics.drawscope.d.j0(dVar, l7.b, j6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                        defpackage.w.C(zVarX0, j2);
                        return Unit.f87273a;
                    } catch (Throwable th) {
                        th = th;
                        defpackage.w.C(zVarX0, j2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j2 = jY;
                }
                break;
            case 1:
                androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("SELECT * FROM screenshot_queue WHERE expiresAtMs <= ? AND (state != ? OR updatedAtMs < ?)");
                try {
                    cVarU1.b(1, j4);
                    cVarU1.y(2, "UPLOADING");
                    cVarU1.b(3, j3);
                    int iS = com.facebook.appevents.internal.e.s(cVarU1, "id");
                    int iS2 = com.facebook.appevents.internal.e.s(cVarU1, "filePath");
                    int iS3 = com.facebook.appevents.internal.e.s(cVarU1, "fileSizeBytes");
                    int iS4 = com.facebook.appevents.internal.e.s(cVarU1, "mimeType");
                    int iS5 = com.facebook.appevents.internal.e.s(cVarU1, "state");
                    int iS6 = com.facebook.appevents.internal.e.s(cVarU1, "attemptCount");
                    int iS7 = com.facebook.appevents.internal.e.s(cVarU1, "createdAtMs");
                    int iS8 = com.facebook.appevents.internal.e.s(cVarU1, "updatedAtMs");
                    int iS9 = com.facebook.appevents.internal.e.s(cVarU1, "expiresAtMs");
                    int iS10 = com.facebook.appevents.internal.e.s(cVarU1, "sessionId");
                    int iS11 = com.facebook.appevents.internal.e.s(cVarU1, "metadataJson");
                    ArrayList arrayList = new ArrayList();
                    while (cVarU1.s1()) {
                        arrayList.add(new in.swiggy.android.screenshotcapture.internal.store.db.d(cVarU1.R0(iS), cVarU1.R0(iS2), cVarU1.getLong(iS3), cVarU1.R0(iS4), cVarU1.R0(iS5), (int) cVarU1.getLong(iS6), cVarU1.getLong(iS7), cVarU1.getLong(iS8), cVarU1.getLong(iS9), cVarU1.R0(iS10), cVarU1.R0(iS11)));
                    }
                    cVarU1.close();
                    return arrayList;
                } catch (Throwable th3) {
                    cVarU1.close();
                    throw th3;
                }
            case 2:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU2 = aVar2.u1("UPDATE screenshot_queue SET state = ?, updatedAtMs = ? WHERE state = ? AND updatedAtMs < ?");
                try {
                    cVarU2.y(1, "PENDING");
                    cVarU2.b(2, j4);
                    cVarU2.y(3, "UPLOADING");
                    cVarU2.b(4, j3);
                    cVarU2.s1();
                    return Integer.valueOf(androidx.room.util.a.c(aVar2));
                } finally {
                    cVarU2.close();
                }
            case 3:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar2.h() >> 32)) / 35.0f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)) / 18.0f;
                androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                lVarA.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2 * 6.0f);
                float f2 = fIntBitsToFloat * 0.879f;
                lVarA.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2 * 3.172f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2 * 1.757f, f2, fIntBitsToFloat2 * 0.879f);
                float f3 = fIntBitsToFloat * 1.757f;
                float f4 = fIntBitsToFloat * 3.172f;
                float f5 = fIntBitsToFloat * 6.0f;
                lVarA.f(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA.h(34.0f * fIntBitsToFloat, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                float f6 = fIntBitsToFloat2 * 18.0f;
                lVarA.h(31.5f * fIntBitsToFloat, f6);
                lVarA.h(f5, f6);
                lVarA.f(f4, f6, f3, f6, f2, fIntBitsToFloat2 * 17.121f);
                lVarA.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2 * 16.243f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2 * 14.828f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2 * 12.0f);
                lVarA.e();
                androidx.compose.ui.graphics.l lVarA2 = androidx.compose.ui.graphics.p.a();
                lVarA2.i(fIntBitsToFloat * 33.8f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA2.h(fIntBitsToFloat * 35.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA2.h(fIntBitsToFloat * 32.5f, f6);
                lVarA2.h(fIntBitsToFloat * 31.3f, f6);
                lVarA2.e();
                androidx.compose.ui.graphics.drawscope.d.j0(dVar2, lVarA, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                androidx.compose.ui.graphics.drawscope.d.j0(dVar2, lVarA2, this.f35157c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 4:
                androidx.compose.ui.graphics.drawscope.d dVar3 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar3.getClass();
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar3.h() >> 32)) / 35.0f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (dVar3.h() & 4294967295L)) / 18.0f;
                androidx.compose.ui.graphics.l lVarA3 = androidx.compose.ui.graphics.p.a();
                lVarA3.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4 * 6.0f);
                float f7 = fIntBitsToFloat3 * 0.879f;
                lVarA3.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4 * 3.172f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4 * 1.757f, f7, fIntBitsToFloat4 * 0.879f);
                float f8 = fIntBitsToFloat3 * 1.757f;
                float f9 = fIntBitsToFloat3 * 3.172f;
                float f10 = fIntBitsToFloat3 * 6.0f;
                lVarA3.f(f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA3.h(34.0f * fIntBitsToFloat3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                float f11 = fIntBitsToFloat4 * 18.0f;
                lVarA3.h(31.5f * fIntBitsToFloat3, f11);
                lVarA3.h(f10, f11);
                lVarA3.f(f9, f11, f8, f11, f7, fIntBitsToFloat4 * 17.121f);
                lVarA3.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4 * 16.243f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4 * 14.828f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat4 * 12.0f);
                lVarA3.e();
                androidx.compose.ui.graphics.l lVarA4 = androidx.compose.ui.graphics.p.a();
                lVarA4.i(fIntBitsToFloat3 * 33.8f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA4.h(fIntBitsToFloat3 * 35.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA4.h(fIntBitsToFloat3 * 32.5f, f11);
                lVarA4.h(fIntBitsToFloat3 * 31.3f, f11);
                lVarA4.e();
                androidx.compose.ui.graphics.drawscope.d.j0(dVar3, lVarA3, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                androidx.compose.ui.graphics.drawscope.d.j0(dVar3, lVarA4, this.f35157c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.graphics.drawscope.d dVar4 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar4.getClass();
                androidx.compose.ui.graphics.l lVarA5 = androidx.compose.ui.graphics.p.a();
                lVarA5.i((Float.intBitsToFloat((int) (dVar4.h() >> 32)) * 3.0f) / 43.0f, Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) / 19.0f);
                lVarA5.h(Float.intBitsToFloat((int) (dVar4.h() >> 32)), Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) / 19.0f);
                lVarA5.h((Float.intBitsToFloat((int) (dVar4.h() >> 32)) * 41.0f) / 43.0f, Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)));
                lVarA5.h(Float.intBitsToFloat((int) (dVar4.h() >> 32)) / 43.0f, Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)));
                lVarA5.e();
                androidx.compose.ui.graphics.drawscope.d.j0(dVar4, lVarA5, this.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                androidx.compose.ui.graphics.l lVarA6 = androidx.compose.ui.graphics.p.a();
                lVarA6.i((Float.intBitsToFloat((int) (dVar4.h() >> 32)) * 2.0f) / 43.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA6.h((Float.intBitsToFloat((int) (dVar4.h() >> 32)) * 42.0f) / 43.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                lVarA6.h((Float.intBitsToFloat((int) (dVar4.h() >> 32)) * 40.0f) / 43.0f, (Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) * 18.0f) / 19.0f);
                lVarA6.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (Float.intBitsToFloat((int) (dVar4.h() & 4294967295L)) * 18.0f) / 19.0f);
                lVarA6.e();
                androidx.compose.ui.graphics.drawscope.d.j0(dVar4, lVarA6, this.f35157c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                return Unit.f87273a;
            default:
                long j7 = this.b;
                long j8 = this.f35157c;
                androidx.compose.ui.graphics.drawscope.d dVar5 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar5.getClass();
                androidx.work.impl.model.z zVarX1 = dVar5.x0();
                long jY2 = zVarX1.y();
                zVarX1.k().save();
                try {
                    androidx.appcompat.app.v vVar2 = (androidx.appcompat.app.v) zVarX1.b;
                    androidx.work.impl.model.z zVar2 = (androidx.work.impl.model.z) vVar2.b;
                    vVar2.x(Float.intBitsToFloat((int) (zVar2.y() >> 32)) / 28.0f, Float.intBitsToFloat((int) (zVar2.y() & 4294967295L)) / 28.0f, 0L);
                    androidx.compose.ui.graphics.drawscope.d.j0(dVar5, in.swiggy.android.widget.menu.header.compose.b.b, j7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 60);
                    androidx.compose.ui.graphics.drawscope.d.j0(dVar5, in.swiggy.android.widget.menu.header.compose.b.f75380c, j8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(2.275f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 1, null, 22), 52);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVarX1, jY2);
                }
        }
    }
}
