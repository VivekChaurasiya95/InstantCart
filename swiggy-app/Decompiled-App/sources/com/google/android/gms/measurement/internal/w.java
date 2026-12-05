package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzpv;
import com.google.android.gms.internal.measurement.zzqz;
import com.google.android.gms.internal.measurement.zzre;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.internal.measurement.zzrx;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements z, com.google.android.material.transition.platform.a, com.google.android.material.transition.platform.c, com.google.android.play.integrity.internal.i, com.google.android.play.core.splitinstall.internal.f, com.nimbusds.jose.shaded.json.h, com.nimbusds.jose.shaded.json.g, rx.b, in.swiggy.address.requestAddress.actionHandler.a, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21693a;

    public /* synthetic */ w(int i2) {
        this.f21693a = i2;
    }

    public static void q(String str) {
        if (in.swiggy.klytics.singleton.b.f84654a == null) {
            Intrinsics.l("core");
            throw null;
        }
        com.google.android.gms.maps.l lVar = in.swiggy.klytics.singleton.a.f84653c;
        if (lVar != null) {
            ((co.touchlab.kermit.e) lVar.f21197f).f12960a = str;
        } else {
            Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
            throw null;
        }
    }

    public static void r(String str) {
        str.getClass();
        if (in.swiggy.klytics.singleton.b.f84654a == null) {
            Intrinsics.l("core");
            throw null;
        }
        com.google.android.gms.maps.l lVar = in.swiggy.klytics.singleton.a.f84653c;
        if (lVar != null) {
            ((co.touchlab.kermit.e) lVar.f21198g).f12960a = str;
        } else {
            Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
            throw null;
        }
    }

    @Override // com.google.android.play.integrity.internal.k
    public Object a() {
        switch (this.f21693a) {
            case 16:
                return new com.google.android.play.integrity.internal.t("StandardIntegrity");
            default:
                return new v(17);
        }
    }

    @Override // com.google.android.material.transition.platform.c
    public void b(RectF rectF, float f2, androidx.core.content.res.a aVar) {
        rectF.bottom -= Math.abs(aVar.f9715f - aVar.f9713d) * f2;
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public boolean c(ClassLoader classLoader, File file, File file2, boolean z) {
        return com.google.android.play.core.splitinstall.internal.o.m(classLoader, file, file2, z, new v(false, 18), "path", new x(19));
    }

    public in.swiggy.android.web.intentChooser.a d(Context context) {
        in.swiggy.android.web.intentChooser.a aVar;
        context.getClass();
        in.swiggy.android.web.intentChooser.a aVar2 = in.swiggy.android.web.intentChooser.a.f68553e;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (this) {
            aVar = in.swiggy.android.web.intentChooser.a.f68553e;
            if (aVar == null) {
                aVar = new in.swiggy.android.web.intentChooser.a(context, 12);
                in.swiggy.android.web.intentChooser.a.f68553e = aVar;
            }
        }
        return aVar;
    }

    @Override // com.nimbusds.jose.shaded.json.g
    public boolean e(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length == 0 || str.trim() != str) {
            return true;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-') {
            return true;
        }
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 == '\r' || cCharAt2 == '\n' || cCharAt2 == '\t' || cCharAt2 == ' ' || com.nimbusds.jose.shaded.json.i.b(cCharAt2) || cCharAt2 == '\b' || cCharAt2 == '\f' || cCharAt2 == '\n' || com.nimbusds.jose.shaded.json.i.c(cCharAt2)) {
                return true;
            }
        }
        return com.nimbusds.jose.shaded.json.i.a(str);
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        try {
            com.wibmo.threeds2.sdk.ui.a.w.f();
            jVar.onNext(new Boolean(true));
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.CllNative", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public com.moengage.pushbase.model.action.a g(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("name");
        Bundle bundle = null;
        if (string != null && !StringsKt.T(string)) {
            switch (string.hashCode()) {
                case -1354573786:
                    if (string.equals(FirebaseAnalytics.Param.COUPON)) {
                        com.moengage.pushbase.model.action.a aVar = new com.moengage.pushbase.model.action.a(string, jSONObject);
                        String string2 = jSONObject.getString("value");
                        string2.getClass();
                        return new com.moengage.pushbase.model.action.d(aVar, string2);
                    }
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case -1349088399:
                    if (string.equals(ComposeSessionReplayConstants.Modes.CUSTOM)) {
                        com.moengage.pushbase.model.action.a aVar2 = new com.moengage.pushbase.model.action.a(string, jSONObject);
                        String string3 = jSONObject.getString("value");
                        string3.getClass();
                        return new com.moengage.pushbase.model.action.e(aVar2, string3);
                    }
                    Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case -897610266:
                    if (string.equals("snooze")) {
                        return new com.moengage.pushbase.model.action.j(new com.moengage.pushbase.model.action.a(string, jSONObject), jSONObject.getInt("value"));
                    }
                    Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case -717304697:
                    if (string.equals("remindLater")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("kvPairs");
                        String string4 = jSONObject.getString("name");
                        string4.getClass();
                        return new com.moengage.pushbase.model.action.h(new com.moengage.pushbase.model.action.a(string4, jSONObject), jSONObject2.optInt("remindAfterHours", -1), jSONObject2.optInt("remindTomorrowAt", -1));
                    }
                    Lazy lazy4 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case 3045982:
                    if (string.equals("call")) {
                        com.moengage.pushbase.model.action.a aVar3 = new com.moengage.pushbase.model.action.a(string, jSONObject);
                        String string5 = jSONObject.getString("value");
                        string5.getClass();
                        return new com.moengage.pushbase.model.action.b(aVar3, string5);
                    }
                    Lazy lazy5 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case 3059573:
                    if (string.equals("copy")) {
                        com.moengage.pushbase.model.action.a aVar4 = new com.moengage.pushbase.model.action.a(string, jSONObject);
                        String string6 = jSONObject.getString("value");
                        string6.getClass();
                        return new com.moengage.pushbase.model.action.c(aVar4, string6);
                    }
                    Lazy lazy6 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case 109400031:
                    if (string.equals(FirebaseAnalytics.Event.SHARE)) {
                        com.moengage.pushbase.model.action.a aVar5 = new com.moengage.pushbase.model.action.a(string, jSONObject);
                        String string7 = jSONObject.getString("value");
                        string7.getClass();
                        return new com.moengage.pushbase.model.action.i(aVar5, string7);
                    }
                    Lazy lazy7 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case 110621003:
                    if (string.equals("track")) {
                        String string8 = jSONObject.getString("type");
                        if (string8 != null && !StringsKt.T(string8)) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("kvPairs");
                            if (string8.equals(LoggingConstants.THREE_DS_EVENT)) {
                                String string9 = jSONObject.getString("name");
                                string9.getClass();
                                com.moengage.pushbase.model.action.a aVar6 = new com.moengage.pushbase.model.action.a(string9, jSONObject);
                                String string10 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.getString("valueOf") : null;
                                String string11 = jSONObject.getString("value");
                                string11.getClass();
                                return new com.moengage.pushbase.model.action.k(aVar6, string8, string10, string11);
                            }
                            if (string8.equals("userAttribute") && jSONObjectOptJSONObject != null) {
                                String string12 = jSONObject.getString("name");
                                string12.getClass();
                                com.moengage.pushbase.model.action.a aVar7 = new com.moengage.pushbase.model.action.a(string12, jSONObject);
                                String string13 = jSONObjectOptJSONObject.getString("valueOf");
                                String string14 = jSONObject.getString("value");
                                string14.getClass();
                                return new com.moengage.pushbase.model.action.k(aVar7, string8, string13, string14);
                            }
                        }
                    }
                    Lazy lazy8 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                case 2102494577:
                    if (string.equals("navigate")) {
                        com.moengage.pushbase.model.action.a aVar8 = new com.moengage.pushbase.model.action.a(string, jSONObject);
                        String string15 = jSONObject.getString("type");
                        string15.getClass();
                        String string16 = jSONObject.getString("value");
                        string16.getClass();
                        if (jSONObject.has("kvPairs")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("kvPairs");
                            jSONObject3.getClass();
                            Bundle bundle2 = new Bundle();
                            try {
                                Iterator<String> itKeys = jSONObject3.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    bundle2.putString(next, jSONObject3.getString(next));
                                }
                            } catch (JSONException e2) {
                                Lazy lazy9 = com.moengage.core.internal.logger.g.f24176c;
                                com.moengage.firebase.a.q(1, e2, null, new com.moengage.core.internal.storage.preference.a(13), 4);
                            }
                            bundle = bundle2;
                        }
                        return new com.moengage.pushbase.model.action.g(aVar8, string15, string16, bundle);
                    }
                    Lazy lazy10 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
                default:
                    Lazy lazy11 = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, null, null, new com.moengage.campaigns.core.internal.utils.a(string, 24, this), 6);
                    return null;
            }
        }
        return null;
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public void h(ClassLoader classLoader, HashSet hashSet) {
        v.o(classLoader, hashSet);
    }

    @Override // com.nimbusds.jose.shaded.json.h
    public void i(StringBuilder sb, String str) {
        try {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == '\f') {
                    sb.append("\\f");
                } else if (cCharAt == '\r') {
                    sb.append("\\r");
                } else if (cCharAt == '\"') {
                    sb.append("\\\"");
                } else if (cCharAt == '/') {
                    sb.append("\\/");
                } else if (cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            sb.append("\\b");
                            break;
                        case '\t':
                            sb.append("\\t");
                            break;
                        case '\n':
                            sb.append("\\n");
                            break;
                        default:
                            if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                sb.append(cCharAt);
                            } else {
                                sb.append("\\u");
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                sb.append("0123456789ABCDEF".charAt(cCharAt & 15));
                            }
                            break;
                    }
                } else {
                    sb.append("\\\\");
                }
            }
        } catch (IOException unused) {
            kotlinx.io.a.s("Impossible Error");
        }
    }

    @Override // com.google.android.material.transition.platform.a
    public com.google.android.exoplayer2.metadata.id3.a k(float f2, float f3, float f4) {
        return new com.google.android.exoplayer2.metadata.id3.a(com.google.android.material.transition.platform.h.g(f3, f4, f2, 255, 0), 255, false);
    }

    @Override // com.google.android.material.transition.platform.c
    public androidx.core.content.res.a l(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = com.google.android.material.transition.platform.h.f(f5, f7, f3, f4, f2, true);
        float f10 = f9 / f5;
        float f11 = f9 / f7;
        return new androidx.core.content.res.a(f10, f11, f9, f6 * f10, f9, f8 * f11);
    }

    @Override // com.google.android.gms.measurement.internal.z
    public Object zza() {
        switch (this.f21693a) {
            case 0:
                return zzow.zzba();
            case 1:
                return zzow.zzar();
            case 2:
                return Boolean.valueOf(zzow.zzbc());
            case 3:
                return zzow.zzap();
            case 4:
                return Boolean.valueOf(zzre.zza());
            case 5:
                return Boolean.valueOf(zzrx.zzb());
            case 6:
                return Boolean.valueOf(zzpv.zzc());
            case 7:
                return Integer.valueOf((int) zzow.zzad());
            case 8:
                return Boolean.valueOf(zzrw.zze());
            case 9:
                return Boolean.valueOf(zzrw.zzb());
            case 10:
                return Boolean.valueOf(zzqz.zzb());
            case 11:
                return Integer.valueOf((int) zzow.zzal());
            default:
                return Boolean.valueOf(zzrl.zzi());
        }
    }

    @Override // com.google.android.material.transition.platform.c
    public boolean a(androidx.core.content.res.a aVar) {
        return aVar.f9713d > aVar.f9715f;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public void m() {
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public void n() {
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public void o() {
    }

    @Override // in.swiggy.address.requestAddress.actionHandler.a
    public void p(String str) {
    }
}
