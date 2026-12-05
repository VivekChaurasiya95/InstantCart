package androidx.navigation.internal;

import android.net.Uri;
import android.os.Bundle;
import androidx.navigation.a0;
import androidx.navigation.x;
import androidx.navigation.z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f11038a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f11039c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f11040d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Lazy f11043g;

    public j(a0 a0Var) {
        this.f11038a = a0Var;
    }

    public final z a(String str) {
        x xVar;
        str.getClass();
        Lazy lazy = this.f11043g;
        if (lazy == null || (xVar = (x) lazy.getF87262a()) == null) {
            return null;
        }
        int i2 = a0.f10942f;
        Uri uriC = in.swiggy.android.nux.fragments.b.c("android-app://androidx.navigation/".concat(str));
        Bundle bundleE = xVar.e(uriC, this.f11040d);
        if (bundleE == null) {
            return null;
        }
        return new z(this.f11038a, bundleE, xVar.l(), xVar.b(uriC), false, -1);
    }
}
