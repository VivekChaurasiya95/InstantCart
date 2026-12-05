package androidx.customview.poolingcontainer;

import android.view.View;
import androidx.compose.ui.platform.k2;
import androidx.core.view.c1;
import java.util.ArrayList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.m;
import kotlin.sequences.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f10071a = c.pooling_container_listener_holder_tag;
    public static final int b = c.is_pooling_container_tag;

    public static final void a(View view) {
        view.getClass();
        m mVarA = o.a((Function2) c1.c(view).b);
        while (mVarA.hasNext()) {
            ArrayList arrayList = b((View) mVarA.next()).f10072a;
            for (int i2 = a0.i(arrayList); -1 < i2; i2--) {
                ((k2) arrayList.get(i2)).f8078a.e();
            }
        }
    }

    public static final b b(View view) {
        int i2 = f10071a;
        b bVar = (b) view.getTag(i2);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        view.setTag(i2, bVar2);
        return bVar2;
    }
}
