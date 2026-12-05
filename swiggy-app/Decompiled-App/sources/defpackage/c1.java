package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.gson.internal.c;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorManager f12952a;

    public c1(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-11185945433475L);
        context.getClass();
        Object systemService = context.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-11220305171843L));
        if (systemService != null) {
            this.f12952a = (SensorManager) systemService;
        } else {
            c.s(Deobfuscator$devicefingerprint$Release.getString(-11250369942915L));
            throw null;
        }
    }

    public final List a() {
        EmptyList emptyList = EmptyList.f87280a;
        try {
            List<Sensor> sensorList = this.f12952a.getSensorList(-1);
            Deobfuscator$devicefingerprint$Release.getString(-11542427719043L);
            sensorList.getClass();
            ArrayList arrayList = new ArrayList(b0.q(sensorList, 10));
            for (Sensor sensor : sensorList) {
                String name = sensor.getName();
                Deobfuscator$devicefingerprint$Release.getString(-11735701247363L);
                name.getClass();
                String vendor = sensor.getVendor();
                Deobfuscator$devicefingerprint$Release.getString(-11770060985731L);
                vendor.getClass();
                arrayList.add(new a1(name, vendor));
            }
            return arrayList;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return emptyList;
        }
    }
}
