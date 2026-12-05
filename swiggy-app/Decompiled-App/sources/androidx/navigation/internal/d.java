package androidx.navigation.internal;

import android.os.Bundle;
import androidx.navigation.l;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11013a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f11014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f11015d;

    public d(Bundle bundle) {
        bundle.getClass();
        bundle.getClass();
        this.f11013a = com.google.android.play.core.appupdate.b.m0(bundle, "nav-entry-state:id");
        this.b = com.google.android.play.core.appupdate.b.d0(bundle, "nav-entry-state:destination-id");
        this.f11014c = com.google.android.play.core.appupdate.b.k0(bundle, "nav-entry-state:args");
        this.f11015d = com.google.android.play.core.appupdate.b.k0(bundle, "nav-entry-state:saved-state");
    }

    public d(l lVar, int i2) {
        this.f11013a = lVar.f11053f;
        this.b = i2;
        c cVar = lVar.f11055h;
        this.f11014c = cVar.a();
        p0.c();
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g((Pair[]) Arrays.copyOf(new Pair[0], 0));
        this.f11015d = bundleG;
        cVar.f11007h.b(bundleG);
    }
}
