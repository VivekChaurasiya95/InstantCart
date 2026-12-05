package in.swiggy.android.commonsui.ui.binding;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {
    public in.swiggy.android.commonsui.viewpager.g o;
    public boolean p;

    public final void y(List list) {
        if (list != null) {
            int size = list.size();
            if (this.f32404g) {
                x(list);
            } else {
                if (size <= 1) {
                    x(list);
                    return;
                }
                x(CollectionsKt.j0(z.c(CollectionsKt.U(list)), CollectionsKt.j0(list, z.c(CollectionsKt.c0(list)))));
            }
        }
    }
}
