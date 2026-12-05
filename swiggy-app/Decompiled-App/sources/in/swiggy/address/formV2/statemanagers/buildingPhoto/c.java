package in.swiggy.address.formV2.statemanagers.buildingPhoto;

import androidx.work.impl.model.p;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public final String a() {
        if (this instanceof a) {
            return "addr_img_" + ((a) this).f27929a;
        }
        if (this instanceof b) {
            return w.k("addr_img_", ((b) this).f27931a);
        }
        p.j();
        return null;
    }
}
