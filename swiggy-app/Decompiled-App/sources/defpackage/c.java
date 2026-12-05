package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import androidx.core.hardware.fingerprint.b;
import com.bureau.devicefingerprint.datacollectors.g;
import com.google.gson.Gson;
import com.google.mlkit.genai.common.GenAiException;
import dagger.internal.e;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import javax.inject.a;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12948a;
    public final a b;

    public /* synthetic */ c(l lVar, e eVar, int i2) {
        this.f12948a = i2;
        this.b = eVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f12948a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                Context context = (Context) aVar.get();
                Deobfuscator$devicefingerprint$Release.getString(-32158270739843L);
                context.getClass();
                x1 x1Var = new x1();
                x1Var.f91175a = context;
                return x1Var;
            case 1:
                return new n((Context) aVar.get());
            case 2:
                return new h1((Context) aVar.get());
            case 3:
                Context context2 = (Context) aVar.get();
                context2.getClass();
                com.bureau.devicefingerprint.datacollectors.a aVar2 = new com.bureau.devicefingerprint.datacollectors.a();
                aVar2.f15723a = context2;
                return aVar2;
            case 4:
                return new s1((Context) aVar.get());
            case 5:
                Context context3 = (Context) aVar.get();
                context3.getClass();
                m mVar = new m();
                mVar.f88776a = context3;
                return mVar;
            case 6:
                return new f1((ContentResolver) aVar.get());
            case 7:
                Context context4 = (Context) aVar.get();
                context4.getClass();
                return new p0(new b(context4));
            case 8:
                return new com.bureau.backendconfig.b((Context) aVar.get());
            case 9:
                return new m0((Context) aVar.get());
            case 10:
                return new n0((Context) aVar.get());
            case 11:
                Context context5 = (Context) aVar.get();
                context5.getClass();
                x0 x0Var = new x0();
                x0Var.f91174a = context5;
                Object systemService = context5.getSystemService("display");
                if (systemService != null) {
                    x0Var.b = (DisplayManager) systemService;
                    return x0Var;
                }
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.hardware.display.DisplayManager");
                return null;
            case 12:
                return new y0((Context) aVar.get());
            case 13:
                return new w1((Context) aVar.get());
            case 14:
                Context context6 = (Context) aVar.get();
                Deobfuscator$devicefingerprint$Release.getString(-46666670265731L);
                context6.getClass();
                g gVar = new g();
                gVar.f15733a = context6;
                return gVar;
            case 15:
                return new c1((Context) aVar.get());
            case 16:
                Context context7 = (Context) aVar.get();
                Deobfuscator$devicefingerprint$Release.getString(-11813010658691L);
                context7.getClass();
                e1 e1Var = new e1();
                PackageManager packageManager = context7.getPackageManager();
                Deobfuscator$devicefingerprint$Release.getString(-11847370397059L);
                packageManager.getClass();
                return e1Var;
            case 17:
                return new d((Gson) aVar.get());
            case 18:
                return new l1((Context) aVar.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new m1((Context) aVar.get());
            case 20:
                return new p1((Context) aVar.get());
            case 21:
                Context context8 = (Context) aVar.get();
                context8.getClass();
                return new com.bureau.base.a(context8);
            case 22:
                return new z1((Context) aVar.get());
            case 23:
                return new t1((Context) aVar.get());
            case 24:
                return new r0((Context) aVar.get());
            case 25:
                Context context9 = (Context) aVar.get();
                context9.getClass();
                f fVar = new f();
                fVar.f27416a = context9;
                return fVar;
            case 26:
                return new y1((Context) aVar.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new r1((Context) aVar.get());
            case 28:
                return new f2((Context) aVar.get());
            default:
                return new h2((Context) aVar.get());
        }
    }

    public /* synthetic */ c(a aVar, int i2) {
        this.f12948a = i2;
        this.b = aVar;
    }
}
