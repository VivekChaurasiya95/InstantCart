package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.backendconfig.models.BackendConfig;
import com.bureau.backendconfig.models.Sks;
import com.bureau.base.a;
import com.bureau.base.models.BureauConfig;
import com.google.gson.JsonObject;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.analytics.DeviceAnalyticsServiceImpl$pushEvents$2", f = "DeviceAnalyticsService.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED}, m = "invokeSuspend")
public final class protected$a0b1c2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90861a;
    public final /* synthetic */ o1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BureauConfig f90862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsonObject f90863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f90864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f90865f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public protected$a0b1c2(o1 o1Var, BureauConfig bureauConfig, JsonObject jsonObject, b bVar, String str, d dVar) {
        super(2, dVar);
        this.b = o1Var;
        this.f90862c = bureauConfig;
        this.f90863d = jsonObject;
        this.f90864e = bVar;
        this.f90865f = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new protected$a0b1c2(this.b, this.f90862c, this.f90863d, this.f90864e, this.f90865f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((protected$a0b1c2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        PackageInfo packageInfo;
        String string = "";
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f90861a;
        o1 o1Var = this.b;
        if (i2 == 0) {
            l.b(obj);
            BureauBackendConfigInternal bureauBackendConfigInternal = o1Var.f88795c;
            if (bureauBackendConfigInternal == null) {
                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-7865935713667L));
                throw null;
            }
            this.f90861a = 1;
            obj = bureauBackendConfigInternal.getBackendConfigFromCache(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-929563530627L));
                return null;
            }
            l.b(obj);
        }
        Sks sks = ((BackendConfig) obj).getFeatureFlags().getSks();
        if (sks != null && sks.getEnabled()) {
            return Unit.f87273a;
        }
        BureauConfig bureauConfig = this.f90862c;
        JsonObject jsonObject = this.f90863d;
        if (bureauConfig != null) {
            b2.z.getClass();
            if (!b2.F) {
                jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-1850594691L), bureauConfig.getCredentialId());
                jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-40505300355L), bureauConfig.getEnvironment().name());
            }
        }
        String string2 = Deobfuscator$devicefingerprint$Release.getString(-92044907907L);
        b bVar = this.f90864e;
        jsonObject.addProperty(string2, (String) bVar.f12931g);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-134994580867L), (String) bVar.f12930f);
        if (bVar.f12926a > 0) {
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-165059351939L), new Integer(bVar.f12926a));
        }
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-216598959491L), (String) bVar.f12928d);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-246663730563L), Boolean.valueOf(bVar.b));
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-268138567043L), (String) bVar.f12929e);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-289613403523L), (String) o1Var.f88796d.getF87262a());
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-328268109187L), new Long(System.currentTimeMillis()));
        String string3 = Deobfuscator$devicefingerprint$Release.getString(-371217782147L);
        String str2 = this.f90865f;
        jsonObject.addProperty(string3, str2);
        String string4 = Deobfuscator$devicefingerprint$Release.getString(-414167455107L);
        a aVar = o1Var.b;
        if (aVar == null) {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-7797216236931L));
            throw null;
        }
        try {
            Context context = aVar.f15667a;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (Throwable unused) {
                packageInfo = null;
            }
            str = packageInfo != null ? packageInfo.packageName : null;
            if (str == null) {
                str = "";
            }
        } catch (Throwable unused2) {
        }
        jsonObject.addProperty(string4, str);
        String string5 = Deobfuscator$devicefingerprint$Release.getString(-478591964547L);
        a aVar2 = o1Var.b;
        if (aVar2 == null) {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-7797216236931L));
            throw null;
        }
        jsonObject.addProperty(string5, aVar2.a());
        String string6 = Deobfuscator$devicefingerprint$Release.getString(-525836604803L);
        a aVar3 = o1Var.b;
        if (aVar3 == null) {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-7797216236931L));
            throw null;
        }
        Context context2 = aVar3.f15667a;
        try {
            ApplicationInfo applicationInfo = context2.getApplicationInfo();
            applicationInfo.getClass();
            string = applicationInfo.loadLabel(context2.getPackageManager()).toString();
        } catch (Throwable unused3) {
        }
        jsonObject.addProperty(string6, string);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-560196343171L), Build.MODEL);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-611735950723L), Build.MANUFACTURER);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-693340329347L), Build.DEVICE);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-740584969603L), String.valueOf(Build.VERSION.SDK_INT));
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-800714511747L), Build.VERSION.RELEASE);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-839369217411L), Deobfuscator$devicefingerprint$Release.getString(-903793726851L));
        o1Var.f88797e.pushEvents(str2, jsonObject);
        return Unit.f87273a;
    }
}
