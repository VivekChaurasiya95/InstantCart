package in.swiggy.android.commonsui.ui.base;

import com.facebook.appevents.j;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f32400d;

    public final void R3() {
        Boolean bool = Boolean.TRUE;
        if (this.f32400d == null) {
            this.f32400d = new HashMap();
        }
        HashMap map = this.f32400d;
        if (map != null) {
            map.put(-127, bool);
        }
    }

    public final Object S3() {
        HashMap map;
        HashMap map2 = this.f32400d;
        if (map2 == null || j.C(Boolean.valueOf(map2.containsKey(-127))) || (map = this.f32400d) == null) {
            return null;
        }
        return map.get(-127);
    }

    public void T3() {
    }
}
