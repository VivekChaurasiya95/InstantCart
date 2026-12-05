package in.swiggy.android.perfkit.startup.internal.app_lifecycle;

import android.content.Intent;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f62062a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Intent f62065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f62066f;

    public c(boolean z, boolean z2, String str, String str2, Intent intent, long j2) {
        str2.getClass();
        this.f62062a = z;
        this.b = z2;
        this.f62063c = str;
        this.f62064d = str2;
        this.f62065e = intent;
        this.f62066f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f62062a == cVar.f62062a && this.b == cVar.b && Intrinsics.e(this.f62063c, cVar.f62063c) && Intrinsics.e(this.f62064d, cVar.f62064d) && Intrinsics.e(this.f62065e, cVar.f62065e) && this.f62066f == cVar.f62066f;
    }

    public final int hashCode() {
        int iC = w.c(Boolean.hashCode(this.f62062a) * 31, 31, this.b);
        String str = this.f62063c;
        int iB = w.b((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f62064d);
        Intent intent = this.f62065e;
        return Long.hashCode(this.f62066f) + ((iB + (intent != null ? intent.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("OnCreateRecord(sameMessage=", ", hasSavedState=", ", referrer=", this.f62062a, this.b);
        androidx.compose.ui.unit.a.z(sbQ, this.f62063c, ", activityName=", this.f62064d, ", intent=");
        sbQ.append(this.f62065e);
        sbQ.append(", start=");
        sbQ.append(this.f62066f);
        sbQ.append(")");
        return sbQ.toString();
    }
}
