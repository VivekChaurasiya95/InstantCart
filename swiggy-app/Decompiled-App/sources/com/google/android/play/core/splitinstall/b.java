package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import android.os.Bundle;
import defpackage.w;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22762a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f22764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f22765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f22766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f22767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f22768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f22769i;

    public b(int i2, int i3, int i4, long j2, long j3, List list, List list2, PendingIntent pendingIntent, List list3) {
        this.f22762a = i2;
        this.b = i3;
        this.f22763c = i4;
        this.f22764d = j2;
        this.f22765e = j3;
        this.f22766f = list;
        this.f22767g = list2;
        this.f22768h = pendingIntent;
        this.f22769i = list3;
    }

    public static b a(int i2, int i3, int i4, long j2, long j3, List list, List list2) {
        if (i3 != 8) {
            return new b(i2, i3, i4, j2, j3, list, list2, null, null);
        }
        com.google.gson.internal.c.t("REQUIRES_USER_CONFIRMATION state not supported.");
        return null;
    }

    public static b d(Bundle bundle) {
        return new b(bundle.getInt("session_id"), bundle.getInt("status"), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    public final int b() {
        return this.b;
    }

    public final List c() {
        return this.f22769i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f22762a == bVar.f22762a && this.b == bVar.b && this.f22763c == bVar.f22763c && this.f22764d == bVar.f22764d && this.f22765e == bVar.f22765e) {
                List list = bVar.f22766f;
                List list2 = this.f22766f;
                if (list2 != null ? list2.equals(list) : list == null) {
                    List list3 = bVar.f22767g;
                    List list4 = this.f22767g;
                    if (list4 != null ? list4.equals(list3) : list3 == null) {
                        PendingIntent pendingIntent = bVar.f22768h;
                        PendingIntent pendingIntent2 = this.f22768h;
                        if (pendingIntent2 != null ? pendingIntent2.equals(pendingIntent) : pendingIntent == null) {
                            List list5 = bVar.f22769i;
                            List list6 = this.f22769i;
                            if (list6 != null ? list6.equals(list5) : list5 == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = ((((this.f22762a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.f22763c;
        long j2 = this.f22764d;
        long j3 = j2 ^ (j2 >>> 32);
        long j4 = this.f22765e;
        long j5 = (j4 >>> 32) ^ j4;
        List list = this.f22766f;
        int iHashCode = ((((((i2 * 1000003) ^ ((int) j3)) * 1000003) ^ ((int) j5)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f22767g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.f22768h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.f22769i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f22766f);
        String strValueOf2 = String.valueOf(this.f22767g);
        String strValueOf3 = String.valueOf(this.f22768h);
        String strValueOf4 = String.valueOf(this.f22769i);
        StringBuilder sbU = w.u("SplitInstallSessionState{sessionId=", ", status=", this.f22762a, this.b, ", errorCode=");
        sbU.append(this.f22763c);
        sbU.append(", bytesDownloaded=");
        sbU.append(this.f22764d);
        androidx.camera.camera2.internal.l.C(this.f22765e, ", totalBytesToDownload=", ", moduleNamesNullable=", sbU);
        androidx.compose.ui.unit.a.z(sbU, strValueOf, ", languagesNullable=", strValueOf2, ", resolutionIntent=");
        return androidx.camera.camera2.internal.l.w(sbU, strValueOf3, ", splitFileIntents=", strValueOf4, "}");
    }
}
