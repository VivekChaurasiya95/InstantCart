package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EmptyList f7348a = EmptyList.f87280a;

    static {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
    }

    public static final List a(String str) {
        if (str == null) {
            return f7348a;
        }
        androidx.work.impl.model.m mVar = new androidx.work.impl.model.m(1);
        mVar.g(str);
        ArrayList arrayList = (ArrayList) mVar.f12634a;
        return arrayList != null ? arrayList : EmptyList.f87280a;
    }
}
