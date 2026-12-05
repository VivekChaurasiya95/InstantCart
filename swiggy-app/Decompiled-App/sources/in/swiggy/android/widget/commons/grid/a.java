package in.swiggy.android.widget.commons.grid;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    default boolean d() {
        return false;
    }

    int g();

    int h();

    List j();

    default GridLayoutOrientation m() {
        return GridLayoutOrientation.DEFAULT;
    }

    int o();

    default void onRelease() {
    }
}
