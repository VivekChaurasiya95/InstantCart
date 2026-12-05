package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.view.View;
import android.view.ViewStub;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commonapp.databinding.a7;
import in.swiggy.android.instamartcommons.databinding.k;
import in.swiggy.android.instamartcommons.databinding.l;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55093a;
    public final /* synthetic */ SplitPageOverlayFragment b;

    public /* synthetic */ a(SplitPageOverlayFragment splitPageOverlayFragment, int i2) {
        this.f55093a = i2;
        this.b = splitPageOverlayFragment;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        androidx.compose.runtime.internal.b bVar;
        androidx.compose.runtime.internal.b bVar2;
        RecyclerView recyclerView;
        int i2 = this.f55093a;
        Pair pair = null;
        SplitPageOverlayFragment splitPageOverlayFragment = this.b;
        switch (i2) {
            case 0:
                dagger.a aVar = splitPageOverlayFragment.U1;
                if (aVar == null) {
                    Intrinsics.l("commonAppUtil");
                    throw null;
                }
                in.swiggy.android.discovery.usecases.g gVar = (in.swiggy.android.discovery.usecases.g) aVar.get();
                k kVarA1 = splitPageOverlayFragment.A1();
                z zVar = (kVarA1 == null || (bVar = kVarA1.A) == null) ? null : (z) bVar.b;
                gVar.getClass();
                if (zVar instanceof a7) {
                    a7 a7Var = (a7) zVar;
                    pair = new Pair(a7Var.D, a7Var.z);
                }
                if (pair != null) {
                    splitPageOverlayFragment.D1((RecyclerView) pair.f87263a, (RecyclerView) pair.b);
                    return;
                }
                return;
            case 1:
                in.swiggy.android.commonapp.navigator.e eVar = SplitPageOverlayFragment.W1;
                k kVarA2 = splitPageOverlayFragment.A1();
                if (kVarA2 == null || (bVar2 = kVarA2.A) == null) {
                    return;
                }
                bVar2.o(new a(splitPageOverlayFragment, 0));
                return;
            default:
                in.swiggy.android.commonapp.navigator.e eVar2 = SplitPageOverlayFragment.W1;
                z zVar2 = (z) ((in.swiggy.android.instamartcommons.databinding.c) splitPageOverlayFragment.t1()).D.b;
                l lVar = zVar2 instanceof l ? (l) zVar2 : null;
                if (lVar == null || (recyclerView = lVar.w) == null) {
                    return;
                }
                splitPageOverlayFragment.D1(recyclerView);
                return;
        }
    }
}
