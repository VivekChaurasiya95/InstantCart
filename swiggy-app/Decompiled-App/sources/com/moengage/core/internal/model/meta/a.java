package com.moengage.core.internal.model.meta;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f24355a;
    public final Bundle b;

    public a(Uri uri, Bundle bundle) {
        this.f24355a = uri;
        this.b = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f24355a, aVar.f24355a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        Uri uri = this.f24355a;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        Bundle bundle = this.b;
        return iHashCode + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "IntentMetaData(intentUri=" + this.f24355a + ", intentExtras=" + this.b + ')';
    }
}
