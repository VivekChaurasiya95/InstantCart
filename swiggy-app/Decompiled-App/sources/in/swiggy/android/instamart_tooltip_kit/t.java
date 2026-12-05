package in.swiggy.android.instamart_tooltip_kit;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import in.swiggy.android.mndutils.datamodel.ToolTipClassification;
import java.util.List;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements com.bumptech.glide.request.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.q f54431a;
    public final /* synthetic */ Ref$IntRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f54432c;

    public t(androidx.concurrent.futures.q qVar, Ref$IntRef ref$IntRef, List list) {
        this.f54431a = qVar;
        this.b = ref$IntRef;
        this.f54432c = list;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean i(GlideException glideException, Object obj, com.bumptech.glide.request.target.i iVar, boolean z) {
        String name;
        if (t.class.isAnonymousClass()) {
            name = t.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = t.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        in.swiggy.android.commons.utils.w.l(name, glideException);
        kotlinx.coroutines.n.h(this.f54431a, null);
        u.f54443c.put(ToolTipClassification.FOOD_MENU, Boolean.FALSE);
        return true;
    }

    @Override // com.bumptech.glide.request.f
    public final boolean k(Object obj, Object obj2, com.bumptech.glide.request.target.i iVar, DataSource dataSource, boolean z) {
        Ref$IntRef ref$IntRef = this.b;
        int i2 = ref$IntRef.f87427a + 1;
        ref$IntRef.f87427a = i2;
        if (i2 != this.f54432c.size()) {
            return false;
        }
        u.f54443c.put(ToolTipClassification.FOOD_MENU, Boolean.TRUE);
        return true;
    }
}
