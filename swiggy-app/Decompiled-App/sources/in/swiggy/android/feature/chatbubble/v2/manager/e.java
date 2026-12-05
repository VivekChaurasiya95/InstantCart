package in.swiggy.android.feature.chatbubble.v2.manager;

import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        in.swiggy.android.tejas.feature.chathead.models.v2.g gVarF = ((in.swiggy.android.tejas.feature.chathead.models.v2.f) obj2).f();
        Long lValueOf = gVarF != null ? Long.valueOf(gVarF.getCreatedAt()) : null;
        in.swiggy.android.tejas.feature.chathead.models.v2.g gVarF2 = ((in.swiggy.android.tejas.feature.chathead.models.v2.f) obj).f();
        return kotlin.comparisons.a.b(lValueOf, gVarF2 != null ? Long.valueOf(gVarF2.getCreatedAt()) : null);
    }
}
