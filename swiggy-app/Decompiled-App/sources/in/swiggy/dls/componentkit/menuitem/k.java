package in.swiggy.dls.componentkit.menuitem;

import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.dls.componentkit.databinding.t2;
import in.swiggy.dls.componentkit.srp.CompactMenuItemV2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81088a;
    public final /* synthetic */ in.swiggy.dls.componentkit.srp.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f81089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f81090d;

    public /* synthetic */ k(ConstraintLayout constraintLayout, in.swiggy.dls.componentkit.srp.d dVar, boolean z, int i2) {
        this.f81088a = i2;
        this.f81090d = constraintLayout;
        this.b = dVar;
        this.f81089c = z;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i2 = this.f81088a;
        boolean z = this.f81089c;
        in.swiggy.dls.componentkit.srp.d dVar = this.b;
        ConstraintLayout constraintLayout = this.f81090d;
        switch (i2) {
            case 0:
                HorizontalMenuItemV2 horizontalMenuItemV2 = (HorizontalMenuItemV2) constraintLayout;
                int i3 = HorizontalMenuItemV2.f80945g;
                horizontalMenuItemV2.f80947c = t2.a(view);
                horizontalMenuItemV2.o(dVar, z);
                break;
            default:
                CompactMenuItemV2 compactMenuItemV2 = (CompactMenuItemV2) constraintLayout;
                int i4 = CompactMenuItemV2.f82079g;
                compactMenuItemV2.f82081c = t2.a(view);
                compactMenuItemV2.l(dVar, z);
                break;
        }
    }
}
