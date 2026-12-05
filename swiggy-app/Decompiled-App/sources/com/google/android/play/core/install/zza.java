package com.google.android.play.core.install;

import android.content.Intent;
import com.google.android.gms.internal.ads.a;
import com.google.android.play.core.appupdate.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22672a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22675e;

    public zza(long j2, long j3, String str, int i2, int i3) {
        this.f22672a = i2;
        this.b = j2;
        this.f22673c = j3;
        this.f22674d = i3;
        if (str != null) {
            this.f22675e = str;
        } else {
            c.s("Null packageName");
            throw null;
        }
    }

    public static zza b(Intent intent, l lVar) {
        lVar.a("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        lVar.a("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
        lVar.a("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
        int intExtra = intent.getIntExtra("install.status", 0);
        return new zza(intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getStringExtra("package.name"), intExtra, intent.getIntExtra("error.code", 0));
    }

    public final int a() {
        return this.f22672a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zza) {
            zza zzaVar = (zza) obj;
            if (this.f22672a == zzaVar.f22672a && this.b == zzaVar.b && this.f22673c == zzaVar.f22673c && this.f22674d == zzaVar.f22674d && this.f22675e.equals(zzaVar.f22675e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.f22672a ^ 1000003;
        long j2 = this.b;
        long j3 = this.f22673c;
        return this.f22675e.hashCode() ^ (((((((i2 * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003) ^ this.f22674d) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallState{installStatus=");
        sb.append(this.f22672a);
        sb.append(", bytesDownloaded=");
        sb.append(this.b);
        androidx.camera.camera2.internal.l.C(this.f22673c, ", totalBytesToDownload=", ", installErrorCode=", sb);
        return a.h(sb, this.f22674d, ", packageName=", this.f22675e, "}");
    }
}
