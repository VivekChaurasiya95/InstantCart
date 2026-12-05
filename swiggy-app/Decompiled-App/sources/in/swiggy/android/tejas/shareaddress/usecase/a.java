package in.swiggy.android.tejas.shareaddress.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.shareaddress.repository.b;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends e {

    @NotNull
    private final in.swiggy.android.tejas.shareaddress.repository.a addressDeepLinkRepo;

    public a(b bVar) {
        super(0);
        this.addressDeepLinkRepo = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        String str = (String) obj;
        str.getClass();
        return ((b) this.addressDeepLinkRepo).a(str);
    }
}
