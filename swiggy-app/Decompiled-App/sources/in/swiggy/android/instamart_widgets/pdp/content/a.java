package in.swiggy.android.instamart_widgets.pdp.content;

import android.graphics.drawable.Drawable;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f54753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f54754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f54755f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f54756g;

    public a(in.swiggy.android.instamart_widgets_kit.pdp.content.a aVar, j jVar, k kVar) {
        jVar.getClass();
        kVar.getClass();
        this.f54753d = jVar;
        Lazy lazy = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 29));
        this.f54754e = lazy;
        this.f54755f = kVar.f(in.swiggy.dls.im.componentkit.c.instamart_placeholder);
        this.f54756g = ((h) lazy.getF87262a()).b(0, 0, aVar.f55044a);
    }
}
