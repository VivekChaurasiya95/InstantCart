package in.swiggy.android.menupage.viewmodel;

import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f56929a = new r();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(obj instanceof GridEntity);
    }
}
