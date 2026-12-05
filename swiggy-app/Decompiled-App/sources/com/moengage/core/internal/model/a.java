package com.moengage.core.internal.model;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24198a;
    public final Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f24199c;

    public a(Uri uri, String str, Bundle bundle) {
        this.f24198a = str;
        this.b = uri;
        this.f24199c = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24198a.equals(aVar.f24198a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f24199c, aVar.f24199c);
    }

    public final int hashCode() {
        int iHashCode = this.f24198a.hashCode() * 31;
        Uri uri = this.b;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        Bundle bundle = this.f24199c;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "ActivityMetaData(activityName=" + this.f24198a + ", intentUri=" + this.b + ", intentExtras=" + this.f24199c + ')';
    }
}
