package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: loaded from: classes5.dex */
public abstract class yh extends ViewModel implements in.swiggy.android.widget.list.paging.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.list.paging.c0 f35956a;

    public yh(in.swiggy.android.widget.list.paging.q qVar, Set set, Set set2, in.swiggy.android.widget.list.paging.d0 d0Var, Map map, BusinessLine businessLine) {
        EmptySet emptySet = EmptySet.f87282a;
        in.swiggy.android.widget.list.paging.p.f74699a.getClass();
        qVar.getClass();
        set.getClass();
        emptySet.getClass();
        map.getClass();
        businessLine.getClass();
        this.f35956a = new in.swiggy.android.widget.list.paging.c0(ViewModelKt.getViewModelScope(this), qVar, set, emptySet, set2, in.swiggy.android.widget.list.paging.o.b, this, d0Var, map, businessLine, null, Barcode.FORMAT_PDF417);
    }

    public final void J3(in.swiggy.android.widget.compose.kit.h0 h0Var) {
        in.swiggy.android.widget.list.paging.c0 c0Var = this.f35956a;
        in.swiggy.android.widget.list.paging.f0 f0Var = c0Var.f74653j;
        if (in.swiggy.android.widget.list.paging.f0.g(f0Var, h0Var)) {
            kotlinx.collections.immutable.b bVarC = f0Var.c();
            bVarC.getClass();
            c0Var.l(bVarC);
            c0Var.b(bVarC);
            c0Var.D.k(f0Var.o);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.f35956a.e();
        super.onCleared();
    }
}
