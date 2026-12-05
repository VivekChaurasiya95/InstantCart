package in.swiggy.android.instamart_tooltip_kit;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import in.swiggy.android.mndutils.datamodel.ToolTipClassification;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f54428a;
    public final /* synthetic */ AtomicInteger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f54429c;

    public s(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, List list) {
        this.f54428a = atomicInteger;
        this.b = atomicInteger2;
        this.f54429c = list;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        String name;
        if (s.class.isAnonymousClass()) {
            name = s.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = s.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        in.swiggy.android.commons.utils.w.l(name, glideException);
        u.f54443c.put(ToolTipClassification.INSTAMART, Boolean.FALSE);
        return true;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        if (dataSource == DataSource.REMOTE) {
            this.f54428a.incrementAndGet();
        }
        if (this.b.incrementAndGet() != this.f54429c.size()) {
            return false;
        }
        u.f54443c.put(ToolTipClassification.INSTAMART, Boolean.TRUE);
        return false;
    }
}
