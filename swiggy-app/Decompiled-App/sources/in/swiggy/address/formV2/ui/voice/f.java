package in.swiggy.address.formV2.ui.voice;

import androidx.compose.runtime.h1;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f28355a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f28356c;

    public f(h1 h1Var, d0 d0Var, List list) {
        this.f28355a = h1Var;
        this.b = d0Var;
        this.f28356c = list;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int iIntValue = ((Number) obj).intValue();
        for (int i2 = 0; i2 < iIntValue; i2++) {
            h1 h1Var = this.f28355a;
            if (!((Set) h1Var.getValue()).contains(new Integer(i2))) {
                LinkedHashSet linkedHashSetH0 = CollectionsKt.H0((Iterable) h1Var.getValue());
                linkedHashSetH0.add(new Integer(i2));
                h1Var.setValue(linkedHashSetH0);
                n.w(this.b, null, null, new WaveformKt$WaveFormVisualizer$1$2$1$3$2(this.f28356c, i2, null), 3);
            }
        }
        return Unit.f87273a;
    }
}
