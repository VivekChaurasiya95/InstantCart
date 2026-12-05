package kotlinx.datetime.format;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends k {
    in.swiggy.android.mxn.feature.dineout.entityTile.ui.g b();

    default kotlinx.datetime.internal.format.d build() {
        ArrayList arrayList = (ArrayList) b().b;
        arrayList.getClass();
        return new kotlinx.datetime.internal.format.d(arrayList);
    }

    b f();
}
