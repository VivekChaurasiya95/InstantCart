package androidx.navigation;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f11109a;
    public final Bundle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11113f;

    public z(a0 a0Var, Bundle bundle, boolean z, int i2, boolean z2, int i3) {
        this.f11109a = a0Var;
        this.b = bundle;
        this.f11110c = z;
        this.f11111d = i2;
        this.f11112e = z2;
        this.f11113f = i3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(z zVar) {
        zVar.getClass();
        boolean z = this.f11110c;
        if (z && !zVar.f11110c) {
            return 1;
        }
        if (!z && zVar.f11110c) {
            return -1;
        }
        int i2 = zVar.f11111d;
        boolean z2 = zVar.f11112e;
        Bundle bundle = zVar.b;
        int i3 = this.f11111d - i2;
        if (i3 > 0) {
            return 1;
        }
        if (i3 < 0) {
            return -1;
        }
        Bundle bundle2 = this.b;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            bundle2.getClass();
            int size = bundle2.size();
            bundle.getClass();
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z3 = this.f11112e;
        if (z3 && !z2) {
            return 1;
        }
        if (z3 || !z2) {
            return this.f11113f - zVar.f11113f;
        }
        return -1;
    }
}
