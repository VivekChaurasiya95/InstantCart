package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9258a = -1;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9259c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f9260d;

    public abstract void a(HashMap map);

    public abstract b b();

    public b c(b bVar) {
        this.f9258a = bVar.f9258a;
        this.b = bVar.b;
        this.f9259c = bVar.f9259c;
        this.f9260d = bVar.f9260d;
        return this;
    }

    public abstract void d(HashSet hashSet);

    public abstract void e(Context context, AttributeSet attributeSet);

    public void f(HashMap map) {
    }
}
