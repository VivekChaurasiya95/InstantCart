package in.swiggy.android.searchcommons.interfaces;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchkit.f;
import in.swiggy.dls.componentkit.searchbar.hint.b;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends f {
    boolean l();

    void n(String str, BusinessLine businessLine, Function0 function0);

    default void q(b bVar) {
        bVar.getClass();
    }
}
