package in.swiggy.android.dogallery.views;

import android.view.View;
import com.bumptech.glide.f;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.view.DineoutToolbar;
import in.swiggy.android.view.SwiggyToolbar;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47193a;
    public final /* synthetic */ io.reactivex.functions.a b;

    public /* synthetic */ a(io.reactivex.functions.a aVar, int i2) {
        this.f47193a = i2;
        this.b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f47193a;
        io.reactivex.functions.a aVar = this.b;
        switch (i2) {
            case 0:
                int i3 = DineoutToolbarV2.V;
                f.g(aVar);
                break;
            case 1:
                int i4 = DineoutToolbarV2.V;
                f.g(aVar);
                break;
            case 2:
                if (aVar != null) {
                    try {
                        aVar.run();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                }
                break;
            case 3:
                f.g(aVar);
                break;
            case 4:
                int i5 = DineoutToolbar.A0;
                f.g(aVar);
                break;
            case 5:
                int i6 = DineoutToolbar.A0;
                f.g(aVar);
                break;
            case 6:
                int i7 = SwiggyToolbar.c0;
                f.g(aVar);
                break;
            case 7:
                int i8 = SwiggyToolbar.c0;
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                f.g(aVar);
                break;
            case 8:
                int i9 = SwiggyToolbar.c0;
                f.g(aVar);
                break;
            default:
                int i10 = SwiggyToolbar.c0;
                f.g(aVar);
                break;
        }
    }
}
