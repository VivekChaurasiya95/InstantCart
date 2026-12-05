package com.google.android.gms.auth.api;

import com.facebook.appevents.j;
import com.google.android.gms.common.api.e;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f20380c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20381a;
    public final String b;

    static {
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
        aVar.f73254a = Boolean.FALSE;
        f20380c = new d(aVar);
    }

    public d(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar) {
        this.f20381a = ((Boolean) aVar.f73254a).booleanValue();
        this.b = (String) aVar.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return j.t(null, null) && this.f20381a == dVar.f20381a && j.t(this.b, dVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f20381a), this.b});
    }
}
