package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f88780a;
    public final Intent b;

    public n(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-35276416996739L);
        context.getClass();
        this.f88780a = context;
        this.b = context.registerReceiver(null, new IntentFilter(Deobfuscator$devicefingerprint$Release.getString(-35358021375363L)));
    }

    public final int a() {
        try {
            Object systemService = this.f88780a.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-35894892287363L));
            if (systemService != null) {
                return ((BatteryManager) systemService).getIntProperty(4);
            }
            throw new NullPointerException(Deobfuscator$devicefingerprint$Release.getString(-35959316796803L));
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return 0;
        }
    }

    public final String b() {
        String string = Deobfuscator$devicefingerprint$Release.getString(-35521230132611L);
        try {
            Intent intent = this.b;
            int intExtra = intent != null ? intent.getIntExtra(Deobfuscator$devicefingerprint$Release.getString(-35525525099907L), -1) : -1;
            if (intExtra == -1) {
                return Deobfuscator$devicefingerprint$Release.getString(-35555589870979L);
            }
            switch (intExtra) {
                case 2:
                    return Deobfuscator$devicefingerprint$Release.getString(-36350158820739L);
                case 3:
                    return Deobfuscator$devicefingerprint$Release.getString(-36371633657219L);
                case 4:
                    return Deobfuscator$devicefingerprint$Release.getString(-36431763199363L);
                case 5:
                    return Deobfuscator$devicefingerprint$Release.getString(-36453238035843L);
                case 6:
                    return Deobfuscator$devicefingerprint$Release.getString(-36509072610691L);
                case 7:
                    return Deobfuscator$devicefingerprint$Release.getString(-36410288362883L);
                default:
                    return Deobfuscator$devicefingerprint$Release.getString(-36594971956611L);
            }
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }

    public final void c() {
        try {
            Intent intent = this.b;
            if (intent != null) {
                intent.getIntExtra(Deobfuscator$devicefingerprint$Release.getString(-36264259474819L), Integer.MIN_VALUE);
            }
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
    }

    public final boolean d() {
        try {
            Intent intent = this.b;
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra(Deobfuscator$devicefingerprint$Release.getString(-36229899736451L), -1)) : null;
            if (numValueOf == null || numValueOf.intValue() != 1) {
                if (numValueOf == null || numValueOf.intValue() != 2) {
                    if (numValueOf == null || numValueOf.intValue() != 4) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final int e() {
        try {
            Intent intent = this.b;
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra(Deobfuscator$devicefingerprint$Release.getString(-36315799082371L), -1)) : null;
            if (numValueOf == null || numValueOf.intValue() <= 0) {
                return 0;
            }
            return numValueOf.intValue();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }
}
