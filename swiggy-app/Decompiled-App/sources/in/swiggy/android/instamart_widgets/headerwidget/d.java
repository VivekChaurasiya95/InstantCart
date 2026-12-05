package in.swiggy.android.instamart_widgets.headerwidget;

import android.graphics.Color;
import in.swiggy.android.commonsui.utils.dls.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.headerwidget.a f54588a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f54589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f54591e;

    public d(in.swiggy.android.tejas.im.headerwidget.a aVar, j jVar) {
        int color;
        this.f54588a = aVar;
        this.b = jVar;
        this.f54589c = aVar.b();
        try {
            String strA = aVar.a();
            color = Color.parseColor(strA == null ? "#333333" : strA);
        } catch (Exception unused) {
            color = Color.parseColor("#333333");
        }
        this.f54590d = color;
        this.f54591e = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 28));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Iterator it = ((List) this.f54591e.getF87262a()).iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        Iterator it = ((List) this.f54591e.getF87262a()).iterator();
        while (it.hasNext()) {
            ((a) it.next()).getClass();
        }
    }
}
