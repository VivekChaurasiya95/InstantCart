package androidx.camera.core.streamsharing;

import android.content.SharedPreferences;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.s1;
import androidx.compose.animation.core.d2;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy;
import in.swiggy.koordinates.compass.directions.dataSource.storage.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.k;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f1917a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1918c;

    public h(long j2, coil.memory.f fVar) {
        this.f1917a = j2;
        this.b = fVar;
        d2 d2Var = new d2();
        d2Var.f2507d = this;
        d2Var.f2506c = new LinkedHashMap(0, 0.75f, true);
        d2Var.f2505a = j2;
        if (j2 > 0) {
            this.f1918c = d2Var;
        } else {
            com.google.gson.internal.c.t("maxSize <= 0");
            throw null;
        }
    }

    @Override // androidx.camera.core.impl.m
    public s1 b() {
        return (s1) this.f1918c;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$FlashState c() {
        m mVar = (m) this.b;
        return mVar != null ? mVar.c() : CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    public void d(long j2, long j3) {
        ((androidx.compose.ui.input.pointer.util.d) this.b).a(j2, Float.intBitsToFloat((int) (j3 >> 32)));
        ((androidx.compose.ui.input.pointer.util.d) this.f1918c).a(j2, Float.intBitsToFloat((int) (j3 & 4294967295L)));
    }

    public in.swiggy.koordinates.compass.directions.api.b e(String str, j jVar) {
        Object failure;
        Object failure2;
        try {
            k kVar = Result.b;
            Instant instant = Instant.f87569c;
            failure = kotlin.time.m.b(str).toInstant();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        Instant instant2 = (Instant) failure;
        try {
            Instant instant3 = Instant.f87569c;
            failure2 = kotlin.jvm.internal.m.P(jVar.f84937c);
        } catch (Throwable th2) {
            k kVar3 = Result.b;
            failure2 = new Result.Failure(th2);
        }
        if (failure2 instanceof Result.Failure) {
            failure2 = null;
        }
        Instant instant4 = (Instant) failure2;
        if (instant2 == null) {
            return new in.swiggy.koordinates.compass.directions.api.b("invalid_request_time_format");
        }
        if (instant4 == null) {
            return new in.swiggy.koordinates.compass.directions.api.b("invalid_cache_time_format");
        }
        kotlin.time.e eVar = kotlin.time.f.b;
        if (kotlin.time.f.c(kotlin.time.f.j(com.google.android.play.core.appupdate.b.K0(instant2.f87571a - instant4.f87571a, DurationUnit.SECONDS), com.google.android.play.core.appupdate.b.J0(instant2.b - instant4.b, DurationUnit.NANOSECONDS)), this.f1917a) > 0) {
            return new in.swiggy.koordinates.compass.directions.api.b("cache_expired");
        }
        return null;
    }

    public Unit f(String str) {
        Object failure;
        Object f87262a;
        in.swiggy.koordinates.compass.directions.dataSource.storage.a aVar = (in.swiggy.koordinates.compass.directions.dataSource.storage.a) this.b;
        try {
            k kVar = Result.b;
            Instant instant = Instant.f87569c;
            failure = kotlin.time.m.b(str).toInstant();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        if (((Instant) failure) == null) {
            return Unit.f87273a;
        }
        in.swiggy.android.track.viewmodels.v3.directions.a aVar2 = (in.swiggy.android.track.viewmodels.v3.directions.a) aVar;
        aVar2.getClass();
        ArrayList<Pair> arrayList = new ArrayList();
        Map<String, ?> all = ((SharedPreferences) ((Lazy) aVar2.f67855a).getF87262a()).getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Object value = entry.getValue();
            String str2 = value instanceof String ? (String) value : null;
            if (str2 != null) {
                arrayList.add(new Pair(entry.getKey(), str2));
            }
        }
        for (Pair pair : arrayList) {
            String str3 = (String) pair.f87263a;
            String str4 = (String) pair.b;
            try {
                r rVar = (r) this.f1918c;
                rVar.getClass();
                if (e(str, (j) rVar.b(str4, j.Companion.serializer())) != null) {
                    aVar2.getClass();
                    str3.getClass();
                    f87262a = ((Lazy) aVar2.f67855a).getF87262a();
                    androidx.compose.ui.unit.a.s((SharedPreferences) f87262a, str3);
                }
            } catch (Exception unused) {
                aVar2.getClass();
                str3.getClass();
                f87262a = ((Lazy) aVar2.f67855a).getF87262a();
            }
        }
        return Unit.f87273a;
    }

    public void g(coil3.memory.a aVar, coil3.j jVar, Map map, long j2) {
        d2 d2Var = (d2) this.f1918c;
        long j3 = d2Var.f2505a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) d2Var.f2506c;
        if (j2 > j3) {
            Object objRemove = linkedHashMap.remove(aVar);
            if (objRemove != null) {
                d2Var.b = d2Var.i() - d2Var.l(aVar, objRemove);
                d2Var.h(aVar, objRemove, null);
            }
            ((coil.memory.f) this.b).e(aVar, jVar, map, j2);
            return;
        }
        coil3.memory.e eVar = new coil3.memory.e(jVar, map, j2);
        Object objPut = linkedHashMap.put(aVar, eVar);
        d2Var.b = d2Var.l(aVar, eVar) + d2Var.i();
        if (objPut != null) {
            d2Var.b = d2Var.i() - d2Var.l(aVar, objPut);
            d2Var.h(aVar, objPut, eVar);
        }
        d2Var.m(d2Var.f2505a);
    }

    @Override // androidx.camera.core.impl.m
    public long getTimestamp() {
        m mVar = (m) this.b;
        if (mVar != null) {
            return mVar.getTimestamp();
        }
        long j2 = this.f1917a;
        if (j2 != -1) {
            return j2;
        }
        defpackage.e.f("No timestamp is available.");
        return 0L;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AfState o() {
        m mVar = (m) this.b;
        return mVar != null ? mVar.o() : CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AwbState r() {
        m mVar = (m) this.b;
        return mVar != null ? mVar.r() : CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AeState x() {
        m mVar = (m) this.b;
        return mVar != null ? mVar.x() : CameraCaptureMetaData$AeState.UNKNOWN;
    }

    public h(in.swiggy.koordinates.compass.directions.dataSource.storage.a aVar, long j2) {
        aVar.getClass();
        this.b = aVar;
        this.f1917a = j2;
        this.f1918c = s.a(new in.swiggy.dls.do_component_kit.offerwidget.v1.b(10));
    }

    public h() {
        VelocityTracker1D$Strategy velocityTracker1D$Strategy = VelocityTracker1D$Strategy.Lsq2;
        this.b = new androidx.compose.ui.input.pointer.util.d(false, velocityTracker1D$Strategy);
        this.f1918c = new androidx.compose.ui.input.pointer.util.d(false, velocityTracker1D$Strategy);
    }

    public h(m mVar, s1 s1Var, long j2) {
        this.b = mVar;
        this.f1918c = s1Var;
        this.f1917a = j2;
    }
}
