package in.swiggy.android.feature.search.srp.improductdescription;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.base.h;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends h {
    public final String v;
    public j w;
    public i x;
    public in.swiggy.android.commonsui.utils.dls.a y;
    public in.swiggy.android.commonsui.utils.dls.h z;

    public c(String str) {
        str.getClass();
        this.v = str;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        j jVar = this.w;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        this.y = j.b(jVar, false, Integer.valueOf((int) f4().s(q.dimen_360dp)), Integer.valueOf((int) f4().s(q.dimen_386dp)), true, false, 496);
        String strK = in.swiggy.android.commons.utils.contextservice.c.k(V3(), this.v, false);
        i iVar = this.x;
        if (iVar != null) {
            this.z = i.d(iVar, AbstractC0233r.im_placeholder_transparent, strK, false, BucketKey$BucketKeyValue.AGGRESSIVE, 40);
        } else {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
    }
}
