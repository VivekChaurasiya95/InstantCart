package in.swiggy.android.blpathways.view;

import android.animation.TimeInterpolator;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public interface s {
    void a(f fVar);

    void b(int i2);

    void c(int i2, TimeInterpolator timeInterpolator, long j2);

    boolean d(int i2);

    void e(l lVar);

    View f(int i2);

    boolean g(int i2);

    boolean getCenterIndicatorOnTab();

    int getContentPaddingEnd();

    int getContentPaddingStart();

    float getFadeStartX();

    View getRowView();

    int getTabCount();

    int getViewportWidth();

    void h(f fVar);

    int i(int i2);

    View j(int i2);

    boolean k(Function0 function0);

    View l(int i2);

    default boolean m() {
        return false;
    }

    int n(int i2);
}
