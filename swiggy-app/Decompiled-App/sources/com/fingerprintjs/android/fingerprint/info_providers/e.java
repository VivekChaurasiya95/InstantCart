package com.fingerprintjs.android.fingerprint.info_providers;

import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements d, h, s {
    public String a() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, CpuInfoProviderImpl$abiType$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String b() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, OsBuildInfoProviderImpl$androidVersion$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public int c() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, CpuInfoProviderImpl$coresCount$1.b);
        if (objG instanceof Result.Failure) {
            objG = 0;
        }
        return ((Number) objG).intValue();
    }

    public Map d() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new CpuInfoProviderImpl$cpuInfo$1(0));
        Map mapC = p0.c();
        if (objG instanceof Result.Failure) {
            objG = mapC;
        }
        return (Map) objG;
    }

    public g e() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new CpuInfoProviderImpl$cpuInfoV2$1(0));
        g gVar = g.f16445c;
        if (objG instanceof Result.Failure) {
            objG = gVar;
        }
        return (g) objG;
    }

    public String f() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, OsBuildInfoProviderImpl$fingerprint$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public List g() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new CameraInfoProviderImpl$getCameraInfo$1(0));
        EmptyList emptyList = EmptyList.f87280a;
        if (objG instanceof Result.Failure) {
            objG = emptyList;
        }
        return (List) objG;
    }

    public String h() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, OsBuildInfoProviderImpl$kernelVersion$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String i() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, OsBuildInfoProviderImpl$manufacturerName$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String j() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, OsBuildInfoProviderImpl$modelName$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String k() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, OsBuildInfoProviderImpl$sdkVersion$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }
}
