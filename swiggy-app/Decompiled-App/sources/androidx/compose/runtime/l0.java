package androidx.compose.runtime;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6606a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0(Object obj, int i2) {
        this.f6606a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f6606a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = ((m0) obj).f6610a;
                androidx.collection.p0 p0Var = new androidx.collection.p0(arrayList.size());
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    androidx.compose.runtime.composer.gapbuffer.e eVar = (androidx.compose.runtime.composer.gapbuffer.e) arrayList.get(i3);
                    Object obj2 = eVar.b;
                    int i4 = eVar.f6380a;
                    androidx.compose.runtime.collection.a.a(p0Var, obj2 != null ? new r0(Integer.valueOf(i4), eVar.b) : Integer.valueOf(i4), eVar);
                }
                return new androidx.compose.runtime.collection.a(p0Var);
            default:
                return new in.swiggy.android.commonsui.ui.binding.f((Fragment) obj);
        }
    }
}
