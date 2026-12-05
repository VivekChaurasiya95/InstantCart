package in.swiggy.android.dodigitalmenu.view;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.l;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f46289a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46291d;

    public e(l lVar, int i2, int i3) {
        this.b = lVar;
        this.f46290c = i2;
        this.f46291d = i3;
        this.f46289a = lVar;
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int a(int i2) {
        return this.f46289a.f57877a.getColor(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String b(int i2) {
        return this.f46289a.b(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String c(int i2) {
        return this.f46289a.c(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String d(int i2, Object... objArr) {
        return this.f46289a.d(i2, objArr);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int e() {
        return this.f46289a.e();
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final Drawable f(int i2) {
        return this.f46289a.f(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String g(Object[] objArr, int i2, int i3) {
        return this.f46289a.g(objArr, i2, i3);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String getString(int i2) {
        return this.f46289a.getString(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final long h() {
        return this.f46289a.h();
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final float i(int i2, int i3) {
        return this.f46289a.i(i2, i3);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String j(int i2, int i3) {
        return this.f46289a.j(i2, i3);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final float k(TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        return this.f46289a.k(textStyleV2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final String l(int i2, int i3) {
        return this.f46289a.l(i2, i3);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int m(int i2) {
        return this.f46289a.m(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int n(int i2) {
        return i2 == this.f46290c ? this.f46291d : this.b.n(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int o(int i2, String str) {
        return this.f46289a.o(i2, str);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int p() {
        return this.f46289a.p();
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int q() {
        return this.f46289a.q();
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final Uri r(int i2) {
        return this.f46289a.r(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final float s(int i2) {
        return this.f46289a.s(i2);
    }

    @Override // in.swiggy.android.mvvm.services.k
    public final int t(int i2, int i3) {
        return this.f46289a.t(i2, i3);
    }
}
