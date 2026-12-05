package com.google.android.gms.auth.api;

import android.os.Bundle;
import com.facebook.appevents.j;
import com.google.android.gms.common.api.e;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements e {
    public static final c b = new c(new Bundle());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f20379a;

    public /* synthetic */ c(Bundle bundle) {
        this.f20379a = bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        Bundle bundle = ((c) obj).f20379a;
        Bundle bundle2 = this.f20379a;
        if (bundle2.size() != bundle.size()) {
            return false;
        }
        Set<String> setKeySet = bundle2.keySet();
        if (!setKeySet.containsAll(bundle.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!j.t(bundle2.get(str), bundle.get(str))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20379a});
    }
}
