package in.swiggy.android.composer.feature.settings.ui;

import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import in.swiggy.android.view.g;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements in.swiggy.android.commonsui.ui.fragment.f, g, in.swiggy.android.commonsui.swipeslider.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38885a;
    public final Function0 b;

    public e() {
        this.f38885a = 1;
        this.b = new j(16);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        switch (this.f38885a) {
            case 0:
                this.b.invoke();
                break;
            default:
                this.b.invoke();
                break;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        int i2 = this.f38885a;
    }

    @Override // in.swiggy.android.commonsui.swipeslider.a
    public void k() {
        this.b.invoke();
    }

    public /* synthetic */ e(int i2, Function0 function0) {
        this.f38885a = i2;
        this.b = function0;
    }

    private final void a() {
    }

    private final void b() {
    }
}
