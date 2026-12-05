package in.swiggy.android.dodineoutwidgets.views;

import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47029a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f47030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f47031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f47032e;

    public /* synthetic */ a(int i2, b bVar, View view, int i3) {
        this.b = i2;
        this.f47031d = bVar;
        this.f47032e = view;
        this.f47030c = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f47029a;
        int i3 = this.f47030c;
        int i4 = this.b;
        View view = this.f47032e;
        FrameLayout frameLayout = this.f47031d;
        switch (i2) {
            case 0:
                b bVar = (b) frameLayout;
                if (i4 == bVar.f47038g) {
                    view.animate().setStartDelay(0L);
                    view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.setAlpha(1.0f);
                    if (Intrinsics.e(view.getParent(), bVar)) {
                        bVar.removeView(view);
                    }
                    bVar.b = i3;
                    bVar.f47039h = false;
                    if (bVar.isAttachedToWindow()) {
                        bVar.c();
                    }
                } else {
                    bVar.f47039h = false;
                }
                break;
            default:
                InstamartCartCroutonV2.m(frameLayout, (InstamartCartCroutonV2) view, i4, i3);
                break;
        }
    }

    public /* synthetic */ a(FrameLayout frameLayout, InstamartCartCroutonV2 instamartCartCroutonV2, int i2, int i3) {
        this.f47031d = frameLayout;
        this.f47032e = instamartCartCroutonV2;
        this.b = i2;
        this.f47030c = i3;
    }
}
