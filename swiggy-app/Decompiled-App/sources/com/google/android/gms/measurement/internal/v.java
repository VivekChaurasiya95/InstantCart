package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Process;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzqb;
import com.google.android.gms.internal.measurement.zzqg;
import com.google.android.gms.internal.measurement.zzqs;
import com.google.android.gms.internal.measurement.zzqz;
import com.google.android.gms.internal.measurement.zzrk;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrq;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.internal.measurement.zzsc;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public /* synthetic */ class v implements z, com.google.android.material.transition.platform.a, com.google.android.play.core.splitinstall.internal.f, com.nimbusds.jose.shaded.json.g, rx.e, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21671a;

    public v(boolean z, int i2) {
        this.f21671a = i2;
        switch (i2) {
            case 18:
                break;
            default:
                defpackage.w.l("UID: [", "]  PID: [", Process.myUid(), Process.myPid(), "] ").concat("IntegrityDialogWrapper");
                break;
        }
    }

    public static in.swiggy.android.analytics.gtm.c n(in.swiggy.android.analytics.gtm.c cVar, HighPriorityMetaData highPriorityMetaData, Restaurant restaurant) {
        String string;
        Map<String, String> context;
        Map<String, String> extraParams;
        cVar.getClass();
        if (restaurant != null && highPriorityMetaData != null && (extraParams = highPriorityMetaData.getExtraParams()) != null) {
            String strO = restaurant.o();
            if (strO != null && !StringsKt.T(strO)) {
                extraParams.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_VALUES, String.valueOf(restaurant.o()));
            }
            String strX = com.bumptech.glide.f.x(restaurant);
            if (androidx.transition.o.A(strX)) {
                extraParams.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.DISCOUNT_TAGS, strX);
            }
            String strH = restaurant.h();
            if (strH == null) {
                strH = "";
            }
            if (!StringsKt.T(strH)) {
                String strH2 = restaurant.h();
                extraParams.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.LM, strH2 != null ? strH2 : "");
            }
        }
        if (highPriorityMetaData == null || (context = highPriorityMetaData.getContext()) == null) {
            string = "-";
        } else {
            string = JSONObjectInstrumentation.toString(new JSONObject(kotlin.collections.p0.o(context)));
            string.getClass();
        }
        return new in.swiggy.android.analytics.gtm.c(cVar.f30020f, cVar.f30021g, cVar.f30022h, (int) cVar.f30023i, string, highPriorityMetaData != null ? highPriorityMetaData.getExtraParams() : null, cVar.f30016a, cVar.b, cVar.f30017c, cVar.f30018d);
    }

    public static void o(ClassLoader classLoader, HashSet hashSet) {
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.P(classLoader, hashSet, new w(19));
    }

    public ApiException a(Bundle bundle) {
        int i2 = bundle.getInt("error");
        if (i2 == 0) {
            return null;
        }
        return new StandardIntegrityException(i2, null);
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public boolean c(ClassLoader classLoader, File file, File file2, boolean z) {
        switch (this.f21671a) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return com.google.android.play.core.splitinstall.internal.o.m(classLoader, file, file2, z, new v(false, 18), "zip", new x(17));
            default:
                return com.google.android.play.core.splitinstall.internal.o.m(classLoader, file, file2, z, new v(false, 18), "path", new x(19));
        }
    }

    @Override // rx.e
    public void d() {
        int i2 = this.f21671a;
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
        if (com.nimbusds.jose.shaded.json.i.b(cCharAt) || com.nimbusds.jose.shaded.json.i.c(cCharAt)) {
            return true;
        }
        for (int i2 = 1; i2 < length; i2++) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 == '}' || cCharAt2 == ']' || cCharAt2 == ',' || cCharAt2 == ':' || com.nimbusds.jose.shaded.json.i.c(cCharAt2)) {
                return true;
            }
        }
        if (com.nimbusds.jose.shaded.json.i.a(str)) {
            return true;
        }
        char cCharAt3 = str.charAt(0);
        if ((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '-') {
            int i3 = 1;
            while (i3 < length) {
                cCharAt3 = str.charAt(i3);
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    break;
                }
                i3++;
            }
            if (i3 == length) {
                return true;
            }
            if (cCharAt3 == '.') {
                i3++;
            }
            while (i3 < length) {
                cCharAt3 = str.charAt(i3);
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    break;
                }
                i3++;
            }
            if (i3 == length) {
                return true;
            }
            if (cCharAt3 == 'E' || cCharAt3 == 'e') {
                int i4 = i3 + 1;
                if (i4 == length) {
                    return false;
                }
                char cCharAt4 = str.charAt(i4);
                if (cCharAt4 == '+' || cCharAt4 == '-') {
                    i3 += 2;
                    str.charAt(i3);
                } else {
                    i3 = i4;
                }
            }
            if (i3 == length) {
                return false;
            }
            while (i3 < length) {
                char cCharAt5 = str.charAt(i3);
                if (cCharAt5 < '0' || cCharAt5 > '9') {
                    break;
                }
                i3++;
            }
            if (i3 == length) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public void h(ClassLoader classLoader, HashSet hashSet) {
        switch (this.f21671a) {
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.P(classLoader, hashSet, new w(18));
                break;
            default:
                o(classLoader, hashSet);
                break;
        }
    }

    @Override // com.google.android.material.transition.platform.a
    public com.google.android.exoplayer2.metadata.id3.a k(float f2, float f3, float f4) {
        switch (this.f21671a) {
            case 14:
                return new com.google.android.exoplayer2.metadata.id3.a(255, com.google.android.material.transition.platform.h.g(f3, f4, f2, 0, 255), true);
            default:
                float fA = androidx.appcompat.widget.a1.a(f4, f3, 0.35f, f3);
                return new com.google.android.exoplayer2.metadata.id3.a(com.google.android.material.transition.platform.h.g(f3, fA, f2, 255, 0), com.google.android.material.transition.platform.h.g(fA, f4, f2, 0, 255), false);
        }
    }

    @Override // rx.e
    public void onError(Throwable th) {
        int i2 = this.f21671a;
    }

    @Override // rx.e
    public void onNext(Object obj) {
        int i2 = this.f21671a;
    }

    @Override // com.google.android.gms.measurement.internal.z
    public Object zza() {
        switch (this.f21671a) {
            case 0:
                return zzow.zzaw();
            case 1:
                return zzow.zzax();
            case 2:
                return Long.valueOf(zzow.zzw());
            case 3:
                return Boolean.valueOf(zzrk.zza());
            case 4:
                return Boolean.valueOf(zzqb.zzc());
            case 5:
                return Boolean.valueOf(zzsc.zza());
            case 6:
                return Boolean.valueOf(zzpd.zze());
            case 7:
                return Boolean.valueOf(zzrq.zzb());
            case 8:
                return Boolean.valueOf(zzrw.zzd());
            case 9:
                return Boolean.valueOf(zzqg.zza());
            case 10:
                return Boolean.valueOf(zzqs.zzb());
            case 11:
                return Boolean.valueOf(zzqz.zzc());
            default:
                return Boolean.valueOf(zzrl.zzh());
        }
    }

    private final void b() {
    }

    private final void f() {
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
    }

    private final void g(Throwable th) {
    }

    private final void i(Throwable th) {
    }

    private final void l(Object obj) {
    }

    private final void m(Object obj) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v() {
        this(false, 16);
        this.f21671a = 16;
    }

    public /* synthetic */ v(int i2) {
        this.f21671a = i2;
    }
}
