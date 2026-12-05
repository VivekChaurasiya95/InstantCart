package in.swiggy.android.widget.commons.commons.grid.viewmodels.base;

import in.swiggy.android.listingkit.interfaces.c;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.widget.commons.d;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends d implements r, c, in.swiggy.android.listingkit.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69570a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f69572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f69573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f69574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f69575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f69576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f69577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f69578j;

    public b(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
        aVar.getClass();
        str.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        this.f69570a = aVar;
        this.b = str;
        this.f69571c = str2;
        this.f69572d = str3;
        this.f69573e = str4;
        this.f69574f = str5;
        this.f69575g = str6;
        this.f69576h = i2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public String B() {
        return this.f69572d;
    }

    public void F0(Map map) {
        I0(map);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.f69573e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.f69574f;
    }

    public void I0(Map map) {
        m(map);
    }

    public boolean K() {
        return this.f69577i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.f69571c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
        this.f69578j = z;
    }

    public Integer getPosition() {
        return Integer.valueOf(this.f69576h);
    }

    public void j0() {
        this.f69577i = true;
    }

    public in.swiggy.android.analytics.interfaces.a k() {
        return this.f69570a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public String o2() {
        return this.f69575g;
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final boolean v() {
        if (K()) {
            return false;
        }
        in.swiggy.android.cappingsdk.a aVarX = x();
        return (aVarX != null ? aVarX.f30836c : null) != null;
    }

    public in.swiggy.android.cappingsdk.a x() {
        return null;
    }
}
