package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class e1 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w1 f11439a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11441d;

    public e1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.f11440c = true;
        this.f11441d = false;
    }

    public final int a() {
        return this.f11439a.s();
    }

    public final boolean b() {
        return this.f11439a.C();
    }

    public final boolean c() {
        return this.f11439a.z();
    }

    public final boolean e() {
        return this.f11439a.x();
    }

    public e1(int i2, int i3) {
        super(i2, i3);
        this.b = new Rect();
        this.f11440c = true;
        this.f11441d = false;
    }

    public e1(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.f11440c = true;
        this.f11441d = false;
    }

    public e1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.f11440c = true;
        this.f11441d = false;
    }

    public e1(e1 e1Var) {
        super((ViewGroup.LayoutParams) e1Var);
        this.b = new Rect();
        this.f11440c = true;
        this.f11441d = false;
    }
}
